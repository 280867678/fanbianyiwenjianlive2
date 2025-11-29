package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class VideoDecoderGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final C4626r f17647a;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4626r c4626r = new C4626r(this);
        this.f17647a = c4626r;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(c4626r);
        setRenderMode(0);
    }

    /* renamed from: getVideoDecoderOutputBufferRenderer */
    public AbstractC4628t m10945x68c138e3() {
        return this.f17647a;
    }
}
