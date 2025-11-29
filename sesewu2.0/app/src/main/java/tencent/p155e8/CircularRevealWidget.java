package tencent.p155e8;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import tencent.p155e8.CircularRevealHelper;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.e8.c */
/* loaded from: classes.dex */
public interface CircularRevealWidget extends CircularRevealHelper.AbstractC1726a {

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: tencent.e8.c$b */
    /* loaded from: classes.dex */
    public static class C1728b implements TypeEvaluator<C1731e> {

        /* renamed from: b */
        public static final TypeEvaluator<C1731e> f8441b = new C1728b();

        /* renamed from: a */
        public final C1731e f8442a = new C1731e(null);

        @Override // android.animation.TypeEvaluator
        public C1731e evaluate(float f, C1731e eVar, C1731e eVar2) {
            C1731e eVar3 = eVar;
            C1731e eVar4 = eVar2;
            C1731e eVar5 = this.f8442a;
            float h0 = AnimatorSetCompat.m2339h0(eVar3.f8445a, eVar4.f8445a, f);
            float h02 = AnimatorSetCompat.m2339h0(eVar3.f8446b, eVar4.f8446b, f);
            float h03 = AnimatorSetCompat.m2339h0(eVar3.f8447c, eVar4.f8447c, f);
            eVar5.f8445a = h0;
            eVar5.f8446b = h02;
            eVar5.f8447c = h03;
            return this.f8442a;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: tencent.e8.c$c */
    /* loaded from: classes.dex */
    public static class C1729c extends Property<CircularRevealWidget, C1731e> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, C1731e> f8443a = new C1729c("circularReveal");

        public C1729c(String str) {
            super(C1731e.class, str);
        }

        @Override // android.util.Property
        public C1731e get(CircularRevealWidget cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(CircularRevealWidget cVar, C1731e eVar) {
            cVar.setRevealInfo(eVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: tencent.e8.c$d */
    /* loaded from: classes.dex */
    public static class C1730d extends Property<CircularRevealWidget, Integer> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, Integer> f8444a = new C1730d("circularRevealScrimColor");

        public C1730d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(CircularRevealWidget cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(CircularRevealWidget cVar, Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: tencent.e8.c$e */
    /* loaded from: classes.dex */
    public static class C1731e {

        /* renamed from: a */
        public float f8445a;

        /* renamed from: b */
        public float f8446b;

        /* renamed from: c */
        public float f8447c;

        public C1731e() {
        }

        public C1731e(C1727a aVar) {
        }

        public C1731e(float f, float f2, float f3) {
            this.f8445a = f;
            this.f8446b = f2;
            this.f8447c = f3;
        }
    }

    /* renamed from: a */
    void mo8893a();

    /* renamed from: d */
    void mo8892d();

    int getCircularRevealScrimColor();

    C1731e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C1731e eVar);
}
