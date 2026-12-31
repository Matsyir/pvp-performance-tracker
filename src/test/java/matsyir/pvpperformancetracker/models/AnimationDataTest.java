package matsyir.pvpperformancetracker.models;

import matsyir.pvpperformancetracker.models.AnimationData.AttackStyle;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class AnimationDataTest
{
	@Test
	public void tracksGuthansWarspearAttackStyles()
	{
		assertNormalAttack(2080, AttackStyle.STAB);
		assertNormalAttack(2081, AttackStyle.SLASH);
		assertNormalAttack(2082, AttackStyle.CRUSH);
	}

	private static void assertNormalAttack(int animationId, AttackStyle expectedStyle)
	{
		AnimationData animation = AnimationData.fromId(animationId);
		assertNotNull("Missing animation " + animationId, animation);
		assertEquals(expectedStyle, animation.attackStyle);
		assertFalse(animation.isSpecial);
	}
}
