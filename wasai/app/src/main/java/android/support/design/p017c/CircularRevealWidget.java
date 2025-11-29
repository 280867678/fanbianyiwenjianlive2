package android.support.design.p017c;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.support.design.p017c.CircularRevealHelper;
import android.support.design.widget.MathUtils;
import android.util.Property;

/* renamed from: android.support.design.c.d */
/* loaded from: classes.dex */
public interface CircularRevealWidget extends CircularRevealHelper.AbstractC0119a {
    /* renamed from: a */
    void mo25530a();

    /* renamed from: b */
    void mo25529b();

    int getCircularRevealScrimColor();

    C0124d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C0124d dVar);

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: android.support.design.c.d$d */
    /* loaded from: classes.dex */
    public static class C0124d {

        /* renamed from: a */
        public float f922a;

        /* renamed from: b */
        public float f923b;

        /* renamed from: c */
        public float f924c;

        private C0124d() {
        }

        public C0124d(float f, float f2, float f3) {
            this.f922a = f;
            this.f923b = f2;
            this.f924c = f3;
        }

        public C0124d(C0124d dVar) {
            this(dVar.f922a, dVar.f923b, dVar.f924c);
        }

        /* renamed from: a */
        public void m25522a(float f, float f2, float f3) {
            this.f922a = f;
            this.f923b = f2;
            this.f924c = f3;
        }

        /* renamed from: a */
        public void m25521a(C0124d dVar) {
            m25522a(dVar.f922a, dVar.f923b, dVar.f924c);
        }

        /* renamed from: a */
        public boolean m25523a() {
            return this.f924c == Float.MAX_VALUE;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: android.support.design.c.d$b */
    /* loaded from: classes.dex */
    public static class C0122b extends Property<CircularRevealWidget, C0124d> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, C0124d> f920a = new C0122b("circularReveal");

        private C0122b(String str) {
            super(C0124d.class, str);
        }

        /* renamed from: a */
        public C0124d get(CircularRevealWidget dVar) {
            return dVar.getRevealInfo();
        }

        /* renamed from: a */
        public void set(CircularRevealWidget dVar, C0124d dVar2) {
            dVar.setRevealInfo(dVar2);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: android.support.design.c.d$a */
    /* loaded from: classes.dex */
    public static class C0121a implements TypeEvaluator<C0124d> {

        /* renamed from: a */
        public static final TypeEvaluator<C0124d> f918a = new C0121a();

        /* renamed from: b */
        private final C0124d f919b = new C0124d();

        /* renamed from: a */
        public C0124d evaluate(float f, C0124d dVar, C0124d dVar2) {
            this.f919b.m25522a(MathUtils.m24984a(dVar.f922a, dVar2.f922a, f), MathUtils.m24984a(dVar.f923b, dVar2.f923b, f), MathUtils.m24984a(dVar.f924c, dVar2.f924c, f));
            return this.f919b;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: android.support.design.c.d$c */
    /* loaded from: classes.dex */
    public static class C0123c extends Property<CircularRevealWidget, Integer> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, Integer> f921a = new C0123c("circularRevealScrimColor");

        private C0123c(String str) {
            super(Integer.class, str);
        }

        /* renamed from: a */
        public Integer get(CircularRevealWidget dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        /* renamed from: a */
        public void set(CircularRevealWidget dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }
}
