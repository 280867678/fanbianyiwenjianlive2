package com.bytedance.embedapplog.b;

import android.content.Context;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.e.b;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends j {

    /* renamed from: j  reason: collision with root package name */
    private boolean f1344j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context, b bVar, h hVar, i iVar) {
        super(context, bVar, hVar, iVar);
    }

    /* renamed from: ٌٍُِِّّْْٜٖٟٖٜٖٖٜٟٟٕٕٝٞٓٔٛ٘ٛٓٗٙٝٙٚٗٝ٘ٓٔٞ  reason: not valid java name and contains not printable characters */
    private static String m607(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8594));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37021));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58526));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍٍٍََََِِّّْٜٜٜٕٜٟٕٙٔٗٗٛٚٔ٘ٞٚ٘ٛٓ٘ٛٚٛ  reason: not valid java name and contains not printable characters */
    private static int m608(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1309250800;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.j, com.bytedance.embedapplog.b.c
    long b() {
        return this.f1344j ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.b.j, com.bytedance.embedapplog.b.c
    public boolean d() {
        boolean d2 = super.d();
        this.f1344j = d2;
        return d2;
    }
}
