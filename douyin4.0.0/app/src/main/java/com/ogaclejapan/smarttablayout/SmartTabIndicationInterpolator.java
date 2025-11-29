package com.ogaclejapan.smarttablayout;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: com.ogaclejapan.smarttablayout.b */
/* loaded from: classes2.dex */
public abstract class SmartTabIndicationInterpolator {

    /* renamed from: a */
    public static final SmartTabIndicationInterpolator f33257a = new C6664b();

    /* renamed from: b */
    public static final SmartTabIndicationInterpolator f33258b = new C6663a();

    /* renamed from: c */
    static final int f33259c = 0;

    /* renamed from: d */
    static final int f33260d = 1;

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: com.ogaclejapan.smarttablayout.b$a */
    /* loaded from: classes2.dex */
    public static class C6663a extends SmartTabIndicationInterpolator {
        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: a */
        public float mo5999a(float f) {
            return f;
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: b */
        public float mo5998b(float f) {
            return f;
        }
    }

    /* renamed from: a */
    public abstract float mo5999a(float f);

    /* renamed from: b */
    public abstract float mo5998b(float f);

    /* renamed from: c */
    public float mo5997c(float f) {
        return 1.0f;
    }

    /* renamed from: a */
    public static SmartTabIndicationInterpolator m6000a(int i) {
        switch (i) {
            case 0:
                return f33257a;
            case 1:
                return f33258b;
            default:
                throw new IllegalArgumentException("Unknown id: " + i);
        }
    }

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: com.ogaclejapan.smarttablayout.b$b */
    /* loaded from: classes2.dex */
    public static class C6664b extends SmartTabIndicationInterpolator {

        /* renamed from: e */
        private static final float f33261e = 3.0f;

        /* renamed from: f */
        private final Interpolator f33262f;

        /* renamed from: g */
        private final Interpolator f33263g;

        public C6664b() {
            this(3.0f);
        }

        public C6664b(float f) {
            this.f33262f = new AccelerateInterpolator(f);
            this.f33263g = new DecelerateInterpolator(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: a */
        public float mo5999a(float f) {
            return this.f33262f.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: b */
        public float mo5998b(float f) {
            return this.f33263g.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabIndicationInterpolator
        /* renamed from: c */
        public float mo5997c(float f) {
            return 1.0f / ((1.0f - mo5999a(f)) + mo5998b(f));
        }
    }
}
