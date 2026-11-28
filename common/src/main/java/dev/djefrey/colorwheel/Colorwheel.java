package dev.djefrey.colorwheel;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;

public final class Colorwheel
{
    public static final String MOD_ID = "colorwheel";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Not ideal but good enough for now
    public static ClrwlConfig CONFIG = null;
    public static String FORMATTED_VERSION = ClrwlXplat.INSTANCE.getFormattedVersion();

    private static ClrwlSafeFlw SAFE_FLW_INSTANCE = null;

    public static void init(boolean hasFlywheel)
    {
        if (hasFlywheel)
        {
            ClrwlBackend.init();
        }
        else
        {
            LOGGER.warn("Flywheel is not installed, Colorwheel will be disabled");
        }
    }

    public static ClrwlSafeFlw getSafeFlw()
    {
        if (SAFE_FLW_INSTANCE == null)
        {
            try
            {
                if (ClrwlXplat.INSTANCE.doesHaveFlywheel())
                {
                    SAFE_FLW_INSTANCE = (ClrwlSafeFlw) Class.forName("dev.djefrey.colorwheel.ClrwlSafeFlwImpl").getConstructor().newInstance();
                }
                else
                {
                    SAFE_FLW_INSTANCE = new ClrwlSafeFlwNoop();
                }
            }
            catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e)
            {
                LOGGER.error("Could not load ClrwlSafeFlwImpl", e);
                throw new RuntimeException("Error while loading Colorwheel", e);
            }
        }

        return SAFE_FLW_INSTANCE;
    }

    public static ResourceLocation rl(String path)
    {
        return new ResourceLocation(MOD_ID, path);
    }

    public static boolean sendWarnMessage(MutableComponent component, boolean prefix)
    {
        var player =  Minecraft.getInstance().player;

        if (player == null)
        {
            return false;
        }

        var comp = prefix
                ? Component.literal("[Colorwheel] ")
                : Component.empty();

        comp.append(component);

        comp.setStyle(Style.EMPTY.withColor(TextColor.fromLegacyFormat(ChatFormatting.YELLOW)));
        player.sendSystemMessage(comp);

        return true;
    }

    public static boolean sendErrorMessage(Component component, boolean prefix)
    {
        var player =  Minecraft.getInstance().player;

        if (player == null)
        {
            return false;
        }

        var comp = prefix
                ? Component.literal("[Colorwheel] ")
                : Component.empty();

        comp.append(component);

        comp.setStyle(Style.EMPTY.withColor(TextColor.fromLegacyFormat(ChatFormatting.RED)));
        player.sendSystemMessage(comp);

        return true;
    }

    public static boolean sendEmptyMessage()
    {
        var player =  Minecraft.getInstance().player;

        if (player == null)
        {
            return false;
        }

        player.sendSystemMessage(Component.empty());

        return true;
    }
}
