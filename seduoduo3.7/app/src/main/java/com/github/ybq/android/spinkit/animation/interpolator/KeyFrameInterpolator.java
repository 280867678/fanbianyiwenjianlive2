package com.github.ybq.android.spinkit.animation.interpolator;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public class KeyFrameInterpolator implements Interpolator {

    /* renamed from: a */
    public TimeInterpolator f13257a;

    /* renamed from: b */
    public float[] f13258b;

    public KeyFrameInterpolator(TimeInterpolator timeInterpolator, float... fArr) {
        this.f13257a = timeInterpolator;
        this.f13258b = fArr;
    }

    /* renamed from: a */
    public static KeyFrameInterpolator m31256a(float... fArr) {
        KeyFrameInterpolator keyFrameInterpolator = new KeyFrameInterpolator(Ease.m31258a(), new float[0]);
        keyFrameInterpolator.m31255b(fArr);
        return keyFrameInterpolator;
    }

    /* renamed from: b */
    public void m31255b(float... fArr) {
        this.f13258b = fArr;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f13258b.length > 1) {
            int i = 0;
            while (true) {
                float[] fArr = this.f13258b;
                if (i >= fArr.length - 1) {
                    break;
                }
                float f2 = fArr[i];
                i++;
                float f3 = fArr[i];
                float f4 = f3 - f2;
                if (f >= f2 && f <= f3) {
                    return f2 + (this.f13257a.getInterpolation((f - f2) / f4) * f4);
                }
            }
        }
        return this.f13257a.getInterpolation(f);
    }

    /* renamed from: a */
    public static KeyFrameInterpolator m31257a(float f, float f2, float f3, float f4, float... fArr) {
        KeyFrameInterpolator keyFrameInterpolator = new KeyFrameInterpolator(PathInterpolatorCompat.m31254a(f, f2, f3, f4), new float[0]);
        keyFrameInterpolator.m31255b(fArr);
        return keyFrameInterpolator;
    }
}
