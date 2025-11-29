package com.ss.android.socialbase.downloader.downloader;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import java.util.List;

/* compiled from: IDownloadCache.java */
/* loaded from: classes.dex */
public interface k {
    /* renamed from: ًٍٍٍٍََُُِِّْْْٕٜٜٕٖٜٜٕٕٙٚٗٔٓٝٞ٘ٛٙٛٞٗٝٛٚ  reason: not valid java name and contains not printable characters */
    private static String m5036(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22280));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57352));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34109));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍٍٍََُِْْٟٕٕٜٜٟٕٖٖٟٚٗٞٗٝٞٞٛٞٝ٘٘ٞٝٛٞ  reason: not valid java name and contains not printable characters */
    private static int m5037(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1105065283);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    c a(int i2);

    c a(int i2, int i3);

    c a(int i2, long j2);

    c a(int i2, long j2, String str, String str2);

    List<c> a(String str);

    void a(int i2, int i3, int i4, int i5);

    void a(int i2, int i3, int i4, long j2);

    void a(int i2, int i3, long j2);

    void a(int i2, List<b> list);

    void a(b bVar);

    boolean a(c cVar);

    c b(int i2, long j2);

    List<c> b(String str);

    void b();

    void b(int i2, List<b> list);

    void b(b bVar);

    void b(c cVar);

    boolean b(int i2);

    c c(int i2);

    c c(int i2, long j2);

    List<c> c(String str);

    boolean c();

    c d(int i2, long j2);

    boolean d(int i2);

    void e(int i2);

    c f(int i2);

    c g(int i2);

    c h(int i2);

    List<b> i(int i2);
}
