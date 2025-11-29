package com.bytedance.embedapplog.b;

import android.content.Context;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.e.b;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f extends h {

    /* renamed from: h  reason: collision with root package name */
    private boolean f1343h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context, i iVar, b bVar) {
        super(context, iVar, bVar);
    }

    /* renamed from: ًٌََُِِّّْْٟٜٖٕٖٓٗٙ٘ٓٝٛٔٗٙٞٓٗٛٔٔٝٝٓٙٗٙٔٗ  reason: not valid java name and contains not printable characters */
    private static String m605(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11910));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47584));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11853));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍُُِِّْْٜٖٕٖٖٟٕٖٕٕٖٜٟٙٓٓٝٔٓٞٚ٘ٔٔٞٞٚ  reason: not valid java name and contains not printable characters */
    private static int m606(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1260464070);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.h, com.bytedance.embedapplog.b.c
    long b() {
        return this.f1343h ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.b.h, com.bytedance.embedapplog.b.c
    public boolean d() {
        boolean d2 = super.d();
        this.f1343h = d2;
        return d2;
    }
}
