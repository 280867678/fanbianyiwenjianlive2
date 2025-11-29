package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.C4823b;
import p063c.p120j.p121a.p168b.p178u.C2607a;

/* renamed from: com.google.android.material.circularreveal.c */
/* loaded from: classes.dex */
public interface AbstractC4825c extends C4823b.AbstractC4824a {

    /* renamed from: com.google.android.material.circularreveal.c$b */
    /* loaded from: classes.dex */
    public static class C4827b implements TypeEvaluator<C4830e> {

        /* renamed from: a */
        public static final TypeEvaluator<C4830e> f18657a = new C4827b();

        /* renamed from: b */
        private final C4830e f18658b = new C4830e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4830e evaluate(float f, C4830e c4830e, C4830e c4830e2) {
            this.f18658b.m10727b(C2607a.m17661d(c4830e.f18661a, c4830e2.f18661a, f), C2607a.m17661d(c4830e.f18662b, c4830e2.f18662b, f), C2607a.m17661d(c4830e.f18663c, c4830e2.f18663c, f));
            return this.f18658b;
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$c */
    /* loaded from: classes.dex */
    public static class C4828c extends Property<AbstractC4825c, C4830e> {

        /* renamed from: a */
        public static final Property<AbstractC4825c, C4830e> f18659a = new C4828c("circularReveal");

        private C4828c(String str) {
            super(C4830e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public C4830e get(AbstractC4825c abstractC4825c) {
            return abstractC4825c.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4825c abstractC4825c, C4830e c4830e) {
            abstractC4825c.setRevealInfo(c4830e);
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$d */
    /* loaded from: classes.dex */
    public static class C4829d extends Property<AbstractC4825c, Integer> {

        /* renamed from: a */
        public static final Property<AbstractC4825c, Integer> f18660a = new C4829d("circularRevealScrimColor");

        private C4829d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(AbstractC4825c abstractC4825c) {
            return Integer.valueOf(abstractC4825c.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4825c abstractC4825c, Integer num) {
            abstractC4825c.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$e */
    /* loaded from: classes.dex */
    public static class C4830e {

        /* renamed from: a */
        public float f18661a;

        /* renamed from: b */
        public float f18662b;

        /* renamed from: c */
        public float f18663c;

        private C4830e() {
        }

        public C4830e(float f, float f2, float f3) {
            this.f18661a = f;
            this.f18662b = f2;
            this.f18663c = f3;
        }

        public C4830e(C4830e c4830e) {
            this(c4830e.f18661a, c4830e.f18662b, c4830e.f18663c);
        }

        /* renamed from: a */
        public boolean m10728a() {
            return this.f18663c == Float.MAX_VALUE;
        }

        /* renamed from: b */
        public void m10727b(float f, float f2, float f3) {
            this.f18661a = f;
            this.f18662b = f2;
            this.f18663c = f3;
        }

        /* renamed from: c */
        public void m10726c(C4830e c4830e) {
            m10727b(c4830e.f18661a, c4830e.f18662b, c4830e.f18663c);
        }
    }

    /* renamed from: a */
    void mo10724a();

    /* renamed from: b */
    void mo10723b();

    int getCircularRevealScrimColor();

    C4830e getRevealInfo();

    /* renamed from: setCircularRevealOverlayDrawable */
    void mo10719x72714ee0(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C4830e c4830e);
}
