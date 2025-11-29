package com.ss.android.downloadlib.c;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.content.c;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.f;
import d.k.a.a.a.a.l;

/* compiled from: DefaultPermissionChecker.java */
/* loaded from: classes.dex */
public class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private l f5713a;

    /* renamed from: ًًًًٍَُُِِِّٕٖٕٕٖٜٕٜٖٜ٘ٗٝٚٓٓٞٗٙٝٝٝٝٓٓٙ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m4806(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 71171727;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍٍٍٍٍَُِِّّْْٟٟٜٟٜٜٖٛٝٔٔٝٓٞ٘ٝٓٗٓٛٓٝٙٓٚ  reason: not valid java name and contains not printable characters */
    private static String m4807(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27535));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18428));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5797));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.a.a.a.f
    public void a(@g0 Activity activity, @g0 String[] strArr, l lVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f5713a = lVar;
            activity.requestPermissions(strArr, 1);
        } else if (lVar != null) {
            lVar.a();
        }
    }

    @Override // d.k.a.a.a.a.f
    public boolean a(@h0 Context context, @g0 String str) {
        return context != null && c.a(context, str) == 0;
    }

    @Override // d.k.a.a.a.a.f
    public void a(@g0 Activity activity, int i2, @g0 String[] strArr, @g0 int[] iArr) {
        l lVar;
        if (iArr.length > 0 && (lVar = this.f5713a) != null) {
            if (iArr[0] == -1) {
                lVar.a(strArr[0]);
            } else if (iArr[0] == 0) {
                lVar.a();
            }
        }
    }
}
