package tencent.p119d4;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* renamed from: tencent.d4.a */
/* loaded from: classes.dex */
public class KeyFrameInterpolator implements Interpolator {

    /* renamed from: a */
    public TimeInterpolator f7216a;

    /* renamed from: b */
    public float[] f7217b;

    public KeyFrameInterpolator(TimeInterpolator timeInterpolator, float... fArr) {
        this.f7216a = timeInterpolator;
        this.f7217b = fArr;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f7217b.length > 1) {
            int i = 0;
            while (true) {
                float[] fArr = this.f7217b;
                if (i >= fArr.length - 1) {
                    break;
                }
                float f2 = fArr[i];
                i++;
                float f3 = fArr[i];
                float f4 = f3 - f2;
                if (f >= f2 && f <= f3) {
                    return (this.f7216a.getInterpolation((f - f2) / f4) * f4) + f2;
                }
            }
        }
        return this.f7216a.getInterpolation(f);
    }
}
