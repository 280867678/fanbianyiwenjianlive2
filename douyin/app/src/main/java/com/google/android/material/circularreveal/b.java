package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealHelper;

/* compiled from: CircularRevealWidget.java */
/* loaded from: classes.dex */
public interface b extends CircularRevealHelper.a {

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0236b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f6837b = new C0236b();

        /* renamed from: a  reason: collision with root package name */
        private final e f6838a = new e();

        /* renamed from: a */
        public e evaluate(float f, e eVar, e eVar2) {
            this.f6838a.a(com.google.android.material.e.a.b(eVar.f6842a, eVar2.f6842a, f), com.google.android.material.e.a.b(eVar.f6843b, eVar2.f6843b, f), com.google.android.material.e.a.b(eVar.f6844c, eVar2.f6844c, f));
            return this.f6838a;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes.dex */
    public static class c extends Property<b, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<b, e> f6839a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        /* renamed from: a */
        public e get(b bVar) {
            return bVar.getRevealInfo();
        }

        /* renamed from: a */
        public void set(b bVar, e eVar) {
            bVar.setRevealInfo(eVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes.dex */
    public static class d extends Property<b, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<b, Integer> f6840a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        /* renamed from: a */
        public Integer get(b bVar) {
            return Integer.valueOf(bVar.getCircularRevealScrimColor());
        }

        /* renamed from: a */
        public void set(b bVar, Integer num) {
            bVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: d  reason: collision with root package name */
        public static final float f6841d = Float.MAX_VALUE;

        /* renamed from: a  reason: collision with root package name */
        public float f6842a;

        /* renamed from: b  reason: collision with root package name */
        public float f6843b;

        /* renamed from: c  reason: collision with root package name */
        public float f6844c;

        public void a(float f, float f2, float f3) {
            this.f6842a = f;
            this.f6843b = f2;
            this.f6844c = f3;
        }

        private e() {
        }

        public e(float f, float f2, float f3) {
            this.f6842a = f;
            this.f6843b = f2;
            this.f6844c = f3;
        }

        public void a(e eVar) {
            a(eVar.f6842a, eVar.f6843b, eVar.f6844c);
        }

        public boolean a() {
            return this.f6844c == Float.MAX_VALUE;
        }

        public e(e eVar) {
            this(eVar.f6842a, eVar.f6843b, eVar.f6844c);
        }
    }

    void a();

    void b();

    void draw(Canvas canvas);

    @Nullable
    Drawable getCircularRevealOverlayDrawable();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    e getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i);

    void setRevealInfo(@Nullable e eVar);
}
