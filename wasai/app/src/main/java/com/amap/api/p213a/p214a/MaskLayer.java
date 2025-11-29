package com.amap.api.p213a.p214a;

import com.autonavi.amap.mapcore.animation.GLAlphaAnimation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.amap.api.a.a.b */
/* loaded from: classes.dex */
public class MaskLayer {

    /* renamed from: a */
    public FloatBuffer f8705a;

    /* renamed from: b */
    public ShortBuffer f8706b;

    /* renamed from: i */
    private GLAlphaAnimation f8713i;

    /* renamed from: e */
    private float f8709e = 0.0f;

    /* renamed from: f */
    private float f8710f = 0.0f;

    /* renamed from: g */
    private float f8711g = 0.0f;

    /* renamed from: h */
    private float f8712h = 0.7f;

    /* renamed from: c */
    float[] f8707c = {-1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: d */
    short[] f8708d = {0, 1, 3, 0, 3, 2};

    public MaskLayer() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.f8708d.length * 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.f8706b = allocateDirect.asShortBuffer();
        this.f8706b.put(this.f8708d);
        this.f8706b.position(0);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(this.f8707c.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.f8705a = allocateDirect2.asFloatBuffer();
        this.f8705a.put(this.f8707c);
        this.f8705a.position(0);
    }

    /* renamed from: a */
    public void m16017a(int i, int i2, int i3, int i4) {
        this.f8709e = i / 255.0f;
        this.f8710f = i2 / 255.0f;
        this.f8711g = i3 / 255.0f;
        this.f8712h = i4 / 255.0f;
    }

    /* renamed from: a */
    public void m16016a(GLAlphaAnimation gLAlphaAnimation) {
        GLAlphaAnimation gLAlphaAnimation2 = this.f8713i;
        if (gLAlphaAnimation2 != null && !gLAlphaAnimation2.hasEnded()) {
            this.f8713i.cancel();
        }
        if (gLAlphaAnimation != null) {
            this.f8713i = gLAlphaAnimation;
            this.f8713i.start();
        }
    }
}
