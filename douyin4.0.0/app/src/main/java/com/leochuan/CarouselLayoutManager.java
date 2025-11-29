package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class CarouselLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f26833a;

    /* renamed from: b */
    private float f26834b;

    /* renamed from: c */
    private float f26835c;

    public CarouselLayoutManager(Context context, int i) {
        this(new C4734a(context, i));
    }

    public CarouselLayoutManager(Context context, int i, int i2) {
        this(new C4734a(context, i).m14490a(i2));
    }

    public CarouselLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4734a(context, i).m14490a(i2).m14488a(z));
    }

    public CarouselLayoutManager(C4734a aVar) {
        this(aVar.f26838c, aVar.f26839d, aVar.f26841f, aVar.f26840e, aVar.f26843h, aVar.f26842g, aVar.f26845j, aVar.f26844i);
    }

    private CarouselLayoutManager(Context context, int i, float f, int i2, int i3, float f2, int i4, boolean z) {
        super(context, i2, z);
        m14267d(true);
        m14259i(i4);
        m14262g(i3);
        this.f26833a = i;
        this.f26834b = f;
        this.f26835c = f2;
    }

    /* renamed from: a */
    public int m14499a() {
        return this.f26833a;
    }

    /* renamed from: b */
    public float m14496b() {
        return this.f26834b;
    }

    /* renamed from: c */
    public float m14494c() {
        return this.f26835c;
    }

    /* renamed from: a */
    public void m14497a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26833a != i) {
            this.f26833a = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14498a(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f26834b != f) {
            this.f26834b = f;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m14495b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26835c != f) {
            this.f26835c = f;
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26985l - this.f26833a;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        float c = m14493c(f + this.f26988o);
        view.setScaleX(c);
        view.setScaleY(c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26835c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo14273b(View view, float f) {
        return view.getScaleX() * 5.0f;
    }

    /* renamed from: c */
    private float m14493c(float f) {
        return (((this.f26834b - 1.0f) * Math.abs(f - ((this.f26991r.mo14212f() - this.f26985l) / 2.0f))) / (this.f26991r.mo14212f() / 2.0f)) + 1.0f;
    }

    /* renamed from: com.leochuan.CarouselLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4734a {

        /* renamed from: a */
        private static final float f26836a = 1.0f;

        /* renamed from: b */
        private static final float f26837b = 0.5f;

        /* renamed from: c */
        private Context f26838c;

        /* renamed from: d */
        private int f26839d;

        /* renamed from: e */
        private int f26840e = 0;

        /* renamed from: f */
        private float f26841f = 0.5f;

        /* renamed from: g */
        private float f26842g = 1.0f;

        /* renamed from: i */
        private boolean f26844i = false;

        /* renamed from: h */
        private int f26843h = -1;

        /* renamed from: j */
        private int f26845j = Integer.MAX_VALUE;

        public C4734a(Context context, int i) {
            this.f26839d = i;
            this.f26838c = context;
        }

        /* renamed from: a */
        public C4734a m14490a(int i) {
            this.f26840e = i;
            return this;
        }

        /* renamed from: a */
        public C4734a m14491a(float f) {
            this.f26841f = f;
            return this;
        }

        /* renamed from: a */
        public C4734a m14488a(boolean z) {
            this.f26844i = z;
            return this;
        }

        /* renamed from: b */
        public C4734a m14487b(float f) {
            this.f26842g = f;
            return this;
        }

        /* renamed from: b */
        public C4734a m14486b(int i) {
            this.f26843h = i;
            return this;
        }

        /* renamed from: c */
        public C4734a m14484c(int i) {
            this.f26845j = i;
            return this;
        }

        /* renamed from: a */
        public CarouselLayoutManager m14492a() {
            return new CarouselLayoutManager(this);
        }
    }
}
