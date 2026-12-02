package matsyir.pvpperformancetracker.controllers;

import com.google.gson.Gson;
import matsyir.pvpperformancetracker.PvpPerformanceTrackerPlugin;
import matsyir.pvpperformancetracker.models.FightLogEntry;
import matsyir.pvpperformancetracker.views.FightPerformancePanel;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class FightPerformanceBgStyleTest
{
	@BeforeClass
	public static void setUpPlugin()
	{
		// BackgroundStyle loads its images through PLUGIN.getClass() in its static initializer
		if (PvpPerformanceTrackerPlugin.PLUGIN == null)
		{
			PvpPerformanceTrackerPlugin.PLUGIN = new PvpPerformanceTrackerPlugin();
		}
	}

	@Test
	public void bgStyleHandlesNullActualDamageSum()
	{
		// Saved fights without the "aD" field deserialize with a null actualDamageSum
		FightLogEntry entry = new Gson().fromJson("{\"m\":\"MELEE_DAGGER_SLASH\",\"h\":25}", FightLogEntry.class);
		assertNull(entry.getActualDamageSum());

		FightPerformance fight = new FightPerformance();
		fight.competitor = new Fighter("Player A");
		fight.opponent = new Fighter("Player B");
		fight.competitor.getFightLogEntries().add(entry);
		fight.opponent.died();

		assertEquals(FightPerformancePanel.BackgroundStyle.DEFAULT, fight.getBgStyle());
	}
}
