package com.cleveroad.fanlayoutmanager;

import android.content.Context;

/* renamed from: com.cleveroad.fanlayoutmanager.f */
/* loaded from: classes.dex */
public class FanLayoutManagerSettings {

    /* renamed from: a */
    private static final float f14633a = 120.0f;

    /* renamed from: b */
    private static final float f14634b = 160.0f;

    /* renamed from: c */
    private float f14635c;

    /* renamed from: d */
    private float f14636d;

    /* renamed from: e */
    private int f14637e;

    /* renamed from: f */
    private int f14638f;

    /* renamed from: g */
    private boolean f14639g;

    /* renamed from: h */
    private float f14640h;

    private FanLayoutManagerSettings(C2368a aVar) {
        this.f14635c = aVar.f14643c;
        this.f14636d = aVar.f14644d;
        this.f14639g = aVar.f14645e;
        this.f14640h = aVar.f14646f;
        this.f14637e = aVar.f14647g;
        this.f14638f = aVar.f14648h;
    }

    /* renamed from: a */
    public static C2368a m26772a(Context context) {
        return new C2368a(context);
    }

    /* renamed from: a */
    float m26773a() {
        return this.f14635c;
    }

    /* renamed from: b */
    float m26771b() {
        return this.f14636d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m26770c() {
        return this.f14639g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m26769d() {
        return this.f14640h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m26768e() {
        return this.f14637e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m26767f() {
        return this.f14638f;
    }

    /* compiled from: FanLayoutManagerSettings.java */
    /* renamed from: com.cleveroad.fanlayoutmanager.f$a */
    /* loaded from: classes.dex */
    public static final class C2368a {

        /* renamed from: a */
        private static final float f14641a = 10.0f;

        /* renamed from: b */
        private Context f14642b;

        /* renamed from: c */
        private float f14643c;

        /* renamed from: d */
        private float f14644d;

        /* renamed from: e */
        private boolean f14645e;

        /* renamed from: f */
        private float f14646f;

        /* renamed from: g */
        private int f14647g;

        /* renamed from: h */
        private int f14648h;

        private C2368a(Context context) {
            this.f14642b = context;
        }

        /* renamed from: a */
        public C2368a m26765a(float f) {
            this.f14643c = f;
            this.f14647g = Math.round(this.f14642b.getResources().getDisplayMetrics().density * f);
            this.f14647g = Math.min(this.f14642b.getResources().getDisplayMetrics().widthPixels, this.f14647g);
            return this;
        }

        /* renamed from: b */
        public C2368a m26762b(float f) {
            this.f14644d = f;
            this.f14648h = Math.round(this.f14642b.getResources().getDisplayMetrics().density * f);
            this.f14648h = Math.min(this.f14642b.getResources().getDisplayMetrics().heightPixels, this.f14648h);
            return this;
        }

        /* renamed from: a */
        public C2368a m26763a(boolean z) {
            this.f14645e = z;
            return this;
        }

        /* renamed from: c */
        public C2368a m26760c(float f) {
            if (f <= 0.0f) {
                return this;
            }
            this.f14646f = Math.min(10.0f, f);
            return this;
        }

        /* renamed from: a */
        public FanLayoutManagerSettings m26766a() {
            if (Float.compare(this.f14643c, 0.0f) == 0) {
                m26765a(FanLayoutManagerSettings.f14633a);
            }
            if (Float.compare(this.f14644d, 0.0f) == 0) {
                m26762b(FanLayoutManagerSettings.f14634b);
            }
            return new FanLayoutManagerSettings(this);
        }
    }
}
