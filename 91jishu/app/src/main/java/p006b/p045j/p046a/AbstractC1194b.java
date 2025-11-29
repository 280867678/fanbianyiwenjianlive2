package p006b.p045j.p046a;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import p006b.p028g.p038l.C1150w;
import p006b.p045j.p046a.AbstractC1194b;
import p006b.p045j.p046a.C1186a;

/* renamed from: b.j.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC1194b<T extends AbstractC1194b<T>> implements C1186a.AbstractC1188b {

    /* renamed from: a */
    public static final AbstractC1212r f5878a = new C1200f("translationX");

    /* renamed from: b */
    public static final AbstractC1212r f5879b = new C1201g("translationY");

    /* renamed from: c */
    public static final AbstractC1212r f5880c = new C1202h("translationZ");

    /* renamed from: d */
    public static final AbstractC1212r f5881d = new C1203i("scaleX");

    /* renamed from: e */
    public static final AbstractC1212r f5882e = new C1204j("scaleY");

    /* renamed from: f */
    public static final AbstractC1212r f5883f = new C1205k("rotation");

    /* renamed from: g */
    public static final AbstractC1212r f5884g = new C1206l("rotationX");

    /* renamed from: h */
    public static final AbstractC1212r f5885h = new C1207m("rotationY");

    /* renamed from: i */
    public static final AbstractC1212r f5886i = new C1208n("x");

    /* renamed from: j */
    public static final AbstractC1212r f5887j = new C1195a("y");

    /* renamed from: k */
    public static final AbstractC1212r f5888k = new C1196b(C6475am.f26136aD);

    /* renamed from: l */
    public static final AbstractC1212r f5889l = new C1197c("alpha");

    /* renamed from: m */
    public static final AbstractC1212r f5890m = new C1198d("scrollX");

    /* renamed from: n */
    public static final AbstractC1212r f5891n = new C1199e("scrollY");

    /* renamed from: r */
    final Object f5895r;

    /* renamed from: s */
    final AbstractC1213c f5896s;

    /* renamed from: x */
    private float f5901x;

    /* renamed from: o */
    float f5892o = 0.0f;

    /* renamed from: p */
    float f5893p = Float.MAX_VALUE;

    /* renamed from: q */
    boolean f5894q = false;

    /* renamed from: t */
    boolean f5897t = false;

    /* renamed from: u */
    float f5898u = Float.MAX_VALUE;

    /* renamed from: v */
    float f5899v = -Float.MAX_VALUE;

    /* renamed from: w */
    private long f5900w = 0;

    /* renamed from: y */
    private final ArrayList<AbstractC1210p> f5902y = new ArrayList<>();

    /* renamed from: z */
    private final ArrayList<AbstractC1211q> f5903z = new ArrayList<>();

    /* renamed from: b.j.a.b$a */
    /* loaded from: classes.dex */
    static class C1195a extends AbstractC1212r {
        C1195a(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getY();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setY(f);
        }
    }

    /* renamed from: b.j.a.b$b */
    /* loaded from: classes.dex */
    static class C1196b extends AbstractC1212r {
        C1196b(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return C1150w.m21577M(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            C1150w.m21568Q0(view, f);
        }
    }

    /* renamed from: b.j.a.b$c */
    /* loaded from: classes.dex */
    static class C1197c extends AbstractC1212r {
        C1197c(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getAlpha();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* renamed from: b.j.a.b$d */
    /* loaded from: classes.dex */
    static class C1198d extends AbstractC1212r {
        C1198d(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getScrollX();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    /* renamed from: b.j.a.b$e */
    /* loaded from: classes.dex */
    static class C1199e extends AbstractC1212r {
        C1199e(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getScrollY();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$f */
    /* loaded from: classes.dex */
    public static class C1200f extends AbstractC1212r {
        C1200f(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getTranslationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setTranslationX(f);
        }
    }

    /* renamed from: b.j.a.b$g */
    /* loaded from: classes.dex */
    static class C1201g extends AbstractC1212r {
        C1201g(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getTranslationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setTranslationY(f);
        }
    }

    /* renamed from: b.j.a.b$h */
    /* loaded from: classes.dex */
    static class C1202h extends AbstractC1212r {
        C1202h(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return C1150w.m21581K(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            C1150w.m21570P0(view, f);
        }
    }

    /* renamed from: b.j.a.b$i */
    /* loaded from: classes.dex */
    static class C1203i extends AbstractC1212r {
        C1203i(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getScaleX();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* renamed from: b.j.a.b$j */
    /* loaded from: classes.dex */
    static class C1204j extends AbstractC1212r {
        C1204j(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getScaleY();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* renamed from: b.j.a.b$k */
    /* loaded from: classes.dex */
    static class C1205k extends AbstractC1212r {
        C1205k(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getRotation();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setRotation(f);
        }
    }

    /* renamed from: b.j.a.b$l */
    /* loaded from: classes.dex */
    static class C1206l extends AbstractC1212r {
        C1206l(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getRotationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* renamed from: b.j.a.b$m */
    /* loaded from: classes.dex */
    static class C1207m extends AbstractC1212r {
        C1207m(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getRotationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* renamed from: b.j.a.b$n */
    /* loaded from: classes.dex */
    static class C1208n extends AbstractC1212r {
        C1208n(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(View view) {
            return view.getX();
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(View view, float f) {
            view.setX(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$o */
    /* loaded from: classes.dex */
    public static class C1209o {

        /* renamed from: a */
        float f5904a;

        /* renamed from: b */
        float f5905b;
    }

    /* renamed from: b.j.a.b$p */
    /* loaded from: classes.dex */
    public interface AbstractC1210p {
        /* renamed from: a */
        void m21296a(AbstractC1194b abstractC1194b, boolean z, float f, float f2);
    }

    /* renamed from: b.j.a.b$q */
    /* loaded from: classes.dex */
    public interface AbstractC1211q {
        /* renamed from: a */
        void m21295a(AbstractC1194b abstractC1194b, float f, float f2);
    }

    /* renamed from: b.j.a.b$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1212r extends AbstractC1213c<View> {
        private AbstractC1212r(String str) {
            super(str);
        }

        /* synthetic */ AbstractC1212r(String str, C1200f c1200f) {
            this(str);
        }
    }

    public <K> AbstractC1194b(K k, AbstractC1213c<K> abstractC1213c) {
        float f;
        this.f5895r = k;
        this.f5896s = abstractC1213c;
        if (abstractC1213c == f5883f || abstractC1213c == f5884g || abstractC1213c == f5885h) {
            f = 0.1f;
        } else if (abstractC1213c == f5889l || abstractC1213c == f5881d || abstractC1213c == f5882e) {
            this.f5901x = 0.00390625f;
            return;
        } else {
            f = 1.0f;
        }
        this.f5901x = f;
    }

    /* renamed from: c */
    private void m21332c(boolean z) {
        this.f5897t = false;
        C1186a.m21340d().m21337g(this);
        this.f5900w = 0L;
        this.f5894q = false;
        for (int i = 0; i < this.f5902y.size(); i++) {
            if (this.f5902y.get(i) != null) {
                this.f5902y.get(i).m21296a(this, z, this.f5893p, this.f5892o);
            }
        }
        m21328g(this.f5902y);
    }

    /* renamed from: d */
    private float m21331d() {
        return this.f5896s.mo9208a(this.f5895r);
    }

    /* renamed from: g */
    private static <T> void m21328g(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: k */
    private void m21325k() {
        if (!this.f5897t) {
            this.f5897t = true;
            if (!this.f5894q) {
                this.f5893p = m21331d();
            }
            float f = this.f5893p;
            if (f > this.f5898u || f < this.f5899v) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            C1186a.m21340d().m21343a(this, 0L);
        }
    }

    @Override // p006b.p045j.p046a.C1186a.AbstractC1188b
    /* renamed from: a */
    public boolean mo21334a(long j) {
        long j2 = this.f5900w;
        if (j2 == 0) {
            this.f5900w = j;
            m21327h(this.f5893p);
            return false;
        }
        this.f5900w = j;
        boolean mo21293l = mo21293l(j - j2);
        float min = Math.min(this.f5893p, this.f5898u);
        this.f5893p = min;
        float max = Math.max(min, this.f5899v);
        this.f5893p = max;
        m21327h(max);
        if (mo21293l) {
            m21332c(false);
        }
        return mo21293l;
    }

    /* renamed from: b */
    public void m21333b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.f5897t) {
                return;
            }
            m21332c(true);
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    /* renamed from: e */
    public float m21330e() {
        return this.f5901x * 0.75f;
    }

    /* renamed from: f */
    public boolean m21329f() {
        return this.f5897t;
    }

    /* renamed from: h */
    void m21327h(float f) {
        this.f5896s.mo9207b(this.f5895r, f);
        for (int i = 0; i < this.f5903z.size(); i++) {
            if (this.f5903z.get(i) != null) {
                this.f5903z.get(i).m21295a(this, this.f5893p, this.f5892o);
            }
        }
        m21328g(this.f5903z);
    }

    /* renamed from: i */
    public T m21326i(float f) {
        this.f5893p = f;
        this.f5894q = true;
        return this;
    }

    /* renamed from: j */
    public void mo21294j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f5897t) {
                return;
            }
            m21325k();
            return;
        }
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    /* renamed from: l */
    abstract boolean mo21293l(long j);
}
