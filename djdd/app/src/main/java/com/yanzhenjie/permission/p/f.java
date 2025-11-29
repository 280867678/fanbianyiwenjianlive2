package com.yanzhenjie.permission.p;

import android.content.Context;
import android.content.Intent;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: WrapperSource.java */
/* loaded from: classes.dex */
public class f extends d {
    private d m;

    public f(d dVar) {
        this.m = dVar;
    }

    /* renamed from: ًًٍٍٍٍُُِْْْٟٖٟٜٖٟٖٟٜٙٛ٘ٗٝ٘٘ٔ٘ٔٝٗٝٓٚٛٛٔٙ  reason: not valid java name and contains not printable characters */
    private static int m5602(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1664845360;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍَََُُِّّّْْْٜٕٖٖٖٕٟٜٖٖٙٛٙٗٝ٘ٙٗٞٙ٘ٝ٘ٛٓٗ  reason: not valid java name and contains not printable characters */
    private static String m5603(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22687));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31412));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55968));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.p.d
    public void a(Intent intent) {
        this.m.a(intent);
    }

    @Override // com.yanzhenjie.permission.p.d
    public Context f() {
        return this.m.f();
    }

    @Override // com.yanzhenjie.permission.p.d
    public void a(Intent intent, int i2) {
        this.m.a(intent, i2);
    }

    @Override // com.yanzhenjie.permission.p.d
    public boolean a(String str) {
        return this.m.a(str);
    }
}
