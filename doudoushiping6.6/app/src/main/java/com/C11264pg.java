package com;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: ۖۢۖۖۢۖۢۖۖۢۖۢۖۢۖۢۖۖۖۖۖۢۢۢۖۢۖۖۖۖ */
/* renamed from: com.pg */
/* loaded from: classes6.dex */
public class C11264pg {

    /* renamed from: i */
    public int[] f38531i;

    /* renamed from: j */
    public int f38532j;

    /* renamed from: k */
    public float f38533k;

    /* renamed from: l */
    public float f38534l;

    /* renamed from: m */
    public float f38535m;

    /* renamed from: n */
    public boolean f38536n;

    /* renamed from: o */
    public Path f38537o;

    /* renamed from: q */
    public float f38539q;

    /* renamed from: r */
    public int f38540r;

    /* renamed from: s */
    public int f38541s;

    /* renamed from: u */
    public int f38543u;

    /* renamed from: a */
    public final RectF f38523a = new RectF();

    /* renamed from: b */
    public final Paint f38524b = new Paint();

    /* renamed from: c */
    public final Paint f38525c = new Paint();

    /* renamed from: d */
    public final Paint f38526d = new Paint();

    /* renamed from: e */
    public float f38527e = 0.0f;

    /* renamed from: f */
    public float f38528f = 0.0f;

    /* renamed from: g */
    public float f38529g = 0.0f;

    /* renamed from: h */
    public float f38530h = 5.0f;

    /* renamed from: p */
    public float f38538p = 1.0f;

    /* renamed from: t */
    public int f38542t = 255;

    public C11264pg() {
        this.f38524b.setStrokeCap(Paint.Cap.SQUARE);
        this.f38524b.setAntiAlias(true);
        this.f38524b.setStyle(Paint.Style.STROKE);
        this.f38525c.setStyle(Paint.Style.FILL);
        this.f38525c.setAntiAlias(true);
        this.f38526d.setColor(0);
    }

    /* renamed from: a */
    public void m34081a(int i) {
        this.f38532j = i;
        this.f38543u = this.f38531i[i];
    }

    /* renamed from: a */
    public void m34080a(boolean z) {
        if (this.f38536n != z) {
            this.f38536n = z;
        }
    }
}
