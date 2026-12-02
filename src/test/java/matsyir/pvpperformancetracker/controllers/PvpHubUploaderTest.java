package matsyir.pvpperformancetracker.controllers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import matsyir.pvpperformancetracker.PvpPerformanceTrackerConfig;
import matsyir.pvpperformancetracker.PvpPerformanceTrackerPlugin;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class PvpHubUploaderTest
{
	@Test
	public void uploadOmitsOnlyTheOpponentName()
	{
		PvpPerformanceTrackerConfig previousConfig = PvpPerformanceTrackerPlugin.CONFIG;
		PvpPerformanceTrackerPlugin.CONFIG = new PvpPerformanceTrackerConfig() {};
		try
		{
			assertOpponentNameOmitted();
		}
		finally
		{
			PvpPerformanceTrackerPlugin.CONFIG = previousConfig;
		}
	}

	private void assertOpponentNameOmitted()
	{
		Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
		FightPerformance fight = new FightPerformance();
		fight.competitor = new Fighter("Player A");
		fight.opponent = new Fighter("Player B");
		fight.opponent.died();

		JsonObject payload = gson.fromJson(PvpHubUploader.serializeFightUpload(fight, gson, 30), JsonObject.class);
		JsonObject expectedOpponent = gson.toJsonTree(fight.opponent).getAsJsonObject();
		expectedOpponent.remove("n");

		assertEquals("Player A", payload.getAsJsonObject("c").get("n").getAsString());
		assertEquals(30, payload.get("publicDelaySeconds").getAsInt());
		assertEquals(expectedOpponent, payload.getAsJsonObject("o"));
		assertFalse(payload.toString().contains("Player B"));
		assertEquals("Player B", fight.opponent.getName());
	}
}
