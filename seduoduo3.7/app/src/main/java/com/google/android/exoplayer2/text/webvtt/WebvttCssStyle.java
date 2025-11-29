package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class WebvttCssStyle {
    @ColorInt

    /* renamed from: f */
    public int f18373f;

    /* renamed from: h */
    public int f18375h;

    /* renamed from: o */
    public float f18382o;

    /* renamed from: a */
    public String f18368a = "";

    /* renamed from: b */
    public String f18369b = "";

    /* renamed from: c */
    public Set<String> f18370c = Collections.emptySet();

    /* renamed from: d */
    public String f18371d = "";
    @Nullable

    /* renamed from: e */
    public String f18372e = null;

    /* renamed from: g */
    public boolean f18374g = false;

    /* renamed from: i */
    public boolean f18376i = false;

    /* renamed from: j */
    public int f18377j = -1;

    /* renamed from: k */
    public int f18378k = -1;

    /* renamed from: l */
    public int f18379l = -1;

    /* renamed from: m */
    public int f18380m = -1;

    /* renamed from: n */
    public int f18381n = -1;

    /* renamed from: p */
    public int f18383p = -1;

    /* renamed from: q */
    public boolean f18384q = false;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    /* renamed from: a */
    public void m26681a(String[] strArr) {
        this.f18370c = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: b */
    public void m26678b(String str) {
        this.f18368a = str;
    }

    /* renamed from: c */
    public void m26674c(String str) {
        this.f18369b = str;
    }

    /* renamed from: d */
    public void m26671d(String str) {
        this.f18371d = str;
    }

    /* renamed from: e */
    public float m26669e() {
        return this.f18382o;
    }

    /* renamed from: f */
    public int m26668f() {
        return this.f18381n;
    }

    /* renamed from: g */
    public int m26667g() {
        return this.f18383p;
    }

    /* renamed from: h */
    public int m26666h() {
        if (this.f18379l == -1 && this.f18380m == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f18379l == 1 ? 1 : 0;
        if (this.f18380m == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: i */
    public boolean m26665i() {
        return this.f18376i;
    }

    /* renamed from: j */
    public boolean m26664j() {
        return this.f18374g;
    }

    /* renamed from: k */
    public boolean m26663k() {
        return this.f18377j == 1;
    }

    /* renamed from: l */
    public boolean m26662l() {
        return this.f18378k == 1;
    }

    /* renamed from: a */
    public int m26683a(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f18368a.isEmpty() && this.f18369b.isEmpty() && this.f18370c.isEmpty() && this.f18371d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int a = m26685a(m26685a(m26685a(0, this.f18368a, str, (int) InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), this.f18369b, str2, 2), this.f18371d, str3, 4);
        if (a == -1 || !set.containsAll(this.f18370c)) {
            return 0;
        }
        return a + (this.f18370c.size() * 4);
    }

    /* renamed from: b */
    public WebvttCssStyle m26679b(int i) {
        this.f18373f = i;
        this.f18374g = true;
        return this;
    }

    /* renamed from: c */
    public WebvttCssStyle m26673c(boolean z) {
        this.f18380m = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public WebvttCssStyle m26670d(boolean z) {
        this.f18378k = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public int m26676c() {
        if (this.f18374g) {
            return this.f18373f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    /* renamed from: d */
    public String m26672d() {
        return this.f18372e;
    }

    /* renamed from: b */
    public WebvttCssStyle m26677b(boolean z) {
        this.f18384q = z;
        return this;
    }

    /* renamed from: b */
    public boolean m26680b() {
        return this.f18384q;
    }

    /* renamed from: c */
    public WebvttCssStyle m26675c(int i) {
        this.f18383p = i;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m26682a(boolean z) {
        this.f18379l = z ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m26684a(@Nullable String str) {
        this.f18372e = str == null ? null : Ascii.m19140a(str);
        return this;
    }

    /* renamed from: a */
    public int m26687a() {
        if (this.f18376i) {
            return this.f18375h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: a */
    public WebvttCssStyle m26686a(int i) {
        this.f18375h = i;
        this.f18376i = true;
        return this;
    }

    /* renamed from: a */
    public static int m26685a(int i, String str, @Nullable String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
