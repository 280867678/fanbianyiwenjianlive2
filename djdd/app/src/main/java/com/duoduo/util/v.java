package com.duoduo.util;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.Thread;
import java.util.Stack;

/* compiled from: KwExceptionHandler.java */
/* loaded from: classes.dex */
public final class v implements Thread.UncaughtExceptionHandler {
    public static final String CRASH_LOG_FILENAME = "crash.log";

    /* renamed from: a  reason: collision with root package name */
    private static final String f5008a = "KwExceptionHandler";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5009b = "v1";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5010c = "_v1.log";
    public static int currentPage = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f5011d = true;

    /* renamed from: g  reason: collision with root package name */
    private static byte[] f5014g;

    /* renamed from: i  reason: collision with root package name */
    private static volatile boolean f5016i;

    /* renamed from: j  reason: collision with root package name */
    private static volatile boolean f5017j;
    public static boolean lockScreenVisible;
    public static boolean nowPlayingVisible;

    /* renamed from: e  reason: collision with root package name */
    private static final String f5012e = i.a(8);

    /* renamed from: f  reason: collision with root package name */
    private static Stack<String> f5013f = new Stack<>();

    /* renamed from: h  reason: collision with root package name */
    private static StringBuilder f5015h = new StringBuilder(16384);
    public static long currentPageChangeTime = System.currentTimeMillis();
    public static boolean lowMemory = false;
    public static long topFragmentChangeTime = System.currentTimeMillis();

    /* compiled from: KwExceptionHandler.java */
    /* loaded from: classes.dex */
    static class a extends c.d {
        a() {
        }

