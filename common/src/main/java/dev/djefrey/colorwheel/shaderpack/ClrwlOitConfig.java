package dev.djefrey.colorwheel.shaderpack;

import dev.djefrey.colorwheel.engine.ClrwlOitAccumulateOverride;

import java.util.Collections;
import java.util.List;

public record ClrwlOitConfig(boolean isEnabled, int[] coeffRanks, List<ClrwlOitAccumulateOverride> accumulateOverrides)
{
    public static ClrwlOitConfig enabled(int[] coeffRanks, List<ClrwlOitAccumulateOverride> accumulateOverrides)
    {
        return new ClrwlOitConfig(true, coeffRanks, accumulateOverrides);
    }

    public static ClrwlOitConfig disabled()
    {
        return new ClrwlOitConfig(false, new int[]{}, Collections.emptyList());
    }
}
