package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.p206e.C3906a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public interface CircularRevealWidget extends CircularRevealHelper.AbstractC3899a {
    /* renamed from: L_ */
    void mo14989L_();

    /* renamed from: a */
    void mo14988a();

    void draw(Canvas canvas);

    @Nullable
    Drawable getCircularRevealOverlayDrawable();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    C3905d getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i);

    void setRevealInfo(@Nullable C3905d dVar);

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$d */
    /* loaded from: classes.dex */
    public static class C3905d {

        /* renamed from: a */
        public static final float f22142a = Float.MAX_VALUE;

        /* renamed from: b */
        public float f22143b;

        /* renamed from: c */
        public float f22144c;

        /* renamed from: d */
        public float f22145d;

        private C3905d() {
        }

        public C3905d(float f, float f2, float f3) {
            this.f22143b = f;
            this.f22144c = f2;
            this.f22145d = f3;
        }

        public C3905d(C3905d dVar) {
            this(dVar.f22143b, dVar.f22144c, dVar.f22145d);
        }

        /* renamed from: a */
        public void m14991a(float f, float f2, float f3) {
            this.f22143b = f;
            this.f22144c = f2;
            this.f22145d = f3;
        }

        /* renamed from: a */
        public void m14990a(C3905d dVar) {
            m14991a(dVar.f22143b, dVar.f22144c, dVar.f22145d);
        }

        /* renamed from: a */
        public boolean m14992a() {
            return this.f22145d == Float.MAX_VALUE;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$b */
    /* loaded from: classes.dex */
    public static class C3903b extends Property<CircularRevealWidget, C3905d> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, C3905d> f22140a = new C3903b("circularReveal");

        private C3903b(String str) {
            super(C3905d.class, str);
        }

        /* renamed from: a */
        public C3905d get(CircularRevealWidget bVar) {
            return bVar.getRevealInfo();
        }

        /* renamed from: a */
        public void set(CircularRevealWidget bVar, C3905d dVar) {
            bVar.setRevealInfo(dVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$a */
    /* loaded from: classes.dex */
    public static class C3902a implements TypeEvaluator<C3905d> {

        /* renamed from: a */
        public static final TypeEvaluator<C3905d> f22138a = new C3902a();

        /* renamed from: b */
        private final C3905d f22139b = new C3905d();

        /* renamed from: a */
        public C3905d evaluate(float f, C3905d dVar, C3905d dVar2) {
            this.f22139b.m14991a(C3906a.m14978a(dVar.f22143b, dVar2.f22143b, f), C3906a.m14978a(dVar.f22144c, dVar2.f22144c, f), C3906a.m14978a(dVar.f22145d, dVar2.f22145d, f));
            return this.f22139b;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$c */
    /* loaded from: classes.dex */
    public static class C3904c extends Property<CircularRevealWidget, Integer> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, Integer> f22141a = new C3904c("circularRevealScrimColor");

        private C3904c(String str) {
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
