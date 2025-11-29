package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WebvttCssStyle {

    /* renamed from: a */
    public static final int f17483a = -1;

    /* renamed from: b */
    public static final int f17484b = 0;

    /* renamed from: c */
    public static final int f17485c = 1;

    /* renamed from: d */
    public static final int f17486d = 2;

    /* renamed from: e */
    public static final int f17487e = 3;

    /* renamed from: f */
    public static final int f17488f = 1;

    /* renamed from: g */
    public static final int f17489g = 2;

    /* renamed from: h */
    public static final int f17490h = 3;

    /* renamed from: i */
    private static final int f17491i = 0;

    /* renamed from: j */
    private static final int f17492j = 1;

    /* renamed from: k */
    private String f17493k;

    /* renamed from: l */
    private String f17494l;

    /* renamed from: m */
    private List<String> f17495m;

    /* renamed from: n */
    private String f17496n;

    /* renamed from: o */
    private String f17497o;

    /* renamed from: p */
    private int f17498p;

    /* renamed from: q */
    private boolean f17499q;

    /* renamed from: r */
    private int f17500r;

    /* renamed from: s */
    private boolean f17501s;

    /* renamed from: t */
    private int f17502t;

    /* renamed from: u */
    private int f17503u;

    /* renamed from: v */
    private int f17504v;

    /* renamed from: w */
    private int f17505w;

    /* renamed from: x */
    private int f17506x;

    /* renamed from: y */
    private float f17507y;

    /* renamed from: z */
    private Layout.Alignment f17508z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    public WebvttCssStyle() {
        m21105a();
    }

    /* renamed from: a */
    public void m21105a() {
        this.f17493k = "";
        this.f17494l = "";
        this.f17495m = Collections.emptyList();
        this.f17496n = "";
        this.f17497o = null;
        this.f17499q = false;
        this.f17501s = false;
        this.f17502t = -1;
        this.f17503u = -1;
        this.f17504v = -1;
        this.f17505w = -1;
        this.f17506x = -1;
        this.f17508z = null;
    }

    /* renamed from: a */
    public void m21099a(String str) {
        this.f17493k = str;
    }

    /* renamed from: b */
    public void m21092b(String str) {
        this.f17494l = str;
    }

    /* renamed from: a */
    public void m21095a(String[] strArr) {
        this.f17495m = Arrays.asList(strArr);
    }

    /* renamed from: c */
    public void m21089c(String str) {
        this.f17496n = str;
    }

    /* renamed from: a */
    public int m21098a(String str, String str2, String[] strArr, String str3) {
        if (this.f17493k.isEmpty() && this.f17494l.isEmpty() && this.f17495m.isEmpty() && this.f17496n.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a = m21102a(m21102a(m21102a(0, this.f17493k, str, 1073741824), this.f17494l, str2, 2), this.f17496n, str3, 4);
        if (a == -1 || !Arrays.asList(strArr).containsAll(this.f17495m)) {
            return 0;
        }
        return a + (this.f17495m.size() * 4);
    }

    /* renamed from: b */
    public int m21094b() {
        if (this.f17504v == -1 && this.f17505w == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f17504v == 1 ? 1 : 0;
        if (this.f17505w == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: c */
    public boolean m21090c() {
        return this.f17502t == 1;
    }

    /* renamed from: a */
    public WebvttCssStyle m21096a(boolean z) {
        this.f17502t = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public boolean m21087d() {
        return this.f17503u == 1;
    }

    /* renamed from: b */
    public WebvttCssStyle m21091b(boolean z) {
        this.f17503u = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public WebvttCssStyle m21088c(boolean z) {
        this.f17504v = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public WebvttCssStyle m21085d(boolean z) {
        this.f17505w = z ? 1 : 0;
        return this;
    }

    /* renamed from: e */
    public String m21084e() {
        return this.f17497o;
    }

    /* renamed from: d */
    public WebvttCssStyle m21086d(String str) {
        this.f17497o = C2493ab.m20329d(str);
        return this;
    }

    /* renamed from: f */
    public int m21083f() {
        if (this.f17499q) {
            return this.f17498p;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: a */
    public WebvttCssStyle m21103a(int i) {
        this.f17498p = i;
        this.f17499q = true;
        return this;
    }

    /* renamed from: g */
    public boolean m21082g() {
        return this.f17499q;
    }

    /* renamed from: h */
    public int m21081h() {
        if (this.f17501s) {
            return this.f17500r;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public WebvttCssStyle m21093b(int i) {
        this.f17500r = i;
        this.f17501s = true;
        return this;
    }

    /* renamed from: i */
    public boolean m21080i() {
        return this.f17501s;
    }

    /* renamed from: j */
    public Layout.Alignment m21079j() {
        return this.f17508z;
    }

    /* renamed from: a */
    public WebvttCssStyle m21101a(Layout.Alignment alignment) {
        this.f17508z = alignment;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m21104a(float f) {
        this.f17507y = f;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m21097a(short s) {
        this.f17506x = s;
        return this;
    }

    /* renamed from: k */
    public int m21078k() {
        return this.f17506x;
    }

    /* renamed from: l */
    public float m21077l() {
        return this.f17507y;
    }

    /* renamed from: a */
    public void m21100a(WebvttCssStyle webvttCssStyle) {
        if (webvttCssStyle.f17499q) {
            m21103a(webvttCssStyle.f17498p);
        }
        int i = webvttCssStyle.f17504v;
        if (i != -1) {
            this.f17504v = i;
        }
        int i2 = webvttCssStyle.f17505w;
        if (i2 != -1) {
            this.f17505w = i2;
        }
        String str = webvttCssStyle.f17497o;
        if (str != null) {
            this.f17497o = str;
        }
        if (this.f17502t == -1) {
            this.f17502t = webvttCssStyle.f17502t;
        }
        if (this.f17503u == -1) {
            this.f17503u = webvttCssStyle.f17503u;
        }
        if (this.f17508z == null) {
            this.f17508z = webvttCssStyle.f17508z;
        }
        if (this.f17506x == -1) {
            this.f17506x = webvttCssStyle.f17506x;
            this.f17507y = webvttCssStyle.f17507y;
        }
        if (webvttCssStyle.f17501s) {
            m21093b(webvttCssStyle.f17500r);
        }
    }

    /* renamed from: a */
    private static int m21102a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
