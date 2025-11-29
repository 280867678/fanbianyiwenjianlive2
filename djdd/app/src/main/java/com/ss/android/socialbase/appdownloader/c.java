package com.ss.android.socialbase.appdownloader;

import a.b.a.g0;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.stub.StubApp;
import d.l.b.a.a;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppDownloadUtils.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static NotificationChannel f5766a;

    private static String a(long j2, long j3, String str) {
        double d2 = j2;
        if (j3 > 1) {
            double d3 = j3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            d2 /= d3;
        }
        return new DecimalFormat(m4899("晼ඨꗐￜ").intern()).format(d2) + m4899("晿").intern() + str;
    }

    public static boolean b(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (!jSONObject.optBoolean(m4899("昽\u0defꖝﾛ昀\u0de7ꖃﾏ").intern(), false)) {
            if (jSONObject.optBoolean(m4899("显ෳꖇﾐ昀\u0defꖝﾌ昫\u0de7ꖟﾓ昀\u0df1ꖚﾋ昷ෙꖝﾐ昫\u0defꖕﾖ昼\u0de7ꖇﾖ昰\u0de8").intern(), true)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return new JSONObject(str).optBoolean(m4899("显ෳꖇﾐ昀\u0defꖝﾌ昫\u0de7ꖟﾓ昀\u0df1ꖚﾋ昷\u0de9ꖆﾋ昀\u0de8ꖜﾋ昶\u0de0ꖚﾜ显ෲꖚﾐ昱").intern(), false);
    }

    public static boolean d(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m4899("显\u0df6ꖃﾓ昶\u0de5ꖒﾋ昶\u0de9ꖝ\uffd0昩\u0de8ꖗ\uffd1显\u0de8ꖗﾍ昰\u0defꖗ\uffd1是\u0de7ꖐﾔ显\u0de1ꖖￒ显෴ꖐﾗ昶\u0df0ꖖ").intern());
    }

    /* renamed from: ًًًٍٍٍَُُِّّّٖٕٖٜٖٕٟٟٖ٘ٙٔٙٝٙٚٗٓٞٗ٘ٙٙٓٙٛٛ  reason: not valid java name and contains not printable characters */
    private static int m4898(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1606743822;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَُِِّّّّْْْْْٖٖٕٜٖٟٖٖٟٟ٘٘٘ٗ٘ٓٔٗ٘ٞٝ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m4899(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26207));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3462));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42483));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(long j2) {
        long[] jArr = {1099511627776L, 1073741824, a.DEFAULT_MAX_FILE_LENGTH, 1024, 1};
        String[] strArr = {m4899("昋හ").intern(), m4899("昘හ").intern(), m4899("昒හ").intern(), m4899("昔හ").intern(), m4899("昝").intern()};
        if (j2 < 1) {
            return m4899("景ඦ").intern() + strArr[strArr.length - 1];
        }
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long j3 = jArr[i2];
            if (j2 >= j3) {
                return a(j2, j3, strArr[i2]);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006d, code lost:
        if (r1 != null) goto L_0x006f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x006f, code lost:
        r1.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0073, code lost:
        if (r1 != null) goto L_0x006f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r6) {
        /*
            java.lang.String r0 = "显\u0de8ꖗﾍ昰\u0defꖗ"
            java.lang.String r0 = m4899(r0)
            java.lang.String r0 = r0.intern()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r3 = 20
            if (r1 <= r3) goto L_0x0076
            if (r6 != 0) goto L_0x0014
            goto L_0x0076
        L_0x0014:
            r1 = 0
            java.lang.String r3 = "显\u0df6ꖃﾛ昰\u0df1ꖝﾓ昰\u0de7ꖗﾚ昭ෙꖝﾐ昫\u0defꖕﾖ昼\u0de7ꖇﾖ昰\u0de8ꖬﾋ昶ෲꖟﾚ昀\u0de5ꖜﾓ昰෴"
            java.lang.String r3 = m4899(r3)     // Catch: all -> 0x0073
            java.lang.String r3 = r3.intern()     // Catch: all -> 0x0073
            int r3 = com.ss.android.socialbase.appdownloader.k.e(r6, r3)     // Catch: all -> 0x0073
            android.content.res.Resources r4 = r6.getResources()     // Catch: all -> 0x0073
            int r3 = r4.getColor(r3)     // Catch: all -> 0x0073
            java.lang.String r4 = "昫\u0de3ꖋﾋ昜\u0de9ꖟﾐ昭"
            java.lang.String r4 = m4899(r4)     // Catch: all -> 0x0073
            java.lang.String r4 = r4.intern()     // Catch: all -> 0x0073
            int r4 = com.ss.android.socialbase.appdownloader.k.b(r6, r4, r0)     // Catch: all -> 0x0073
            java.lang.String r5 = "昫\u0de3ꖋﾋ昌\u0defꖉﾚ"
            java.lang.String r5 = m4899(r5)     // Catch: all -> 0x0073
            java.lang.String r5 = r5.intern()     // Catch: all -> 0x0073
            int r0 = com.ss.android.socialbase.appdownloader.k.b(r6, r5, r0)     // Catch: all -> 0x0073
            r5 = 2
            int[] r5 = new int[r5]     // Catch: all -> 0x0073
            r5[r2] = r4     // Catch: all -> 0x0073
            r4 = 1
            r5[r4] = r0     // Catch: all -> 0x0073
            java.lang.String r0 = "显\u0df6ꖃﾛ昰\u0df1ꖝﾓ昰\u0de7ꖗﾚ昭ෙꖀﾋ昦\u0deaꖖﾠ昱\u0de9ꖇﾖ昹\u0defꖐﾞ昫\u0defꖜﾑ昀ෲꖚﾋ昳\u0de3"
            java.lang.String r0 = m4899(r0)     // Catch: all -> 0x0073
            java.lang.String r0 = r0.intern()     // Catch: all -> 0x0073
            int r0 = com.ss.android.socialbase.appdownloader.k.c(r6, r0)     // Catch: all -> 0x0073
            android.content.res.TypedArray r1 = r6.obtainStyledAttributes(r0, r5)     // Catch: all -> 0x0073
            int r6 = r1.getColor(r2, r2)     // Catch: all -> 0x0073
            if (r3 != r6) goto L_0x006d
            if (r1 == 0) goto L_0x006c
            r1.recycle()     // Catch: all -> 0x006c
        L_0x006c:
            return r4
        L_0x006d:
            if (r1 == 0) goto L_0x0076
        L_0x006f:
            r1.recycle()     // Catch: all -> 0x0076
            goto L_0x0076
        L_0x0073:
            if (r1 == 0) goto L_0x0076
            goto L_0x006f
        L_0x0076:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.c.b(android.content.Context):boolean");
    }

    @TargetApi(26)
    public static String c(@g0 Context context) {
        String intern = m4899("普භꗂￎ普භ").intern();
        try {
            if (f5766a == null) {
                f5766a = new NotificationChannel(intern, m4899("昼\u0deeꖒﾑ昱\u0de3ꖟﾠ显\u0df6ꖃﾛ昰\u0df1ꖝﾓ昰\u0de7ꖗﾚ昭").intern(), 3);
                f5766a.setSound(null, null);
                f5766a.setShowBadge(false);
                ((NotificationManager) context.getSystemService(m4899("昱\u0de9ꖇﾖ昹\u0defꖐﾞ昫\u0defꖜﾑ").intern())).createNotificationChannel(f5766a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return intern;
    }

    public static int a(Context context, int i2, boolean z) {
        com.ss.android.socialbase.downloader.f.c g2 = f.a(context).g(i2);
        if (g2 == null || TextUtils.isEmpty(g2.z()) || !g2.z().equals(m4899("显\u0df6ꖃﾓ昶\u0de5ꖒﾋ昶\u0de9ꖝ\uffd0昩\u0de8ꖗ\uffd1显\u0de8ꖗﾍ昰\u0defꖗ\uffd1是\u0de7ꖐﾔ显\u0de1ꖖￒ显෴ꖐﾗ昶\u0df0ꖖ").intern())) {
            return 2;
        }
        int[] iArr = {0};
        Intent a2 = a(context, i2, z, iArr);
        if (a2 == null) {
            return (iArr.length == 1 && iArr[0] == 1) ? 2 : 0;
        }
        d.f a3 = d.m().a();
        int i3 = 268435456;
        if ((a3 == null || !(a3 instanceof d.C0139d)) ? true : ((d.C0139d) a3).b()) {
            i3 = 268959744;
        }
        a2.addFlags(i3);
        try {
            context.startActivity(a2);
            return 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int a() {
        return d.m().e() ? 16384 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.net.Uri a(int r1, d.k.a.d.a.d.x r2, android.content.Context r3, java.lang.String r4, java.io.File r5) {
        /*
            if (r2 == 0) goto L_0x000b
            java.lang.String r1 = r5.getAbsolutePath()     // Catch: all -> 0x001e
            android.net.Uri r1 = r2.a(r4, r1)     // Catch: all -> 0x001e
            goto L_0x001f
        L_0x000b:
            com.ss.android.socialbase.appdownloader.d r2 = com.ss.android.socialbase.appdownloader.d.m()
            com.ss.android.socialbase.appdownloader.d$i r2 = r2.d()
            if (r2 == 0) goto L_0x001e
            java.lang.String r0 = r5.getAbsolutePath()     // Catch: all -> 0x001e
            android.net.Uri r1 = r2.a(r1, r4, r0)     // Catch: all -> 0x001e
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 != 0) goto L_0x003b
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x0037
            r0 = 24
            if (r2 < r0) goto L_0x0032
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x0037
            if (r2 != 0) goto L_0x0032
            android.net.Uri r1 = android.support.v4.content.FileProvider.getUriForFile(r3, r4, r5)     // Catch: all -> 0x0037
            goto L_0x003b
        L_0x0032:
            android.net.Uri r1 = android.net.Uri.fromFile(r5)     // Catch: all -> 0x0037
            goto L_0x003b
        L_0x0037:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.c.a(int, d.k.a.d.a.d.x, android.content.Context, java.lang.String, java.io.File):android.net.Uri");
    }

    private static Intent a(Context context, int i2, boolean z, int[] iArr) {
        Intent intent;
        boolean z2;
        com.ss.android.socialbase.downloader.f.c g2 = f.a(context).g(i2);
        if (g2 != null && !TextUtils.isEmpty(g2.u0()) && !TextUtils.isEmpty(g2.r0())) {
            File file = new File(g2.u0(), g2.r0());
            if (file.exists() && file.getPath().startsWith(context.getCacheDir().toString())) {
                try {
                    Runtime.getRuntime().exec(m4899("昼\u0deeꖞﾐ昻ඦꗄ\uffc8晨ඦ").intern() + file.getAbsolutePath());
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), a());
            if (a(context, g2.u0(), g2.r0())) {
                intent = packageArchiveInfo != null ? packageManager.getLaunchIntentForPackage(packageArchiveInfo.packageName) : null;
                z2 = false;
            } else {
                Uri a2 = a(i2, f.a(context).l(i2), context, d.m().c(), file);
                if (a2 != null && file.exists()) {
                    if (!TextUtils.isEmpty(g2.J0()) && packageArchiveInfo != null && !packageArchiveInfo.packageName.equals(g2.J0())) {
                        d.g b2 = d.m().b();
                        if (b2 != null) {
                            b2.a(i2, 8, g2.J0(), packageArchiveInfo.packageName, "");
                            if (b2.a()) {
                                return null;
                            }
                        }
                        d.k.a.d.a.d.g0 h2 = f.a(context).h(i2);
                        if (h2 != null) {
                            h2.a(8, g2, packageArchiveInfo.packageName, "");
                            d.f a3 = d.m().a();
                            if ((a3 instanceof d.C0139d) && ((d.C0139d) a3).c()) {
                                return null;
                            }
                        }
                    }
                    intent = new Intent(m4899("显\u0de8ꖗﾍ昰\u0defꖗ\uffd1昶\u0de8ꖇﾚ昱ෲꗝﾞ昼ෲꖚﾐ昱ඨꖥﾶ昚ෑ").intern());
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.addFlags(1);
                    }
                    intent.setDataAndType(a2, m4899("显\u0df6ꖃﾓ昶\u0de5ꖒﾋ昶\u0de9ꖝ\uffd0昩\u0de8ꖗ\uffd1显\u0de8ꖗﾍ昰\u0defꖗ\uffd1是\u0de7ꖐﾔ显\u0de1ꖖￒ显෴ꖐﾗ昶\u0df0ꖖ").intern());
                    d.g b3 = d.m().b();
                    z2 = b3 != null ? b3.a(i2, z) : false;
                    d.k.a.d.a.d.g0 h3 = f.a(context).h(i2);
                    if (h3 != null) {
                        z2 = h3.a(z);
                    }
                }
            }
            int i3 = z2 ? 1 : 0;
            char c2 = z2 ? 1 : 0;
            char c3 = z2 ? 1 : 0;
            char c4 = z2 ? 1 : 0;
            char c5 = z2 ? 1 : 0;
            iArr[0] = i3;
            if (z2) {
                return null;
            }
            return intent;
        }
        return null;
    }

    public static boolean a(com.ss.android.socialbase.downloader.f.c cVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(cVar.J0()) || !str.equals(cVar.J0())) {
            return !TextUtils.isEmpty(cVar.r0()) && a(b.y(), cVar, str);
        }
        return true;
    }

    public static boolean a(Context context, com.ss.android.socialbase.downloader.f.c cVar, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null) {
            return false;
        }
        try {
            File file = new File(cVar.u0(), cVar.r0());
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), a())) == null || !packageArchiveInfo.packageName.equals(str)) {
                return false;
            }
            int i2 = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str, a());
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i2 == packageInfo.versionCode;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean a(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str, str2);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), a())) == null) {
                return false;
            }
            String str3 = packageArchiveInfo.packageName;
            int i2 = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str3, a());
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i2 <= packageInfo.versionCode;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (!TextUtils.isEmpty(lastPathSegment)) {
            str2 = lastPathSegment;
        } else if (TextUtils.isEmpty(str2)) {
            str2 = m4899("昻\u0de3ꖕﾞ昪\u0deaꖇ\uffd1显\u0df6ꖘ").intern();
        }
        if (!d(str3)) {
            return str2;
        }
        String intern = m4899("晱\u0de7ꖃﾔ").intern();
        if (str2.endsWith(intern)) {
            return str2;
        }
        return str2 + intern;
    }

    public static String a(Context context) {
        File file;
        String str = "";
        Context origApplicationContext = StubApp.getOrigApplicationContext(context.getApplicationContext());
        try {
            str = Environment.getExternalStorageState();
        } catch (IncompatibleClassChangeError | NullPointerException unused) {
        }
        if (m4899("昲\u0de9ꖆﾑ昫\u0de3ꖗ").intern().equals(str)) {
            file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } else {
            file = origApplicationContext.getFilesDir();
        }
        if (file != null) {
            if (file.exists()) {
                if (!file.isDirectory()) {
                    throw new IllegalStateException(file.getAbsolutePath() + m4899("晿\u0de7ꖟﾍ昺\u0de7ꖗﾆ晿\u0de3ꖋﾖ昬ෲꖀ\uffdf显\u0de8ꖗ\uffdf昶\u0df5ꗓﾑ昰ෲꗓﾞ晿\u0de2ꖚﾍ昺\u0de5ꖇﾐ昭\u0dff").intern());
                }
            } else if (!file.mkdirs()) {
                throw new IllegalStateException(m4899("昊\u0de8ꖒﾝ昳\u0de3ꗓﾋ昰ඦꖐﾍ昺\u0de7ꖇﾚ晿\u0de2ꖚﾍ昺\u0de5ꖇﾐ昭\u0dffꗉ\uffdf").intern() + file.getAbsolutePath());
            }
            return file.getAbsolutePath();
        }
        throw new IllegalStateException(m4899("昙\u0de7ꖚﾓ昺\u0de2ꗓﾋ昰ඦꖔﾚ昫ඦꖀﾋ昰෴ꖒﾘ昺ඦꖗﾖ昭\u0de3ꖐﾋ昰෴ꖊ").intern());
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return new JSONObject(str).optBoolean(m4899("昽\u0defꖝﾛ昀\u0de7ꖃﾏ").intern(), false);
    }

    public static int a(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == -2) {
            return 2;
        }
        if (i2 == 1) {
            return 4;
        }
        if (d.k.a.d.a.b.f.b(i2)) {
            return 1;
        }
        return d.k.a.d.a.b.f.a(i2) ? 3 : 0;
    }
}
