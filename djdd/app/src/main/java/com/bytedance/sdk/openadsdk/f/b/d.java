package com.bytedance.sdk.openadsdk.f.b;

import com.bytedance.sdk.openadsdk.f.a.b;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.UUID;

/* compiled from: LogUploaderImpl4MultiProcess.java */
/* loaded from: classes.dex */
public class d implements a {
    /* renamed from: ًًٌٌٍٍٍٍَََِِّّْْْٟٜٟٜٖٖٖٜٕٕٔٓ٘ٞٛٝٗٞٔٝٗٔ  reason: not valid java name and contains not printable characters */
    private static String m2073(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39304));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40900));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57700));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٍَََُُِّْْٜٜٜٕٜٖٜٟٜٞٚٝٙٛٗٓٔٙٙٝ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2074(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1742882640;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a() {
        a.d();
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar) {
        try {
            a.c(bVar.a().toString());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar, boolean z) {
        try {
            a.a(new c.a(UUID.randomUUID().toString(), bVar.a()).a(), z);
        } catch (Throwable unused) {
        }
    }
}
