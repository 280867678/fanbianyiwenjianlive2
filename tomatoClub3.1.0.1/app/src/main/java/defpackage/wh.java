package defpackage;

import android.view.animation.Interpolator;
import defpackage.yh;
import java.util.ArrayList;

/* compiled from: FloatKeyframeSet.java */
/* renamed from: wh  reason: default package */
/* loaded from: classes.dex */
class wh extends zh {
    private float f;
    private float g;
    private float h;
    private boolean i = true;

    public wh(yh.a... aVarArr) {
        super(aVarArr);
    }

    @Override // defpackage.zh
    public Object a(float f) {
        return Float.valueOf(b(f));
    }

    public float b(float f) {
        int i = this.a;
        if (i == 2) {
            if (this.i) {
                this.i = false;
                this.f = ((yh.a) this.d.get(0)).d();
                this.g = ((yh.a) this.d.get(1)).d();
                this.h = this.g - this.f;
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            bi biVar = this.e;
            if (biVar == null) {
                return this.f + (f * this.h);
            }
            return ((Number) biVar.evaluate(f, Float.valueOf(this.f), Float.valueOf(this.g))).floatValue();
        } else if (f <= 0.0f) {
            yh.a aVar = (yh.a) this.d.get(0);
            yh.a aVar2 = (yh.a) this.d.get(1);
            float d = aVar.d();
            float d2 = aVar2.d();
            float a = aVar.a();
            float a2 = aVar2.a();
            Interpolator b = aVar2.b();
            if (b != null) {
                f = b.getInterpolation(f);
            }
            float f2 = (f - a) / (a2 - a);
            bi biVar2 = this.e;
            return biVar2 == null ? d + (f2 * (d2 - d)) : ((Number) biVar2.evaluate(f2, Float.valueOf(d), Float.valueOf(d2))).floatValue();
        } else if (f >= 1.0f) {
            yh.a aVar3 = (yh.a) this.d.get(i - 2);
            yh.a aVar4 = (yh.a) this.d.get(this.a - 1);
            float d3 = aVar3.d();
            float d4 = aVar4.d();
            float a3 = aVar3.a();
            float a4 = aVar4.a();
            Interpolator b2 = aVar4.b();
            if (b2 != null) {
                f = b2.getInterpolation(f);
            }
            float f3 = (f - a3) / (a4 - a3);
            bi biVar3 = this.e;
            return biVar3 == null ? d3 + (f3 * (d4 - d3)) : ((Number) biVar3.evaluate(f3, Float.valueOf(d3), Float.valueOf(d4))).floatValue();
        } else {
            yh.a aVar5 = (yh.a) this.d.get(0);
            int i2 = 1;
            while (true) {
                int i3 = this.a;
                if (i2 >= i3) {
                    return ((Number) this.d.get(i3 - 1).c()).floatValue();
                }
                yh.a aVar6 = (yh.a) this.d.get(i2);
                if (f < aVar6.a()) {
                    Interpolator b3 = aVar6.b();
                    if (b3 != null) {
                        f = b3.getInterpolation(f);
                    }
                    float a5 = (f - aVar5.a()) / (aVar6.a() - aVar5.a());
                    float d5 = aVar5.d();
                    float d6 = aVar6.d();
                    bi biVar4 = this.e;
                    return biVar4 == null ? d5 + (a5 * (d6 - d5)) : ((Number) biVar4.evaluate(a5, Float.valueOf(d5), Float.valueOf(d6))).floatValue();
                }
                i2++;
                aVar5 = aVar6;
            }
        }
    }

    @Override // defpackage.zh
    public wh clone() {
        ArrayList<yh> arrayList = this.d;
        int size = arrayList.size();
        yh.a[] aVarArr = new yh.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = (yh.a) arrayList.get(i).clone();
        }
        return new wh(aVarArr);
    }
}
