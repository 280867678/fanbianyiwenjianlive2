package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.p226e.C4269a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public interface CircularRevealWidget extends CircularRevealHelper.AbstractC4262a {
    /* renamed from: K_ */
    void mo17574K_();

    /* renamed from: a */
    void mo17573a();

    void draw(Canvas canvas);

    @Nullable
    Drawable getCircularRevealOverlayDrawable();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    C4268d getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i);

    void setRevealInfo(@Nullable C4268d dVar);

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$d */
    /* loaded from: classes.dex */
    public static class C4268d {

        /* renamed from: a */
        public static final float f24168a = Float.MAX_VALUE;

        /* renamed from: b */
        public float f24169b;

        /* renamed from: c */
        public float f24170c;

        /* renamed from: d */
        public float f24171d;

        private C4268d() {
        }

        public C4268d(float f, float f2, float f3) {
            this.f24169b = f;
            this.f24170c = f2;
            this.f24171d = f3;
        }

        public C4268d(C4268d dVar) {
            this(dVar.f24169b, dVar.f24170c, dVar.f24171d);
        }

        /* renamed from: a */
        public void m17576a(float f, float f2, float f3) {
            this.f24169b = f;
            this.f24170c = f2;
            this.f24171d = f3;
        }

        /* renamed from: a */
        public void m17575a(C4268d dVar) {
            m17576a(dVar.f24169b, dVar.f24170c, dVar.f24171d);
        }

        /* renamed from: a */
        public boolean m17577a() {
            return this.f24171d == Float.MAX_VALUE;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$b */
    /* loaded from: classes.dex */
    public static class C4266b extends Property<CircularRevealWidget, C4268d> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, C4268d> f24166a = new C4266b("circularReveal");

        private C4266b(String str) {
            super(C4268d.class, str);
        }

        /* renamed from: a */
        public C4268d get(CircularRevealWidget bVar) {
            return bVar.getRevealInfo();
        }

        /* renamed from: a */
        public void set(CircularRevealWidget bVar, C4268d dVar) {
            bVar.setRevealInfo(dVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$a */
    /* loaded from: classes.dex */
    public static class C4265a implements TypeEvaluator<C4268d> {

        /* renamed from: a */
        public static final TypeEvaluator<C4268d> f24164a = new C4265a();

        /* renamed from: b */
        private final C4268d f24165b = new C4268d();

        /* renamed from: a */
        public C4268d evaluate(float f, C4268d dVar, C4268d dVar2) {
            this.f24165b.m17576a(C4269a.m17563a(dVar.f24169b, dVar2.f24169b, f), C4269a.m17563a(dVar.f24170c, dVar2.f24170c, f), C4269a.m17563a(dVar.f24171d, dVar2.f24171d, f));
            return this.f24165b;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$c */
    /* loaded from: classes.dex */
    public static class C4267c extends Property<CircularRevealWidget, Integer> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, Integer> f24167a = new C4267c("circularRevealScrimColor");

        private C4267c(String str) {
            super(Integer.class, str);
        }

        /* renamed from: a */
        public Integer get(CircularRevealWidget bVar) {
            return Integer.valueOf(bVar.getCircularRevealScrimColor());
        }

        /* renamed from: a */
        public void set(CircularRevealWidget bVar, Integer num) {
            bVar.setCircularRevealScrimColor(num.intValue());
        }
    }
}
