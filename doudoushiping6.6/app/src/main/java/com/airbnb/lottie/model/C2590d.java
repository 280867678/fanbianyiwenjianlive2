package com.airbnb.lottie.model;

import android.support.annotation.RestrictTo;
import com.airbnb.lottie.model.content.C2587j;
import java.util.List;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.model.d */
/* loaded from: classes2.dex */
public class C2590d {

    /* renamed from: a */
    private final List<C2587j> f5041a;

    /* renamed from: b */
    private final char f5042b;

    /* renamed from: c */
    private final double f5043c;

    /* renamed from: d */
    private final double f5044d;

    /* renamed from: e */
    private final String f5045e;

    /* renamed from: f */
    private final String f5046f;

    /* renamed from: a */
    public static int m67275a(char c, String str, String str2) {
        return ((((0 + c) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public C2590d(List<C2587j> list, char c, double d, double d2, String str, String str2) {
        this.f5041a = list;
        this.f5042b = c;
        this.f5043c = d;
        this.f5044d = d2;
        this.f5045e = str;
        this.f5046f = str2;
    }

    /* renamed from: a */
    public List<C2587j> m67276a() {
        return this.f5041a;
    }

    /* renamed from: b */
    double m67274b() {
        return this.f5043c;
    }

    /* renamed from: c */
    public double m67273c() {
        return this.f5044d;
    }

    /* renamed from: d */
    String m67272d() {
        return this.f5045e;
    }

    public int hashCode() {
        return m67275a(this.f5042b, this.f5046f, this.f5045e);
    }
}
