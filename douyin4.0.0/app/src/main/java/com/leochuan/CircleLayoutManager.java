package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class CircleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    public static final int f26846a = 10;

    /* renamed from: b */
    public static final int f26847b = 11;

    /* renamed from: c */
    public static final int f26848c = 12;

    /* renamed from: d */
    public static final int f26849d = 13;

    /* renamed from: e */
    public static final int f26850e = 4;

    /* renamed from: f */
    public static final int f26851f = 5;

    /* renamed from: g */
    public static final int f26852g = 6;

    /* renamed from: A */
    private boolean f26853A;

    /* renamed from: B */
    private int f26854B;

    /* renamed from: u */
    private int f26855u;

    /* renamed from: v */
    private int f26856v;

    /* renamed from: w */
    private float f26857w;

    /* renamed from: x */
    private float f26858x;

    /* renamed from: y */
    private float f26859y;

    /* renamed from: z */
    private int f26860z;

    public CircleLayoutManager(Context context) {
        this(new C4735a(context));
    }

    public CircleLayoutManager(Context context, boolean z) {
        this(new C4735a(context).m14453a(z));
    }

    public CircleLayoutManager(Context context, int i, boolean z) {
        this(new C4735a(context).m14445d(i).m14453a(z));
    }

    public CircleLayoutManager(C4735a aVar) {
        this(aVar.f26872l, aVar.f26866f, aVar.f26867g, aVar.f26868h, aVar.f26869i, aVar.f26870j, aVar.f26873m, aVar.f26875o, aVar.f26874n, aVar.f26876p, aVar.f26877q, aVar.f26871k);
    }

    private CircleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, (i3 == 10 || i3 == 11) ? 1 : 0, z2);
        m14267d(true);
        m14262g(i5);
        m14259i(i6);
        this.f26855u = i;
        this.f26856v = i2;
        this.f26857w = f;
        this.f26858x = f2;
        this.f26859y = f3;
        this.f26860z = i3;
        this.f26853A = z;
        this.f26854B = i4;
    }

    /* renamed from: a */
    public int m14477a() {
        return this.f26855u;
    }

    /* renamed from: b */
    public int m14473b() {
        return this.f26856v;
    }

    /* renamed from: c */
    public float m14470c() {
        return this.f26857w;
    }

    /* renamed from: f */
    public float m14465f() {
        return this.f26858x;
    }

    /* renamed from: g */
    public float m14463g() {
        return this.f26859y;
    }

    /* renamed from: h */
    public int m14462h() {
        return this.f26860z;
    }

    /* renamed from: i */
    public boolean m14461i() {
        return this.f26853A;
    }

    /* renamed from: j */
    public int m14460j() {
        return this.f26854B;
    }

    /* renamed from: a */
    public void m14475a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26855u != i) {
            this.f26855u = i;
            removeAllViews();
        }
    }

    /* renamed from: b */
    public void m14471b(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26856v != i) {
            this.f26856v = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14476a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26857w != f) {
            this.f26857w = f;
        }
    }

    /* renamed from: b */
    public void m14472b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26858x != f) {
            this.f26858x = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m14469c(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26859y != f) {
            this.f26859y = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m14468c(int i) {
        assertNotInLayoutOrScroll(null);
        m14459j(i);
        if (this.f26860z != i) {
            this.f26860z = i;
            if (i == 10 || i == 11) {
                setOrientation(1);
            } else {
                setOrientation(0);
            }
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m14474a(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26853A != z) {
            this.f26853A = z;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m14467d(int i) {
        assertNotInLayoutOrScroll(null);
        m14458k(i);
        if (this.f26854B != i) {
            this.f26854B = i;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26856v;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: k */
    protected void mo14258k() {
        this.f26855u = this.f26855u == C4735a.f26863c ? this.f26986m : this.f26855u;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: l */
    protected float mo14257l() {
        return this.f26858x;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: m */
    protected float mo14256m() {
        return this.f26859y;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: c */
    protected int mo14271c(View view, float f) {
        switch (this.f26860z) {
            case 10:
                return (int) ((this.f26855u * Math.sin(Math.toRadians(90.0f - f))) - this.f26855u);
            case 11:
                int i = this.f26855u;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
            default:
                return (int) (this.f26855u * Math.cos(Math.toRadians(90.0f - f)));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected int mo14268d(View view, float f) {
        switch (this.f26860z) {
            case 10:
            case 11:
                return (int) (this.f26855u * Math.cos(Math.toRadians(90.0f - f)));
            case 12:
                return (int) ((this.f26855u * Math.sin(Math.toRadians(90.0f - f))) - this.f26855u);
            default:
                int i = this.f26855u;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        switch (this.f26860z) {
            case 11:
            case 12:
                if (this.f26853A) {
                    view.setRotation(f);
                    return;
                } else {
                    view.setRotation(360.0f - f);
                    return;
                }
            default:
                if (this.f26853A) {
                    view.setRotation(360.0f - f);
                    return;
                } else {
                    view.setRotation(f);
                    return;
                }
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo14273b(View view, float f) {
        int i = this.f26854B;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26857w;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static void m14459j(int i) {
        if (i != 10 && i != 11 && i != 12 && i != 13) {
            throw new IllegalArgumentException("gravity must be one of LEFT RIGHT TOP and BOTTOM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static void m14458k(int i) {
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException("zAlignment must be one of LEFT_ON_TOP RIGHT_ON_TOP and CENTER_ON_TOP");
        }
    }

    /* renamed from: com.leochuan.CircleLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4735a {

        /* renamed from: a */
        private static int f26861a = 30;

        /* renamed from: b */
        private static float f26862b = 10.0f;

        /* renamed from: c */
        private static int f26863c = Integer.MIN_VALUE;

        /* renamed from: d */
        private static int f26864d = 90;

        /* renamed from: e */
        private static int f26865e = -90;

        /* renamed from: l */
        private Context f26872l;

        /* renamed from: f */
        private int f26866f = f26863c;

        /* renamed from: g */
        private int f26867g = f26861a;

        /* renamed from: h */
        private float f26868h = 1.0f / f26862b;

        /* renamed from: i */
        private float f26869i = f26864d;

        /* renamed from: j */
        private float f26870j = f26865e;

        /* renamed from: k */
        private boolean f26871k = false;

        /* renamed from: n */
        private boolean f26874n = false;

        /* renamed from: m */
        private int f26873m = 13;

        /* renamed from: o */
        private int f26875o = 4;

        /* renamed from: p */
        private int f26876p = -1;

        /* renamed from: q */
        private int f26877q = Integer.MAX_VALUE;

        public C4735a(Context context) {
            this.f26872l = context;
        }

        /* renamed from: a */
        public C4735a m14455a(int i) {
            this.f26866f = i;
            return this;
        }

        /* renamed from: b */
        public C4735a m14450b(int i) {
            this.f26867g = i;
            return this;
        }

        /* renamed from: c */
        public C4735a m14447c(int i) {
            this.f26868h = i;
            return this;
        }

        /* renamed from: a */
        public C4735a m14456a(float f) {
            this.f26869i = f;
            return this;
        }

        /* renamed from: b */
        public C4735a m14451b(float f) {
            this.f26870j = f;
            return this;
        }

        /* renamed from: a */
        public C4735a m14453a(boolean z) {
            this.f26871k = z;
            return this;
        }

        /* renamed from: d */
        public C4735a m14445d(int i) {
            CircleLayoutManager.m14459j(i);
            this.f26873m = i;
            return this;
        }

        /* renamed from: b */
        public C4735a m14448b(boolean z) {
            this.f26874n = z;
            return this;
        }

        /* renamed from: e */
        public C4735a m14443e(int i) {
            CircleLayoutManager.m14458k(i);
            this.f26875o = i;
            return this;
        }

        /* renamed from: f */
        public C4735a m14441f(int i) {
            this.f26876p = i;
            return this;
        }

        /* renamed from: g */
        public C4735a m14439g(int i) {
            this.f26877q = i;
            return this;
        }

        /* renamed from: a */
        public CircleLayoutManager m14457a() {
            return new CircleLayoutManager(this);
        }
    }
}
