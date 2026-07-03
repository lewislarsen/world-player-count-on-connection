package com.playercountconnection;

import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.WorldsFetch;
import net.runelite.client.game.WorldService;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.http.api.worlds.World;
import net.runelite.http.api.worlds.WorldResult;

@Slf4j
@PluginDescriptor(
		name = "World Player Count On Connection"
)
public class WorldPlayerCountOnConnectionPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private WorldService worldService;

	private volatile WorldResult worldResult;

	@Override
	protected void startUp() throws Exception
	{
		log.debug("World Player Count On Connection started!");
		worldResult = worldService.getWorlds();
	}

	@Override
	protected void shutDown() throws Exception
	{
		log.debug("World Player Count On Connection stopped!");
		worldResult = null;
	}

	@Subscribe
	public void onWorldsFetch(WorldsFetch worldsFetch)
	{
		worldResult = worldService.getWorlds();
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{
		if (gameStateChanged.getGameState() != GameState.LOGGED_IN)
		{
			return;
		}

		int currentWorld = client.getWorld();
		String message;

		if (worldResult == null)
		{
			message = "World player count is not available yet.";
		}
		else
		{
			World world = worldResult.findWorld(currentWorld);
			message = world != null
					? "World " + currentWorld + " currently has " + world.getPlayers() + " players online."
					: "Could not find World " + currentWorld + " in the world list.";
		}

		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", message, null);
	}
}