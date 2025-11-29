package com.cleveroad.fanlayoutmanager;

import android.content.Context;

/* renamed from: com.cleveroad.fanlayoutmanager.f */
/* loaded from: classes.dex */
public class FanLayoutManagerSettings {

    /* renamed from: a */
    private static final float f12695a = 120.0f;

    /* renamed from: b */
    private static final float f12696b = 160.0f;

    /* renamed from: c */
    private float f12697c;

    /* renamed from: d */
    private float f12698d;

    /* renamed from: e */
    private int f12699e;

    /* renamed from: f */
    private int f12700f;

    /* renamed from: g */
    private boolean f12701g;

    /* renamed from: h */
    private float f12702h;

    private FanLayoutManagerSettings(C2020a aVar) {
        this.f12697c = aVar.f12705c;
        this.f12698d = aVar.f12706d;
        this.f12701g = aVar.f12707e;
        this.f12702h = aVar.f12708f;
        this.f12699e = aVar.f12709g;
        this.f12700f = aVar.f12710h;
    }

    /* renamed from: a */
    public static C2020a m24092a(Context context) {
        return new C2020a(context);
    }

    /* renamed from: a */
    float m24093a() {
        return this.f12697c;
    }

    /* renamed from: b */
    float m24091b() {
        return this.f12698d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m24090c() {
        return this.f12701g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m24089d() {
        return this.f12702h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m24088e() {
        return this.f12699e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m24087f() {
        return this.f12700f;
    }

    /* compiled from: FanLayoutManagerSettings.java */
    /* renamed from: com.cleveroad.fanlayoutmanager.f$a */
    /* loaded from: classes.dex */
    public static final class C2020a {

        /* renamed from: a */
        private static final float f12703a = 10.0f;

        /* renamed from: b */
        private Context f12704b;

        /* renamed from: c */
        private float f12705c;

        /* renamed from: d */
        private float f12706d;

        /* renamed from: e */
        private boolean f12707e;

        /* renamed from: f */
        private float f12708f;

        /* renamed from: g */
        private int f12709g;

        /* renamed from: h */
        private int f12710h;

        private C2020a(Context context) {
            this.f12704b = context;
        }

        /* renamed from: a */
        public C2020a m24085a(float f) {
            this.f12705c = f;
            this.f12709g = Math.round(this.f12704b.getResources().getDisplayMetrics().density * f);
            this.f12709g = Math.min(this.f12704b.getResources().getDisplayMetrics().widthPixels, this.f12709g);
            return this;
        }

        /* renamed from: b */
        public C2020a m24082b(float f) {
            this.f12706d = f;
            this.f12710h = Math.round(this.f12704b.getResources().getDisplayMetrics().density * f);
            this.f12710h = Math.min(this.f12704b.getResources().getDisplayMetrics().heightPixels, this.f12710h);
            return this;
        }

        /* renamed from: a */
        public C2020a m24083a(boolean z) {
            this.f12707e = z;
            return this;
        }

        /* renamed from: c */
        public C2020a m24080c(float f) {
            if (f <= 0.0f) {
                return this;
            }
            this.f12708f = Math.min(10.0f, f);
            return this;
        }

        /* renamed from: a */
        public FanLayoutManagerSettings m24086a() {
            if (Float.compare(this.f12705c, 0.0f) == 0) {
                m24085a(FanLayoutManagerSettings.f12695a);
            }
            if (Float.compare(this.f12706d, 0.0f) == 0) {
                m24082b(FanLayoutManagerSettings.f12696b);
            }
            return new FanLayoutManagerSettings(this);
        }
    }
}
