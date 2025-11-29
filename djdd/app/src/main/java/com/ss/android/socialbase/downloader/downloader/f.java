package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.f.d;
import d.k.a.d.a.b.h;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.x;
import java.util.List;

/* compiled from: Downloader.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f5907a;

    private f() {
    }

    public static synchronized void a(g gVar) {
        synchronized (f.class) {
            if (gVar != null) {
                if (f5907a == null) {
                    f5907a = gVar.p();
                } else {
                    b.a(gVar);
                }
            }
        }
    }

    public static d b(Context context) {
        a(context);
        return new d();
    }

    /* renamed from: ًٍَََُُُِّْْْٕٖٜٖٟٜٕٜٖٜٓٝ٘ٗٔٝٔٞٛٙٛٚ٘ٚٓٝٝ  reason: not valid java name and contains not printable characters */
    private static String m5022(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17018));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 921));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31676));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍََُُُُُِِّْٖٜٟٕٕٟٜٜٜٖٔ٘ٝٞٝٚٓٔٗٚٗٝٔٗ  reason: not valid java name and contains not printable characters */
    private static int m5023(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1900011461;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c(int i2) {
        c.c().g(i2);
    }

    public boolean d(int i2) {
        return c.c().f(i2);
    }

    public void e(int i2) {
        c.c().h(i2);
    }

    public boolean f(int i2) {
        return c.c().i(i2);
    }

    public c g(int i2) {
        return c.c().j(i2);
    }

    public g0 h(int i2) {
        return c.c().k(i2);
    }

    public void i(int i2) {
        c.c().m(i2);
    }

    public void j(int i2) {
        c.c().n(i2);
    }

    @Deprecated
    public void k(int i2) {
        c.c().a(i2, null, h.MAIN, true);
    }

    public x l(int i2) {
        return c.c().q(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(g gVar) {
        b.a(gVar);
    }

    public List<c> c(String str) {
        return c.c().c(str);
    }

    public void b(int i2) {
        c.c().e(i2);
    }

    public List<c> b(String str) {
        return c.c().b(str);
    }

    public static f a(Context context) {
        if (f5907a == null) {
            synchronized (f.class) {
                if (f5907a == null) {
                    b.a(context);
                    f5907a = new f();
                }
            }
        }
        return f5907a;
    }

    public void a(int i2) {
        c.c().d(i2);
    }

    public void a() {
        c.c().b();
    }

    public void a(List<String> list) {
        c.c().a(list);
    }

    public c a(String str, String str2) {
        return c.c().b(str, str2);
    }

    public List<c> a(String str) {
        return c.c().a(str);
    }

    @Deprecated
    public void a(int i2, d0 d0Var) {
        if (d0Var != null) {
            c.c().b(i2, d0Var, h.MAIN, true);
        }
    }

    public boolean a(c cVar) {
        return c.c().a(cVar);
    }
}
