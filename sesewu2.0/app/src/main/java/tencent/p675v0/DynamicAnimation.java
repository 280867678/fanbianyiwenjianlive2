package tencent.p675v0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p675v0.AnimationHandler;
import tencent.p675v0.DynamicAnimation;

/* renamed from: tencent.v0.b */
/* loaded from: classes.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AbstractC5693b {

    /* renamed from: l */
    public static final AbstractC5707k f21652l = new C5699c("scaleX");

    /* renamed from: m */
    public static final AbstractC5707k f21653m = new C5700d("scaleY");

    /* renamed from: n */
    public static final AbstractC5707k f21654n = new C5701e("rotation");

    /* renamed from: o */
    public static final AbstractC5707k f21655o = new C5702f("rotationX");

    /* renamed from: p */
    public static final AbstractC5707k f21656p = new C5703g("rotationY");

    /* renamed from: q */
    public static final AbstractC5707k f21657q = new C5697a("alpha");

    /* renamed from: d */
    public final Object f21661d;

    /* renamed from: e */
    public final FloatPropertyCompat f21662e;

    /* renamed from: i */
    public float f21666i;

    /* renamed from: a */
    public float f21658a = 0.0f;

    /* renamed from: b */
    public float f21659b = Float.MAX_VALUE;

    /* renamed from: c */
    public boolean f21660c = false;

    /* renamed from: f */
    public boolean f21663f = false;

    /* renamed from: g */
    public float f21664g = -3.4028235E38f;

    /* renamed from: h */
    public long f21665h = 0;

    /* renamed from: j */
    public final ArrayList<AbstractC5705i> f21667j = new ArrayList<>();

    /* renamed from: k */
    public final ArrayList<AbstractC5706j> f21668k = new ArrayList<>();

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$a */
    /* loaded from: classes.dex */
    public static class C5697a extends AbstractC5707k {
        public C5697a(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getAlpha();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$b */
    /* loaded from: classes.dex */
    public static class C5698b extends AbstractC5707k {
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$c */
    /* loaded from: classes.dex */
    public static class C5699c extends AbstractC5707k {
        public C5699c(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getScaleX();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$d */
    /* loaded from: classes.dex */
    public static class C5700d extends AbstractC5707k {
        public C5700d(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getScaleY();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$e */
    /* loaded from: classes.dex */
    public static class C5701e extends AbstractC5707k {
        public C5701e(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getRotation();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setRotation(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$f */
    /* loaded from: classes.dex */
    public static class C5702f extends AbstractC5707k {
        public C5702f(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getRotationX();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$g */
    /* loaded from: classes.dex */
    public static class C5703g extends AbstractC5707k {
        public C5703g(String str) {
            super(str, null);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(View view) {
            return view.getRotationY();
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$h */
    /* loaded from: classes.dex */
    public static class C5704h {

        /* renamed from: a */
        public float f21669a;

        /* renamed from: b */
        public float f21670b;
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$i */
    /* loaded from: classes.dex */
    public interface AbstractC5705i {
        /* renamed from: a */
        void m2944a(DynamicAnimation bVar, boolean z, float f, float f2);
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$j */
    /* loaded from: classes.dex */
    public interface AbstractC5706j {
        /* renamed from: a */
        void m2943a(DynamicAnimation bVar, float f, float f2);
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: tencent.v0.b$k */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5707k extends FloatPropertyCompat<View> {
        public AbstractC5707k(String str, C5698b bVar) {
            super(str);
        }
    }

    public <K> DynamicAnimation(K k, FloatPropertyCompat<K> cVar) {
        this.f21661d = k;
        this.f21662e = cVar;
        if (cVar == f21654n || cVar == f21655o || cVar == f21656p) {
            this.f21666i = 0.1f;
        } else if (cVar == f21657q) {
            this.f21666i = 0.00390625f;
        } else if (cVar == f21652l || cVar == f21653m) {
            this.f21666i = 0.00390625f;
        } else {
            this.f21666i = 1.0f;
        }
    }

    /* renamed from: d */
    public static <T> void m2946d(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // tencent.p675v0.AnimationHandler.AbstractC5693b
    /* renamed from: a */
    public boolean mo2949a(long j) {
        long j2 = this.f21665h;
        if (j2 == 0) {
            this.f21665h = j;
            m2945e(this.f21659b);
            return false;
        }
        long j3 = j - j2;
        this.f21665h = j;
        SpringAnimation dVar = (SpringAnimation) this;
        boolean z = true;
        if (dVar.f21672s != Float.MAX_VALUE) {
            SpringForce eVar = dVar.f21671r;
            double d = eVar.f21681i;
            long j4 = j3 / 2;
            C5704h b = eVar.m2939b(dVar.f21659b, dVar.f21658a, j4);
            SpringForce eVar2 = dVar.f21671r;
            eVar2.f21681i = dVar.f21672s;
            dVar.f21672s = Float.MAX_VALUE;
            C5704h b2 = eVar2.m2939b(b.f21669a, b.f21670b, j4);
            dVar.f21659b = b2.f21669a;
            dVar.f21658a = b2.f21670b;
        } else {
            C5704h b3 = dVar.f21671r.m2939b(dVar.f21659b, dVar.f21658a, j3);
            dVar.f21659b = b3.f21669a;
            dVar.f21658a = b3.f21670b;
        }
        float max = Math.max(dVar.f21659b, dVar.f21664g);
        dVar.f21659b = max;
        float min = Math.min(max, Float.MAX_VALUE);
        dVar.f21659b = min;
        float f = dVar.f21658a;
        SpringForce eVar3 = dVar.f21671r;
        Objects.requireNonNull(eVar3);
        if (((double) Math.abs(f)) < eVar3.f21677e && ((double) Math.abs(min - ((float) eVar3.f21681i))) < eVar3.f21676d) {
            dVar.f21659b = (float) dVar.f21671r.f21681i;
            dVar.f21658a = 0.0f;
        } else {
            z = false;
        }
        float min2 = Math.min(this.f21659b, Float.MAX_VALUE);
        this.f21659b = min2;
        float max2 = Math.max(min2, this.f21664g);
        this.f21659b = max2;
        m2945e(max2);
        if (z) {
            m2947c(false);
        }
        return z;
    }

    /* renamed from: b */
    public void m2948b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        } else if (this.f21663f) {
            m2947c(true);
        }
    }

    /* renamed from: c */
    public final void m2947c(boolean z) {
        this.f21663f = false;
        AnimationHandler a = AnimationHandler.m2951a();
        a.f21643a.remove(this);
        int indexOf = a.f21644b.indexOf(this);
        if (indexOf >= 0) {
            a.f21644b.set(indexOf, null);
            a.f21648f = true;
        }
        this.f21665h = 0L;
        this.f21660c = false;
        for (int i = 0; i < this.f21667j.size(); i++) {
            if (this.f21667j.get(i) != null) {
                this.f21667j.get(i).m2944a(this, z, this.f21659b, this.f21658a);
            }
        }
        m2946d(this.f21667j);
    }

    /* renamed from: e */
    public void m2945e(float f) {
        this.f21662e.mo2941b(this.f21661d, f);
        for (int i = 0; i < this.f21668k.size(); i++) {
            if (this.f21668k.get(i) != null) {
                this.f21668k.get(i).m2943a(this, this.f21659b, this.f21658a);
            }
        }
        m2946d(this.f21668k);
    }
}
