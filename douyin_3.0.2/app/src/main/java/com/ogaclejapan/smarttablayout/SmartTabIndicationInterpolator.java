package com.ogaclejapan.smarttablayout;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: com.ogaclejapan.smarttablayout.b */
/* loaded from: classes2.dex */
public abstract class SmartTabIndicationInterpolator {

    /* renamed from: a */
    public static final SmartTabIndicationInterpolator f29624a = new C5594b();

    /* renamed from: b */
    public static final SmartTabIndicationInterpolator f29625b = new C5593a();

    /* renamed from: c */
    static final int f29626c = 0;

    /* renamed from: d */
    static final int f29627d = 1;

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: com.ogaclejapan.smarttablayout.b$a */
    /* loaded from: classes2.dex */
    public static class C5593a extends SmartTabIndicationInterpolator {
        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: a */
        public float mo6078a(float f) {
            return f;
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: b */
        public float mo6077b(float f) {
            return f;
        }
    }

    /* renamed from: a */
    public abstract float mo6078a(float f);

    /* renamed from: b */
    public abstract float mo6077b(float f);

    /* renamed from: c */
    public float mo6076c(float f) {
        return 1.0f;
    }

    /* renamed from: a */
    public static SmartTabIndicationInterpolator m6079a(int i) {
        switch (i) {
            case 0:
                return f29624a;
            case 1:
                return f29625b;
            default:
                throw new IllegalArgumentException("Unknown id: " + i);
        }
    }

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: com.ogaclejapan.smarttablayout.b$b */
    /* loaded from: classes2.dex */
    public static class C5594b extends SmartTabIndicationInterpolator {

        /* renamed from: e */
        private static final float f29628e = 3.0f;

        /* renamed from: f */
        private final Interpolator f29629f;

        /* renamed from: g */
        private final Interpolator f29630g;

        public C5594b() {
            this(3.0f);
        }

        public C5594b(float f) {
            this.f29629f = new AccelerateInterpolator(f);
            this.f29630g = new DecelerateInterpolator(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: a */
        public float mo6078a(float f) {
            return this.f29629f.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: b */
        public float mo6077b(float f) {
            return this.f29630g.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: c */
        public float mo6076c(float f) {
            return 1.0f / ((1.0f - mo6078a(f)) + mo6077b(f));
        }
    }
}
