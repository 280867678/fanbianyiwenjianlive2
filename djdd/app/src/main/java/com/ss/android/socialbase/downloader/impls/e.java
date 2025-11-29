package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.b.f;
import d.k.a.d.a.e.a;
import d.k.a.d.a.h.d;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* compiled from: DefaultDownloadEngine.java */
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: j  reason: collision with root package name */
    private static d f6009j;

    public e() {
        f6009j = new d();
    }

    public static void b(List<Callable<Object>> list) throws InterruptedException {
        ExecutorService l = b.l();
        if (l != null) {
            l.invokeAll(list);
        }
    }

    /* renamed from: ًًٌٌٍٍٍٍََُُِِِِّْٖٖٕٕٖٓٞٚ٘ٝٛٙٔٞٓٞٞٚٓٗٗٙ  reason: not valid java name and contains not printable characters */
    private static String m5104(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21307));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16289));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50060));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍَُِِّّّّْْٜٜٖٟٖٜٕٜٜٕٕٙٓٝٔ٘ٓٚٚٗ  reason: not valid java name and contains not printable characters */
    private static int m5105(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 553284364;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public boolean a(int i2) {
        c e2;
        d dVar = f6009j;
        if (dVar == null || !dVar.b(i2) || (e2 = e(i2)) == null) {
            return false;
        }
        if (f.b(e2.A0())) {
            return true;
        }
        b(i2);
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    protected void c(int i2) {
        d dVar = f6009j;
        if (dVar != null) {
            dVar.c(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void d(int i2) {
        d dVar = f6009j;
        if (dVar != null && i2 != 0) {
            dVar.a(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void b(int i2) {
        d dVar = f6009j;
        if (dVar != null) {
            dVar.d(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void a(int i2, com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar != null) {
            a.b(m5104("卿㿎쏻ﾑ南㿎쏭ﾛ卯㿀쏿ﾔ").intern(), m5104("午㿕쏭ﾍ协㾁쏨ﾐ卿㿎쏻ﾑ南㿎쏭ﾛ匛㿇쏣ﾍ匛㿕쏭ﾌ卐㾁쎶\uffdf").intern() + i2);
            f6009j.a(new d.k.a.d.a.h.c(dVar, this.f5989i));
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public List<Integer> a() {
        return f6009j.a();
    }
}
