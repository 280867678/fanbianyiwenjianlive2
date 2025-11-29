package p006b.p045j.p046a;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import p006b.p028g.p038l.C1132w;
import p006b.p045j.p046a.AbstractC1176b;
import p006b.p045j.p046a.C1168a;

/* renamed from: b.j.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC1176b<T extends AbstractC1176b<T>> implements C1168a.AbstractC1170b {

    /* renamed from: a */
    public static final AbstractC1194r f5872a = new C1182f("translationX");

    /* renamed from: b */
    public static final AbstractC1194r f5873b = new C1183g("translationY");

    /* renamed from: c */
    public static final AbstractC1194r f5874c = new C1184h("translationZ");

    /* renamed from: d */
    public static final AbstractC1194r f5875d = new C1185i("scaleX");

    /* renamed from: e */
    public static final AbstractC1194r f5876e = new C1186j("scaleY");

    /* renamed from: f */
    public static final AbstractC1194r f5877f = new C1187k("rotation");

    /* renamed from: g */
    public static final AbstractC1194r f5878g = new C1188l("rotationX");

    /* renamed from: h */
    public static final AbstractC1194r f5879h = new C1189m("rotationY");

    /* renamed from: i */
    public static final AbstractC1194r f5880i = new C1190n("x");

    /* renamed from: j */
    public static final AbstractC1194r f5881j = new C1177a("y");

    /* renamed from: k */
    public static final AbstractC1194r f5882k = new C1178b(C6448am.f23975aD);

    /* renamed from: l */
    public static final AbstractC1194r f5883l = new C1179c("alpha");

    /* renamed from: m */
    public static final AbstractC1194r f5884m = new C1180d("scrollX");

    /* renamed from: n */
    public static final AbstractC1194r f5885n = new C1181e("scrollY");

    /* renamed from: r */
    final Object f5889r;

    /* renamed from: s */
    final AbstractC1195c f5890s;

    /* renamed from: x */
    private float f5895x;

    /* renamed from: o */
    float f5886o = 0.0f;

    /* renamed from: p */
    float f5887p = Float.MAX_VALUE;

    /* renamed from: q */
    boolean f5888q = false;

    /* renamed from: t */
    boolean f5891t = false;

    /* renamed from: u */
    float f5892u = Float.MAX_VALUE;

    /* renamed from: v */
    float f5893v = -Float.MAX_VALUE;

    /* renamed from: w */
    private long f5894w = 0;

    /* renamed from: y */
    private final ArrayList<AbstractC1192p> f5896y = new ArrayList<>();

    /* renamed from: z */
    private final ArrayList<AbstractC1193q> f5897z = new ArrayList<>();

    /* renamed from: b.j.a.b$a */
    /* loaded from: classes.dex */
    static class C1177a extends AbstractC1194r {
        C1177a(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getY();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setY(f);
        }
    }

    /* renamed from: b.j.a.b$b */
    /* loaded from: classes.dex */
    static class C1178b extends AbstractC1194r {
        C1178b(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return C1132w.m6271M(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            C1132w.m6280Q0(view, f);
        }
    }

    /* renamed from: b.j.a.b$c */
    /* loaded from: classes.dex */
    static class C1179c extends AbstractC1194r {
        C1179c(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getAlpha();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* renamed from: b.j.a.b$d */
    /* loaded from: classes.dex */
    static class C1180d extends AbstractC1194r {
        C1180d(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getScrollX();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    /* renamed from: b.j.a.b$e */
    /* loaded from: classes.dex */
    static class C1181e extends AbstractC1194r {
        C1181e(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getScrollY();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$f */
    /* loaded from: classes.dex */
    public static class C1182f extends AbstractC1194r {
        C1182f(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getTranslationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setTranslationX(f);
        }
    }

    /* renamed from: b.j.a.b$g */
    /* loaded from: classes.dex */
    static class C1183g extends AbstractC1194r {
        C1183g(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getTranslationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setTranslationY(f);
        }
    }

    /* renamed from: b.j.a.b$h */
    /* loaded from: classes.dex */
    static class C1184h extends AbstractC1194r {
        C1184h(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return C1132w.m6267K(view);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            C1132w.m6278P0(view, f);
        }
    }

    /* renamed from: b.j.a.b$i */
    /* loaded from: classes.dex */
    static class C1185i extends AbstractC1194r {
        C1185i(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getScaleX();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* renamed from: b.j.a.b$j */
    /* loaded from: classes.dex */
    static class C1186j extends AbstractC1194r {
        C1186j(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getScaleY();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* renamed from: b.j.a.b$k */
    /* loaded from: classes.dex */
    static class C1187k extends AbstractC1194r {
        C1187k(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getRotation();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setRotation(f);
        }
    }

    /* renamed from: b.j.a.b$l */
    /* loaded from: classes.dex */
    static class C1188l extends AbstractC1194r {
        C1188l(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getRotationX();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* renamed from: b.j.a.b$m */
    /* loaded from: classes.dex */
    static class C1189m extends AbstractC1194r {
        C1189m(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getRotationY();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* renamed from: b.j.a.b$n */
    /* loaded from: classes.dex */
    static class C1190n extends AbstractC1194r {
        C1190n(String str) {
            super(str, null);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(View view) {
            return view.getX();
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(View view, float f) {
            view.setX(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.b$o */
    /* loaded from: classes.dex */
    public static class C1191o {

        /* renamed from: a */
        float f5898a;

        /* renamed from: b */
        float f5899b;
    }

    /* renamed from: b.j.a.b$p */
    /* loaded from: classes.dex */
    public interface AbstractC1192p {
        /* renamed from: a */
        void mo6244a(AbstractC1176b abstractC1176b, boolean z, float f, float f2);
    }

    /* renamed from: b.j.a.b$q */
    /* loaded from: classes.dex */
    public interface AbstractC1193q {
        /* renamed from: a */
        void mo6245a(AbstractC1176b abstractC1176b, float f, float f2);
    }

    /* renamed from: b.j.a.b$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1194r extends AbstractC1195c<View> {
        private AbstractC1194r(String str) {
            super(str);
        }

        /* synthetic */ AbstractC1194r(String str, C1182f c1182f) {
            this(str);
        }
    }

    public <K> AbstractC1176b(K k, AbstractC1195c<K> abstractC1195c) {
        float f;
        this.f5889r = k;
        this.f5890s = abstractC1195c;
        if (abstractC1195c == f5877f || abstractC1195c == f5878g || abstractC1195c == f5879h) {
            f = 0.1f;
        } else if (abstractC1195c == f5883l || abstractC1195c == f5875d || abstractC1195c == f5876e) {
            this.f5895x = 0.00390625f;
            return;
        } else {
            f = 1.0f;
        }
        this.f5895x = f;
    }

    /* renamed from: c */
    private void m6551c(boolean z) {
        this.f5891t = false;
        C1168a.m6540d().mo6201g(this);
        this.f5894w = 0L;
        this.f5888q = false;
        for (int i = 0; i < this.f5896y.size(); i++) {
            if (this.f5896y.get(i) != null) {
                this.f5896y.get(i).mo6244a(this, z, this.f5887p, this.f5886o);
            }
        }
        m6553g(this.f5896y);
    }

    /* renamed from: d */
    private float m6552d() {
        return this.f5890s.mo6214a(this.f5889r);
    }

    /* renamed from: g */
    private static <T> void m6553g(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: k */
    private void m6554k() {
        if (!this.f5891t) {
            this.f5891t = true;
            if (!this.f5888q) {
                this.f5887p = m6552d();
            }
            float f = this.f5887p;
            if (f > this.f5892u || f < this.f5893v) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            C1168a.m6540d().mo6198a(this, 0L);
        }
    }

    @Override // p006b.p045j.p046a.C1168a.AbstractC1170b
    /* renamed from: a */
    public boolean mo6203a(long j) {
        long j2 = this.f5894w;
        if (j2 == 0) {
            this.f5894w = j;
            mo6210h(this.f5887p);
            return false;
        }
        this.f5894w = j;
        boolean mo6213l = mo6213l(j - j2);
        float min = Math.min(this.f5887p, this.f5892u);
        this.f5887p = min;
        float max = Math.max(min, this.f5893v);
        this.f5887p = max;
        mo6210h(max);
        if (mo6213l) {
            m6551c(false);
        }
        return mo6213l;
    }

    /* renamed from: b */
    public void mo6207b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.f5891t) {
                return;
            }
            m6551c(true);
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    /* renamed from: e */
    public float mo6208e() {
        return this.f5895x * 0.75f;
    }

    /* renamed from: f */
    public boolean mo6209f() {
        return this.f5891t;
    }

    /* renamed from: h */
    void mo6210h(float f) {
        this.f5890s.mo6215b(this.f5889r, f);
        for (int i = 0; i < this.f5897z.size(); i++) {
            if (this.f5897z.get(i) != null) {
                this.f5897z.get(i).mo6245a(this, this.f5887p, this.f5886o);
            }
        }
        m6553g(this.f5897z);
    }

    /* renamed from: i */
    public T mo6211i(float f) {
        this.f5887p = f;
        this.f5888q = true;
        return this;
    }

    /* renamed from: j */
    public void mo6212j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f5891t) {
                return;
            }
            m6554k();
            return;
        }
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    /* renamed from: l */
    abstract boolean mo6213l(long j);
}
