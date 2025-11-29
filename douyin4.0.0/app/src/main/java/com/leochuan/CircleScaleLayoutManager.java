package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class CircleScaleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    public static final int f26878a = 10;

    /* renamed from: b */
    public static final int f26879b = 11;

    /* renamed from: c */
    public static final int f26880c = 12;

    /* renamed from: d */
    public static final int f26881d = 13;

    /* renamed from: e */
    public static final int f26882e = 4;

    /* renamed from: f */
    public static final int f26883f = 5;

    /* renamed from: g */
    public static final int f26884g = 6;

    /* renamed from: A */
    private int f26885A;

    /* renamed from: B */
    private boolean f26886B;

    /* renamed from: C */
    private int f26887C;

    /* renamed from: u */
    private int f26888u;

    /* renamed from: v */
    private int f26889v;

    /* renamed from: w */
    private float f26890w;

    /* renamed from: x */
    private float f26891x;

    /* renamed from: y */
    private float f26892y;

    /* renamed from: z */
    private float f26893z;

    public CircleScaleLayoutManager(Context context) {
        this(new C4736a(context));
    }

    public CircleScaleLayoutManager(Context context, int i, boolean z) {
        this(new C4736a(context).m14397d(i).m14406a(z));
    }

    public CircleScaleLayoutManager(Context context, boolean z) {
        this(new C4736a(context).m14406a(z));
    }

    public CircleScaleLayoutManager(C4736a aVar) {
        this(aVar.f26905l, aVar.f26898e, aVar.f26899f, aVar.f26900g, aVar.f26901h, aVar.f26902i, aVar.f26903j, aVar.f26906m, aVar.f26908o, aVar.f26907n, aVar.f26909p, aVar.f26910q, aVar.f26904k);
    }

    private CircleScaleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, 0, z2);
        m14267d(true);
        m14262g(i5);
        m14259i(i6);
        this.f26888u = i;
        this.f26889v = i2;
        this.f26891x = f;
        this.f26890w = f2;
        this.f26892y = f3;
        this.f26893z = f4;
        this.f26885A = i3;
        this.f26886B = z;
        this.f26887C = i4;
    }

    /* renamed from: a */
    public int m14432a() {
        return this.f26888u;
    }

    /* renamed from: b */
    public int m14428b() {
        return this.f26889v;
    }

    /* renamed from: c */
    public float m14425c() {
        return this.f26891x;
    }

    /* renamed from: f */
    public float m14419f() {
        return this.f26890w;
    }

    /* renamed from: g */
    public float m14417g() {
        return this.f26892y;
    }

    /* renamed from: h */
    public float m14416h() {
        return this.f26893z;
    }

    /* renamed from: i */
    public int m14415i() {
        return this.f26885A;
    }

    /* renamed from: j */
    public boolean m14414j() {
        return this.f26886B;
    }

    /* renamed from: n */
    public int m14411n() {
        return this.f26887C;
    }

    /* renamed from: a */
    public void m14430a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26888u != i) {
            this.f26888u = i;
            removeAllViews();
        }
    }

    /* renamed from: b */
    public void m14426b(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26889v != i) {
            this.f26889v = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14431a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26891x != f) {
            this.f26891x = f;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m14427b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26890w != f) {
            this.f26890w = f;
        }
    }

    /* renamed from: c */
    public void m14424c(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26892y != f) {
            this.f26892y = f;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m14422d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26893z != f) {
            this.f26893z = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m14423c(int i) {
        assertNotInLayoutOrScroll(null);
        m14413j(i);
        if (this.f26885A != i) {
            this.f26885A = i;
            if (i == 10 || i == 11) {
                setOrientation(1);
            } else {
                setOrientation(0);
            }
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m14429a(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26886B != z) {
            this.f26886B = z;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m14421d(int i) {
        assertNotInLayoutOrScroll(null);
        m14412k(i);
        if (this.f26887C != i) {
            this.f26887C = i;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26889v;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: k */
    protected void mo14258k() {
        this.f26888u = this.f26888u == C4736a.f26897d ? this.f26986m : this.f26888u;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: l */
    protected float mo14257l() {
        return this.f26892y;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: m */
    protected float mo14256m() {
        return this.f26893z;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: c */
    protected int mo14271c(View view, float f) {
        switch (this.f26885A) {
            case 10:
                return (int) ((this.f26888u * Math.sin(Math.toRadians(90.0f - f))) - this.f26888u);
            case 11:
                int i = this.f26888u;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
            default:
                return (int) (this.f26888u * Math.cos(Math.toRadians(90.0f - f)));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected int mo14268d(View view, float f) {
        switch (this.f26885A) {
            case 10:
            case 11:
                return (int) (this.f26888u * Math.cos(Math.toRadians(90.0f - f)));
            case 12:
                return (int) ((this.f26888u * Math.sin(Math.toRadians(90.0f - f))) - this.f26888u);
            default:
                int i = this.f26888u;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        float f2 = 1.0f;
        switch (this.f26885A) {
            case 11:
            case 12:
                if (!this.f26886B) {
                    view.setRotation(360.0f - f);
                    int i = this.f26889v;
                    if (f < i && f > (-i)) {
                        float abs = Math.abs(Math.abs((360.0f - view.getRotation()) - this.f26889v) - this.f26889v);
                        float f3 = this.f26891x;
                        f2 = (((f3 - 1.0f) / (-this.f26889v)) * abs) + f3;
                        break;
                    }
                } else {
                    view.setRotation(f);
                    int i2 = this.f26889v;
                    if (f < i2 && f > (-i2)) {
                        float abs2 = Math.abs(Math.abs(view.getRotation() - this.f26889v) - this.f26889v);
                        float f4 = this.f26891x;
                        f2 = (((f4 - 1.0f) / (-this.f26889v)) * abs2) + f4;
                        break;
                    }
                }
                break;
            default:
                if (!this.f26886B) {
                    view.setRotation(f);
                    int i3 = this.f26889v;
                    if (f < i3 && f > (-i3)) {
                        float abs3 = Math.abs(Math.abs(view.getRotation() - this.f26889v) - this.f26889v);
                        float f5 = this.f26891x;
                        f2 = (((f5 - 1.0f) / (-this.f26889v)) * abs3) + f5;
                        break;
                    }
                } else {
                    view.setRotation(360.0f - f);
                    int i4 = this.f26889v;
                    if (f < i4 && f > (-i4)) {
                        float abs4 = Math.abs(Math.abs((360.0f - view.getRotation()) - this.f26889v) - this.f26889v);
                        float f6 = this.f26891x;
                        f2 = (((f6 - 1.0f) / (-this.f26889v)) * abs4) + f6;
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
    protected float mo14273b(View view, float f) {
        int i = this.f26887C;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26890w;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static void m14413j(int i) {
        if (i != 10 && i != 11 && i != 12 && i != 13) {
            throw new IllegalArgumentException("gravity must be one of LEFT RIGHT TOP and BOTTOM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static void m14412k(int i) {
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException("zAlignment must be one of LEFT_ON_TOP RIGHT_ON_TOP and CENTER_ON_TOP");
        }
    }

    /* renamed from: com.leochuan.CircleScaleLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4736a {

        /* renamed from: a */
        private static int f26894a = 30;

        /* renamed from: b */
        private static float f26895b = 10.0f;

        /* renamed from: c */
        private static final float f26896c = 1.2f;

        /* renamed from: d */
        private static int f26897d = Integer.MIN_VALUE;

        /* renamed from: l */
        private Context f26905l;

        /* renamed from: e */
        private int f26898e = f26897d;

        /* renamed from: f */
        private int f26899f = f26894a;

        /* renamed from: g */
        private float f26900g = f26896c;

        /* renamed from: h */
        private float f26901h = 1.0f / f26895b;

        /* renamed from: i */
        private float f26902i = 90.0f;

        /* renamed from: j */
        private float f26903j = -90.0f;

        /* renamed from: k */
        private boolean f26904k = false;

        /* renamed from: n */
        private boolean f26907n = false;

        /* renamed from: m */
        private int f26906m = 13;

        /* renamed from: o */
        private int f26908o = 6;

        /* renamed from: q */
        private int f26910q = Integer.MAX_VALUE;

        /* renamed from: p */
        private int f26909p = -1;

        public C4736a(Context context) {
            this.f26905l = context;
        }

        /* renamed from: a */
        public C4736a m14408a(int i) {
            this.f26898e = i;
            return this;
        }

        /* renamed from: b */
        public C4736a m14403b(int i) {
            this.f26899f = i;
            return this;
        }

        /* renamed from: a */
        public C4736a m14409a(float f) {
            this.f26900g = f;
            return this;
        }

        /* renamed from: c */
        public C4736a m14399c(int i) {
            this.f26901h = i;
            return this;
        }

        /* renamed from: b */
        public C4736a m14404b(float f) {
            this.f26902i = f;
            return this;
        }

        /* renamed from: c */
        public C4736a m14400c(float f) {
            this.f26903j = f;
            return this;
        }

        /* renamed from: a */
        public C4736a m14406a(boolean z) {
            this.f26904k = z;
            return this;
        }

        /* renamed from: d */
        public C4736a m14397d(int i) {
            CircleScaleLayoutManager.m14413j(i);
            this.f26906m = i;
            return this;
        }

        /* renamed from: b */
        public C4736a m14401b(boolean z) {
            this.f26907n = z;
            return this;
        }

        /* renamed from: e */
        public C4736a m14395e(int i) {
            CircleScaleLayoutManager.m14412k(i);
            this.f26908o = i;
            return this;
        }

        /* renamed from: f */
        public C4736a m14393f(int i) {
            this.f26909p = i;
            return this;
        }

        /* renamed from: g */
        public C4736a m14391g(int i) {
            this.f26910q = i;
            return this;
        }

        /* renamed from: a */
        public CircleScaleLayoutManager m14410a() {
            return new CircleScaleLayoutManager(this);
        }
    }
}
