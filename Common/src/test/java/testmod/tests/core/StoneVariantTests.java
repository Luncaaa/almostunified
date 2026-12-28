package testmod.tests.core;

import net.minecraft.resources.Identifier;

import com.almostreliable.unified.api.AlmostUnified;

import testmod.gametest_core.SimpleGameTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class StoneVariantTests {

    @SimpleGameTest
    public void testOresWithMultipleStoneVariantsAreNotUnified() {
        var lookup = AlmostUnified.INSTANCE.getRuntimeOrThrow().getUnificationLookup();

        assertNull(lookup.getVariantItemTarget(Identifier.parse("testmod:tin_ore")), "has both item tags");
        assertNull(lookup.getVariantItemTarget(Identifier.parse("ie_fake:tin_ore")), "has both block tags");

        // testmod has the highest priority, but its ore is skipped
        var target = lookup.getVariantItemTarget(Identifier.parse("thermal_fake:tin_ore"));
        assertNotNull(target);
        assertEquals(Identifier.parse("meka_fake:tin_ore"), target.id());
    }
}
