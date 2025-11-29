package tencent.p311j8;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

/* compiled from: FloatingActionButtonImpl.java */
/* renamed from: tencent.j8.i */
/* loaded from: classes.dex */
public class C2615i implements TypeEvaluator<Float> {

    /* renamed from: a */
    public FloatEvaluator f11671a = new FloatEvaluator();

    public C2615i(C2606h hVar) {
    }

    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f, Float f2, Float f3) {
        float floatValue = this.f11671a.evaluate(f, (Number) f2, (Number) f3).floatValue();
        if (floatValue < 0.1f) {
            floatValue = 0.0f;
        }
        return Float.valueOf(floatValue);
    }
}
