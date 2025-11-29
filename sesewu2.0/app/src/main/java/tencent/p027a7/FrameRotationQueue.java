package tencent.p027a7;

import android.opengl.Matrix;
import tencent.p774y6.TimedValueQueue;

/* renamed from: tencent.a7.f */
/* loaded from: classes.dex */
public final class FrameRotationQueue {

    /* renamed from: a */
    public final float[] f5361a = new float[16];

    /* renamed from: b */
    public final float[] f5362b = new float[16];

    /* renamed from: c */
    public final TimedValueQueue<float[]> f5363c = new TimedValueQueue<>();

    /* renamed from: d */
    public boolean f5364d;

    /* renamed from: a */
    public static void m9910a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[8] * fArr2[8]) + (fArr2[10] * fArr2[10]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }
}
