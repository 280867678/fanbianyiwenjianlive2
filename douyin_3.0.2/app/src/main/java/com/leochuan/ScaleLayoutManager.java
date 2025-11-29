package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class ScaleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f24766a;

    /* renamed from: b */
    private float f24767b;

    /* renamed from: c */
    private float f24768c;

    /* renamed from: d */
    private float f24769d;

    /* renamed from: e */
    private float f24770e;

    public ScaleLayoutManager(Context context, int i) {
        this(new C4352a(context, i));
    }

    public ScaleLayoutManager(Context context, int i, int i2) {
        this(new C4352a(context, i).m11927a(i2));
    }

    public ScaleLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4352a(context, i).m11927a(i2).m11925a(z));
    }

    public ScaleLayoutManager(C4352a aVar) {
        this(aVar.f24782l, aVar.f24775e, aVar.f24777g, aVar.f24779i, aVar.f24780j, aVar.f24776f, aVar.f24778h, aVar.f24783m, aVar.f24784n, aVar.f24781k);
    }

    private ScaleLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, int i3, int i4, boolean z) {
        super(context, i2, z);
        m11847u(i4);
        m11849s(i3);
        this.f24766a = i;
        this.f24767b = f;
        this.f24768c = f4;
        this.f24769d = f2;
        this.f24770e = f3;
    }

    /* renamed from: b */
    public int m11936b() {
        return this.f24766a;
    }

    /* renamed from: c */
    public float m11934c() {
        return this.f24767b;
    }

    /* renamed from: ab */
    public float m11939ab() {
        return this.f24768c;
    }

    /* renamed from: ae */
    public float m11938ae() {
        return this.f24769d;
    }

    /* renamed from: af */
    public float m11937af() {
        return this.f24770e;
    }

    /* renamed from: a */
    public void m11940a(int i) {
        mo32535a((String) null);
        if (this.f24766a != i) {
            this.f24766a = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m11941a(float f) {
        mo32535a((String) null);
        if (this.f24767b != f) {
            this.f24767b = f;
            m32827E();
        }
    }

    /* renamed from: b */
    public void m11935b(float f) {
        mo32535a((String) null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f24769d != f) {
            this.f24769d = f;
            m32717y();
        }
    }

    /* renamed from: c */
    public void m11933c(float f) {
        mo32535a((String) null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f24770e != f) {
            this.f24770e = f;
            m32717y();
        }
    }

    /* renamed from: d */
    public void m11932d(float f) {
        mo32535a((String) null);
        if (this.f24768c != f) {
            this.f24768c = f;
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24766a + this.f24792G;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        float f2 = m11930f(this.f24795J + f);
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setAlpha(m11931e(f));
    }

    /* renamed from: e */
    private float m11931e(float f) {
        float abs = Math.abs(f);
        return abs >= this.f24799N ? this.f24770e : (((this.f24770e - this.f24769d) / this.f24799N) * abs) + this.f24769d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24768c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: f */
    private float m11930f(float f) {
        float abs = Math.abs(f - this.f24795J);
        if (abs - this.f24792G > 0.0f) {
            abs = this.f24792G;
        }
        return 1.0f - ((abs / this.f24792G) * (1.0f - this.f24767b));
    }

    /* renamed from: com.leochuan.ScaleLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4352a {

        /* renamed from: a */
        private static final float f24771a = 0.8f;

        /* renamed from: b */
        private static final float f24772b = 1.0f;

        /* renamed from: c */
        private static float f24773c = 1.0f;

        /* renamed from: d */
        private static float f24774d = 1.0f;

        /* renamed from: e */
        private int f24775e;

        /* renamed from: l */
        private Context f24782l;

        /* renamed from: f */
        private int f24776f = 0;

        /* renamed from: g */
        private float f24777g = f24771a;

        /* renamed from: h */
        private float f24778h = 1.0f;

        /* renamed from: i */
        private float f24779i = f24774d;

        /* renamed from: j */
        private float f24780j = f24773c;

        /* renamed from: k */
        private boolean f24781k = false;

        /* renamed from: n */
        private int f24784n = Integer.MAX_VALUE;

        /* renamed from: m */
        private int f24783m = -1;

        public C4352a(Context context, int i) {
            this.f24775e = i;
            this.f24782l = context;
        }

        /* renamed from: a */
        public C4352a m11927a(int i) {
            this.f24776f = i;
            return this;
        }

        /* renamed from: a */
        public C4352a m11928a(float f) {
            this.f24777g = f;
            return this;
        }

        /* renamed from: a */
        public C4352a m11925a(boolean z) {
            this.f24781k = z;
            return this;
        }

        /* renamed from: b */
        public C4352a m11924b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f24779i = f;
            return this;
        }

        /* renamed from: c */
        public C4352a m11921c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f24780j = f;
            return this;
        }

        /* renamed from: d */
        public C4352a m11918d(float f) {
            this.f24778h = f;
            return this;
        }

        /* renamed from: b */
        public C4352a m11923b(int i) {
            this.f24783m = i;
            return this;
        }

        /* renamed from: c */
        public C4352a m11920c(int i) {
            this.f24784n = i;
            return this;
        }

        /* renamed from: a */
        public ScaleLayoutManager m11929a() {
            return new ScaleLayoutManager(this);
        }
    }
}
