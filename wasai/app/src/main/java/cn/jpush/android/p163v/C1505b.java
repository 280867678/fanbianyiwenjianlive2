package cn.jpush.android.p163v;

import android.annotation.SuppressLint;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p144d.C1356d;

/* renamed from: cn.jpush.android.v.b */
/* loaded from: classes.dex */
public class C1505b extends C1508c {

    /* renamed from: w */
    private int f7207w;

    /* renamed from: x */
    private double f7208x;

    /* renamed from: y */
    private float f7209y;

    /* renamed from: cn.jpush.android.v.b$a */
    /* loaded from: classes.dex */
    public static class C1507a {

        /* renamed from: a */
        private int f7210a;

        /* renamed from: b */
        private double f7211b;

        /* renamed from: c */
        private float f7212c;

        /* renamed from: d */
        private C1356d f7213d;

        /* renamed from: a */
        public C1507a m17706a(float f) {
            this.f7211b = Math.min(Math.max(f, 0.0f), 1.0f);
            return this;
        }

        @SuppressLint({"RtlHardcoded"})
        /* renamed from: a */
        public C1507a m17705a(int i) {
            int i2;
            if (i > 1 || i < 0) {
                i = 0;
            }
            switch (i) {
                case 0:
                    i2 = 53;
                    break;
                case 1:
                    i2 = 51;
                    break;
                default:
                    return this;
            }
            this.f7210a = i2;
            return this;
        }

        /* renamed from: a */
        public C1507a m17704a(C1356d dVar) {
            this.f7213d = dVar;
            return this;
        }

        /* renamed from: a */
        public C1505b m17707a() {
            Logger.m18398d("InAppFloatMessage", "build InAppFloatMessage object, floatMarginYPer: " + this.f7211b);
            return new C1505b(this.f7210a, this.f7211b, this.f7212c, this.f7213d);
        }

        /* renamed from: b */
        public C1507a m17703b(float f) {
            this.f7212c = f * 1000.0f;
            return this;
        }
    }

    private C1505b(int i, double d, float f, C1356d dVar) {
        super(dVar);
        this.f7207w = i;
        this.f7208x = d;
        this.f7209y = f;
    }

    /* renamed from: d */
    public static C1507a m17708d() {
        return new C1507a();
    }

    /* renamed from: a */
    public int m17711a() {
        return this.f7207w;
    }

    /* renamed from: b */
    public double m17710b() {
        return this.f7208x;
    }

    /* renamed from: c */
    public float m17709c() {
        return this.f7209y;
    }
}
