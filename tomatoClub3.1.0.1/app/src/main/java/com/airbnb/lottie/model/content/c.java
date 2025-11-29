package com.airbnb.lottie.model.content;

/* compiled from: GradientColor.java */
/* loaded from: classes.dex */
public class c {
    private final float[] a;
    private final int[] b;

    public c(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public int[] a() {
        return this.b;
    }

    public float[] b() {
        return this.a;
    }

    public int c() {
        return this.b.length;
    }

    public void a(c cVar, c cVar2, float f) {
        if (cVar.b.length == cVar2.b.length) {
            for (int i = 0; i < cVar.b.length; i++) {
                this.a[i] = c3.c(cVar.a[i], cVar2.a[i], f);
                this.b[i] = z2.a(f, cVar.b[i], cVar2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.b.length + " vs " + cVar2.b.length + ")");
    }
}
