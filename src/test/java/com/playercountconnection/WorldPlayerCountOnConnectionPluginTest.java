package com.playercountconnection;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class WorldPlayerCountOnConnectionPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(WorldPlayerCountOnConnectionPlugin.class);
		RuneLite.main(args);
	}
}