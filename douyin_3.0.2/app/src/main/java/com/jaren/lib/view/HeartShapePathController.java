package com.jaren.lib.view;

import android.graphics.Path;
import android.graphics.PointF;

/* renamed from: com.jaren.lib.view.b */
/* loaded from: classes.dex */
public final class HeartShapePathController {

    /* renamed from: a */
    public static final float f24579a = 0.92f;

    /* renamed from: b */
    public static final float f24580b = 1.0f;

    /* renamed from: c */
    public static final float f24581c = 0.7f;

    /* renamed from: d */
    public static final float f24582d = 0.5f;

    /* renamed from: e */
    private static final float f24583e = 0.55191505f;

    /* renamed from: f */
    private final float f24584f;

    /* renamed from: g */
    private final float f24585g;

    /* renamed from: h */
    private final float f24586h;

    /* renamed from: i */
    private final float f24587i;

    /* renamed from: j */
    private PointF f24588j;

    /* renamed from: k */
    private PointF f24589k;

    /* renamed from: l */
    private PointF f24590l;

    /* renamed from: m */
    private PointF f24591m;

    /* renamed from: n */
    private PointF f24592n;

    /* renamed from: o */
    private PointF f24593o;

    /* renamed from: p */
    private PointF f24594p;

    /* renamed from: q */
    private PointF f24595q;

    /* renamed from: r */
    private PointF f24596r;

    /* renamed from: s */
    private PointF f24597s;

    /* renamed from: t */
    private PointF f24598t;

    /* renamed from: u */
    private PointF f24599u;

    public HeartShapePathController(float f, float f2, float f3, float f4) {
        this.f24584f = f;
        this.f24585g = f2;
        this.f24586h = f3;
        this.f24587i = f4;
    }

    /* renamed from: b */
    private void m12208b(int i) {
        float f = i;
        float f2 = f24583e * f;
        float f3 = -f2;
        float f4 = -i;
        this.f24588j = new PointF(f3, f4);
        this.f24589k = new PointF(0.0f, this.f24587i * f4);
        this.f24590l = new PointF(f2, f4);
        this.f24591m = new PointF(f, f3);
        this.f24592n = new PointF(this.f24585g * f, 0.0f);
        this.f24593o = new PointF(this.f24584f * f, f2);
        this.f24594p = new PointF(f3, this.f24586h * f);
        this.f24595q = new PointF(0.0f, f);
        this.f24596r = new PointF(f2, f * this.f24586h);
        this.f24597s = new PointF(f4, f3);
        this.f24598t = new PointF(this.f24585g * f4, 0.0f);
        this.f24599u = new PointF(f4 * this.f24584f, f2);
    }

    /* renamed from: a */
    public Path m12209a(int i) {
        m12208b(i);
        Path path = new Path();
        path.moveTo(this.f24589k.x, this.f24589k.y);
        path.cubicTo(this.f24590l.x, this.f24590l.y, this.f24591m.x, this.f24591m.y, this.f24592n.x, this.f24592n.y);
        path.cubicTo(this.f24593o.x, this.f24593o.y, this.f24596r.x, this.f24596r.y, this.f24595q.x, this.f24595q.y);
        path.cubicTo(this.f24594p.x, this.f24594p.y, this.f24599u.x, this.f24599u.y, this.f24598t.x, this.f24598t.y);
        path.cubicTo(this.f24597s.x, this.f24597s.y, this.f24588j.x, this.f24588j.y, this.f24589k.x, this.f24589k.y);
        return path;
    }
}
