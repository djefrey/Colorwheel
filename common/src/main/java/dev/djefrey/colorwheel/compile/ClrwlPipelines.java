package dev.djefrey.colorwheel.compile;

import dev.djefrey.colorwheel.Colorwheel;
import dev.djefrey.colorwheel.compile.component.SsboInstanceComponent;
import dev.djefrey.colorwheel.indirect.ClrwlBufferBindings;
import dev.engine_room.flywheel.backend.compile.component.BufferTextureInstanceComponent;
import net.minecraft.resources.ResourceLocation;

import java.util.Collection;

public class ClrwlPipelines
{
    public enum ID
    {
        INSTANCING("instancing", "CLRWL_IS_INSTANCING"),
        INDIRECT("indirect", "CLRWL_IS_INDIRECT");

        private final String name;
        private final String define;

        ID(String name, String define)
        {
            this.name = name;
            this.define = define;
        }

        public String getName()
        {
            return this.name;
        }

        public String getDefine()
        {
            return this.define;
        }
    }

    public static final ResourceLocation INSTANCING_MAIN_VERT = Colorwheel.rl("internal/instancing/main.vert");
    public static final ResourceLocation INSTANCING_MAIN_GEOM = Colorwheel.rl("internal/instancing/main_geom.glsl");
    public static final ResourceLocation INSTANCING_MAIN_FRAG = Colorwheel.rl("internal/instancing/main.frag");

    public static final ResourceLocation INDIRECT_MAIN_VERT = Colorwheel.rl("internal/indirect/main.vert");
    public static final ResourceLocation INDIRECT_MAIN_GEOM = Colorwheel.rl("internal/indirect/main_geom.glsl");
    public static final ResourceLocation INDIRECT_MAIN_FRAG = Colorwheel.rl("internal/indirect/main.frag");

    private static final PipelineBuilder INSTANCING_BUILDER = PipelineBuilder.builder()
            .id(ID.INSTANCING)
            .extensions(ClrwlInstancedPrograms.EXTENSIONS)
            .assembler(BufferTextureInstanceComponent::new)
            .vertex(INSTANCING_MAIN_VERT)
            .geometry(INSTANCING_MAIN_GEOM)
            .fragment(INSTANCING_MAIN_FRAG);

    private static final PipelineBuilder INDIRECT_BUILDER = PipelineBuilder.builder()
            .id(ID.INDIRECT)
            .extensions(ClrwlIndirectPrograms.EXTENSIONS)
            .assembler(SsboInstanceComponent::new)
            .ssboOffset(ClrwlBufferBindings.TOTAL_BINDING_COUNT)
            .vertex(INDIRECT_MAIN_VERT)
            .geometry(INDIRECT_MAIN_GEOM)
            .fragment(INDIRECT_MAIN_FRAG);

    public static final ClrwlPrograms.Pipeline INSTANCING = INSTANCING_BUILDER.build(false);
    public static final ClrwlPrograms.Pipeline INSTANCING_FALLBACK = INSTANCING_BUILDER.build(true);

    public static final ClrwlPrograms.Pipeline INDIRECT = INDIRECT_BUILDER.build(false);
    public static final ClrwlPrograms.Pipeline INDIRECT_FALLBACK = INDIRECT_BUILDER.build(true);

    private static class PipelineBuilder
    {
        private ClrwlPipelines.ID id;
        private int ssboOffset = 0;
        private Collection<String> extensions;
        private ClrwlPrograms.Pipeline.InstanceAssembler assembler;
        private ResourceLocation vertex;
        private ResourceLocation geometry;
        private ResourceLocation fragment;

        static PipelineBuilder builder()
        {
            return new PipelineBuilder();
        }

        public PipelineBuilder id(ClrwlPipelines.ID id)
        {
            this.id = id;
            return this;
        }

        public PipelineBuilder ssboOffset(int ssboOffset)
        {
            this.ssboOffset = ssboOffset;
            return this;
        }

        public PipelineBuilder extensions(Collection<String> extensions)
        {
            this.extensions = extensions;
            return this;
        }

        public PipelineBuilder assembler(ClrwlPrograms.Pipeline.InstanceAssembler assembler)
        {
            this.assembler = assembler;
            return this;
        }

        public PipelineBuilder vertex(ResourceLocation vertex)
        {
            this.vertex = vertex;
            return this;
        }

        public PipelineBuilder geometry(ResourceLocation geometry)
        {
            this.geometry = geometry;
            return this;
        }

        public PipelineBuilder fragment(ResourceLocation fragment)
        {
            this.fragment = fragment;
            return this;
        }

        public ClrwlPrograms.Pipeline build(boolean fallback)
        {
            return new ClrwlPrograms.Pipeline(id, fallback, ssboOffset, extensions, assembler, vertex, geometry, fragment);
        }
    }
}
