package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class VideoDecoderGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final C4699r f17820a;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4699r c4699r = new C4699r(this);
        this.f17820a = c4699r;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(c4699r);
        setRenderMode(0);
    }

    /* renamed from: getVideoDecoderOutputBufferRenderer */
    public AbstractC4701t m11855x68c138e3() {
        return this.f17820a;
    }
}
