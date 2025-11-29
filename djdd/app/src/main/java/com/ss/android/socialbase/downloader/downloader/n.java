package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.f.d;
import d.k.a.d.a.b.h;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.x;
import java.util.List;

/* compiled from: IDownloadProxy.java */
/* loaded from: classes.dex */
public interface n {
    /* renamed from: ًًًٌٌٍٍٍٍَُُِِّْْْْْٖٟٖٟٜٜٟٖٖٕٕٔٓٔٓٗٓٚٙٔ  reason: not valid java name and contains not printable characters */
    private static String m5042(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45257));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13416));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35679));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍَُِِِِّٜٕٜٕٖٕٖٕٝٚٛٔٓٔٙ٘ٝٚٞٙٗٙٛٛٙٓ  reason: not valid java name and contains not printable characters */
    private static int m5043(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 493147043;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    int a(String str, String str2);

    List<c> a(String str);

    void a();

    void a(int i2);

    void a(int i2, int i3);

    void a(int i2, int i3, int i4, int i5);

    void a(int i2, int i3, int i4, long j2);

    void a(int i2, int i3, long j2);

    void a(int i2, int i3, d0 d0Var, h hVar, boolean z);

    void a(int i2, Notification notification);

    void a(int i2, g0 g0Var);

    void a(int i2, List<b> list);

    void a(int i2, boolean z);

    void a(b bVar);

    void a(d dVar);

    void a(d.k.a.d.a.d.h hVar);

    void a(List<String> list);

    void a(boolean z, boolean z2);

    boolean a(c cVar);

    long b(int i2);

    c b(String str, String str2);

    List<c> b(String str);

    void b(int i2, int i3, d0 d0Var, h hVar, boolean z);

    void b(int i2, List<b> list);

    void b(c cVar);

    void b(d dVar);

    boolean b();

    List<c> c(String str);

    void c();

    boolean c(int i2);

    boolean c(c cVar);

    int d(int i2);

    List<c> d(String str);

    boolean d();

    void e();

    void e(int i2);

    boolean f();

    boolean f(int i2);

    c g(int i2);

    List<b> h(int i2);

    void i(int i2);

    void j(int i2);

    int k(int i2);

    boolean l(int i2);

    void m(int i2);

    boolean n(int i2);

    g0 o(int i2);

    void p(int i2);

    d.k.a.d.a.d.d q(int i2);

    void r(int i2);

    x t(int i2);

    void u(int i2);

    boolean w(int i2);
}
