package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class ScaleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f26950a;

    /* renamed from: b */
    private float f26951b;

    /* renamed from: c */
    private float f26952c;

    /* renamed from: d */
    private float f26953d;

    /* renamed from: e */
    private float f26954e;

    public ScaleLayoutManager(Context context, int i) {
        this(new C4741a(context, i));
    }

    public ScaleLayoutManager(Context context, int i, int i2) {
        this(new C4741a(context, i).m14303a(i2));
    }

    public ScaleLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4741a(context, i).m14303a(i2).m14301a(z));
    }

    public ScaleLayoutManager(C4741a aVar) {
        this(aVar.f26966l, aVar.f26959e, aVar.f26961g, aVar.f26963i, aVar.f26964j, aVar.f26960f, aVar.f26962h, aVar.f26967m, aVar.f26968n, aVar.f26965k);
    }

    private ScaleLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, int i3, int i4, boolean z) {
        super(context, i2, z);
        m14259i(i4);
        m14262g(i3);
        this.f26950a = i;
        this.f26951b = f;
        this.f26952c = f4;
        this.f26953d = f2;
        this.f26954e = f3;
    }

    /* renamed from: a */
    public int m14317a() {
        return this.f26950a;
    }

    /* renamed from: b */
    public float m14314b() {
        return this.f26951b;
    }

    /* renamed from: c */
    public float m14312c() {
        return this.f26952c;
    }

    /* renamed from: f */
    public float m14308f() {
        return this.f26953d;
    }

    /* renamed from: g */
    public float m14306g() {
        return this.f26954e;
    }

    /* renamed from: a */
    public void m14315a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26950a != i) {
            this.f26950a = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14316a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26951b != f) {
            this.f26951b = f;
            removeAllViews();
        }
    }

    /* renamed from: b */
    public void m14313b(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f26953d != f) {
            this.f26953d = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m14311c(float f) {
        assertNotInLayoutOrScroll(null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f26954e != f) {
            this.f26954e = f;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m14310d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26952c != f) {
            this.f26952c = f;
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26950a + this.f26985l;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        float f2 = m14307f(this.f26988o + f);
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setAlpha(m14309e(f));
    }

    /* renamed from: e */
    private float m14309e(float f) {
        float abs = Math.abs(f);
        return abs >= this.f26992s ? this.f26954e : (((this.f26954e - this.f26953d) / this.f26992s) * abs) + this.f26953d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26952c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: f */
    private float m14307f(float f) {
        float abs = Math.abs(f - this.f26988o);
        if (abs - this.f26985l > 0.0f) {
            abs = this.f26985l;
        }
        return 1.0f - ((abs / this.f26985l) * (1.0f - this.f26951b));
    }

    /* renamed from: com.leochuan.ScaleLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4741a {

        /* renamed from: a */
        private static final float f26955a = 0.8f;

        /* renamed from: b */
        private static final float f26956b = 1.0f;

        /* renamed from: c */
        private static float f26957c = 1.0f;

        /* renamed from: d */
        private static float f26958d = 1.0f;

        /* renamed from: e */
        private int f26959e;

        /* renamed from: l */
        private Context f26966l;

        /* renamed from: f */
        private int f26960f = 0;

        /* renamed from: g */
        private float f26961g = f26955a;

        /* renamed from: h */
        private float f26962h = 1.0f;

        /* renamed from: i */
        private float f26963i = f26958d;

        /* renamed from: j */
        private float f26964j = f26957c;

        /* renamed from: k */
        private boolean f26965k = false;

        /* renamed from: n */
        private int f26968n = Integer.MAX_VALUE;

        /* renamed from: m */
        private int f26967m = -1;

        public C4741a(Context context, int i) {
            this.f26959e = i;
            this.f26966l = context;
        }

        /* renamed from: a */
        public C4741a m14303a(int i) {
            this.f26960f = i;
            return this;
        }

        /* renamed from: a */
        public C4741a m14304a(float f) {
            this.f26961g = f;
            return this;
        }

        /* renamed from: a */
        public C4741a m14301a(boolean z) {
            this.f26965k = z;
            return this;
        }

        /* renamed from: b */
        public C4741a m14300b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f26963i = f;
            return this;
        }

        /* renamed from: c */
        public C4741a m14297c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f26964j = f;
            return this;
        }

        /* renamed from: d */
        public C4741a m14294d(float f) {
            this.f26962h = f;
            return this;
        }

        /* renamed from: b */
        public C4741a m14299b(int i) {
            this.f26967m = i;
            return this;
        }

        /* renamed from: c */
        public C4741a m14296c(int i) {
            this.f26968n = i;
            return this;
        }

        /* renamed from: a */
        public ScaleLayoutManager m14305a() {
            return new ScaleLayoutManager(this);
        }
    }
}
