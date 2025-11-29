package com.yanzhenjie.permission.p;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.app.Fragment;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SupportFragmentSource.java */
/* loaded from: classes.dex */
public class e extends d {
    private Fragment m;

    public e(Fragment fragment) {
        this.m = fragment;
    }

    /* renamed from: ًًٌٌٍٍٍٍٍٍٍَََُِِِْْْٕٟٟٖٟٜٜٜٕٕٓٛٚٓ٘ٛ٘ٛٞ  reason: not valid java name and contains not printable characters */
    private static int m5600(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-143473836);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍٍٍَََُُِِّّّّّّْٕٖٟٖٜٜٝٛٞٓٗٚٙٝٓٗٚٔٞٛٙ  reason: not valid java name and contains not printable characters */
    private static String m5601(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54879));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36583));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17973));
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
        return this.m.i();
    }

    @Override // com.yanzhenjie.permission.p.d
    public void a(Intent intent, int i2) {
        this.m.a(intent, i2);
    }

    @Override // com.yanzhenjie.permission.p.d
    public boolean a(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        return this.m.b(str);
    }
}
