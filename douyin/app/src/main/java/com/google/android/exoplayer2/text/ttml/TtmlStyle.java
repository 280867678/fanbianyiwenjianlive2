package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import com.google.android.exoplayer2.util.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
final class TtmlStyle {
    public static final int o = -1;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 3;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 3;
    private static final int w = 0;
    private static final int x = 1;

    /* renamed from: a  reason: collision with root package name */
    private String f5399a;

    /* renamed from: b  reason: collision with root package name */
    private int f5400b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5401c;

    /* renamed from: d  reason: collision with root package name */
    private int f5402d;
    private boolean e;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private float k;
    private String l;
    private TtmlStyle m;
    private Layout.Alignment n;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    public TtmlStyle a(boolean z) {
        a.b(this.m == null);
        this.h = z ? 1 : 0;
        return this;
    }

    public TtmlStyle b(boolean z) {
        a.b(this.m == null);
        this.i = z ? 1 : 0;
        return this;
    }

    public TtmlStyle c(boolean z) {
        a.b(this.m == null);
        this.f = z ? 1 : 0;
        return this;
    }

    public TtmlStyle d(boolean z) {
        a.b(this.m == null);
        this.g = z ? 1 : 0;
        return this;
    }

    public int e() {
        return this.j;
    }

    public String f() {
        return this.l;
    }

    public int g() {
        if (this.h == -1 && this.i == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.h == 1 ? 1 : 0;
        if (this.i == 1) {
            i = 2;
        }
        return i2 | i;
    }

    public Layout.Alignment h() {
        return this.n;
    }

    public boolean i() {
        return this.e;
    }

    public boolean j() {
        return this.f5401c;
    }

    public boolean k() {
        return this.f == 1;
    }

    public boolean l() {
        return this.g == 1;
    }

    public TtmlStyle a(String str) {
        a.b(this.m == null);
        this.f5399a = str;
        return this;
    }

    public int b() {
        if (this.f5401c) {
            return this.f5400b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String c() {
        return this.f5399a;
    }

    public float d() {
        return this.k;
    }

    public TtmlStyle c(int i) {
        this.j = i;
        return this;
    }

    public int a() {
        if (this.e) {
            return this.f5402d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public TtmlStyle b(int i) {
        a.b(this.m == null);
        this.f5400b = i;
        this.f5401c = true;
        return this;
    }

    public TtmlStyle a(int i) {
        this.f5402d = i;
        this.e = true;
        return this;
    }

    public TtmlStyle b(TtmlStyle ttmlStyle) {
        return a(ttmlStyle, false);
    }

    public TtmlStyle a(TtmlStyle ttmlStyle) {
        return a(ttmlStyle, true);
    }

    public TtmlStyle b(String str) {
        this.l = str;
        return this;
    }

    private TtmlStyle a(TtmlStyle ttmlStyle, boolean z) {
        if (ttmlStyle != null) {
            if (!this.f5401c && ttmlStyle.f5401c) {
                b(ttmlStyle.f5400b);
            }
            if (this.h == -1) {
                this.h = ttmlStyle.h;
            }
            if (this.i == -1) {
                this.i = ttmlStyle.i;
            }
            if (this.f5399a == null) {
                this.f5399a = ttmlStyle.f5399a;
            }
            if (this.f == -1) {
                this.f = ttmlStyle.f;
            }
            if (this.g == -1) {
                this.g = ttmlStyle.g;
            }
            if (this.n == null) {
                this.n = ttmlStyle.n;
            }
            if (this.j == -1) {
                this.j = ttmlStyle.j;
                this.k = ttmlStyle.k;
            }
            if (z && !this.e && ttmlStyle.e) {
                a(ttmlStyle.f5402d);
            }
        }
        return this;
    }

    public TtmlStyle a(Layout.Alignment alignment) {
        this.n = alignment;
        return this;
    }

    public TtmlStyle a(float f) {
        this.k = f;
        return this;
    }
}
