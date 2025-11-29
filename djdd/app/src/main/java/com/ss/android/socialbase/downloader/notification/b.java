package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.e.a;
import java.util.HashSet;
import java.util.Set;

/* compiled from: DownloadNotificationManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static volatile b f6052c;

    /* renamed from: d  reason: collision with root package name */
    private static final Object f6053d = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f6054a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<a> f6055b = new SparseArray<>();

    private b() {
    }

    public static b a() {
        if (f6052c == null) {
            synchronized (b.class) {
                if (f6052c == null) {
                    f6052c = new b();
                }
            }
        }
        return f6052c;
    }

    static boolean c(c cVar) {
        return cVar.a0() && f(cVar.v());
    }

    static boolean f(int i2) {
        return i2 == 1 || i2 == 3;
    }

    /* renamed from: ًًٌٌٍٍٍََََِِّّْْْٖٜٕٜٞٞٚٙٓٝٛٞ٘ٞٛٚٛٓٗٞٗٓ  reason: not valid java name and contains not printable characters */
    private static int m5144(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-625731078);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍََُُُُِّّْٟٖٖٖٜٟٕٜٛ٘ٓٙٚٓٗٚ٘ٔٔٔٗٗٝٗ  reason: not valid java name and contains not printable characters */
    private static String m5145(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44038));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47178));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45774));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void b(c cVar) {
        if (c(cVar)) {
            e(cVar.q0());
        }
    }

    public a d(int i2) {
        a aVar;
        if (i2 == 0) {
            return null;
        }
        synchronized (this.f6055b) {
            aVar = this.f6055b.get(i2);
        }
        return aVar;
    }

    public void e(int i2) {
        c(i2);
        if (i2 != 0) {
            a().b(i2);
        }
    }

    public a c(int i2) {
        a aVar;
        if (i2 == 0) {
            return null;
        }
        synchronized (this.f6055b) {
            aVar = this.f6055b.get(i2);
            if (aVar != null) {
                this.f6055b.remove(i2);
                a.a(m5145("건렯늣ﾐ거렯늀ﾐ걲렣늨ﾖ걥렫늺ﾖ걩려늇ﾛ갦").intern() + i2);
            }
        }
        return aVar;
    }

    public void b(int i2) {
        Context y = com.ss.android.socialbase.downloader.downloader.b.y();
        if (y != null && i2 != 0) {
            try {
                Intent intent = new Intent(y, DownloadNotificationService.class);
                intent.setAction(m5145("걧려늪ﾍ걩렣늪\uffd1걵령닠ﾖ걨렾늫ﾑ걲롤늯ﾜ걲렣늡ﾑ갨렎늁ﾨ걈렆늁ﾾ걂렕늀ﾰ걒렃늈ﾶ걅렋늚ﾶ걉렄늑ﾼ걇렄늍ﾺ걊").intern());
                intent.putExtra(m5145("걂렅늙ﾱ걊렅늏ﾻ걙렄늁ﾫ걏렌늇ﾼ걇렞늇ﾰ걈렕늌ﾪ걈렎늂ﾺ걙렏늖ﾫ걔렋늑ﾶ걂").intern(), i2);
                y.startService(intent);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void a(int i2) {
        c g2 = f.a(com.ss.android.socialbase.downloader.downloader.b.y()).g(i2);
        if (g2 != null) {
            a(g2);
            b(g2);
        }
    }

    void a(c cVar) {
        k p = com.ss.android.socialbase.downloader.downloader.b.p();
        if (p != null && cVar.a0()) {
            cVar.c(3);
            try {
                p.a(cVar);
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(int i2, int i3, Notification notification) {
        Context y = com.ss.android.socialbase.downloader.downloader.b.y();
        if (y != null && i2 != 0 && notification != null) {
            try {
                Intent intent = new Intent(y, DownloadNotificationService.class);
                intent.setAction(m5145("걧려늪ﾍ걩렣늪\uffd1걵령닠ﾖ걨렾늫ﾑ걲롤늯ﾜ걲렣늡ﾑ갨렎늁ﾨ걈렆늁ﾾ걂렕늀ﾰ걒렃늈ﾶ걅렋늚ﾶ걉렄늑ﾱ걉렞늇ﾹ걟").intern());
                intent.putExtra(m5145("걂렅늙ﾱ걊렅늏ﾻ걙렄늁ﾫ걏렌늇ﾼ걇렞늇ﾰ걈렕늌ﾪ걈렎늂ﾺ걙렏늖ﾫ걔렋").intern(), notification);
                intent.putExtra(m5145("걂렅늙ﾱ걊렅늏ﾻ걙렄늁ﾫ걏렌늇ﾼ걇렞늇ﾰ걈렕늋ﾧ걒렘늏ﾠ걕렞늏ﾫ걓렙").intern(), i3);
                intent.putExtra(m5145("걂렅늙ﾱ걊렅늏ﾻ걙렄늁ﾫ걏렌늇ﾼ걇렞늇ﾰ걈렕늌ﾪ걈렎늂ﾺ걙렏늖ﾫ걔렋늑ﾶ걂").intern(), i2);
                y.startService(intent);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void a(a aVar) {
        if (aVar != null) {
            synchronized (this.f6055b) {
                this.f6055b.put(aVar.a(), aVar);
            }
        }
    }
}
