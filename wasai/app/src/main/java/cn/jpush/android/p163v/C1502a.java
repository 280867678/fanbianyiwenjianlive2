package cn.jpush.android.p163v;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.p144d.C1356d;

/* renamed from: cn.jpush.android.v.a */
/* loaded from: classes.dex */
public class C1502a extends C1508c {

    /* renamed from: A */
    private int f7194A;

    /* renamed from: B */
    private int f7195B;

    /* renamed from: w */
    private float f7196w;

    /* renamed from: x */
    private float f7197x;

    /* renamed from: y */
    private float f7198y;

    /* renamed from: z */
    private int f7199z;

    /* renamed from: cn.jpush.android.v.a$a */
    /* loaded from: classes.dex */
    public static class C1504a {

        /* renamed from: a */
        private float f7200a;

        /* renamed from: b */
        private float f7201b;

        /* renamed from: c */
        private float f7202c;

        /* renamed from: d */
        private int f7203d;

        /* renamed from: e */
        private int f7204e;

        /* renamed from: f */
        private int f7205f;

        /* renamed from: g */
        private C1356d f7206g;

        /* renamed from: a */
        public C1504a m17718a(float f) {
            this.f7200a = f * 1000.0f;
            return this;
        }

        /* renamed from: a */
        public C1504a m17717a(int i) {
            this.f7203d = i;
            return this;
        }

        /* renamed from: a */
        public C1504a m17716a(C1356d dVar) {
            this.f7206g = dVar;
            return this;
        }

        /* renamed from: a */
        public C1502a m17719a() {
            Logger.m18398d("InAppBannerMessage", "build InAppBannerMessage object");
            return new C1502a(this.f7200a, this.f7201b, this.f7202c, this.f7203d, this.f7204e, this.f7205f, this.f7206g);
        }

        /* renamed from: b */
        public C1504a m17715b(float f) {
            this.f7201b = f * 1000.0f;
            return this;
        }

        /* renamed from: b */
        public C1504a m17714b(int i) {
            this.f7204e = i;
            return this;
        }

        /* renamed from: c */
        public C1504a m17713c(float f) {
            this.f7202c = f * 1000.0f;
            return this;
        }

        /* renamed from: c */
        public C1504a m17712c(int i) {
            this.f7205f = i;
            return this;
        }
    }

    private C1502a(float f, float f2, float f3, int i, int i2, int i3, C1356d dVar) {
        super(dVar);
        this.f7196w = f;
        this.f7197x = f2;
        this.f7198y = f3;
        this.f7199z = i;
        this.f7194A = i2;
        this.f7195B = i3;
    }

    /* renamed from: h */
    public static C1504a m17720h() {
        return new C1504a();
    }

    /* renamed from: a */
    public int m17727a() {
        return this.f7199z;
    }

    /* renamed from: b */
    public int m17726b() {
        return this.f7194A;
    }

    /* renamed from: c */
    public int m17725c() {
        return this.f7195B;
    }

    /* renamed from: d */
    public boolean m17724d() {
        return this.f7196w > 0.0f;
    }

    /* renamed from: e */
    public float m17723e() {
        return this.f7196w;
    }

    /* renamed from: f */
    public float m17722f() {
        return this.f7197x;
    }

    /* renamed from: g */
    public float m17721g() {
        return this.f7198y;
    }
}
