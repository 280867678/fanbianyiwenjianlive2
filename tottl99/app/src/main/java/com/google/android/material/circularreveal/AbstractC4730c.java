package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.C4728b;
import p063c.p118i.p119a.p166b.p176u.C2565a;

/* renamed from: com.google.android.material.circularreveal.c */
/* loaded from: classes.dex */
public interface AbstractC4730c extends C4728b.AbstractC4729a {

    /* renamed from: com.google.android.material.circularreveal.c$b */
    /* loaded from: classes.dex */
    public static class C4732b implements TypeEvaluator<C4735e> {

        /* renamed from: a */
        public static final TypeEvaluator<C4735e> f18471a = new C4732b();

        /* renamed from: b */
        private final C4735e f18472b = new C4735e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4735e evaluate(float f, C4735e c4735e, C4735e c4735e2) {
            this.f18472b.mo17036b(C2565a.m12762d(c4735e.f18475a, c4735e2.f18475a, f), C2565a.m12762d(c4735e.f18476b, c4735e2.f18476b, f), C2565a.m12762d(c4735e.f18477c, c4735e2.f18477c, f));
            return this.f18472b;
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$c */
    /* loaded from: classes.dex */
    public static class C4733c extends Property<AbstractC4730c, C4735e> {

        /* renamed from: a */
        public static final Property<AbstractC4730c, C4735e> f18473a = new C4733c("circularReveal");

        private C4733c(String str) {
            super(C4735e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public C4735e get(AbstractC4730c abstractC4730c) {
            return abstractC4730c.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4730c abstractC4730c, C4735e c4735e) {
            abstractC4730c.setRevealInfo(c4735e);
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$d */
    /* loaded from: classes.dex */
    public static class C4734d extends Property<AbstractC4730c, Integer> {

        /* renamed from: a */
        public static final Property<AbstractC4730c, Integer> f18474a = new C4734d("circularRevealScrimColor");

        private C4734d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(AbstractC4730c abstractC4730c) {
            return Integer.valueOf(abstractC4730c.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4730c abstractC4730c, Integer num) {
            abstractC4730c.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$e */
    /* loaded from: classes.dex */
    public static class C4735e {

        /* renamed from: a */
        public float f18475a;

        /* renamed from: b */
        public float f18476b;

        /* renamed from: c */
        public float f18477c;

        private C4735e() {
        }

        public C4735e(float f, float f2, float f3) {
            this.f18475a = f;
            this.f18476b = f2;
            this.f18477c = f3;
        }

        public C4735e(C4735e c4735e) {
            this(c4735e.f18475a, c4735e.f18476b, c4735e.f18477c);
        }

        /* renamed from: a */
        public boolean mo17035a() {
            return this.f18477c == Float.MAX_VALUE;
        }

        /* renamed from: b */
        public void mo17036b(float f, float f2, float f3) {
            this.f18475a = f;
            this.f18476b = f2;
            this.f18477c = f3;
        }

        /* renamed from: c */
        public void mo17037c(C4735e c4735e) {
            mo17036b(c4735e.f18475a, c4735e.f18476b, c4735e.f18477c);
        }
    }

    /* renamed from: a */
    void mo16992a();

    /* renamed from: b */
    void mo16993b();

    int getCircularRevealScrimColor();

    C4735e getRevealInfo();

    /* renamed from: setCircularRevealOverlayDrawable */
    void mo32958x72714ee0(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C4735e c4735e);
}
