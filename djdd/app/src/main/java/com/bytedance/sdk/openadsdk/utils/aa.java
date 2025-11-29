package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: RomUtils.java */
/* loaded from: classes.dex */
public class aa {

    /* renamed from: c  reason: collision with root package name */
    private static final CharSequence f3470c = m2405("ꝶ굵ꑰﾆ").intern();

    /* renamed from: d  reason: collision with root package name */
    private static final CharSequence f3471d = m2405("Ꝥ굷ꑷﾘꝪ").intern();

    /* renamed from: e  reason: collision with root package name */
    private static final CharSequence f3472e = m2405("ꝣ굯ꑰﾋꝪ굯ꑽﾗ").intern();

    /* renamed from: f  reason: collision with root package name */
    private static ExecutorService f3473f = Executors.newSingleThreadExecutor();

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3468a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f3469b = false;

    /* compiled from: RomUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Callable<String> {

        /* renamed from: a  reason: collision with root package name */
        private String f3474a;

        public a(String str) {
            this.f3474a = str;
        }

        /* renamed from: ًٌٍٍَُُُِّْٟٕٕٕٖٕٕٟٚٙٗٝ٘ٚٓ٘ٔٝٗ٘ٝ٘ٝٗ٘ٞٚٞٞ  reason: not valid java name and contains not printable characters */
        private static String m2407(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39020));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38075));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35067));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَُُُُُِِِّّّّْْْْْٜٕٖٜٜ٘ٔ٘ٚٙٓٚٞٚٓٞٛٛ  reason: not valid java name and contains not printable characters */
        private static int m2408(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1916605224;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public String call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            String c2 = aa.c(this.f3474a);
            String intern = m2407("頾铔袖ﾪ領铒袗ﾌ").intern();
            s.b(intern, m2407("頜铉袔ﾏ頉铉袏ﾆ顖").intern() + c2 + m2407("顀铜袞ﾋ頿铂袈ﾋ頉铖被ﾍ頃铋袞ﾍ領铂裛ﾊ頟铞裛ﾋ項铖袞\uffdf顖").intern() + (System.currentTimeMillis() - currentTimeMillis));
            if (!TextUtils.isEmpty(c2)) {
                try {
                    boolean b2 = b.b();
                    String intern2 = m2407("頞铔袖ﾠ頜铉袔ﾏ頉铉袏ﾆ頳铒袕ﾙ頃").intern();
                    String intern3 = m2407("頞铔袖ﾠ項铕袝ﾐ").intern();
                    if (b2) {
                        s.d(intern, m2407("頿铫袶ﾊ頀铏袒ﾷ頉铗袋ﾚ頞钖袜ﾚ領铫袉ﾐ頜铞袉ﾋ頕铽袉ﾐ頁铨被ﾲ頙铗袏ﾖ頤铞袗ﾏ頉铉裁").intern() + c2);
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern3, intern2, c2);
                    } else {
                        s.d(intern, m2407("頿铫裖ﾘ頉铏被ﾍ頃铋袞ﾍ領铂袽ﾍ頃铖袨ﾯ顖").intern() + c2);
                        ab.a(intern3, n.a()).a(intern2, c2);
                    }
                } catch (Throwable unused) {
                }
            }
            return c2;
        }
    }

    public static String a() {
        if (o()) {
            return p();
        }
        if (e()) {
            return l();
        }
        if (b()) {
            return q();
        }
        if (r()) {
            return s();
        }
        String m = m();
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        if (g()) {
            return f();
        }
        if (h()) {
            return i();
        }
        if (d()) {
            return c();
        }
        String j2 = j();
        return !TextUtils.isEmpty(j2) ? j2 : Build.DISPLAY;
    }

    public static String c() {
        return d(m2405("ꝷ굵ꐰﾝꝰ굳ꑲﾛꜫ굯ꑷﾉꝠ굨ꑭﾖꝪ굴").intern()) + m2405("Ꝛ").intern() + Build.DISPLAY;
    }

    public static boolean d() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains(m2405("Ꜷ괬ꐮ").intern()) || lowerCase.contains(m2405("ꝴ굳ꑵﾊ").intern());
    }

    public static boolean e() {
        if (!f3469b) {
            try {
                if (Class.forName(m2405("Ꝩ굳ꑫﾖꜫ굵ꑭ\uffd1ꝇ굯ꑷﾓꝡ").intern()) != null) {
                    f3468a = true;
                    f3469b = true;
                    return f3468a;
                }
            } catch (Exception unused) {
            }
            f3469b = true;
        }
        return f3468a;
    }

    public static String f() {
        return d(m2405("ꝷ굵ꐰﾉꝬ구ꑱ\uffd1Ꝫ굩ꐰﾝꝰ굳ꑲﾛꜫ굾ꑷﾌꝵ굶ꑿﾆꜫ굳ꑺ").intern()) + m2405("Ꝛ").intern() + d(m2405("ꝷ굵ꐰﾉꝬ구ꑱ\uffd1ꝵ굨ꑱﾛꝰ굹ꑪ\uffd1ꝳ굿ꑬﾌꝬ굵ꑰ").intern());
    }

    public static boolean g() {
        String d2 = d(m2405("ꝷ굵ꐰﾉꝬ구ꑱ\uffd1Ꝫ굩ꐰﾝꝰ굳ꑲﾛꜫ굾ꑷﾌꝵ굶ꑿﾆꜫ굳ꑺ").intern());
        return !TextUtils.isEmpty(d2) && d2.toLowerCase().contains(f3472e);
    }

    public static boolean h() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(f3471d);
    }

    public static String i() {
        return Build.DISPLAY + m2405("Ꝛ").intern() + d(m2405("ꝷ굵ꐰﾘꝫ괴ꑭﾉꜫ구ꑻﾍꝶ굳ꑱﾑ").intern());
    }

    public static String j() {
        if (!k()) {
            return "";
        }
        return m2405("Ꝡ굯ꑷﾠ").intern() + d(m2405("ꝷ굵ꐰﾓꝠ굮ꑨ\uffd1ꝷ굿ꑲﾚꝤ굩ꑻ\uffd1ꝳ굿ꑬﾌꝬ굵ꑰ").intern()) + m2405("Ꝛ").intern() + Build.DISPLAY;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(d(m2405("ꝷ굵ꐰﾓꝠ굮ꑨ\uffd1ꝷ굿ꑲﾚꝤ굩ꑻ\uffd1ꝳ굿ꑬﾌꝬ굵ꑰ").intern()));
    }

    public static String l() {
        if (!e()) {
            return "";
        }
        return m2405("Ꝩ굳ꑫﾖꝚ").intern() + d(m2405("ꝷ굵ꐰﾒꝬ굯ꑷ\uffd1ꝰ굳ꐰﾉꝠ굨ꑭﾖꝪ굴ꐰﾑꝤ굷ꑻ").intern()) + m2405("Ꝛ").intern() + Build.VERSION.INCREMENTAL;
    }

    public static String m() {
        String n = n();
        if (n == null || !n.toLowerCase().contains(m2405("Ꝡ굷ꑱﾋꝬ굵ꑰﾊꝬ").intern())) {
            return "";
        }
        return n + m2405("Ꝛ").intern() + Build.DISPLAY;
    }

    public static String n() {
        return d(m2405("ꝷ굵ꐰﾝꝰ굳ꑲﾛꜫ구ꑻﾍꝶ굳ꑱﾑꜫ굿ꑳﾊꝬ").intern());
    }

    public static boolean o() {
        String str = Build.MANUFACTURER;
        String intern = m2405("ꝶ굷ꑿﾍꝱ굳ꑭﾞꝫ").intern();
        return intern.equalsIgnoreCase(str) || intern.equalsIgnoreCase(Build.BRAND);
    }

    public static String p() {
        if (o()) {
            try {
                String d2 = d(m2405("ꝷ굵ꐰﾌꝨ굻ꑬﾋꝬ굩ꑿﾑꜫ구ꑻﾍꝶ굳ꑱﾑ").intern());
                return m2405("ꝶ굷ꑿﾍꝱ굳ꑭﾞꝫ굅").intern() + d2;
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String q() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains(m2405("ꝣ굶ꑧﾒꝠ").intern())) ? "" : str;
    }

    public static boolean r() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(m2405("Ꝫ굪ꑮﾐ").intern());
    }

    public static String s() {
        if (!r()) {
            return "";
        }
        return m2405("Ꝧ굵ꑲﾐꝷ굵ꑭﾠ").intern() + d(m2405("ꝷ굵ꐰﾝꝰ굳ꑲﾛꜫ구ꑻﾍꝶ굳ꑱﾑꜫ굵ꑮﾏꝪ굨ꑱﾒ").intern()) + m2405("Ꝛ").intern() + Build.DISPLAY;
    }

    public static boolean t() {
        try {
            boolean isEmpty = TextUtils.isEmpty(Build.BRAND);
            String intern = m2405("ꝭ굯ꑿﾈꝠ굳").intern();
            if (isEmpty || !Build.BRAND.toLowerCase().startsWith(intern)) {
                if (TextUtils.isEmpty(Build.MANUFACTURER)) {
                    return false;
                }
                if (!Build.MANUFACTURER.toLowerCase().startsWith(intern)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String u() {
        try {
            boolean b2 = b.b();
            String intern = m2405("ꝗ굵ꑳﾪꝱ굳ꑲﾌ").intern();
            String intern2 = m2405("ꝷ굵ꑳﾠꝵ굨ꑱﾏꝠ굨ꑪﾆꝚ굳ꑰﾙꝪ").intern();
            String intern3 = m2405("ꝷ굵ꑳﾠꝬ굴ꑸﾐ").intern();
            if (b2) {
                String b3 = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern3, intern2, "");
                s.c(intern, m2405("Ꝣ굿ꑪ\uffdfꝕ굨ꑱﾏꝠ굨ꑪﾆꜥ굜ꑬﾐꝨ괺ꑍﾯꝈ굯ꑲﾋꝬ굒ꑻﾓꝵ굿ꑬ\uffd1ꜫ괴").intern() + b3);
                return b3;
            }
            String b4 = ab.a(intern3, n.a()).b(intern2, "");
            s.c(intern, m2405("Ꝣ굿ꑪ\uffdfꝕ굨ꑱﾏꝠ굨ꑪﾆꜥ굜ꑬﾐꝨ괺ꑍﾯꜫ괴ꐰￂ").intern() + b4);
            return b4;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ًٌٌٍٍٍَُُُِِْْْْٕٕٖٜٟٛٞٔٞ٘ٚٚٞٛٞٚٗٔٓ٘ٞٚٞٞ  reason: not valid java name and contains not printable characters */
    private static String m2405(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42757));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44314));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42014));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍُُُِِِِّّْْٜٟٜٕٕٟٕٕٖٖٖٜٛٚٝٞٝٚٔٗ٘ٙٚ  reason: not valid java name and contains not printable characters */
    private static int m2406(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1929861750;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean b() {
        return Build.DISPLAY.contains(m2405("ꝃ굶ꑧﾒꝠ").intern()) || Build.USER.equals(m2405("ꝣ굶ꑧﾒꝠ").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) {
        Throwable th;
        String intern = m2405("Ꝁ굢ꑽﾚꝵ굮ꑷﾐꝫ괺ꑩﾗꝬ굶ꑻ\uffdfꝦ굶ꑱﾌꝬ굴ꑹ\uffdfꝌ굴ꑮﾊꝱ굉ꑪﾍꝠ굻ꑳ").intern();
        String intern2 = m2405("ꝑ굵ꑱﾓꝐ굮ꑷﾓꝶ").intern();
        String str2 = "";
        BufferedReader bufferedReader = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            Process exec = runtime.exec(m2405("Ꝣ굿ꑪﾏꝷ굵ꑮ\uffdf").intern() + str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader2.readLine();
                exec.destroy();
                try {
                    bufferedReader2.close();
                } catch (IOException e2) {
                    s.c(intern2, intern, e2);
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                try {
                    s.c(intern2, m2405("Ꝑ굴ꑿﾝꝩ굿ꐾﾋꝪ괺ꑬﾚꝤ굾ꐾﾌꝼ굩ꑮﾍꝪ굪ꐾ").intern() + str, th);
                    return str2;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            s.c(intern2, intern, e3);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String d(java.lang.String r5) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = u()     // Catch: all -> 0x0028
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x0026
            if (r2 == 0) goto L_0x0026
            com.bytedance.sdk.openadsdk.utils.aa$a r2 = new com.bytedance.sdk.openadsdk.utils.aa$a     // Catch: all -> 0x0026
            r2.<init>(r5)     // Catch: all -> 0x0026
            java.util.concurrent.FutureTask r5 = new java.util.concurrent.FutureTask     // Catch: all -> 0x0026
            r5.<init>(r2)     // Catch: all -> 0x0026
            java.util.concurrent.ExecutorService r2 = com.bytedance.sdk.openadsdk.utils.aa.f3473f     // Catch: all -> 0x0026
            r2.execute(r5)     // Catch: all -> 0x0026
            r2 = 1
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS     // Catch: all -> 0x0026
            java.lang.Object r5 = r5.get(r2, r4)     // Catch: all -> 0x0026
            java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x0026
            goto L_0x0029
        L_0x0026:
            r5 = r1
            goto L_0x0029
        L_0x0028:
            r5 = r0
        L_0x0029:
            if (r5 != 0) goto L_0x002c
            return r0
        L_0x002c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.aa.d(java.lang.String):java.lang.String");
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = n();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(m2405("Ꝡ굷ꑱﾋꝬ굵ꑰﾊꝬ").intern())) || t();
    }
}
