package com.bytedance.sdk.openadsdk.component.splash;

import a.b.a.d0;
import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.n;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.m;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.WeakHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SplashAdCacheManager.java */
/* loaded from: classes.dex */
public class a implements ai.a {

    /* renamed from: a  reason: collision with root package name */
    private static final Integer f1811a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final Integer f1812b = 2;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f1813c;

    /* renamed from: d  reason: collision with root package name */
    private Context f1814d;

    /* renamed from: g  reason: collision with root package name */
    private c f1817g;

    /* renamed from: h  reason: collision with root package name */
    private d f1818h;

    /* renamed from: e  reason: collision with root package name */
    private final ai f1815e = new ai(Looper.getMainLooper(), this);

    /* renamed from: f  reason: collision with root package name */
    private final WeakHashMap<Integer, b> f1816f = new WeakHashMap<>();

    /* renamed from: i  reason: collision with root package name */
    private final ScheduledExecutorService f1819i = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: j  reason: collision with root package name */
    private long f1820j = 0;

    /* renamed from: k  reason: collision with root package name */
    private long f1821k = 0;
    private AtomicBoolean l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SplashAdCacheManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.splash.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0059a {

        /* renamed from: a  reason: collision with root package name */
        boolean f1829a = true;

        /* renamed from: b  reason: collision with root package name */
        long f1830b = 0;

        /* renamed from: c  reason: collision with root package name */
        long f1831c = 0;

        /* renamed from: d  reason: collision with root package name */
        long f1832d = 0;

        C0059a() {
        }

        /* renamed from: ًٌٍٍٍٍٍََُُُِّّْٟٕٟٜٜٜٚٞٙٝ٘ٓٙٞٙٞٙٓ٘ٝٓٞٓٗ  reason: not valid java name and contains not printable characters */
        private static String m1181(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23306));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37890));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13098));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍَِِّْْْٜٖٖٜٖٕٟٜٕٕٖٟٖٗٞٛٙ٘ٓٔٔ٘ٗٝٙٙٗ  reason: not valid java name and contains not printable characters */
        private static int m1182(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2066185286;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: SplashAdCacheManager.java */
    /* loaded from: classes.dex */
    interface b {
        /* renamed from: ًًًٌٌٌٍٍُُُِّْْْْٕٟٜٜٕٜٜٚٞٞٙ٘٘ٗٗ٘ٞ٘ٔٓٔٔٓ  reason: not valid java name and contains not printable characters */
        private static int m1183(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1557749266);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍََََّّّْْْٖٕٜٟٟٟٕٟٕٟٖٛٓٛٗٞ٘ٚٙ٘ٔٚٓ٘ٓٞٚ  reason: not valid java name and contains not printable characters */
        private static String m1184(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17687));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13529));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 369));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(@g0 n nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SplashAdCacheManager.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        private File f1834b;

        public c(File file) {
            this.f1834b = file;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
            if (r3 == null) goto L_0x003a;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private byte[] b(java.io.File r6) {
            /*
                r5 = this;
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                r1 = 1024(0x400, float:1.435E-42)
                byte[] r1 = new byte[r1]
                r2 = 0
                java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0028, Exception -> 0x0033
                r3.<init>(r6)     // Catch: all -> 0x0028, Exception -> 0x0033
            L_0x000f:
                int r6 = r1.length     // Catch: all -> 0x0026, Exception -> 0x0034
                r2 = 0
                int r6 = r3.read(r1, r2, r6)     // Catch: all -> 0x0026, Exception -> 0x0034
                r4 = -1
                if (r6 == r4) goto L_0x001c
                r0.write(r1, r2, r6)     // Catch: all -> 0x0026, Exception -> 0x0034
                goto L_0x000f
            L_0x001c:
                r0.flush()     // Catch: all -> 0x0026, Exception -> 0x0034
                r0.close()     // Catch: IOException -> 0x003a
            L_0x0022:
                r3.close()     // Catch: IOException -> 0x003a
                goto L_0x003a
            L_0x0026:
                r6 = move-exception
                goto L_0x002a
            L_0x0028:
                r6 = move-exception
                r3 = r2
            L_0x002a:
                r0.close()     // Catch: IOException -> 0x0032
                if (r3 == 0) goto L_0x0032
                r3.close()     // Catch: IOException -> 0x0032
            L_0x0032:
                throw r6
            L_0x0033:
                r3 = r2
            L_0x0034:
                r0.close()     // Catch: IOException -> 0x003a
                if (r3 == 0) goto L_0x003a
                goto L_0x0022
            L_0x003a:
                byte[] r6 = r0.toByteArray()
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.splash.a.c.b(java.io.File):byte[]");
        }

        /* renamed from: ًٌٌٌُُُِْْْْْٖٜٖٕٖٟٟ٘ٝٔٛ٘ٔ٘ٔٔ٘ٝٝٙٞ٘ٔٙٗ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m1185(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 446434451;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍَََُُُُِِّْْٟٕٖٜٕٟٙٞٝٝٚٙٝٝٙٙٓ٘ٝٙٚ٘ٛٛ  reason: not valid java name and contains not printable characters */
        private static String m1186(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2466));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22108));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55713));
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
            k kVar;
            byte[] b2;
            Message obtainMessage = a.this.f1815e.obtainMessage();
            obtainMessage.what = 1;
            try {
                com.bytedance.sdk.openadsdk.core.e.a g2 = a.this.g();
                n nVar = new n(g2, null, null);
                if (!(g2 == null || g2.c() == null || g2.c().isEmpty() || (kVar = g2.c().get(0)) == null || !kVar.T() || (b2 = b(this.f1834b)) == null || b2.length == 0)) {
                    nVar.a(kVar);
                    nVar.a(b2);
                }
                obtainMessage.obj = nVar;
            } catch (Throwable unused) {
            }
            a.this.f1815e.sendMessage(obtainMessage);
            try {
                a.this.d();
            } catch (Throwable unused2) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(File file) {
            this.f1834b = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SplashAdCacheManager.java */
    /* loaded from: classes.dex */
    public static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private n f1835a;

        /* renamed from: b  reason: collision with root package name */
        private File f1836b;

        public d(n nVar, File file) {
            this.f1835a = nVar;
            this.f1836b = file;
        }

        private void b() {
            boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
            String intern = m1187("\uedb7항㨖ﾚ\ueda8핥㨃ﾓ\ued97합㨖ﾞ").intern();
            String intern2 = m1187("\uedae핸㨽ﾒ\uedbb핸㨇ﾍ\uedb3항㨎ﾲ\uedbf핸㨃").intern();
            if (b2) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, this.f1835a.c().d());
            } else {
                com.bytedance.sdk.openadsdk.core.n.a().getSharedPreferences(intern2, 0).edit().putString(intern, this.f1835a.c().d()).apply();
            }
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍَُُُِِِْْٜٟٜٟٖٟٕٖٜٟٙٞٚٓ٘ٝٛٝ٘ٚٗ  reason: not valid java name and contains not printable characters */
        private static String m1187(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60890));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54540));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14946));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍٍٍَُُِّّْٟٟٖٖٖٟٚٔٔٗٝٚٝٔٞٔٛٗٙٞٔٝٝ٘ٝٙٝ٘  reason: not valid java name and contains not printable characters */
        private static int m1188(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1178956815;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(n nVar) {
            this.f1835a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            b();
        }

        public void a(File file) {
            this.f1836b = file;
        }

        private void a() {
            BufferedOutputStream bufferedOutputStream = null;
            try {
                if (!(this.f1835a == null || this.f1835a.b() == null)) {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(this.f1836b));
                    try {
                        bufferedOutputStream2.write(this.f1835a.b());
                        bufferedOutputStream2.flush();
                        bufferedOutputStream = bufferedOutputStream2;
                    } catch (Throwable unused) {
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream == null) {
                            return;
                        }
                        bufferedOutputStream.close();
                    }
                }
                if (bufferedOutputStream == null) {
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                bufferedOutputStream.close();
            } catch (Throwable unused3) {
            }
        }
    }

    private a(Context context) {
        if (context != null) {
            this.f1814d = StubApp.getOrigApplicationContext(context.getApplicationContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.e.a g() {
        String str;
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽠䥞囟ﾚ뽿䥖囊ﾓ뽀䥚囟ﾞ").intern();
        String intern2 = m1171("뽹䥋围ﾒ뽬䥋囎ﾍ뽤䥞囇ﾲ뽨䥋囊").intern();
        if (b2) {
            str = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern2, intern, (String) null);
        } else {
            str = f().getSharedPreferences(intern2, 0).getString(intern, null);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                p.a a2 = p.a.a(new JSONObject(str));
                if (!(a2 == null || a2.f2394g == null)) {
                    return a2.f2394g;
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: ًٍُُُُِِّّّّْٖٜٖٜٟٞٔٝٔٝٝٓٗٚٛٓ٘ٚٛٛٞٚٔ٘ٞ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m1171(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48909));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18751));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22187));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََََََُِِّْٜٟٟٖٜٟٚٚٝٔ٘ٚ٘ٛٗٔٝٛٚٔٗٗٞٓ  reason: not valid java name and contains not printable characters */
    private static int m1172(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1827106741;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private Context f() {
        Context context = this.f1814d;
        return context != null ? context : com.bytedance.sdk.openadsdk.core.n.a();
    }

    @g0
    C0059a c() {
        C0059a aVar = new C0059a();
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        boolean z = true;
        String intern = m1171("뽸䥏囏ﾞ뽹䥚").intern();
        String intern2 = m1171("뽨䥇四ﾖ뽿䥞囟ﾖ뽢䥑").intern();
        String intern3 = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        if (b2) {
            long a2 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern3, intern2, 0L);
            long a3 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern3, intern, 0L);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            if (currentTimeMillis >= a3 && currentTimeMillis < a2) {
                z = false;
            }
            aVar.f1829a = z;
            aVar.f1830b = a3;
            aVar.f1831c = a2;
            aVar.f1832d = currentTimeMillis;
            return aVar;
        }
        SharedPreferences sharedPreferences = f().getSharedPreferences(intern3, 0);
        long j2 = sharedPreferences.getLong(intern2, 0L);
        long j3 = sharedPreferences.getLong(intern, 0L);
        long currentTimeMillis2 = System.currentTimeMillis() / 1000;
        if (currentTimeMillis2 >= j3 && currentTimeMillis2 < j2) {
            z = false;
        }
        aVar.f1829a = z;
        aVar.f1830b = j3;
        aVar.f1831c = j2;
        aVar.f1832d = currentTimeMillis2;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        String intern2 = m1171("뽹䥋围ﾒ뽬䥋囎ﾍ뽤䥞囇ﾲ뽨䥋囊").intern();
        if (b2) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern);
            return;
        }
        f().getSharedPreferences(intern2, 0).edit().clear().apply();
        f().getSharedPreferences(intern, 0).edit().clear().apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        File file;
        File[] listFiles;
        try {
            d();
        } catch (Throwable unused) {
        }
        try {
            if ((m1171("뽠䥐回ﾑ뽹䥚囏").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && f().getExternalCacheDir() != null) {
                file = f().getExternalCacheDir();
            } else {
                file = f().getCacheDir();
            }
            if (file != null && file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.2
                /* renamed from: ًًًٌٌَُِّّْْْْٕٜٟٖٟٕٚٝٝٔٙ٘ٓ٘ٚٔ٘ٚٛٙٔٝٙٙٙٛ  reason: not valid java name and contains not printable characters */
                private static String m1175(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 42802));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 35624));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 56496));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٌٍٍَُُِْْٟٜٜٜٖٖٟٟٜٖٗٞٚٗٞٛٗ٘٘ٔٔٔٙٞٔ٘ٝ  reason: not valid java name and contains not printable characters */
                private static int m1176(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1109860582);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 == null) {
                        return false;
                    }
                    String name = file2.getName();
                    return name.contains(m1175("ꝁ識\udcdcﾞꝁ譀\udcefﾞꝖ護\udcd3ﾞꝑ譀\udcd5").intern()) || name.contains(m1175("ꝁ識\udcdcﾞꝁ譀\udcefﾉꝛ譌\udcd5ﾐꝭ譋\udcd1ﾜꝚ譍").intern());
                }
            })) != null && listFiles.length > 0) {
                for (File file2 : listFiles) {
                    try {
                        com.bytedance.sdk.openadsdk.utils.k.c(file2);
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Context context) {
        if (f1813c == null) {
            synchronized (a.class) {
                if (f1813c == null) {
                    f1813c = new a(context);
                }
            }
        }
        return f1813c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(n nVar) {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽥䥞囘ﾠ뽻䥖囏ﾚ뽢䥠囊ﾛ뽒䥜囊ﾜ뽥䥚").intern();
        String intern2 = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        if (b2) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, (Boolean) true);
        } else {
            f().getSharedPreferences(intern2, 0).edit().putBoolean(intern, true).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@g0 b bVar) {
        File a2 = com.bytedance.sdk.openadsdk.component.splash.c.a(f(), com.bytedance.sdk.openadsdk.multipro.b.b() ? m1171("뽾䥏囇ﾞ뽾䥗围ﾞ뽩䥠囈ﾞ뽮䥗囎\uffd0").intern() : m1171("뼢䥌四ﾓ뽬䥌囃ﾠ뽬䥛围ﾜ뽬䥜囃ﾚ뼢").intern(), m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥䥠囂ﾒ뽬䥘囎ﾠ뽮䥞囈ﾗ뽨").intern());
        if (a2 == null || !a2.exists() || !a2.isFile() || a2.length() <= 0) {
            bVar.a();
            return;
        }
        this.f1816f.put(f1811a, bVar);
        this.f1819i.execute(b(a2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n nVar) {
        if (nVar != null) {
            File a2 = com.bytedance.sdk.openadsdk.component.splash.c.a(f(), com.bytedance.sdk.openadsdk.multipro.b.b() ? m1171("뽾䥏囇ﾞ뽾䥗围ﾞ뽩䥠囈ﾞ뽮䥗囎\uffd0").intern() : m1171("뼢䥌四ﾓ뽬䥌囃ﾠ뽬䥛围ﾜ뽬䥜囃ﾚ뼢").intern(), m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥䥠囂ﾒ뽬䥘囎ﾠ뽮䥞囈ﾗ뽨").intern());
            if (a2 != null) {
                a(nVar.a().M());
                a(nVar, a2);
            }
        }
    }

    private void a(n nVar, File file) {
        d dVar = this.f1818h;
        if (dVar == null) {
            this.f1818h = new d(nVar, file);
        } else {
            dVar.a(nVar);
            this.f1818h.a(file);
        }
        this.f1819i.execute(this.f1818h);
    }

    private Runnable b(File file) {
        c cVar = this.f1817g;
        if (cVar == null) {
            this.f1817g = new c(file);
        } else {
            cVar.a(file);
        }
        return this.f1817g;
    }

    private void a(long j2) {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽥䥞囘ﾠ뽬䥛围ﾜ뽬䥜囃ﾚ").intern();
        String intern2 = m1171("뽸䥏囏ﾞ뽹䥚").intern();
        String intern3 = m1171("뽨䥇四ﾖ뽿䥞囟ﾖ뽢䥑").intern();
        String intern4 = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        if (b2) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern4, intern3, Long.valueOf(j2));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern4, intern2, Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern4, intern, (Boolean) true);
            return;
        }
        f().getSharedPreferences(intern4, 0).edit().putLong(intern3, j2).putLong(intern2, System.currentTimeMillis() / 1000).putBoolean(intern, true).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽥䥞囘ﾠ뽻䥖囏ﾚ뽢䥠囊ﾛ뽒䥜囊ﾜ뽥䥚").intern();
        String intern2 = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        if (b2) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, false);
        }
        return f().getSharedPreferences(intern2, 0).getBoolean(intern, false);
    }

    private void b(AdSlot adSlot, l lVar) {
        if (this.l.getAndSet(true)) {
            s.b(m1171("뽾䥏囇ﾞ뽾䥗囧ﾐ뽬䥛").intern(), m1171("\ue2ffḗ츯굟ばᘿ\u0ae4ꆀ\ueb47䤑嚅\uffd1뼣ܲܦ갮\ueef7").intern());
            return;
        }
        if ((com.bytedance.sdk.openadsdk.core.n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > CropImageView.DEFAULT_ASPECT_RATIO) && lVar != null) {
            lVar.f2092e = 2;
        }
        com.bytedance.sdk.openadsdk.core.n.f().a(adSlot, lVar, 4, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.3
            /* renamed from: ًًًٌََََُُُِِِّْٖٖٜٕٕٟٟٖٜٜٙ٘ٞٛٔٙٔٔٓٓٓٛٙٓ  reason: not valid java name and contains not printable characters */
            private static String m1177(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 12277));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 1339));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 34375));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍٍٍُُِِّّْْْْٖٜٜٕٜٕٕٖٖٕٖٖٗٓٛٝٙٞٗٞٚٛٗٙٛ  reason: not valid java name and contains not printable characters */
            private static int m1178(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1365344689);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i2, String str) {
                s.b(m1177("⾆Ջ蘫ﾞ⾆Փ蘋ﾐ⾔՟").intern(), m1177("熊共\uf42e驦띱垛ऺꛎꋐԕ虩\uffd1\u2fdb").intern() + str + i2);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(i2);
                s.b(m1177("⾦Ջ蘫ﾞ⾆Փ蘆ﾛ⾶՚蘤ﾗ⾐ն蘦ﾑ⾔՜蘢ﾍ").intern(), sb.toString());
                a.this.l.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(final com.bytedance.sdk.openadsdk.core.e.a aVar) {
                int i2 = 0;
                if (com.bytedance.sdk.openadsdk.component.splash.c.b(aVar)) {
                    s.b(m1177("⾆Ջ蘫ﾞ⾆Փ蘋ﾐ⾔՟").intern(), m1177("熊共\uf42e驦띱垛ऺ鷯絪ԕ虩\uffd1\u2fdb").intern());
                    final k kVar = aVar.c().get(0);
                    if (kVar.T()) {
                        final boolean z = kVar.t() != null;
                        j x = kVar.x();
                        if (x == null) {
                            x = kVar.z().get(0);
                        }
                        String a2 = x.a();
                        int b2 = x.b();
                        a.this.f1820j = System.currentTimeMillis();
                        if (z) {
                            i2 = 2;
                        }
                        com.bytedance.sdk.openadsdk.component.splash.c.a(kVar, i2);
                        a.this.f1821k = SystemClock.elapsedRealtime();
                        m.a(a.this.f1814d, a2, b2, new m.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.3.1
                            /* renamed from: ًٌٌٍََََُُُِِّْٜٖٖٖٖٟٔٛٙٚٓٛٛٔٝٚٙٔٞٗٛٚٔٞٙ  reason: not valid java name and contains not printable characters */
                            private static int m1179(int i3) {
                                int[] iArr = new int[4];
                                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                                for (int i4 = 0; i4 < iArr.length; i4++) {
                                    iArr[i4] = iArr[i4] ^ (-2053016188);
                                }
                                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                            }

                            /* renamed from: ًٌٌٌٌٍََََََُُِِّّّّْٖٕٟٖٜٖٖٗٔٔٛٙٗٛٞٗٔٓٞ  reason: not valid java name and contains not printable characters */
                            private static String m1180(String str) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = str.toCharArray();
                                for (int i3 = 0; i3 < charArray.length; i3++) {
                                    switch (i3 % 4) {
                                        case 0:
                                            sb.append((char) (charArray[i3] ^ 52508));
                                            break;
                                        case 1:
                                            sb.append((char) (charArray[i3] ^ 48255));
                                            break;
                                        case 2:
                                            sb.append((char) (charArray[i3] ^ 2192));
                                            break;
                                        default:
                                            sb.append((char) (charArray[i3] ^ 65535));
                                            break;
                                    }
                                }
                                return sb.toString();
                            }

                            @Override // com.bytedance.sdk.openadsdk.utils.m.a
                            @d0
                            public void a(@g0 byte[] bArr) {
                                com.bytedance.sdk.openadsdk.component.splash.c.a(aVar);
                                com.bytedance.sdk.openadsdk.component.splash.c.a(kVar);
                                if (!z) {
                                    com.bytedance.sdk.openadsdk.c.d.a(kVar, m1180("쵯및ࣼﾞ쵯밗\u08cfﾞ쵸").intern(), m1180("쵸밐ࣧﾑ쵰밐ࣱﾛ쵃발\u08e2ﾚ쵽밋ࣹﾉ쵹밠ࣴﾊ쵮밞ࣤﾖ쵳밑").intern(), System.currentTimeMillis() - a.this.f1820j);
                                }
                                a.this.f1820j = 0L;
                                s.b(m1180("쵏및ࣼﾞ쵯밗\u08d1ﾛ쵟밞ࣳﾗ쵹밲ࣱﾑ쵽반ࣵﾍ").intern(), m1180("鯢츸淠鲑龼㌂縔ꆀ饖썬又귏ꨰ\ueb4f").intern());
                                s.b(m1180("쵯및ࣼﾞ쵯밗\u08dcﾐ쵽받").intern(), m1180("喘\ueedf蟭鷯龃䍳囯\uabb5눏\ue727媠飓騬뱒\u08bdￒ촱뱎ࢠ").intern());
                                a.a(a.this.f1814d).a(new n(aVar, kVar, bArr));
                                if (z) {
                                    com.bytedance.sdk.openadsdk.component.splash.c.a(a.this.f1821k, false, true, kVar, 0L, null);
                                }
                                a.this.l.set(false);
                            }

                            @Override // com.bytedance.sdk.openadsdk.utils.m.a
                            @d0
                            public void a() {
                                com.bytedance.sdk.openadsdk.component.splash.c.a(aVar);
                                s.b(m1180("쵏및ࣼﾞ쵯밗\u08d1ﾛ쵟밞ࣳﾗ쵹밲ࣱﾑ쵽반ࣵﾍ").intern(), m1180("鯢츸淠鲑龼㌂冡狚").intern());
                                s.b(m1180("쵯및ࣼﾞ쵯밗\u08dcﾐ쵽받").intern(), m1180("鯢츸淠鲑喘\ueedf蟭ꛎ䀹뱑\u08be\uffd1촲").intern());
                                if (z) {
                                    com.bytedance.sdk.openadsdk.component.splash.c.a(a.this.f1821k, false, false, kVar, -7L, null);
                                }
                                a.this.l.set(false);
                            }
                        });
                        return;
                    }
                    return;
                }
                a.this.l.set(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@g0 b bVar) {
        this.f1816f.put(f1812b, bVar);
        this.f1819i.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.1
            /* renamed from: ًًٌٌٌٍٍَُِِّّّْْْٜٜٕٖٛٞ٘ٗٝٙٔٞٗٝٝٝٚٞٓٗٚٓٞ  reason: not valid java name and contains not printable characters */
            private static int m1173(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 746761392;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٌٌُُُِِِّّْْْٖٟٜٟٖٕٕٝٓٙٙٗٚٓٗٛٗ٘ٞٝٓٛ  reason: not valid java name and contains not printable characters */
            private static String m1174(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 61730));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 17648));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45890));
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
                k kVar;
                Message obtainMessage = a.this.f1815e.obtainMessage();
                obtainMessage.what = 2;
                try {
                    com.bytedance.sdk.openadsdk.core.e.a g2 = a.this.g();
                    n nVar = new n(g2, null, null);
                    if (!(g2 == null || g2.c() == null || g2.c().isEmpty() || (kVar = g2.c().get(0)) == null)) {
                        nVar.a(kVar);
                    }
                    obtainMessage.obj = nVar;
                } catch (Throwable unused) {
                }
                a.this.f1815e.sendMessage(obtainMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1171("뽥䥞囘ﾠ뽬䥛围ﾜ뽬䥜囃ﾚ").intern();
        String intern2 = m1171("뽹䥋围ﾌ뽽䥓囊ﾌ뽥").intern();
        if (b2) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, false);
        }
        return f().getSharedPreferences(intern2, 0).getBoolean(intern, false);
    }

    public String a(String str, boolean z) {
        String intern = m1171("뼢").intern();
        if (z) {
            return m1171("뽾䥏囇ﾞ뽾䥗围ﾉ뽤䥛囎ﾐ뽒䥜囊ﾜ뽥䥚围").intern() + str + intern;
        }
        return m1171("뼢䥌四ﾓ뽬䥌囃ﾠ뽻䥖囏ﾚ뽢䥠囈ﾞ뽮䥗囎ﾠ").intern() + str + intern;
    }

    public void a(File file) {
        try {
            h.b().o().a(file);
        } catch (IOException e2) {
            s.e(m1171("뽞䥏囇ﾞ뽾䥗囪ﾛ뽎䥞囈ﾗ뽨䥲囊ﾑ뽬䥘囎ﾍ").intern(), m1171("뽹䥍囂ﾒ뽋䥖囇ﾚ뽎䥞囈ﾗ뽨䤟团ﾰ뽈䥇囈ﾚ뽽䥋囂ﾐ뽣䤅").intern() + e2.toString());
        }
    }

    public String a(k kVar) {
        if (kVar == null || kVar.t() == null || TextUtils.isEmpty(kVar.t().g())) {
            return null;
        }
        return a(kVar.t().g(), kVar.t().j(), String.valueOf(af.d(kVar.J())));
    }

    public String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.utils.j.a(str);
        }
        File a2 = com.bytedance.sdk.openadsdk.component.splash.c.a(this.f1814d, a(String.valueOf(str3), com.bytedance.sdk.openadsdk.multipro.b.b()), str2);
        if (a2 == null || !a2.exists() || !a2.isFile()) {
            return null;
        }
        return a2.getAbsolutePath();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        int i2 = message.what;
        boolean z = false;
        String intern = m1171("뽂䥑囧ﾐ뽬䥛囨ﾞ뽮䥗囎ﾼ뽬䥓囇ﾝ뽬䥜囀\uffdf뽤䥌嚋ﾑ뽸䥓囇ￅ뼭").intern();
        String intern2 = m1171("뽞䥏囇ﾞ뽾䥗囪ﾛ뽎䥞囈ﾗ뽨䥲囊ﾑ뽬䥘囎ﾍ").intern();
        if (i2 == 1) {
            b remove = this.f1816f.remove(f1811a);
            if (remove != null) {
                Object obj = message.obj;
                if (obj == null || !(obj instanceof n)) {
                    remove.a();
                    s.b(intern2, m1171("쀞ቧզꅰ\ued1aᨩྚ狚").intern());
                } else {
                    remove.a((n) obj);
                    s.b(intern2, m1171("쀞ቧզꅰ\ued1aᨩ㒻굠").intern());
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(intern);
            if (remove == null) {
                z = true;
            }
            sb.append(z);
            s.b(intern2, sb.toString());
            this.f1815e.removeCallbacksAndMessages(null);
        } else if (i2 == 2) {
            b remove2 = this.f1816f.remove(f1812b);
            if (remove2 != null) {
                Object obj2 = message.obj;
                if (obj2 == null || !(obj2 instanceof n)) {
                    remove2.a();
                    s.b(intern2, m1171("㛋톮Ⓜ驦쀞ቧզꅰ\ued1aᨩྚ狚").intern());
                } else {
                    remove2.a((n) obj2);
                    s.b(intern2, m1171("㛋톮Ⓜ驦쀞ቧզꅰ\ued1aᨩ㒻굠").intern());
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(intern);
            if (remove2 == null) {
                z = true;
            }
            sb2.append(z);
            s.b(intern2, sb2.toString());
            this.f1815e.removeCallbacksAndMessages(null);
        }
    }

    public boolean a(AdSlot adSlot, boolean z) {
        C0059a c2 = a(this.f1814d).c();
        if (z && c2.f1829a) {
            try {
                long j2 = c2.f1832d - c2.f1830b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(m1171("뽬䥉囊ﾖ뽡䥞囉ﾓ뽨䥠囟ﾆ뽽䥚").intern(), 0);
                jSONObject.putOpt(m1171("뽮䥍囎ﾞ뽹䥖囝ﾚ뽒䥋囂ﾒ뽨䥐回ﾋ뽒䥛回ﾍ뽬䥋囂ﾐ뽣").intern(), Long.valueOf(j2 / 3600));
                com.bytedance.sdk.openadsdk.f.a.a().n(com.bytedance.sdk.openadsdk.f.a.d.b().a(3).c(adSlot.getCodeId()).b(jSONObject.toString()));
            } catch (Throwable unused) {
            }
        }
        return c2.f1829a;
    }

    public void a(AdSlot adSlot, l lVar) {
        if (com.bytedance.sdk.openadsdk.core.n.h().p() && adSlot != null) {
            l lVar2 = lVar == null ? new l() : lVar.a();
            lVar2.f2093f = System.currentTimeMillis();
            b(adSlot, lVar2);
        }
    }
}
