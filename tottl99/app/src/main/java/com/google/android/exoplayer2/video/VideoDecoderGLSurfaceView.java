package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class VideoDecoderGLSurfaceView extends GLSurfaceView {

    /* renamed from: a */
    private final C4604r f17634a;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4604r c4604r = new C4604r(this);
        this.f17634a = c4604r;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(c4604r);
        setRenderMode(0);
    }

    /* renamed from: getVideoDecoderOutputBufferRenderer */
    public AbstractC4606t m32978x68c138e3() {
        return this.f17634a;
    }
}
