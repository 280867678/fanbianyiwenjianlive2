package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import com.google.android.exoplayer2.util.b0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WebvttCssStyle {
    public static final int q = -1;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    private static final int y = 0;
    private static final int z = 1;

    /* renamed from: a  reason: collision with root package name */
    private String f5416a;

    /* renamed from: b  reason: collision with root package name */
    private String f5417b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f5418c;

    /* renamed from: d  reason: collision with root package name */
    private String f5419d;
    private String e;
    private int f;
    private boolean g;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private float o;
    private Layout.Alignment p;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    public WebvttCssStyle() {
        l();
    }

    public void a(String[] strArr) {
        this.f5418c = Arrays.asList(strArr);
    }

    public void b(String str) {
        this.f5416a = str;
    }

    public void c(String str) {
        this.f5417b = str;
    }

    public void d(String str) {
        this.f5419d = str;
    }

    public int e() {
        return this.n;
    }

    public int f() {
        if (this.l == -1 && this.m == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.l == 1 ? 1 : 0;
        if (this.m == 1) {
            i = 2;
        }
        return i2 | i;
    }

    public Layout.Alignment g() {
        return this.p;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.j == 1;
    }

    public boolean k() {
        return this.k == 1;
    }

    public void l() {
        this.f5416a = "";
        this.f5417b = "";
        this.f5418c = Collections.emptyList();
        this.f5419d = "";
        this.e = null;
        this.g = false;
        this.i = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.p = null;
    }

    public int a(String str, String str2, String[] strArr, String str3) {
        if (this.f5416a.isEmpty() && this.f5417b.isEmpty() && this.f5418c.isEmpty() && this.f5419d.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a2 = a(a(a(0, this.f5416a, str, 1073741824), this.f5417b, str2, 2), this.f5419d, str3, 4);
        if (a2 == -1 || !Arrays.asList(strArr).containsAll(this.f5418c)) {
            return 0;
        }
        return a2 + (this.f5418c.size() * 4);
    }

    public WebvttCssStyle b(boolean z2) {
        this.m = z2 ? 1 : 0;
        return this;
    }

    public WebvttCssStyle c(boolean z2) {
        this.j = z2 ? 1 : 0;
        return this;
    }

    public WebvttCssStyle d(boolean z2) {
        this.k = z2 ? 1 : 0;
        return this;
    }

    public int b() {
        if (this.g) {
            return this.f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String c() {
        return this.e;
    }

    public float d() {
        return this.o;
    }

    public WebvttCssStyle b(int i) {
        this.f = i;
        this.g = true;
        return this;
    }

    public WebvttCssStyle a(boolean z2) {
        this.l = z2 ? 1 : 0;
        return this;
    }

    public WebvttCssStyle a(String str) {
        this.e = b0.k(str);
        return this;
    }

    public int a() {
        if (this.i) {
            return this.h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public WebvttCssStyle a(int i) {
        this.h = i;
        this.i = true;
        return this;
    }

    public WebvttCssStyle a(Layout.Alignment alignment) {
        this.p = alignment;
        return this;
    }

    public WebvttCssStyle a(float f) {
        this.o = f;
        return this;
    }

    public WebvttCssStyle a(short s2) {
        this.n = s2;
        return this;
    }

    public void a(WebvttCssStyle webvttCssStyle) {
        if (webvttCssStyle.g) {
            b(webvttCssStyle.f);
        }
        int i = webvttCssStyle.l;
        if (i != -1) {
            this.l = i;
        }
        int i2 = webvttCssStyle.m;
        if (i2 != -1) {
            this.m = i2;
        }
        String str = webvttCssStyle.e;
        if (str != null) {
            this.e = str;
        }
        if (this.j == -1) {
            this.j = webvttCssStyle.j;
        }
        if (this.k == -1) {
            this.k = webvttCssStyle.k;
        }
        if (this.p == null) {
            this.p = webvttCssStyle.p;
        }
        if (this.n == -1) {
            this.n = webvttCssStyle.n;
            this.o = webvttCssStyle.o;
        }
        if (webvttCssStyle.i) {
            a(webvttCssStyle.h);
        }
    }

    private static int a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
