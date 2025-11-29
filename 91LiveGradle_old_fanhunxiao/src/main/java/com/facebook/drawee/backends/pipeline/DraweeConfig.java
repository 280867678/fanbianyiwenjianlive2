package com.facebook.drawee.backends.pipeline;

import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.drawable.DrawableFactory;

public class DraweeConfig {
    public ImmutableList<DrawableFactory> getCustomDrawableFactories() {
        throw null;
    }

    public Supplier<Boolean> getDebugOverlayEnabledSupplier() {
        throw null;
    }

    public PipelineDraweeControllerFactory getPipelineDraweeControllerFactory() {
        throw null;
    }
}
