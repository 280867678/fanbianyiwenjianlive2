package com.one.cucumber.widget.rank;

import android.content.Context;
import android.view.View;

/* loaded from: classes4.dex */
public class CarouselLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: o */
    private int f37928o;

    /* renamed from: p */
    private float f37929p;

    /* renamed from: q */
    private float f37930q;

    public CarouselLayoutManager(Context context, int i) {
        this(new C11097a(context, i));
    }

    public CarouselLayoutManager(Context context, int i, int i2) {
        this(new C11097a(context, i).m34745a(i2));
    }

    public CarouselLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C11097a(context, i).m34745a(i2).m34743a(z));
    }

    public CarouselLayoutManager(C11097a aVar) {
        this(aVar.f37933c, aVar.f37934d, aVar.f37936f, aVar.f37935e, aVar.f37938h, aVar.f37937g, aVar.f37940j, aVar.f37939i);
    }

    private CarouselLayoutManager(Context context, int i, float f, int i2, int i3, float f2, int i4, boolean z) {
        super(context, i2, z);
        m34664d(true);
        m34666d(i4);
        m34674b(i3);
        this.f37928o = i;
        this.f37929p = f;
        this.f37930q = f2;
    }

    /* renamed from: a */
    public int m34755a() {
        return this.f37928o;
    }

    /* renamed from: b */
    public float m34752b() {
        return this.f37929p;
    }

    /* renamed from: c */
    public float m34750c() {
        return this.f37930q;
    }

    /* renamed from: a */
    public void m34753a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f37928o != i) {
            this.f37928o = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m34754a(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f37929p != f) {
            this.f37929p = f;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m34751b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f37930q != f) {
            this.f37930q = f;
        }
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo34667d() {
        return this.f37985e - this.f37928o;
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo34679a(View view, float f) {
        float c = m34749c(this.f37988h + f);
        float d = m34748d(f + this.f37988h);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight() / 2);
        if (d > -3.4028235E38d) {
            view.setScaleX(d);
            view.setScaleY(c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo34663e() {
        float f = this.f37930q;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo34672b(View view, float f) {
        return view.getScaleX() * 5.0f;
    }

    /* renamed from: c */
    private float m34749c(float f) {
        return (((this.f37929p - 1.0f) * Math.abs(f - this.f37988h)) / (this.f37991k.mo34627f() / 2.0f)) + 1.0f;
    }

    /* renamed from: d */
    private float m34748d(float f) {
        return ((Math.abs(f - this.f37988h) * (-0.050000012f)) / (this.f37991k.mo34627f() / 2.0f)) + 1.0f;
    }

    /* renamed from: com.one.cucumber.widget.rank.CarouselLayoutManager$a */
    /* loaded from: classes4.dex */
    public static class C11097a {

        /* renamed from: a */
        private static final float f37931a = 1.0f;

        /* renamed from: b */
        private static final float f37932b = 0.9f;

        /* renamed from: c */
        private Context f37933c;

        /* renamed from: d */
        private int f37934d;

        /* renamed from: e */
        private int f37935e = 0;

        /* renamed from: f */
        private float f37936f = f37932b;

        /* renamed from: g */
        private float f37937g = 1.0f;

        /* renamed from: i */
        private boolean f37939i = false;

        /* renamed from: h */
        private int f37938h = -1;

        /* renamed from: j */
        private int f37940j = Integer.MAX_VALUE;

        public C11097a(Context context, int i) {
            this.f37934d = i;
            this.f37933c = context;
        }

        /* renamed from: a */
        public C11097a m34745a(int i) {
            this.f37935e = i;
            return this;
        }

        /* renamed from: a */
        public C11097a m34746a(float f) {
            this.f37936f = f;
            return this;
        }

        /* renamed from: a */
        public C11097a m34743a(boolean z) {
            this.f37939i = z;
            return this;
        }

        /* renamed from: b */
        public C11097a m34742b(float f) {
            this.f37937g = f;
            return this;
        }

        /* renamed from: b */
        public C11097a m34741b(int i) {
            this.f37938h = i;
            return this;
        }

        /* renamed from: c */
        public C11097a m34739c(int i) {
            this.f37940j = i;
            return this;
        }

        /* renamed from: a */
        public CarouselLayoutManager m34747a() {
            return new CarouselLayoutManager(this);
        }
    }
}
