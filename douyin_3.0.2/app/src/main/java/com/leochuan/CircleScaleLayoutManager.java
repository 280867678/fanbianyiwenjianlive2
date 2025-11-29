package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class CircleScaleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    public static final int f24694a = 10;

    /* renamed from: b */
    public static final int f24695b = 11;

    /* renamed from: c */
    public static final int f24696c = 12;

    /* renamed from: d */
    public static final int f24697d = 13;

    /* renamed from: e */
    public static final int f24698e = 4;

    /* renamed from: f */
    public static final int f24699f = 5;

    /* renamed from: g */
    public static final int f24700g = 6;

    /* renamed from: P */
    private int f24701P;

    /* renamed from: Q */
    private int f24702Q;

    /* renamed from: R */
    private float f24703R;

    /* renamed from: S */
    private float f24704S;

    /* renamed from: T */
    private float f24705T;

    /* renamed from: U */
    private float f24706U;

    /* renamed from: V */
    private int f24707V;

    /* renamed from: W */
    private boolean f24708W;

    /* renamed from: X */
    private int f24709X;

    public CircleScaleLayoutManager(Context context) {
        this(new C4347a(context));
    }

    public CircleScaleLayoutManager(Context context, int i, boolean z) {
        this(new C4347a(context).m12021d(i).m12030a(z));
    }

    public CircleScaleLayoutManager(Context context, boolean z) {
        this(new C4347a(context).m12030a(z));
    }

    public CircleScaleLayoutManager(C4347a aVar) {
        this(aVar.f24721l, aVar.f24714e, aVar.f24715f, aVar.f24716g, aVar.f24717h, aVar.f24718i, aVar.f24719j, aVar.f24722m, aVar.f24724o, aVar.f24723n, aVar.f24725p, aVar.f24726q, aVar.f24720k);
    }

    private CircleScaleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, 0, z2);
        m11853k(true);
        m11849s(i5);
        m11847u(i6);
        this.f24701P = i;
        this.f24702Q = i2;
        this.f24704S = f;
        this.f24703R = f2;
        this.f24705T = f3;
        this.f24706U = f4;
        this.f24707V = i3;
        this.f24708W = z;
        this.f24709X = i4;
    }

    /* renamed from: b */
    public int m12047b() {
        return this.f24701P;
    }

    /* renamed from: c */
    public int m12045c() {
        return this.f24702Q;
    }

    /* renamed from: ab */
    public float m12054ab() {
        return this.f24704S;
    }

    /* renamed from: ae */
    public float m12053ae() {
        return this.f24703R;
    }

    /* renamed from: af */
    public float m12052af() {
        return this.f24705T;
    }

    /* renamed from: ag */
    public float m12051ag() {
        return this.f24706U;
    }

    /* renamed from: ah */
    public int m12050ah() {
        return this.f24707V;
    }

    /* renamed from: ai */
    public boolean m12049ai() {
        return this.f24708W;
    }

    /* renamed from: am */
    public int m12048am() {
        return this.f24709X;
    }

    /* renamed from: a */
    public void m12055a(int i) {
        mo32535a((String) null);
        if (this.f24701P != i) {
            this.f24701P = i;
            m32827E();
        }
    }

    /* renamed from: n */
    public void m12041n(int i) {
        mo32535a((String) null);
        if (this.f24702Q != i) {
            this.f24702Q = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m12056a(float f) {
        mo32535a((String) null);
        if (this.f24704S != f) {
            this.f24704S = f;
            m32717y();
        }
    }

    /* renamed from: b */
    public void m12046b(float f) {
        mo32535a((String) null);
        if (this.f24703R != f) {
            this.f24703R = f;
        }
    }

    /* renamed from: c */
    public void m12044c(float f) {
        mo32535a((String) null);
        if (this.f24705T != f) {
            this.f24705T = f;
            m32717y();
        }
    }

    /* renamed from: d */
    public void m12043d(float f) {
        mo32535a((String) null);
        if (this.f24706U != f) {
            this.f24706U = f;
            m32717y();
        }
    }

    /* renamed from: o */
    public void m12040o(int i) {
        mo32535a((String) null);
        m12036v(i);
        if (this.f24707V != i) {
            this.f24707V = i;
            if (i == 10 || i == 11) {
                mo11877b(1);
            } else {
                mo11877b(0);
            }
            m32717y();
        }
    }

    /* renamed from: h */
    public void m12042h(boolean z) {
        mo32535a((String) null);
        if (this.f24708W != z) {
            this.f24708W = z;
            m32717y();
        }
    }

    /* renamed from: p */
    public void m12039p(int i) {
        mo32535a((String) null);
        m12035w(i);
        if (this.f24709X != i) {
            this.f24709X = i;
            m32717y();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24702Q;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: aj */
    protected void mo11891aj() {
        this.f24701P = this.f24701P == C4347a.f24713d ? this.f24793H : this.f24701P;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ak */
    protected float mo11890ak() {
        return this.f24705T;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: al */
    protected float mo11889al() {
        return this.f24706U;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: c */
    protected int mo11872c(View view, float f) {
        switch (this.f24707V) {
            case 10:
                return (int) ((this.f24701P * Math.sin(Math.toRadians(90.0f - f))) - this.f24701P);
            case 11:
                int i = this.f24701P;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
            default:
                return (int) (this.f24701P * Math.cos(Math.toRadians(90.0f - f)));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected int mo11868d(View view, float f) {
        switch (this.f24707V) {
            case 10:
            case 11:
                return (int) (this.f24701P * Math.cos(Math.toRadians(90.0f - f)));
            case 12:
                return (int) ((this.f24701P * Math.sin(Math.toRadians(90.0f - f))) - this.f24701P);
            default:
                int i = this.f24701P;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        float f2 = 1.0f;
        switch (this.f24707V) {
            case 11:
            case 12:
                if (!this.f24708W) {
                    view.setRotation(360.0f - f);
                    int i = this.f24702Q;
                    if (f < i && f > (-i)) {
                        float abs = Math.abs(Math.abs((360.0f - view.getRotation()) - this.f24702Q) - this.f24702Q);
                        float f3 = this.f24704S;
                        f2 = (((f3 - 1.0f) / (-this.f24702Q)) * abs) + f3;
                        break;
                    }
                } else {
                    view.setRotation(f);
                    int i2 = this.f24702Q;
                    if (f < i2 && f > (-i2)) {
                        float abs2 = Math.abs(Math.abs(view.getRotation() - this.f24702Q) - this.f24702Q);
                        float f4 = this.f24704S;
                        f2 = (((f4 - 1.0f) / (-this.f24702Q)) * abs2) + f4;
                        break;
                    }
                }
                break;
            default:
                if (!this.f24708W) {
                    view.setRotation(f);
                    int i3 = this.f24702Q;
                    if (f < i3 && f > (-i3)) {
                        float abs3 = Math.abs(Math.abs(view.getRotation() - this.f24702Q) - this.f24702Q);
                        float f5 = this.f24704S;
                        f2 = (((f5 - 1.0f) / (-this.f24702Q)) * abs3) + f5;
                        break;
                    }
                } else {
                    view.setRotation(360.0f - f);
                    int i4 = this.f24702Q;
                    if (f < i4 && f > (-i4)) {
                        float abs4 = Math.abs(Math.abs((360.0f - view.getRotation()) - this.f24702Q) - this.f24702Q);
                        float f6 = this.f24704S;
                        f2 = (((f6 - 1.0f) / (-this.f24702Q)) * abs4) + f6;
                        break;
                    }
                }
                break;
        }
        view.setScaleX(f2);
        view.setScaleY(f2);
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo11876b(View view, float f) {
        int i = this.f24709X;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24703R;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static void m12036v(int i) {
        if (i != 10 && i != 11 && i != 12 && i != 13) {
            throw new IllegalArgumentException("gravity must be one of LEFT RIGHT TOP and BOTTOM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m12035w(int i) {
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException("zAlignment must be one of LEFT_ON_TOP RIGHT_ON_TOP and CENTER_ON_TOP");
        }
    }

    /* renamed from: com.leochuan.CircleScaleLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4347a {

        /* renamed from: a */
        private static int f24710a = 30;

        /* renamed from: b */
        private static float f24711b = 10.0f;

        /* renamed from: c */
        private static final float f24712c = 1.2f;

        /* renamed from: d */
        private static int f24713d = Integer.MIN_VALUE;

        /* renamed from: l */
        private Context f24721l;

        /* renamed from: e */
        private int f24714e = f24713d;

        /* renamed from: f */
        private int f24715f = f24710a;

        /* renamed from: g */
        private float f24716g = f24712c;

        /* renamed from: h */
        private float f24717h = 1.0f / f24711b;

        /* renamed from: i */
        private float f24718i = 90.0f;

        /* renamed from: j */
        private float f24719j = -90.0f;

        /* renamed from: k */
        private boolean f24720k = false;

        /* renamed from: n */
        private boolean f24723n = false;

        /* renamed from: m */
        private int f24722m = 13;

        /* renamed from: o */
        private int f24724o = 6;

        /* renamed from: q */
        private int f24726q = Integer.MAX_VALUE;

        /* renamed from: p */
        private int f24725p = -1;

        public C4347a(Context context) {
            this.f24721l = context;
        }

        /* renamed from: a */
        public C4347a m12032a(int i) {
            this.f24714e = i;
            return this;
        }

        /* renamed from: b */
        public C4347a m12027b(int i) {
            this.f24715f = i;
            return this;
        }

        /* renamed from: a */
        public C4347a m12033a(float f) {
            this.f24716g = f;
            return this;
        }

        /* renamed from: c */
        public C4347a m12023c(int i) {
            this.f24717h = i;
            return this;
        }

        /* renamed from: b */
        public C4347a m12028b(float f) {
            this.f24718i = f;
            return this;
        }

        /* renamed from: c */
        public C4347a m12024c(float f) {
            this.f24719j = f;
            return this;
        }

        /* renamed from: a */
        public C4347a m12030a(boolean z) {
            this.f24720k = z;
            return this;
        }

        /* renamed from: d */
        public C4347a m12021d(int i) {
            CircleScaleLayoutManager.m12036v(i);
            this.f24722m = i;
            return this;
        }

        /* renamed from: b */
        public C4347a m12025b(boolean z) {
            this.f24723n = z;
            return this;
        }

        /* renamed from: e */
        public C4347a m12019e(int i) {
            CircleScaleLayoutManager.m12035w(i);
            this.f24724o = i;
            return this;
        }

        /* renamed from: f */
        public C4347a m12017f(int i) {
            this.f24725p = i;
            return this;
        }

        /* renamed from: g */
        public C4347a m12015g(int i) {
            this.f24726q = i;
            return this;
        }

        /* renamed from: a */
        public CircleScaleLayoutManager m12034a() {
            return new CircleScaleLayoutManager(this);
        }
    }
}
