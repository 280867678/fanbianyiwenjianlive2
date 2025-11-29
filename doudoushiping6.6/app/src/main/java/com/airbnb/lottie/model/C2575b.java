package com.airbnb.lottie.model;

import android.support.annotation.AbstractC0237k;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.model.b */
/* loaded from: classes2.dex */
public class C2575b {

    /* renamed from: a */
    public final String f4943a;

    /* renamed from: b */
    public final String f4944b;

    /* renamed from: c */
    public final double f4945c;

    /* renamed from: d */
    final int f4946d;

    /* renamed from: e */
    public final int f4947e;

    /* renamed from: f */
    final double f4948f;

    /* renamed from: g */
    public final double f4949g;
    @AbstractC0237k

    /* renamed from: h */
    public final int f4950h;
    @AbstractC0237k

    /* renamed from: i */
    public final int f4951i;

    /* renamed from: j */
    public final int f4952j;

    /* renamed from: k */
    public final boolean f4953k;

    public C2575b(String str, String str2, double d, int i, int i2, double d2, double d3, @AbstractC0237k int i3, @AbstractC0237k int i4, int i5, boolean z) {
        this.f4943a = str;
        this.f4944b = str2;
        this.f4945c = d;
        this.f4946d = i;
        this.f4947e = i2;
        this.f4948f = d2;
        this.f4949g = d3;
        this.f4950h = i3;
        this.f4951i = i4;
        this.f4952j = i5;
        this.f4953k = z;
    }

    public int hashCode() {
        double hashCode = ((this.f4943a.hashCode() * 31) + this.f4944b.hashCode()) * 31;
        double d = this.f4945c;
        Double.isNaN(hashCode);
        int i = (((((int) (hashCode + d)) * 31) + this.f4946d) * 31) + this.f4947e;
        long doubleToLongBits = Double.doubleToLongBits(this.f4948f);
        return (((i * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + this.f4950h;
    }
}
