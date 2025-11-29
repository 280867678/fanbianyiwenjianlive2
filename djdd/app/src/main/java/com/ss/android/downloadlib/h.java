package com.ss.android.downloadlib;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.c.a.a;
import d.k.a.a.a.c.b;
import d.k.a.a.a.c.c;
import d.k.a.a.a.c.d;
import d.k.a.a.a.c.e;

/* compiled from: DownloadDispatcher.java */
/* loaded from: classes.dex */
interface h {
    /* renamed from: ًًًًٌٌٍََُُِِّّْْْْٖٟٖٟٟٖٜٟٜٖٔٝٔٗٞٞٚٔٞ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m4866(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 302300072;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍِِِِِْٜٖٜٖٟٜٖٖٕٜٞٗٔ٘ٗٝٔٓٗٞٙٚٔٔٚٙٔ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m4867(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44590));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61631));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34578));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void a(Context context, int i2, e eVar, d dVar);

    void a(a aVar);

    void a(String str, int i2);

    void a(String str, long j2, int i2);

    void a(String str, long j2, int i2, c cVar, b bVar);

    void a(String str, boolean z);
}
