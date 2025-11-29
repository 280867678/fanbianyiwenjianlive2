package b.b.a.a.m;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* loaded from: classes.dex */
public interface d {

    /* loaded from: classes.dex */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f2134b = new b();

        /* renamed from: a  reason: collision with root package name */
        public final e f2135a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f2, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.f2135a;
            float F = b.b.a.a.a.F(eVar3.f2138a, eVar4.f2138a, f2);
            float F2 = b.b.a.a.a.F(eVar3.f2139b, eVar4.f2139b, f2);
            float F3 = b.b.a.a.a.F(eVar3.f2140c, eVar4.f2140c, f2);
            eVar5.f2138a = F;
            eVar5.f2139b = F2;
            eVar5.f2140c = F3;
            return this.f2135a;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends Property<d, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, e> f2136a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* renamed from: b.b.a.a.m.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0041d extends Property<d, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, Integer> f2137a = new C0041d("circularRevealScrimColor");

        public C0041d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public float f2138a;

        /* renamed from: b  reason: collision with root package name */
        public float f2139b;

        /* renamed from: c  reason: collision with root package name */
        public float f2140c;

        public e() {
        }

        public e(float f2, float f3, float f4) {
            this.f2138a = f2;
            this.f2139b = f3;
            this.f2140c = f4;
        }

        public e(a aVar) {
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(e eVar);
}
