package b.b.a.a.x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public d f2357a;

    /* renamed from: b  reason: collision with root package name */
    public d f2358b;

    /* renamed from: c  reason: collision with root package name */
    public d f2359c;

    /* renamed from: d  reason: collision with root package name */
    public d f2360d;

    /* renamed from: e  reason: collision with root package name */
    public c f2361e;

    /* renamed from: f  reason: collision with root package name */
    public c f2362f;

    /* renamed from: g  reason: collision with root package name */
    public c f2363g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    public j() {
        this.f2357a = new i();
        this.f2358b = new i();
        this.f2359c = new i();
        this.f2360d = new i();
        this.f2361e = new b.b.a.a.x.a(0.0f);
        this.f2362f = new b.b.a.a.x.a(0.0f);
        this.f2363g = new b.b.a.a.x.a(0.0f);
        this.h = new b.b.a.a.x.a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public static b a(Context context, int i, int i2, c cVar) {
        if (i2 != 0) {
            context = new ContextThemeWrapper(context, i);
            i = i2;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, b.b.a.a.b.w);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            c c2 = c(obtainStyledAttributes, 5, cVar);
            c c3 = c(obtainStyledAttributes, 8, c2);
            c c4 = c(obtainStyledAttributes, 9, c2);
            c c5 = c(obtainStyledAttributes, 7, c2);
            c c6 = c(obtainStyledAttributes, 6, c2);
            b bVar = new b();
            d n = b.b.a.a.a.n(i4);
            bVar.f2364a = n;
            b.b(n);
            bVar.f2368e = c3;
            d n2 = b.b.a.a.a.n(i5);
            bVar.f2365b = n2;
            b.b(n2);
            bVar.f2369f = c4;
            d n3 = b.b.a.a.a.n(i6);
            bVar.f2366c = n3;
            b.b(n3);
            bVar.f2370g = c5;
            d n4 = b.b.a.a.a.n(i7);
            bVar.f2367d = n4;
            b.b(n4);
            bVar.h = c6;
            return bVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b b(Context context, AttributeSet attributeSet, int i, int i2) {
        b.b.a.a.x.a aVar = new b.b.a.a.x.a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b.a.a.b.q, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return cVar;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new b.b.a.a.x.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new h(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float a2 = this.f2361e.a(rectF);
        return z && ((this.f2362f.a(rectF) > a2 ? 1 : (this.f2362f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.h.a(rectF) > a2 ? 1 : (this.h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.f2363g.a(rectF) > a2 ? 1 : (this.f2363g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.f2358b instanceof i) && (this.f2357a instanceof i) && (this.f2359c instanceof i) && (this.f2360d instanceof i));
    }

    public j e(float f2) {
        b bVar = new b(this);
        bVar.f2368e = new b.b.a.a.x.a(f2);
        bVar.f2369f = new b.b.a.a.x.a(f2);
        bVar.f2370g = new b.b.a.a.x.a(f2);
        bVar.h = new b.b.a.a.x.a(f2);
        return bVar.a();
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public d f2364a;

        /* renamed from: b  reason: collision with root package name */
        public d f2365b;

        /* renamed from: c  reason: collision with root package name */
        public d f2366c;

        /* renamed from: d  reason: collision with root package name */
        public d f2367d;

        /* renamed from: e  reason: collision with root package name */
        public c f2368e;

        /* renamed from: f  reason: collision with root package name */
        public c f2369f;

        /* renamed from: g  reason: collision with root package name */
        public c f2370g;
        public c h;
        public f i;
        public f j;
        public f k;
        public f l;

        public b() {
            this.f2364a = new i();
            this.f2365b = new i();
            this.f2366c = new i();
            this.f2367d = new i();
            this.f2368e = new b.b.a.a.x.a(0.0f);
            this.f2369f = new b.b.a.a.x.a(0.0f);
            this.f2370g = new b.b.a.a.x.a(0.0f);
            this.h = new b.b.a.a.x.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
        }

        public static float b(d dVar) {
            Object obj;
            if (dVar instanceof i) {
                obj = (i) dVar;
            } else if (!(dVar instanceof e)) {
                return -1.0f;
            } else {
                obj = (e) dVar;
            }
            obj.getClass();
            return -1.0f;
        }

        public j a() {
            return new j(this, null);
        }

        public b c(float f2) {
            this.h = new b.b.a.a.x.a(f2);
            return this;
        }

        public b d(float f2) {
            this.f2370g = new b.b.a.a.x.a(f2);
            return this;
        }

        public b e(float f2) {
            this.f2368e = new b.b.a.a.x.a(f2);
            return this;
        }

        public b f(float f2) {
            this.f2369f = new b.b.a.a.x.a(f2);
            return this;
        }

        public b(j jVar) {
            this.f2364a = new i();
            this.f2365b = new i();
            this.f2366c = new i();
            this.f2367d = new i();
            this.f2368e = new b.b.a.a.x.a(0.0f);
            this.f2369f = new b.b.a.a.x.a(0.0f);
            this.f2370g = new b.b.a.a.x.a(0.0f);
            this.h = new b.b.a.a.x.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
            this.f2364a = jVar.f2357a;
            this.f2365b = jVar.f2358b;
            this.f2366c = jVar.f2359c;
            this.f2367d = jVar.f2360d;
            this.f2368e = jVar.f2361e;
            this.f2369f = jVar.f2362f;
            this.f2370g = jVar.f2363g;
            this.h = jVar.h;
            this.i = jVar.i;
            this.j = jVar.j;
            this.k = jVar.k;
            this.l = jVar.l;
        }
    }

    public j(b bVar, a aVar) {
        this.f2357a = bVar.f2364a;
        this.f2358b = bVar.f2365b;
        this.f2359c = bVar.f2366c;
        this.f2360d = bVar.f2367d;
        this.f2361e = bVar.f2368e;
        this.f2362f = bVar.f2369f;
        this.f2363g = bVar.f2370g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }
}
