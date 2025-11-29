package com.bytedance.sdk.openadsdk.downloadnew.a;

import a.b.a.h0;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a.a.c;
import com.bytedance.sdk.openadsdk.downloadnew.a.a.e;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.j;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.downloader.g;
import com.stub.StubApp;
import d.k.a.a.a.b;
import d.k.a.a.a.d.a;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LibHolder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f3028a;

    /* renamed from: c  reason: collision with root package name */
    private static Context f3030c;

    /* renamed from: d  reason: collision with root package name */
    private static Map<Integer, a.AbstractC0070a> f3031d;

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f3029b = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private static boolean f3032e = true;

    static {
        try {
            f3028a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
        } catch (Throwable unused) {
        }
    }

    private d() {
    }

    public static void a(Context context) {
        if (context == null) {
            context = n.a();
        }
        if (context != null) {
            f3030c = StubApp.getOrigApplicationContext(context.getApplicationContext());
            a();
            if (!f3029b.get()) {
                synchronized (d.class) {
                    if (!f3029b.get()) {
                        f3029b.set(b(f3030c));
                    }
                }
            }
        }
    }

    public static void b() {
        boolean B;
        l h2 = n.h();
        if (!(h2 == null || f3032e == (B = h2.B()))) {
            f3032e = B;
            a();
        }
        try {
            b a2 = c().a();
            if (a2 != null) {
                a2.a(new e(n.a()));
            }
        } catch (Throwable th) {
            s.c(m2028("\udce5권趒ﾷ\udcc6궉趔ﾚ\udcdb").intern(), m2028("\udcda궜趞ﾜ\udc89궆趟ﾑ\udccf권趗\uffdf\udccc궗趂ﾐ\udcdb귟跐").intern(), th);
        }
    }

    public static j c() {
        if (!f3029b.get()) {
            b(n.a());
        }
        return j.a(e());
    }

    public static void d() {
        c().f();
        if (!TextUtils.isEmpty(f3028a)) {
            k.c(new File(f3028a));
        }
    }

    private static Context e() {
        Context context = f3030c;
        return context == null ? n.a() : context;
    }

    private static boolean f() {
        if (Build.VERSION.SDK_INT >= 23) {
            return com.bytedance.sdk.openadsdk.core.g.d.a().a(e(), m2028("\udcc8궋趔ﾍ\udcc6권趔\uffd1\udcd9궀趂ﾒ\udcc0궖趃ﾖ\udcc6궋跞ﾨ\udcfb궬趤ﾺ\udcf6궠趨ﾫ\udcec궷趾ﾾ\udce5궺趣ﾫ\udce6궷趱ﾸ\udcec").intern());
        }
        return true;
    }

    @h0
    private static Map<Integer, a.AbstractC0070a> g() {
        return f3031d;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h() {
        /*
            r0 = 0
            r1 = 5
            r2 = 2
            com.bytedance.sdk.openadsdk.core.i.l r3 = com.bytedance.sdk.openadsdk.core.n.h()     // Catch: all -> 0x0018
            if (r3 == 0) goto L_0x0018
            boolean r4 = r3.C()     // Catch: all -> 0x0018
            int r1 = r3.D()     // Catch: all -> 0x0016
            int r2 = r3.E()     // Catch: all -> 0x0016
            goto L_0x0019
        L_0x0016:
            goto L_0x0019
        L_0x0018:
            r4 = 0
        L_0x0019:
            if (r4 != 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            r2 = 60000(0xea60, float:8.4078E-41)
            int r1 = r1 * r2
            com.ss.android.socialbase.appdownloader.d r2 = com.ss.android.socialbase.appdownloader.d.m()
            r2.b(r0)
            com.ss.android.socialbase.appdownloader.d r2 = com.ss.android.socialbase.appdownloader.d.m()
            r2.a(r0)
            com.ss.android.socialbase.appdownloader.d r2 = com.ss.android.socialbase.appdownloader.d.m()
            long r3 = (long) r1
            r2.a(r3)
            com.ss.android.socialbase.appdownloader.d r2 = com.ss.android.socialbase.appdownloader.d.m()
            r2.b(r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "\udcca궊超ﾑ\udcdd귘"
            java.lang.String r3 = m2028(r3)
            java.lang.String r3 = r3.intern()
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = "\udc85귅趄ﾖ\udcc4궀跍"
            java.lang.String r0 = m2028(r0)
            java.lang.String r0 = r0.intern()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "\udce5권趒ﾷ\udcc6궉趔ﾚ\udcdb"
            java.lang.String r1 = m2028(r1)
            java.lang.String r1 = r1.intern()
            com.bytedance.sdk.openadsdk.utils.s.b(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.downloadnew.a.d.h():void");
    }

    /* renamed from: ًٍََََُُِِِِّّّّْْٜٜٟٟٕٟٓٞٗٓٚٝٛ٘ٙ٘٘ٛٚٝٙٗ  reason: not valid java name and contains not printable characters */
    private static int m2027(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1733505643;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍََُِِِِّْٟٕٜٜٖٕٖٛٝ٘ٝٞٛٝٚٛٛٞ٘ٚٛٛ٘ٚٝٗٗ  reason: not valid java name and contains not printable characters */
    private static String m2028(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56489));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44517));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36336));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static void c(Context context) {
        g gVar = new g(context);
        gVar.a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.g(context));
        f.a(gVar);
    }

    private static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        Context origApplicationContext = StubApp.getOrigApplicationContext(context.getApplicationContext());
        String packageName = origApplicationContext.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "";
        }
        h();
        b a2 = j.a(origApplicationContext).a();
        if (a2 == null) {
            return false;
        }
        b a3 = a2.a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.d(origApplicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.b(origApplicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.f(origApplicationContext)).a(new c(origApplicationContext)).a(new e(origApplicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.a(origApplicationContext)).a(new a.C0283a().b(m2028("\udc98귑跃").intern()).a(m2028("\udcc6궕趕ﾑ\udcf6궋趕ﾈ\udcda").intern()).c(m2028("\udc9b귋跇\uffd1\udc9c귋跄").intern()).d(String.valueOf(2754)).a());
        a3.a(packageName + m2028("\udc87궱趤ﾹ\udcc0궉趕ﾯ\udcdb궊趆ﾖ\udccd궀趂").intern());
        com.ss.android.socialbase.appdownloader.d.m().a(true);
        c(origApplicationContext);
        j.a(origApplicationContext).d().a(1);
        return true;
    }

    public static void a() {
        File externalFilesDir;
        String str = null;
        try {
            boolean z = f3032e;
            String intern = m2028("\udce5권趒ﾷ\udcc6궉趔ﾚ\udcdb").intern();
            if (z && !f()) {
                File file = new File(e().getCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                file.mkdirs();
                str = file.getPath();
                if (!TextUtils.isEmpty(str)) {
                    Runtime runtime = Runtime.getRuntime();
                    runtime.exec(m2028("\udcca궍趝ﾐ\udccd귅跇\uffc8\udc9e귅").intern() + str);
                }
            }
            if (TextUtils.isEmpty(str)) {
                if (m2028("\udcc4궊超ﾑ\udcdd궀趔").intern().equals(Environment.getExternalStorageState()) && (externalFilesDir = e().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) != null) {
                    str = externalFilesDir.getPath();
                }
                if (TextUtils.isEmpty(str)) {
                    File file2 = new File(e().getFilesDir(), Environment.DIRECTORY_DOWNLOADS);
                    file2.mkdirs();
                    str = file2.getPath();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                f3028a = str;
            }
            s.b(intern, m2028("\udcd9궄趄ﾗ\udc93귅").intern() + String.valueOf(f3028a));
        } catch (Throwable unused) {
        }
    }

    public static void a(int i2) {
        Map<Integer, a.AbstractC0070a> map = f3031d;
        if (map != null) {
            map.remove(Integer.valueOf(i2));
        }
    }

    public static void a(int i2, a.AbstractC0070a aVar) {
        if (aVar != null) {
            if (f3031d == null) {
                f3031d = Collections.synchronizedMap(new WeakHashMap());
            }
            f3031d.put(Integer.valueOf(i2), aVar);
        }
    }

    public static boolean a(String str, String str2, com.bytedance.sdk.openadsdk.core.e.k kVar, Object obj) {
        Map<Integer, a.AbstractC0070a> g2;
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && kVar != null && (g2 = g()) != null) {
            for (Map.Entry<Integer, a.AbstractC0070a> entry : g2.entrySet()) {
                int intValue = entry.getKey().intValue();
                a.AbstractC0070a value = entry.getValue();
                if (value != null) {
                    boolean a2 = value.a(intValue, kVar, str, str2, obj);
                    if (!z && !a2) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            List<com.ss.android.socialbase.downloader.f.c> b2 = com.ss.android.socialbase.appdownloader.d.m().b(context);
            if (!b2.isEmpty()) {
                for (com.ss.android.socialbase.downloader.f.c cVar : b2) {
                    if (cVar != null && str.equals(cVar.t0())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
