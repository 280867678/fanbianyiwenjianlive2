package defpackage;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* compiled from: KeyFrameInterpolator.java */
/* renamed from: t9  reason: default package */
/* loaded from: classes.dex */
public class t9 implements Interpolator {
    private TimeInterpolator a;
    private float[] b;

    public t9(TimeInterpolator timeInterpolator, float... fArr) {
        this.a = timeInterpolator;
        this.b = fArr;
    }

    public static t9 a(float f, float f2, float f3, float f4, float... fArr) {
        t9 t9Var = new t9(u9.a(f, f2, f3, f4), new float[0]);
        t9Var.a(fArr);
        return t9Var;
    }

    public static t9 b(float... fArr) {
        t9 t9Var = new t9(s9.a(), new float[0]);
        t9Var.a(fArr);
        return t9Var;
    }

    @Override // android.animation.TimeInterpolator
    public synchronized float getInterpolation(float f) {
        if (this.b.length > 1) {
            int i = 0;
            while (i < this.b.length - 1) {
                float f2 = this.b[i];
                i++;
                float f3 = this.b[i];
                float f4 = f3 - f2;
                if (f >= f2 && f <= f3) {
                    return f2 + (this.a.getInterpolation((f - f2) / f4) * f4);
                }
            }
        }
        return this.a.getInterpolation(f);
    }

    public void a(float... fArr) {
        this.b = fArr;
    }
}
