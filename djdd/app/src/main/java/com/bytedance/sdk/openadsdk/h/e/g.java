package com.bytedance.sdk.openadsdk.h.e;

import com.bytedance.sdk.openadsdk.h.i;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.a;
import d.c.b.a.e.b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VolleyResponseWrapper.java */
/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: c  reason: collision with root package name */
    private b f3259c;

    public g(b bVar, f fVar) {
        this.f3259c = bVar;
        this.f3250a = new ArrayList();
        for (int i2 = 0; i2 < this.f3259c.c().size(); i2++) {
            a aVar = this.f3259c.c().get(i2);
            if (aVar != null) {
                this.f3250a.add(new i.b(aVar.a(), aVar.b()));
            }
        }
        this.f3251b = fVar;
    }

    /* renamed from: ًًٍٍُِِِّٜٜٖٜٟٖٟٕٗٛٙٙٙٝٗٓ٘ٓٚٝ٘ٓٛٛٓٔٓٝٓٙٗ  reason: not valid java name and contains not printable characters */
    private static int m2209(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2036407010;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍَََِِّٕٖٜٟٜٜٕٜٕٙٛٓٞٞٞٔٙٔٚٙٚٞٛٝٝٙٔٔٞ٘ٛٚ  reason: not valid java name and contains not printable characters */
    private static String m2210(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58994));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5414));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15430));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public int a() {
        return this.f3259c.d();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public boolean b() {
        return this.f3259c.d() >= 200 && this.f3259c.d() < 300;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public List<i.b> c() {
        return this.f3250a;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public InputStream d() {
        return this.f3259c.a();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String e() {
        return m2210("\ue61aᕒ㰲ﾏ\ue65dᔗ㱨ￎ").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String f() {
        return a(this.f3259c.d());
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String a(String str, String str2) {
        return a(str) != null ? a(str).f3328b : str2;
    }
}
