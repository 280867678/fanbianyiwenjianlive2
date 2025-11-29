package com.jaren.lib.view;

import android.graphics.Path;
import android.graphics.PointF;

/* renamed from: com.jaren.lib.view.b */
/* loaded from: classes2.dex */
public final class HeartShapePathController {

    /* renamed from: a */
    public static final float f26763a = 0.92f;

    /* renamed from: b */
    public static final float f26764b = 1.0f;

    /* renamed from: c */
    public static final float f26765c = 0.7f;

    /* renamed from: d */
    public static final float f26766d = 0.5f;

    /* renamed from: e */
    private static final float f26767e = 0.55191505f;

    /* renamed from: f */
    private final float f26768f;

    /* renamed from: g */
    private final float f26769g;

    /* renamed from: h */
    private final float f26770h;

    /* renamed from: i */
    private final float f26771i;

    /* renamed from: j */
    private PointF f26772j;

    /* renamed from: k */
    private PointF f26773k;

    /* renamed from: l */
    private PointF f26774l;

    /* renamed from: m */
    private PointF f26775m;

    /* renamed from: n */
    private PointF f26776n;

    /* renamed from: o */
    private PointF f26777o;

    /* renamed from: p */
    private PointF f26778p;

    /* renamed from: q */
    private PointF f26779q;

    /* renamed from: r */
    private PointF f26780r;

    /* renamed from: s */
    private PointF f26781s;

    /* renamed from: t */
    private PointF f26782t;

    /* renamed from: u */
    private PointF f26783u;

    public HeartShapePathController(float f, float f2, float f3, float f4) {
        this.f26768f = f;
        this.f26769g = f2;
        this.f26770h = f3;
        this.f26771i = f4;
    }

    /* renamed from: b */
    private void m14584b(int i) {
        float f = i;
        float f2 = f26767e * f;
        float f3 = -f2;
        float f4 = -i;
        this.f26772j = new PointF(f3, f4);
        this.f26773k = new PointF(0.0f, this.f26771i * f4);
        this.f26774l = new PointF(f2, f4);
        this.f26775m = new PointF(f, f3);
        this.f26776n = new PointF(this.f26769g * f, 0.0f);
        this.f26777o = new PointF(this.f26768f * f, f2);
        this.f26778p = new PointF(f3, this.f26770h * f);
        this.f26779q = new PointF(0.0f, f);
        this.f26780r = new PointF(f2, f * this.f26770h);
        this.f26781s = new PointF(f4, f3);
        this.f26782t = new PointF(this.f26769g * f4, 0.0f);
        this.f26783u = new PointF(f4 * this.f26768f, f2);
    }

    /* renamed from: a */
    public Path m14585a(int i) {
        m14584b(i);
        Path path = new Path();
        path.moveTo(this.f26773k.x, this.f26773k.y);
        path.cubicTo(this.f26774l.x, this.f26774l.y, this.f26775m.x, this.f26775m.y, this.f26776n.x, this.f26776n.y);
        path.cubicTo(this.f26777o.x, this.f26777o.y, this.f26780r.x, this.f26780r.y, this.f26779q.x, this.f26779q.y);
        path.cubicTo(this.f26778p.x, this.f26778p.y, this.f26783u.x, this.f26783u.y, this.f26782t.x, this.f26782t.y);
        path.cubicTo(this.f26781s.x, this.f26781s.y, this.f26772j.x, this.f26772j.y, this.f26773k.x, this.f26773k.y);
        return path;
    }
}
