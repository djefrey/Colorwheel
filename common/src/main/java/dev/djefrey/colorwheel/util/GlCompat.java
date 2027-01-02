package dev.djefrey.colorwheel.util;

import com.mojang.blaze3d.platform.GlUtil;
import dev.djefrey.colorwheel.Colorwheel;
import net.irisshaders.iris.gl.sampler.SamplerLimits;

import java.util.Locale;

public class GlCompat
{
    public static final boolean SUPPORTS_OIT = isOitSupported();

    public static void init()
    {

    }

    private static boolean isOitSupported()
    {
        // There are some rendering issues on Apple GPUs
        var isApple = GlUtil.getRenderer().toLowerCase(Locale.ROOT).startsWith("apple");

        // OIT requires a lot of Texture Units. If instancing is used, Colorwheel consumes at least 9 TUs.
        // In practice, this only discriminates against:
        // - old hardware, which would take a significant performance hit from the OIT pass
        // - Apple hardware, which is already unsupported
        var hasEnoughTUs = SamplerLimits.get().getMaxTextureUnits() > 16;

        Colorwheel.LOGGER.info("Is OIT supported ? Is not Apple: {}, has enough TUs: {}", !isApple, hasEnoughTUs);
        return !isApple && hasEnoughTUs;
    }
}
