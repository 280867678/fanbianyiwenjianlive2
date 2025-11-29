package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.robinhood.ticker.TickerCharacterList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.robinhood.ticker.d */
/* loaded from: classes.dex */
public class TickerColumn {

    /* renamed from: a */
    private final TickerCharacterList[] f17531a;

    /* renamed from: b */
    private final TickerDrawMetrics f17532b;

    /* renamed from: c */
    private char f17533c = 0;

    /* renamed from: d */
    private char f17534d = 0;

    /* renamed from: e */
    private char[] f17535e;

    /* renamed from: f */
    private int f17536f;

    /* renamed from: g */
    private int f17537g;

    /* renamed from: h */
    private int f17538h;

    /* renamed from: i */
    private float f17539i;

    /* renamed from: j */
    private float f17540j;

    /* renamed from: k */
    private float f17541k;

    /* renamed from: l */
    private float f17542l;

    /* renamed from: m */
    private float f17543m;

    /* renamed from: n */
    private float f17544n;

    /* renamed from: o */
    private float f17545o;

    /* renamed from: p */
    private float f17546p;

    /* renamed from: q */
    private int f17547q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TickerColumn(TickerCharacterList[] cVarArr, TickerDrawMetrics fVar) {
        this.f17531a = cVarArr;
        this.f17532b = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6606a(char c) {
        this.f17534d = c;
        this.f17541k = this.f17542l;
        this.f17543m = this.f17532b.m6587a(c);
        this.f17544n = Math.max(this.f17541k, this.f17543m);
        m6599e();
        int i = 1;
        if (!(this.f17537g >= this.f17536f)) {
            i = -1;
        }
        this.f17547q = i;
        this.f17546p = this.f17545o;
        this.f17545o = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public char m6607a() {
        return this.f17533c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m6602b() {
        m6598f();
        return this.f17542l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m6601c() {
        m6598f();
        return this.f17544n;
    }

    /* renamed from: e */
    private void m6599e() {
        this.f17535e = null;
        int i = 0;
        while (true) {
            TickerCharacterList[] cVarArr = this.f17531a;
            if (i >= cVarArr.length) {
                break;
            }
            TickerCharacterList.C3768a a = cVarArr[i].m6609a(this.f17533c, this.f17534d, this.f17532b.m6583d());
            if (a != null) {
                this.f17535e = this.f17531a[i].m6608b();
                this.f17536f = a.f17528a;
                this.f17537g = a.f17529b;
            }
            i++;
        }
        if (this.f17535e == null) {
            char c = this.f17533c;
            char c2 = this.f17534d;
            if (c == c2) {
                this.f17535e = new char[]{c};
                this.f17537g = 0;
                this.f17536f = 0;
                return;
            }
            this.f17535e = new char[]{c, c2};
            this.f17536f = 0;
            this.f17537g = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m6600d() {
        m6598f();
        this.f17544n = this.f17542l;
    }

    /* renamed from: f */
    private void m6598f() {
        float a = this.f17532b.m6587a(this.f17534d);
        float f = this.f17542l;
        float f2 = this.f17543m;
        if (f == f2 && f2 != a) {
            this.f17543m = a;
            this.f17542l = a;
            this.f17544n = a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6605a(float f) {
        if (f == 1.0f) {
            this.f17533c = this.f17534d;
            this.f17545o = 0.0f;
            this.f17546p = 0.0f;
        }
        float b = this.f17532b.m6585b();
        float abs = ((Math.abs(this.f17537g - this.f17536f) * b) * f) / b;
        int i = (int) abs;
        float f2 = this.f17546p * (1.0f - f);
        int i2 = this.f17547q;
        this.f17539i = ((abs - i) * b * i2) + f2;
        this.f17538h = this.f17536f + (i * i2);
        this.f17540j = b;
        float f3 = this.f17541k;
        this.f17542l = f3 + ((this.f17543m - f3) * f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6604a(Canvas canvas, Paint paint) {
        if (m6603a(canvas, paint, this.f17535e, this.f17538h, this.f17539i)) {
            int i = this.f17538h;
            if (i >= 0) {
                this.f17533c = this.f17535e[i];
            }
            this.f17545o = this.f17539i;
        }
        m6603a(canvas, paint, this.f17535e, this.f17538h + 1, this.f17539i - this.f17540j);
        m6603a(canvas, paint, this.f17535e, this.f17538h - 1, this.f17539i + this.f17540j);
    }

    /* renamed from: a */
    private boolean m6603a(Canvas canvas, Paint paint, char[] cArr, int i, float f) {
        if (i < 0 || i >= cArr.length) {
            return false;
        }
        canvas.drawText(cArr, i, 1, 0.0f, f, paint);
        return true;
    }
}
