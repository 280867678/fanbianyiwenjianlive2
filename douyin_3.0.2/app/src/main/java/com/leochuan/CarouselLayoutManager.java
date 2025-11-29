package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class CarouselLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f24649a;

    /* renamed from: b */
    private float f24650b;

    /* renamed from: c */
    private float f24651c;

    public CarouselLayoutManager(Context context, int i) {
        this(new C4345a(context, i));
    }

    public CarouselLayoutManager(Context context, int i, int i2) {
        this(new C4345a(context, i).m12114a(i2));
    }

    public CarouselLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4345a(context, i).m12114a(i2).m12112a(z));
    }

    public CarouselLayoutManager(C4345a aVar) {
        this(aVar.f24654c, aVar.f24655d, aVar.f24657f, aVar.f24656e, aVar.f24659h, aVar.f24658g, aVar.f24661j, aVar.f24660i);
    }

    private CarouselLayoutManager(Context context, int i, float f, int i2, int i3, float f2, int i4, boolean z) {
        super(context, i2, z);
        m11853k(true);
        m11847u(i4);
        m11849s(i3);
        this.f24649a = i;
        this.f24650b = f;
        this.f24651c = f2;
    }

    /* renamed from: b */
    public int m12120b() {
        return this.f24649a;
    }

    /* renamed from: c */
    public float m12118c() {
        return this.f24650b;
    }

    /* renamed from: ab */
    public float m12121ab() {
        return this.f24651c;
    }

    /* renamed from: a */
    public void m12122a(int i) {
        mo32535a((String) null);
        if (this.f24649a != i) {
            this.f24649a = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m12123a(float f) {
        mo32535a((String) null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f24650b != f) {
            this.f24650b = f;
            m32717y();
        }
    }

    /* renamed from: b */
    public void m12119b(float f) {
        mo32535a((String) null);
        if (this.f24651c != f) {
            this.f24651c = f;
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24792G - this.f24649a;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        float c = m12117c(f + this.f24795J);
        view.setScaleX(c);
        view.setScaleY(c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24651c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo11876b(View view, float f) {
        return view.getScaleX() * 5.0f;
    }

    /* renamed from: c */
    private float m12117c(float f) {
        return (((this.f24650b - 1.0f) * Math.abs(f - ((this.f24798M.mo11811f() - this.f24792G) / 2.0f))) / (this.f24798M.mo11811f() / 2.0f)) + 1.0f;
    }

    /* renamed from: com.leochuan.CarouselLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4345a {

        /* renamed from: a */
        private static final float f24652a = 1.0f;

        /* renamed from: b */
        private static final float f24653b = 0.5f;

        /* renamed from: c */
        private Context f24654c;

        /* renamed from: d */
        private int f24655d;

        /* renamed from: e */
        private int f24656e = 0;

        /* renamed from: f */
        private float f24657f = 0.5f;

        /* renamed from: g */
        private float f24658g = 1.0f;

        /* renamed from: i */
        private boolean f24660i = false;

        /* renamed from: h */
        private int f24659h = -1;

        /* renamed from: j */
        private int f24661j = Integer.MAX_VALUE;

        public C4345a(Context context, int i) {
            this.f24655d = i;
            this.f24654c = context;
        }

        /* renamed from: a */
        public C4345a m12114a(int i) {
            this.f24656e = i;
            return this;
        }

        /* renamed from: a */
        public C4345a m12115a(float f) {
            this.f24657f = f;
            return this;
        }

        /* renamed from: a */
        public C4345a m12112a(boolean z) {
            this.f24660i = z;
            return this;
        }

        /* renamed from: b */
        public C4345a m12111b(float f) {
            this.f24658g = f;
            return this;
        }

        /* renamed from: b */
        public C4345a m12110b(int i) {
            this.f24659h = i;
            return this;
        }

        /* renamed from: c */
        public C4345a m12108c(int i) {
            this.f24661j = i;
            return this;
        }

        /* renamed from: a */
        public CarouselLayoutManager m12116a() {
            return new CarouselLayoutManager(this);
        }
    }
}
