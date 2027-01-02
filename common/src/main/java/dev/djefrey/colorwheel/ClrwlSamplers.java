package dev.djefrey.colorwheel;

import dev.engine_room.flywheel.backend.Samplers;
import dev.engine_room.flywheel.backend.gl.GlTextureUnit;

public class ClrwlSamplers
{
	// Render
	public static final GlTextureUnit DIFFUSE = GlTextureUnit.T0;
	public static final GlTextureUnit OVERLAY = GlTextureUnit.T1;
	public static final GlTextureUnit LIGHT = GlTextureUnit.T2;
	public static final GlTextureUnit CRUMBLING = GlTextureUnit.T3;

	// Instancing
	public static final GlTextureUnit INSTANCE_BUFFER = Samplers.INSTANCE_BUFFER;
	public static final GlTextureUnit LIGHT_LUT = Samplers.LIGHT_LUT;
	public static final GlTextureUnit LIGHT_SECTIONS = Samplers.LIGHT_SECTIONS;

	// OIT
	public static final GlTextureUnit DEPTH_RANGE = GlTextureUnit.T7;
	public static final GlTextureUnit NOISE = GlTextureUnit.T8;
	public static final GlTextureUnit FIRST_COEFFICIENT = GlTextureUnit.T9;

	public static GlTextureUnit getAccumulate(int idx)
	{
		return GlTextureUnit.fromGlEnum(GlTextureUnit.T0.glEnum + idx);
	}

	public static GlTextureUnit getCoefficient(int idx)
	{
		return GlTextureUnit.fromGlEnum(FIRST_COEFFICIENT.glEnum + idx);
	}
}
