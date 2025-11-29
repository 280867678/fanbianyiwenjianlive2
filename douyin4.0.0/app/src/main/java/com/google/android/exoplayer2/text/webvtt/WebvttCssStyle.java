package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WebvttCssStyle {

    /* renamed from: a */
    public static final int f19509a = -1;

    /* renamed from: b */
    public static final int f19510b = 0;

    /* renamed from: c */
    public static final int f19511c = 1;

    /* renamed from: d */
    public static final int f19512d = 2;

    /* renamed from: e */
    public static final int f19513e = 3;

    /* renamed from: f */
    public static final int f19514f = 1;

    /* renamed from: g */
    public static final int f19515g = 2;

    /* renamed from: h */
    public static final int f19516h = 3;

    /* renamed from: i */
    private static final int f19517i = 0;

    /* renamed from: j */
    private static final int f19518j = 1;

    /* renamed from: k */
    private String f19519k;

    /* renamed from: l */
    private String f19520l;

    /* renamed from: m */
    private List<String> f19521m;

    /* renamed from: n */
    private String f19522n;

    /* renamed from: o */
    private String f19523o;

    /* renamed from: p */
    private int f19524p;

    /* renamed from: q */
    private boolean f19525q;

    /* renamed from: r */
    private int f19526r;

    /* renamed from: s */
    private boolean f19527s;

    /* renamed from: t */
    private int f19528t;

    /* renamed from: u */
    private int f19529u;

    /* renamed from: v */
    private int f19530v;

    /* renamed from: w */
    private int f19531w;

    /* renamed from: x */
    private int f19532x;

    /* renamed from: y */
    private float f19533y;

    /* renamed from: z */
    private Layout.Alignment f19534z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    public WebvttCssStyle() {
        m23690a();
    }

    /* renamed from: a */
    public void m23690a() {
        this.f19519k = "";
        this.f19520l = "";
        this.f19521m = Collections.emptyList();
        this.f19522n = "";
        this.f19523o = null;
        this.f19525q = false;
        this.f19527s = false;
        this.f19528t = -1;
        this.f19529u = -1;
        this.f19530v = -1;
        this.f19531w = -1;
        this.f19532x = -1;
        this.f19534z = null;
    }

    /* renamed from: a */
    public void m23684a(String str) {
        this.f19519k = str;
    }

    /* renamed from: b */
    public void m23677b(String str) {
        this.f19520l = str;
    }

    /* renamed from: a */
    public void m23680a(String[] strArr) {
        this.f19521m = Arrays.asList(strArr);
    }

    /* renamed from: c */
    public void m23674c(String str) {
        this.f19522n = str;
    }

    /* renamed from: a */
    public int m23683a(String str, String str2, String[] strArr, String str3) {
        if (this.f19519k.isEmpty() && this.f19520l.isEmpty() && this.f19521m.isEmpty() && this.f19522n.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a = m23687a(m23687a(m23687a(0, this.f19519k, str, 1073741824), this.f19520l, str2, 2), this.f19522n, str3, 4);
        if (a == -1 || !Arrays.asList(strArr).containsAll(this.f19521m)) {
            return 0;
        }
        return a + (this.f19521m.size() * 4);
    }

    /* renamed from: b */
    public int m23679b() {
        if (this.f19530v == -1 && this.f19531w == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f19530v == 1 ? 1 : 0;
        if (this.f19531w == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: c */
    public boolean m23675c() {
        return this.f19528t == 1;
    }

    /* renamed from: a */
    public WebvttCssStyle m23681a(boolean z) {
        this.f19528t = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public boolean m23672d() {
        return this.f19529u == 1;
    }

    /* renamed from: b */
    public WebvttCssStyle m23676b(boolean z) {
        this.f19529u = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public WebvttCssStyle m23673c(boolean z) {
        this.f19530v = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public WebvttCssStyle m23670d(boolean z) {
        this.f19531w = z ? 1 : 0;
        return this;
    }

    /* renamed from: e */
    public String m23669e() {
        return this.f19523o;
    }

    /* renamed from: d */
    public WebvttCssStyle m23671d(String str) {
        this.f19523o = C2855ab.m22914d(str);
        return this;
    }

    /* renamed from: f */
    public int m23668f() {
        if (this.f19525q) {
            return this.f19524p;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: a */
    public WebvttCssStyle m23688a(int i) {
        this.f19524p = i;
        this.f19525q = true;
        return this;
    }

    /* renamed from: g */
    public boolean m23667g() {
        return this.f19525q;
    }

    /* renamed from: h */
    public int m23666h() {
        if (this.f19527s) {
            return this.f19526r;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public WebvttCssStyle m23678b(int i) {
        this.f19526r = i;
        this.f19527s = true;
        return this;
    }

    /* renamed from: i */
    public boolean m23665i() {
        return this.f19527s;
    }

    /* renamed from: j */
    public Layout.Alignment m23664j() {
        return this.f19534z;
    }

    /* renamed from: a */
    public WebvttCssStyle m23686a(Layout.Alignment alignment) {
        this.f19534z = alignment;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m23689a(float f) {
        this.f19533y = f;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m23682a(short s) {
        this.f19532x = s;
        return this;
    }

    /* renamed from: k */
    public int m23663k() {
        return this.f19532x;
    }

    /* renamed from: l */
    public float m23662l() {
        return this.f19533y;
    }

    /* renamed from: a */
    public void m23685a(WebvttCssStyle webvttCssStyle) {
        if (webvttCssStyle.f19525q) {
            m23688a(webvttCssStyle.f19524p);
        }
        int i = webvttCssStyle.f19530v;
        if (i != -1) {
            this.f19530v = i;
        }
        int i2 = webvttCssStyle.f19531w;
        if (i2 != -1) {
            this.f19531w = i2;
        }
        String str = webvttCssStyle.f19523o;
        if (str != null) {
            this.f19523o = str;
        }
        if (this.f19528t == -1) {
            this.f19528t = webvttCssStyle.f19528t;
        }
        if (this.f19529u == -1) {
            this.f19529u = webvttCssStyle.f19529u;
        }
        if (this.f19534z == null) {
            this.f19534z = webvttCssStyle.f19534z;
        }
        if (this.f19532x == -1) {
            this.f19532x = webvttCssStyle.f19532x;
            this.f19533y = webvttCssStyle.f19533y;
        }
        if (webvttCssStyle.f19527s) {
            m23678b(webvttCssStyle.f19526r);
        }
    }

    /* renamed from: a */
    private static int m23687a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
