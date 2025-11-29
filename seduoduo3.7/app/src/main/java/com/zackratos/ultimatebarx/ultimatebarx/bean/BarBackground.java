package com.zackratos.ultimatebarx.ultimatebarx.bean;

import android.os.Build;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import java.util.Objects;

/* loaded from: classes2.dex */
public class BarBackground {
    @ColorInt

    /* renamed from: a */
    public int f35062a;
    @ColorRes

    /* renamed from: b */
    public int f35063b;
    @DrawableRes

    /* renamed from: c */
    public int f35064c;

    /* renamed from: e */
    public static BarBackground m6217e() {
        BarBackground barBackground = new BarBackground();
        barBackground.m6222a();
        return barBackground;
    }

    /* renamed from: a */
    public void m6221a(@ColorInt int i) {
        this.f35063b = -1;
        this.f35064c = -1;
        this.f35062a = i;
    }

    @ColorInt
    /* renamed from: b */
    public int m6220b() {
        return this.f35062a;
    }

    @ColorRes
    /* renamed from: c */
    public int m6219c() {
        return this.f35063b;
    }

    @DrawableRes
    /* renamed from: d */
    public int m6218d() {
        return this.f35064c;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof BarBackground)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        BarBackground barBackground = (BarBackground) obj;
        return this.f35062a == barBackground.f35062a && this.f35063b == barBackground.f35063b && this.f35064c == barBackground.f35064c;
    }

    /* renamed from: f */
    public void m6216f() {
        this.f35062a = 0;
        this.f35063b = -1;
        this.f35064c = -1;
    }

    public int hashCode() {
        return Build.VERSION.SDK_INT >= 19 ? Objects.hash(Integer.valueOf(this.f35062a), Integer.valueOf(this.f35063b), Integer.valueOf(this.f35064c)) : super.hashCode();
    }

    /* renamed from: a */
    public void m6222a() {
        this.f35062a = -16777217;
        this.f35063b = -1;
        this.f35064c = -1;
    }
}
