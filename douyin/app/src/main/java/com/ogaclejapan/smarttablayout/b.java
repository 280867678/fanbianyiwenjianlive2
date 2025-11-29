package com.ogaclejapan.smarttablayout;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* compiled from: SmartTabIndicationInterpolator.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f9412a = new C0353b();

    /* renamed from: b  reason: collision with root package name */
    public static final b f9413b = new a();

    /* renamed from: c  reason: collision with root package name */
    static final int f9414c = 0;

    /* renamed from: d  reason: collision with root package name */
    static final int f9415d = 1;

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* loaded from: classes2.dex */
    public static class a extends b {
        @Override // com.ogaclejapan.smarttablayout.b
        public float a(float f) {
            return f;
        }

        @Override // com.ogaclejapan.smarttablayout.b
        public float b(float f) {
            return f;
        }
    }

    /* compiled from: SmartTabIndicationInterpolator.java */
    /* renamed from: com.ogaclejapan.smarttablayout.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0353b extends b {
        private static final float g = 3.0f;
        private final Interpolator e;
        private final Interpolator f;

        public C0353b() {
            this(3.0f);
        }

        @Override // com.ogaclejapan.smarttablayout.b
        public float a(float f) {
            return this.e.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.b
        public float b(float f) {
            return this.f.getInterpolation(f);
        }

        @Override // com.ogaclejapan.smarttablayout.b
        public float c(float f) {
            return 1.0f / ((1.0f - a(f)) + b(f));
        }

        public C0353b(float f) {
            this.e = new AccelerateInterpolator(f);
            this.f = new DecelerateInterpolator(f);
        }
    }

    public static b a(int i) {
        if (i == 0) {
            return f9412a;
        }
        if (i == 1) {
            return f9413b;
        }
        throw new IllegalArgumentException("Unknown id: " + i);
    }

    public abstract float a(float f);

    public abstract float b(float f);

    public float c(float f) {
        return 1.0f;
    }
}
