package tencent.p547qr;

import android.graphics.PointF;

/* renamed from: tencent.qr.a */
/* loaded from: classes.dex */
public class PtrIndicator {

    /* renamed from: c */
    public float f18417c;

    /* renamed from: d */
    public float f18418d;

    /* renamed from: g */
    public int f18421g;

    /* renamed from: a */
    public int f18415a = 0;

    /* renamed from: b */
    public PointF f18416b = new PointF();

    /* renamed from: e */
    public int f18419e = 0;

    /* renamed from: f */
    public int f18420f = 0;

    /* renamed from: h */
    public int f18422h = 0;

    /* renamed from: i */
    public float f18423i = 1.2f;

    /* renamed from: j */
    public float f18424j = 1.7f;

    /* renamed from: k */
    public boolean f18425k = false;

    /* renamed from: l */
    public int f18426l = -1;

    /* renamed from: m */
    public int f18427m = 0;

    /* renamed from: a */
    public float m4475a() {
        int i = this.f18421g;
        if (i == 0) {
            return 0.0f;
        }
        return (this.f18419e * 1.0f) / i;
    }

    /* renamed from: b */
    public int m4474b() {
        int i = this.f18426l;
        return i >= 0 ? i : this.f18421g;
    }

    /* renamed from: c */
    public boolean m4473c() {
        return this.f18419e > 0;
    }

    /* renamed from: d */
    public boolean m4472d() {
        return this.f18419e == 0;
    }
}
