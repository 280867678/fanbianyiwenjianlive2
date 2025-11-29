package org.opengl.surface;

import android.view.Surface;

/* loaded from: classes.dex */
public class GLRender {

    /* renamed from: a */
    long f66244a;

    /* renamed from: b */
    long f66245b;

    public native void createCanvas(int i, int i2, float f);

    public native boolean draw();

    public native byte[] getImageData(float[] fArr);

    public native Object nativeGetResult(String str);

    public native void nativeInput(String str);

    public native void nativeOnPause();

    public native void nativeOnStart();

    public native void nativeOnStop();

    public native void nativeSetSize(int i, int i2);

    public native void nativeSetSurface(Surface surface);

    public native String nativeSetup(String str, Object obj, String str2);

    public GLRender() {
        nativeOnStart();
    }

    static {
        System.loadLibrary("render");
    }

    /* renamed from: a */
    public long m1530a() {
        return this.f66244a;
    }

    /* renamed from: a */
    public void m1529a(long j) {
        this.f66244a = j;
    }

    /* renamed from: b */
    public long m1528b() {
        return this.f66245b;
    }

    /* renamed from: b */
    public void m1527b(long j) {
        this.f66245b = j;
    }
}
