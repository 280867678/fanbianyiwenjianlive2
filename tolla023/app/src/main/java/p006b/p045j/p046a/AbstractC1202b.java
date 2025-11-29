package p006b.p045j.p046a;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import p006b.p028g.p038l.C1158w;
import p006b.p045j.p046a.AbstractC1202b;
import p006b.p045j.p046a.C1194a;

/* renamed from: b.j.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC1202b<T extends AbstractC1202b<T>> implements C1194a.AbstractC1196b {

    /* renamed from: a */
    public static final AbstractC1220r f5863a = new C1208f("translationX");

    /* renamed from: b */
    public static final AbstractC1220r f5864b = new C1209g("translationY");

    /* renamed from: c */
    public static final AbstractC1220r f5865c = new C1210h("translationZ");

    /* renamed from: d */
    public static final AbstractC1220r f5866d = new C1211i("scaleX");

    /* renamed from: e */
    public static final AbstractC1220r f5867e = new C1212j("scaleY");

    /* renamed from: f */
    public static final AbstractC1220r f5868f = new C1213k("rotation");

    /* renamed from: g */
    public static final AbstractC1220r f5869g = new C1214l("rotationX");

    /* renamed from: h */
    public static final AbstractC1220r f5870h = new C1215m("rotationY");

    /* renamed from: i */
    public static final AbstractC1220r f5871i = new C1216n("x");

    /* renamed from: j */
    public static final AbstractC1220r f5872j = new C1203a("y");

    /* renamed from: k */
    public static final AbstractC1220r f5873k = new C1204b(C6817am.f26894aD);

    /* renamed from: l */
    public static final AbstractC1220r f5874l = new C1205c("alpha");

    /* renamed from: m */
    public static final AbstractC1220r f5875m = new C1206d("scrollX");

    /* renamed from: n */
    public static final AbstractC1220r f5876n = new C1207e("scrollY");

    /* renamed from: r */
    final Object f5880r;

    /* renamed from: s */
    final AbstractC1221c f5881s;

    /* renamed from: x */
    private float f5886x;

    /* renamed from: o */
    float f5877o = 0.0f;

    /* renamed from: p */
    float f5878p = Float.MAX_VALUE;

    /* renamed from: q */
    boolean f5879q = false;

    /* renamed from: t */
    boolean f5882t = false;

    /* renamed from: u */
    float f5883u = Float.MAX_VALUE;

    /* renamed from: v */
    float f5884v = -Float.MAX_VALUE;

    /* renamed from: w */
    private long f5885w = 0;

    /* renamed from: y */
    private final ArrayList<AbstractC1218p> f5887y = new ArrayList<>();

    /* renamed from: z */
    private final ArrayList<AbstractC1219q> f5888z = new ArrayList<>();

    /* renamed from: b.j.a.b$a */
    /* loaded from: classes.dex */
    static class C1203a extends AbstractC1220r {
        C1203a(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getY();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setY(f);
        }
    }

    /* renamed from: b.j.a.b$b */
    /* loaded from: classes.dex */
    static class C1204b extends AbstractC1220r {
        C1204b(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return C1158w.m22622M(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            C1158w.m22613Q0(view, f);
        }
    }

    /* renamed from: b.j.a.b$c */
    /* loaded from: classes.dex */
    static class C1205c extends AbstractC1220r {
        C1205c(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getAlpha();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* renamed from: b.j.a.b$d */
    /* loaded from: classes.dex */
    static class C1206d extends AbstractC1220r {
        C1206d(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getScrollX();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    /* renamed from: b.j.a.b$e */
    /* loaded from: classes.dex */
    static class C1207e extends AbstractC1220r {
        C1207e(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getScrollY();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$f */
    /* loaded from: classes.dex */
    public static class C1208f extends AbstractC1220r {
        C1208f(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getTranslationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setTranslationX(f);
        }
    }

    /* renamed from: b.j.a.b$g */
    /* loaded from: classes.dex */
    static class C1209g extends AbstractC1220r {
        C1209g(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getTranslationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setTranslationY(f);
        }
    }

    /* renamed from: b.j.a.b$h */
    /* loaded from: classes.dex */
    static class C1210h extends AbstractC1220r {
        C1210h(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return C1158w.m22626K(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            C1158w.m22615P0(view, f);
        }
    }

    /* renamed from: b.j.a.b$i */
    /* loaded from: classes.dex */
    static class C1211i extends AbstractC1220r {
        C1211i(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getScaleX();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* renamed from: b.j.a.b$j */
    /* loaded from: classes.dex */
    static class C1212j extends AbstractC1220r {
        C1212j(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getScaleY();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* renamed from: b.j.a.b$k */
    /* loaded from: classes.dex */
    static class C1213k extends AbstractC1220r {
        C1213k(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getRotation();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setRotation(f);
        }
    }

    /* renamed from: b.j.a.b$l */
    /* loaded from: classes.dex */
    static class C1214l extends AbstractC1220r {
        C1214l(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getRotationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* renamed from: b.j.a.b$m */
    /* loaded from: classes.dex */
    static class C1215m extends AbstractC1220r {
        C1215m(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getRotationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* renamed from: b.j.a.b$n */
    /* loaded from: classes.dex */
    static class C1216n extends AbstractC1220r {
        C1216n(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(View view) {
            return view.getX();
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(View view, float f) {
            view.setX(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$o */
    /* loaded from: classes.dex */
    public static class C1217o {

        /* renamed from: a */
        float f5889a;

        /* renamed from: b */
        float f5890b;
    }

    /* renamed from: b.j.a.b$p */
    /* loaded from: classes.dex */
    public interface AbstractC1218p {
        /* renamed from: a */
        void m22341a(AbstractC1202b abstractC1202b, boolean z, float f, float f2);
    }

    /* renamed from: b.j.a.b$q */
    /* loaded from: classes.dex */
    public interface AbstractC1219q {
        /* renamed from: a */
        void m22340a(AbstractC1202b abstractC1202b, float f, float f2);
    }

    /* renamed from: b.j.a.b$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1220r extends AbstractC1221c<View> {
        private AbstractC1220r(String str) {
            super(str);
        }

        /* synthetic */ AbstractC1220r(String str, C1208f c1208f) {
            this(str);
        }
    }

    public <K> AbstractC1202b(K k, AbstractC1221c<K> abstractC1221c) {
        float f;
        this.f5880r = k;
        this.f5881s = abstractC1221c;
        if (abstractC1221c == f5868f || abstractC1221c == f5869g || abstractC1221c == f5870h) {
            f = 0.1f;
        } else if (abstractC1221c == f5874l || abstractC1221c == f5866d || abstractC1221c == f5867e) {
            this.f5886x = 0.00390625f;
            return;
        } else {
            f = 1.0f;
        }
        this.f5886x = f;
    }

    /* renamed from: c */
    private void m22377c(boolean z) {
        this.f5882t = false;
        C1194a.m22385d().m22382g(this);
        this.f5885w = 0L;
        this.f5879q = false;
        for (int i = 0; i < this.f5887y.size(); i++) {
            if (this.f5887y.get(i) != null) {
                this.f5887y.get(i).m22341a(this, z, this.f5878p, this.f5877o);
            }
        }
        m22373g(this.f5887y);
    }

    /* renamed from: d */
    private float m22376d() {
        return this.f5881s.mo10118a(this.f5880r);
    }

    /* renamed from: g */
    private static <T> void m22373g(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: k */
    private void m22370k() {
        if (!this.f5882t) {
            this.f5882t = true;
            if (!this.f5879q) {
                this.f5878p = m22376d();
            }
            float f = this.f5878p;
            if (f > this.f5883u || f < this.f5884v) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            C1194a.m22385d().m22388a(this, 0L);
        }
    }

    @Override // p006b.p045j.p046a.C1194a.AbstractC1196b
    /* renamed from: a */
    public boolean mo22379a(long j) {
        long j2 = this.f5885w;
        if (j2 == 0) {
            this.f5885w = j;
            m22372h(this.f5878p);
            return false;
        }
        this.f5885w = j;
        boolean mo22338l = mo22338l(j - j2);
        float min = Math.min(this.f5878p, this.f5883u);
        this.f5878p = min;
        float max = Math.max(min, this.f5884v);
        this.f5878p = max;
        m22372h(max);
        if (mo22338l) {
            m22377c(false);
        }
        return mo22338l;
    }

    /* renamed from: b */
    public void m22378b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.f5882t) {
                return;
            }
            m22377c(true);
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    /* renamed from: e */
    public float m22375e() {
        return this.f5886x * 0.75f;
    }

    /* renamed from: f */
    public boolean m22374f() {
        return this.f5882t;
    }

    /* renamed from: h */
    void m22372h(float f) {
        this.f5881s.mo10117b(this.f5880r, f);
        for (int i = 0; i < this.f5888z.size(); i++) {
            if (this.f5888z.get(i) != null) {
                this.f5888z.get(i).m22340a(this, this.f5878p, this.f5877o);
            }
        }
        m22373g(this.f5888z);
    }

    /* renamed from: i */
    public T m22371i(float f) {
        this.f5878p = f;
        this.f5879q = true;
        return this;
    }

    /* renamed from: j */
    public void mo22339j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f5882t) {
                return;
            }
            m22370k();
            return;
        }
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    /* renamed from: l */
    abstract boolean mo22338l(long j);
}
