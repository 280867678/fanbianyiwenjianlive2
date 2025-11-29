package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class RotateLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f24751a;

    /* renamed from: b */
    private float f24752b;

    /* renamed from: c */
    private float f24753c;

    /* renamed from: d */
    private boolean f24754d;

    public RotateLayoutManager(Context context, int i) {
        this(new C4351a(context, i));
    }

    public RotateLayoutManager(Context context, int i, int i2) {
        this(new C4351a(context, i).m11956a(i2));
    }

    public RotateLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4351a(context, i).m11956a(i2).m11954a(z));
    }

    public RotateLayoutManager(C4351a aVar) {
        this(aVar.f24763i, aVar.f24757c, aVar.f24759e, aVar.f24758d, aVar.f24760f, aVar.f24761g, aVar.f24764j, aVar.f24765k, aVar.f24762h);
    }

    private RotateLayoutManager(Context context, int i, float f, int i2, float f2, boolean z, int i3, int i4, boolean z2) {
        super(context, i2, z2);
        m11847u(i4);
        m11849s(i3);
        this.f24751a = i;
        this.f24752b = f;
        this.f24753c = f2;
        this.f24754d = z;
    }

    /* renamed from: b */
    public int m11963b() {
        return this.f24751a;
    }

    /* renamed from: c */
    public float m11961c() {
        return this.f24752b;
    }

    /* renamed from: ab */
    public float m11965ab() {
        return this.f24753c;
    }

    /* renamed from: ae */
    public boolean m11964ae() {
        return this.f24754d;
    }

    /* renamed from: a */
    public void m11966a(int i) {
        mo32535a((String) null);
        if (this.f24751a != i) {
            this.f24751a = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m11967a(float f) {
        mo32535a((String) null);
        if (this.f24752b != f) {
            this.f24752b = f;
            m32717y();
        }
    }

    /* renamed from: b */
    public void m11962b(float f) {
        mo32535a((String) null);
        if (this.f24753c != f) {
            this.f24753c = f;
        }
    }

    /* renamed from: h */
    public void m11959h(boolean z) {
        mo32535a((String) null);
        if (this.f24754d != z) {
            this.f24754d = z;
            m32717y();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24792G + this.f24751a;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        view.setRotation(m11960c(f));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24753c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: c */
    private float m11960c(float f) {
        return ((this.f24754d ? this.f24752b : -this.f24752b) / this.f24799N) * f;
    }

    /* renamed from: com.leochuan.RotateLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4351a {

        /* renamed from: a */
        private static float f24755a = 360.0f;

        /* renamed from: b */
        private static final float f24756b = 1.0f;

        /* renamed from: c */
        private int f24757c;

        /* renamed from: i */
        private Context f24763i;

        /* renamed from: d */
        private int f24758d = 0;

        /* renamed from: e */
        private float f24759e = f24755a;

        /* renamed from: f */
        private float f24760f = 1.0f;

        /* renamed from: g */
        private boolean f24761g = false;

        /* renamed from: h */
        private boolean f24762h = false;

        /* renamed from: k */
        private int f24765k = Integer.MAX_VALUE;

        /* renamed from: j */
        private int f24764j = -1;

        public C4351a(Context context, int i) {
            this.f24763i = context;
            this.f24757c = i;
        }

        /* renamed from: a */
        public C4351a m11956a(int i) {
            this.f24758d = i;
            return this;
        }

        /* renamed from: a */
        public C4351a m11957a(float f) {
            this.f24759e = f;
            return this;
        }

        /* renamed from: a */
        public C4351a m11954a(boolean z) {
            this.f24762h = z;
            return this;
        }

        /* renamed from: b */
        public C4351a m11953b(float f) {
            this.f24760f = f;
            return this;
        }

        /* renamed from: b */
        public C4351a m11950b(boolean z) {
            this.f24761g = z;
            return this;
        }

        /* renamed from: b */
        public C4351a m11952b(int i) {
            this.f24764j = i;
            return this;
        }

        /* renamed from: c */
        public C4351a m11949c(int i) {
            this.f24765k = i;
            return this;
        }

        /* renamed from: a */
        public RotateLayoutManager m11958a() {
            return new RotateLayoutManager(this);
        }
    }
}