        /* renamed from: ًًًٌٌٍٍٍٍُُُِّّّّّّْٕٕٖٖٖٞٗٚ٘ٗٞٔٙ٘ٝٛٙٙٚٞ  reason: not valid java name and contains not printable characters */
        private static String m4109(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42485));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41522));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40309));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَُُِِّْْْٜٖٕٜٖٕٕٖٕٔٝٙٞٞٚٓٓ٘ٛٛٚٚٗٙ٘  reason: not valid java name and contains not printable characters */
        private static int m4110(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-109019953);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            v.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwExceptionHandler.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        b() {
        }

        /* renamed from: ًًًٌٌٌٌٌٍٍٍٍٍَُُّّٕٟٖٖٜٜٖٗٔٙٔٛٗٔٞٞٓٙٔ٘ٓٞ  reason: not valid java name and contains not printable characters */
        private static int m4111(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 751551678;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٌٍٍََُِِّْْْٖٟٕٜٜٝ٘ٞٚٓٝٔٛٔٓٚٗٔٓٗٞ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m4112(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8976));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24611));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62517));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                v.c();
            } catch (Throwable unused) {
            }
            boolean unused2 = v.f5017j = false;
        }
    }

    public static void b() {
        f5014g = new byte[1048576];
        if (NetworkStateUtil.l()) {
            d();
        }
        if (!com.duoduo.util.b.IS_FORMAL && NetworkStateUtil.l()) {
            c.b().a(com.github.mjdev.libaums.g.c.TRANSFER_TIMEOUT, new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (f5012e == null) {
        }
    }

    private static void d() {
        String str = f5012e + m4107("\uf8db\ud8ccⱑﾌ\uf8d0\ud890ⱜﾐ\uf8df").intern();
        if (p.p(str)) {
            String b2 = r.b(new File(str));
            p.d(str);
            if (TextUtils.isEmpty(b2)) {
            }
        }
    }

    /* renamed from: ًًًًٌٍَُُُُُِِّْٖٜٕٙٗٚٞٝٞٚٔٛٓٛٞٝٞٙ٘ٚٙٝٝٞ  reason: not valid java name and contains not printable characters */
    private static String m4107(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63672));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55486));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11312));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍََِِّّْْْٜٜٖٖٕ٘ٔ٘ٛٛٓٝٝٗٔٛٗٝٚ٘ٔٚٔٓٝ  reason: not valid java name and contains not printable characters */
    private static int m4108(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-528309853);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        f5014g = null;
        try {
            System.gc();
            Thread.sleep(1000L);
            a(u.a(th), m4107("\uf8db\ud8ccⱑﾌ\uf8d0\ud890ⱜﾐ\uf8df").intern());
        } catch (Throwable unused) {
        }
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public static void a(String str) {
        try {
            String c2 = new t().c(m4107("\uf8c1\ud8c7ⱉﾆ\uf895\ud8f3ⱽￒ\uf8dc\ud8daⱯﾷ\uf8f0\ud893ⱝﾒ\uf895\ud8cdⱃ").intern());
            Stack<String> stack = f5013f;
            stack.push(c2 + str.replaceAll(m4107("\uf8b2").intern(), m4107("\uf8b5\ud8b4").intern()));
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2) {
        String str3;
        t tVar = new t();
        boolean isEmpty = TextUtils.isEmpty(str2);
        String intern = m4107("\uf8e7\ud8c8Ⰱ\uffd1\uf8d4\ud8d1ⱗ").intern();
        String intern2 = m4107("\uf8c1\ud8c7ⱉﾆ\uf895\ud8f3ⱽￒ\uf8dc\ud8daⱯﾷ\uf8f0\ud893ⱝﾒ\uf895\ud8cdⱃ").intern();
        if (isEmpty) {
            str3 = f5012e + tVar.c(intern2) + intern;
        } else {
            str3 = f5012e + str2;
        }
        String intern3 = m4107("\uf8b5\ud8b4").intern();
        String replaceAll = str.replaceAll(m4107("\uf8b2").intern(), intern3);
        boolean z = com.duoduo.util.b.IS_DEBUG;
        String intern4 = m4107("\uf8f3\ud8c9Ⱶﾇ\uf8db\ud8dbⱀﾋ\uf8d1\ud8d1ⱞﾷ\uf8d9\ud8d0ⱔﾓ\uf8dd\ud8cc").intern();
        if (z) {
            com.duoduo.util.v0.a.b(intern4, replaceAll);
        }
        try {
            StringBuilder sb = f5015h;
            sb.append(m4107("\uf8ec\ud8f7ⱽﾺ\uf882").intern());
            sb.append(tVar.c());
            StringBuilder sb2 = f5015h;
            sb2.append(intern3);
            sb2.append(m4107("\uf8ee\ud8fbⱢﾬ\uf8f1\ud8f1Ȿￅ").intern());
            sb2.append(com.duoduo.util.b.VERSION_CODE);
            StringBuilder sb3 = f5015h;
            sb3.append(intern3);
            sb3.append(m4107("\uf8f1\ud8f0Ɽﾺ\uf8ea\ud8e8ⱱﾳ\uf8e7\ud8e8Ⱶﾭ\uf882").intern());
            sb3.append(com.duoduo.util.b.INSTALL_SOURCE);
            StringBuilder sb4 = f5015h;
            sb4.append(intern3);
            sb4.append(m4107("\uf8ea\ud8ebⱾﾠ\uf8ec\ud8f7ⱽﾺ\uf890\ud8cdⰙￅ").intern());
            sb4.append((System.currentTimeMillis() - com.duoduo.util.b.START_TIME) / 1000);
            StringBuilder sb5 = f5015h;
            sb5.append(intern3);
            sb5.append(m4107("\uf8eb\ud8eaⱱﾭ\uf8ec\ud8e1Ɽﾶ\uf8f5\ud8fbⰊ").intern());
            sb5.append(com.duoduo.util.b.START_TIME);
            StringBuilder sb6 = f5015h;
            sb6.append(intern3);
            sb6.append(m4107("\uf8fb\ud8f1ⱦﾺ\uf8ea\ud8e1ⱹﾱ\uf8eb\ud8eaⱱﾳ\uf8f4\ud884").intern());
            sb6.append(com.duoduo.util.b.COVER_INSTALL);
            StringBuilder sb7 = f5015h;
            sb7.append(intern3);
            sb7.append(m4107("\uf8e8\ud8f6Ɀﾫ\uf8f7\ud8e1ⱽﾰ\uf8fc\ud8fbⱼￅ").intern());
            sb7.append(Build.MODEL);
            StringBuilder sb8 = f5015h;
            sb8.append(intern3);
            sb8.append(m4107("\uf8e8\ud8ecⱿﾻ\uf8ed\ud8fdⱤￅ").intern());
            sb8.append(Build.PRODUCT);
            StringBuilder sb9 = f5015h;
            sb9.append(intern3);
            sb9.append(m4107("\uf8fb\ud8eeⱥￅ").intern());
            sb9.append(Build.CPU_ABI);
            StringBuilder sb10 = f5015h;
            sb10.append(intern3);
            sb10.append(m4107("\uf8fe\ud8f1Ɫﾸ\uf8ea\ud8f1ⱥﾱ\uf8fc\ud884").intern());
            sb10.append(com.duoduo.util.b.IS_FORGROUND);
            StringBuilder sb11 = f5015h;
            sb11.append(intern3);
            sb11.append(m4107("\uf8fb\ud8ebⱢﾭ\uf8fd\ud8f0Ɽﾠ\uf8e8\ud8ffⱷﾺ\uf882").intern());
            sb11.append(currentPage);
            StringBuilder sb12 = f5015h;
            sb12.append(intern3);
            sb12.append(m4107("\uf8fb\ud8ebⱢﾭ\uf8fd\ud8f0Ɽﾠ\uf8e8\ud8ffⱷﾺ\uf8e7\ud8eaⰘﾒ\uf8cb\ud897Ⰺ").intern());
            sb12.append(System.currentTimeMillis() - currentPageChangeTime);
            StringBuilder sb13 = f5015h;
            sb13.append(intern3);
            sb13.append(m4107("\uf8fb\ud8ebⱢﾭ\uf8fd\ud8f0Ɽﾠ\uf8fe\ud8ecⱱﾸ\uf8f5\ud8fbⱾﾫ\uf8e7\ud8eaⰘﾒ\uf8cb\ud897Ⰺ").intern());
            sb13.append(System.currentTimeMillis() - topFragmentChangeTime);
            StringBuilder sb14 = f5015h;
            sb14.append(intern3);
            sb14.append(m4107("\uf8f6\ud8f1Ⱨﾯ\uf8f4\ud8ffⱩﾶ\uf8f6\ud8f9Ɐﾩ\uf8f1\ud8edⱹﾽ\uf8f4\ud8fbⰊ").intern());
            sb14.append(nowPlayingVisible);
            StringBuilder sb15 = f5015h;
            sb15.append(intern3);
            sb15.append(m4107("\uf8f4\ud8f1ⱳﾴ\uf8e7\ud8edⱳﾭ\uf8fd\ud8fbⱾﾠ\uf8ee\ud8f7Ᵽﾶ\uf8fa\ud8f2Ⱶￅ").intern());
            sb15.append(lockScreenVisible);
            StringBuilder sb16 = f5015h;
            sb16.append(intern3);
            sb16.append(m4107("\uf8f4\ud8f1Ⱨﾠ\uf8f5\ud8fbⱽﾰ\uf8ea\ud8e7Ⰺ").intern());
            sb16.append(lowMemory);
            StringBuilder sb17 = f5015h;
            sb17.append(intern3);
            sb17.append(m4107("\uf8fd\ud8e6ⱳﾺ\uf8e8\ud8eaⱹﾰ\uf8f6\ud884").intern());
            StringBuilder sb18 = f5015h;
            sb18.append(intern3);
            sb18.append(replaceAll);
        } catch (Throwable unused) {
        }
        int i2 = 0;
        while (!f5013f.isEmpty()) {
            try {
                StringBuilder sb19 = f5015h;
                sb19.append(intern3);
                sb19.append(m4107("\uf8f9\ud8faⱴﾶ\uf8ec\ud8f7Ɀﾱ\uf8f9\ud8f2ⱹﾱ\uf8fe\ud8f1Ⱀ").intern());
                i2++;
                sb19.append(i2);
                sb19.append(m4107("\uf882").intern());
                StringBuilder sb20 = f5015h;
                sb20.append(intern3);
                sb20.append(f5013f.pop());
            } catch (Throwable unused2) {
            }
        }
        f5015h.append(intern3);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
            r.a(fileOutputStream, f5015h.toString());
            fileOutputStream.close();
            if (com.duoduo.util.b.IS_DEBUG) {
                com.duoduo.util.v0.a.b(intern4, m4107("ꖑ똽䧕ꀨ꾐➤").intern() + str3);
            } else if (!com.duoduo.util.b.IS_FORMAL) {
                p.b(str3, f5012e + tVar.c(intern2) + intern);
                b(true);
                Thread.sleep(2000L);
            }
        } catch (Throwable unused3) {
        }
    }

    public static void b(boolean z) {
        if ((z || !f5016i) && !f5017j) {
            f5016i = true;
            f5017j = true;
            w.a(w.b.NET, new b());
        }
    }
}
