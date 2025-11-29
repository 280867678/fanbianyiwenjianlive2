package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
final class TtmlStyle {

    /* renamed from: a */
    public static final int f19402a = -1;

    /* renamed from: b */
    public static final int f19403b = 0;

    /* renamed from: c */
    public static final int f19404c = 1;

    /* renamed from: d */
    public static final int f19405d = 2;

    /* renamed from: e */
    public static final int f19406e = 3;

    /* renamed from: f */
    public static final int f19407f = 1;

    /* renamed from: g */
    public static final int f19408g = 2;

    /* renamed from: h */
    public static final int f19409h = 3;

    /* renamed from: i */
    private static final int f19410i = 0;

    /* renamed from: j */
    private static final int f19411j = 1;

    /* renamed from: k */
    private String f19412k;

    /* renamed from: l */
    private int f19413l;

    /* renamed from: m */
    private boolean f19414m;

    /* renamed from: n */
    private int f19415n;

    /* renamed from: o */
    private boolean f19416o;

    /* renamed from: p */
    private int f19417p = -1;

    /* renamed from: q */
    private int f19418q = -1;

    /* renamed from: r */
    private int f19419r = -1;

    /* renamed from: s */
    private int f19420s = -1;

    /* renamed from: t */
    private int f19421t = -1;

    /* renamed from: u */
    private float f19422u;

    /* renamed from: v */
    private String f19423v;

    /* renamed from: w */
    private TtmlStyle f19424w;

    /* renamed from: x */
    private Layout.Alignment f19425x;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    /* renamed from: a */
    public int m23749a() {
        if (this.f19419r == -1 && this.f19420s == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f19419r == 1 ? 1 : 0;
        if (this.f19420s == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: b */
    public boolean m23741b() {
        return this.f19417p == 1;
    }

    /* renamed from: a */
    public TtmlStyle m23742a(boolean z) {
        Assertions.m22985b(this.f19424w == null);
        this.f19417p = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public boolean m23736c() {
        return this.f19418q == 1;
    }

    /* renamed from: b */
    public TtmlStyle m23737b(boolean z) {
        Assertions.m22985b(this.f19424w == null);
        this.f19418q = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m23734c(boolean z) {
        Assertions.m22985b(this.f19424w == null);
        this.f19419r = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public TtmlStyle m23732d(boolean z) {
        Assertions.m22985b(this.f19424w == null);
        this.f19420s = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public String m23733d() {
        return this.f19412k;
    }

    /* renamed from: a */
    public TtmlStyle m23743a(String str) {
        Assertions.m22985b(this.f19424w == null);
        this.f19412k = str;
        return this;
    }

    /* renamed from: e */
    public int m23731e() {
        if (this.f19414m) {
            return this.f19413l;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: a */
    public TtmlStyle m23747a(int i) {
        Assertions.m22985b(this.f19424w == null);
        this.f19413l = i;
        this.f19414m = true;
        return this;
    }

    /* renamed from: f */
    public boolean m23730f() {
        return this.f19414m;
    }

    /* renamed from: g */
    public int m23729g() {
        if (this.f19416o) {
            return this.f19415n;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: b */
    public TtmlStyle m23740b(int i) {
        this.f19415n = i;
        this.f19416o = true;
        return this;
    }

    /* renamed from: h */
    public boolean m23728h() {
        return this.f19416o;
    }

    /* renamed from: a */
    public TtmlStyle m23745a(TtmlStyle ttmlStyle) {
        return m23744a(ttmlStyle, false);
    }

    /* renamed from: b */
    public TtmlStyle m23739b(TtmlStyle ttmlStyle) {
        return m23744a(ttmlStyle, true);
    }

    /* renamed from: a */
    private TtmlStyle m23744a(TtmlStyle ttmlStyle, boolean z) {
        if (ttmlStyle != null) {
            if (!this.f19414m && ttmlStyle.f19414m) {
                m23747a(ttmlStyle.f19413l);
            }
            if (this.f19419r == -1) {
                this.f19419r = ttmlStyle.f19419r;
            }
            if (this.f19420s == -1) {
                this.f19420s = ttmlStyle.f19420s;
            }
            if (this.f19412k == null) {
                this.f19412k = ttmlStyle.f19412k;
            }
            if (this.f19417p == -1) {
                this.f19417p = ttmlStyle.f19417p;
            }
            if (this.f19418q == -1) {
                this.f19418q = ttmlStyle.f19418q;
            }
            if (this.f19425x == null) {
                this.f19425x = ttmlStyle.f19425x;
            }
            if (this.f19421t == -1) {
                this.f19421t = ttmlStyle.f19421t;
                this.f19422u = ttmlStyle.f19422u;
            }
            if (z && !this.f19416o && ttmlStyle.f19416o) {
                m23740b(ttmlStyle.f19415n);
            }
        }
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m23738b(String str) {
        this.f19423v = str;
        return this;
    }

    /* renamed from: i */
    public String m23727i() {
        return this.f19423v;
    }

    /* renamed from: j */
    public Layout.Alignment m23726j() {
        return this.f19425x;
    }

    /* renamed from: a */
    public TtmlStyle m23746a(Layout.Alignment alignment) {
        this.f19425x = alignment;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m23748a(float f) {
        this.f19422u = f;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m23735c(int i) {
        this.f19421t = i;
        return this;
    }

    /* renamed from: k */
    public int m23725k() {
        return this.f19421t;
    }

    /* renamed from: l */
    public float m23724l() {
        return this.f19422u;
    }
}
