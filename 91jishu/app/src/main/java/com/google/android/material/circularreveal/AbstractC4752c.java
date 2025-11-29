package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.C4750b;
import p063c.p118i.p119a.p166b.p176u.C2583a;

/* renamed from: com.google.android.material.circularreveal.c */
/* loaded from: classes.dex */
public interface AbstractC4752c extends C4750b.AbstractC4751a {

    /* renamed from: com.google.android.material.circularreveal.c$b */
    /* loaded from: classes.dex */
    public static class C4754b implements TypeEvaluator<C4757e> {

        /* renamed from: a */
        public static final TypeEvaluator<C4757e> f18484a = new C4754b();

        /* renamed from: b */
        private final C4757e f18485b = new C4757e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4757e evaluate(float f, C4757e c4757e, C4757e c4757e2) {
            this.f18485b.m9817b(C2583a.m16654d(c4757e.f18488a, c4757e2.f18488a, f), C2583a.m16654d(c4757e.f18489b, c4757e2.f18489b, f), C2583a.m16654d(c4757e.f18490c, c4757e2.f18490c, f));
            return this.f18485b;
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$c */
    /* loaded from: classes.dex */
    public static class C4755c extends Property<AbstractC4752c, C4757e> {

        /* renamed from: a */
        public static final Property<AbstractC4752c, C4757e> f18486a = new C4755c("circularReveal");

        private C4755c(String str) {
            super(C4757e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public C4757e get(AbstractC4752c abstractC4752c) {
            return abstractC4752c.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4752c abstractC4752c, C4757e c4757e) {
            abstractC4752c.setRevealInfo(c4757e);
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$d */
    /* loaded from: classes.dex */
    public static class C4756d extends Property<AbstractC4752c, Integer> {

        /* renamed from: a */
        public static final Property<AbstractC4752c, Integer> f18487a = new C4756d("circularRevealScrimColor");

        private C4756d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(AbstractC4752c abstractC4752c) {
            return Integer.valueOf(abstractC4752c.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4752c abstractC4752c, Integer num) {
            abstractC4752c.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$e */
    /* loaded from: classes.dex */
    public static class C4757e {

        /* renamed from: a */
        public float f18488a;

        /* renamed from: b */
        public float f18489b;

        /* renamed from: c */
        public float f18490c;

        private C4757e() {
        }

        public C4757e(float f, float f2, float f3) {
            this.f18488a = f;
            this.f18489b = f2;
            this.f18490c = f3;
        }

        public C4757e(C4757e c4757e) {
            this(c4757e.f18488a, c4757e.f18489b, c4757e.f18490c);
        }

        /* renamed from: a */
        public boolean m9818a() {
            return this.f18490c == Float.MAX_VALUE;
        }

        /* renamed from: b */
        public void m9817b(float f, float f2, float f3) {
            this.f18488a = f;
            this.f18489b = f2;
            this.f18490c = f3;
        }

        /* renamed from: c */
        public void m9816c(C4757e c4757e) {
            m9817b(c4757e.f18488a, c4757e.f18489b, c4757e.f18490c);
        }
    }

    /* renamed from: a */
    void mo9814a();

    /* renamed from: b */
    void mo9813b();

    int getCircularRevealScrimColor();

    C4757e getRevealInfo();

    /* renamed from: setCircularRevealOverlayDrawable */
    void mo9809x72714ee0(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C4757e c4757e);
}
