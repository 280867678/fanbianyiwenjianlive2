package com.bytedance.sdk.openadsdk.core.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: AdSlotSetter.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f2215a;

    /* renamed from: b  reason: collision with root package name */
    public int f2216b = 1;

    /* renamed from: c  reason: collision with root package name */
    public int f2217c = 1;

    /* renamed from: d  reason: collision with root package name */
    public int f2218d = 2;

    /* renamed from: e  reason: collision with root package name */
    public int f2219e = 1;

    /* renamed from: f  reason: collision with root package name */
    public int f2220f = 1;

    /* renamed from: g  reason: collision with root package name */
    public int f2221g = 100;

    /* renamed from: h  reason: collision with root package name */
    public int f2222h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f2223i = 2;

    /* renamed from: j  reason: collision with root package name */
    public int f2224j = 1;

    /* renamed from: k  reason: collision with root package name */
    public int f2225k = 3;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = 2;
    public int p = 1;
    public int q = 0;
    public int r = d.g.a.a.a.DEFAULT_RETRY_SLEEP_TIME_MILLIS;
    public int s = 2;
    public int t = -1;
    public int u = 20;
    public int v = -1;
    public List<String> w;

    private a() {
    }

    public static a a() {
        return new a();
    }

    /* renamed from: ٌٌٌٌٌٌٌََُُِِِْْٕٕٜٖٜٖٟٜٕٖٗٛٚٞٓٞٝ٘ٚٔٙٛٞٔ  reason: not valid java name and contains not printable characters */
    private static String m1393(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50690));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46601));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15819));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌَُِِِّّْْٜٟٖٟٜٖٜٕٜٕٟٗٓٚٔٝٝٚٛٝٗٔٝٙٗٓٚٗ  reason: not valid java name and contains not printable characters */
    private static int m1394(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1772364275);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a b(int i2) {
        this.u = i2;
        return this;
    }

    public a c(int i2) {
        this.t = i2;
        return this;
    }

    public a d(int i2) {
        this.q = i2;
        return this;
    }

    public a e(int i2) {
        this.r = i2;
        return this;
    }

    public a f(int i2) {
        this.s = i2;
        return this;
    }

    public a g(int i2) {
        this.o = i2;
        return this;
    }

    public a h(int i2) {
        this.m = i2;
        return this;
    }

    public a i(int i2) {
        this.n = i2;
        return this;
    }

    public a j(int i2) {
        this.l = i2;
        return this;
    }

    public a k(int i2) {
        this.f2225k = i2;
        return this;
    }

    public a l(int i2) {
        this.f2216b = i2;
        return this;
    }

    public a m(int i2) {
        this.f2217c = i2;
        return this;
    }

    public a n(int i2) {
        this.f2218d = i2;
        return this;
    }

    public a o(int i2) {
        this.f2219e = i2;
        return this;
    }

    public a p(int i2) {
        this.f2220f = i2;
        return this;
    }

    public a q(int i2) {
        this.f2221g = i2;
        return this;
    }

    public a r(int i2) {
        this.f2222h = i2;
        return this;
    }

    public a s(int i2) {
        this.f2223i = i2;
        return this;
    }

    public a t(int i2) {
        this.f2224j = i2;
        return this;
    }

    public a u(int i2) {
        this.p = i2;
        return this;
    }

    public a a(int i2) {
        this.v = i2;
        return this;
    }

    public a a(String str) {
        this.f2215a = str;
        return this;
    }

    public a a(JSONArray jSONArray) {
        if (!(jSONArray == null || jSONArray.length() == 0)) {
            this.w = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    this.w.add(jSONArray.get(i2).toString());
                } catch (Exception unused) {
                }
            }
        }
        return this;
    }
}
