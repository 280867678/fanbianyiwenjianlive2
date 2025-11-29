package com.bytedance.sdk.openadsdk.h.e;

import com.bytedance.sdk.openadsdk.g.e;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.h;
import d.c.b.a.e.k;
import d.c.b.a.g.a;
import java.io.IOException;

/* compiled from: NetworkSoureVolleyImpl.java */
/* loaded from: classes.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private a f3253a;

    public d() {
        this.f3253a = e.a();
        if (this.f3253a == null) {
            this.f3253a = new k();
        }
    }

    /* renamed from: ًٌٌٌٌٍٍََُُُِِِّّّْٜٜٜٖٖٕٖٔ٘٘ٓٝٓٔٞٗٙ٘ٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m2203(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2089679769);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍََُُُّْٖٕٜٖٜٖٖٓٞٞٞٔٚٙٗٓٓٞٞٔ٘٘ٞٙٙٔٝ  reason: not valid java name and contains not printable characters */
    private static String m2204(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36749));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55521));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48057));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.b
    public a a(f fVar) throws IOException, d.c.b.a.f.a {
        e eVar = new e(fVar.f3254a, fVar.f3255b);
        if (fVar.f3256c != -1) {
            eVar.setRetryPolicy(new h().a((int) fVar.f3256c));
        }
        return new g(this.f3253a.performRequest(eVar, fVar.f3258e), fVar);
    }
}
