package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
final class TtmlStyle {

    /* renamed from: a */
    public static final int f17376a = -1;

    /* renamed from: b */
    public static final int f17377b = 0;

    /* renamed from: c */
    public static final int f17378c = 1;

    /* renamed from: d */
    public static final int f17379d = 2;

    /* renamed from: e */
    public static final int f17380e = 3;

    /* renamed from: f */
    public static final int f17381f = 1;

    /* renamed from: g */
    public static final int f17382g = 2;

    /* renamed from: h */
    public static final int f17383h = 3;

    /* renamed from: i */
    private static final int f17384i = 0;

    /* renamed from: j */
    private static final int f17385j = 1;

    /* renamed from: k */
    private String f17386k;

    /* renamed from: l */
    private int f17387l;

    /* renamed from: m */
    private boolean f17388m;

    /* renamed from: n */
    private int f17389n;

    /* renamed from: o */
    private boolean f17390o;

    /* renamed from: p */
    private int f17391p = -1;

    /* renamed from: q */
    private int f17392q = -1;

    /* renamed from: r */
    private int f17393r = -1;

    /* renamed from: s */
    private int f17394s = -1;

    /* renamed from: t */
    private int f17395t = -1;

    /* renamed from: u */
    private float f17396u;

    /* renamed from: v */
    private String f17397v;

    /* renamed from: w */
    private TtmlStyle f17398w;

    /* renamed from: x */
    private Layout.Alignment f17399x;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    /* renamed from: a */
    public int m21164a() {
        if (this.f17393r == -1 && this.f17394s == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f17393r == 1 ? 1 : 0;
        if (this.f17394s == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: b */
    public boolean m21156b() {
        return this.f17391p == 1;
    }

    /* renamed from: a */
    public TtmlStyle m21157a(boolean z) {
        Assertions.m20400b(this.f17398w == null);
        this.f17391p = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public boolean m21151c() {
        return this.f17392q == 1;
    }

    /* renamed from: b */
    public TtmlStyle m21152b(boolean z) {
        Assertions.m20400b(this.f17398w == null);
        this.f17392q = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m21149c(boolean z) {
        Assertions.m20400b(this.f17398w == null);
        this.f17393r = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public TtmlStyle m21147d(boolean z) {
        Assertions.m20400b(this.f17398w == null);
        this.f17394s = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public String m21148d() {
        return this.f17386k;
    }

    /* renamed from: a */
    public TtmlStyle m21158a(String str) {
        Assertions.m20400b(this.f17398w == null);
        this.f17386k = str;
        return this;
    }

    /* renamed from: e */
    public int m21146e() {
        if (this.f17388m) {
            return this.f17387l;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: a */
    public TtmlStyle m21162a(int i) {
        Assertions.m20400b(this.f17398w == null);
        this.f17387l = i;
        this.f17388m = true;
        return this;
    }

    /* renamed from: f */
    public boolean m21145f() {
        return this.f17388m;
    }

    /* renamed from: g */
    public int m21144g() {
        if (this.f17390o) {
            return this.f17389n;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: b */
    public TtmlStyle m21155b(int i) {
        this.f17389n = i;
        this.f17390o = true;
        return this;
    }

    /* renamed from: h */
    public boolean m21143h() {
        return this.f17390o;
    }

    /* renamed from: a */
    public TtmlStyle m21160a(TtmlStyle ttmlStyle) {
        return m21159a(ttmlStyle, false);
    }

    /* renamed from: b */
    public TtmlStyle m21154b(TtmlStyle ttmlStyle) {
        return m21159a(ttmlStyle, true);
    }

    /* renamed from: a */
    private TtmlStyle m21159a(TtmlStyle ttmlStyle, boolean z) {
        if (ttmlStyle != null) {
            if (!this.f17388m && ttmlStyle.f17388m) {
                m21162a(ttmlStyle.f17387l);
            }
            if (this.f17393r == -1) {
                this.f17393r = ttmlStyle.f17393r;
            }
            if (this.f17394s == -1) {
                this.f17394s = ttmlStyle.f17394s;
            }
            if (this.f17386k == null) {
                this.f17386k = ttmlStyle.f17386k;
            }
            if (this.f17391p == -1) {
                this.f17391p = ttmlStyle.f17391p;
            }
            if (this.f17392q == -1) {
                this.f17392q = ttmlStyle.f17392q;
            }
            if (this.f17399x == null) {
                this.f17399x = ttmlStyle.f17399x;
            }
            if (this.f17395t == -1) {
                this.f17395t = ttmlStyle.f17395t;
                this.f17396u = ttmlStyle.f17396u;
            }
            if (z && !this.f17390o && ttmlStyle.f17390o) {
                m21155b(ttmlStyle.f17389n);
            }
        }
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m21153b(String str) {
        this.f17397v = str;
        return this;
    }

    /* renamed from: i */
    public String m21142i() {
        return this.f17397v;
    }

    /* renamed from: j */
    public Layout.Alignment m21141j() {
        return this.f17399x;
    }

    /* renamed from: a */
    public TtmlStyle m21161a(Layout.Alignment alignment) {
        this.f17399x = alignment;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m21163a(float f) {
        this.f17396u = f;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m21150c(int i) {
        this.f17395t = i;
        return this;
    }

    /* renamed from: k */
    public int m21140k() {
        return this.f17395t;
    }

    /* renamed from: l */
    public float m21139l() {
        return this.f17396u;
    }
}
