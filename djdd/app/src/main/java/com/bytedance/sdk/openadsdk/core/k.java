package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.InitConfig;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManagerFactory;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.i.b;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.a;
import com.bytedance.sdk.openadsdk.multipro.d;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.c.c.c.h;
import d.c.c.c.l;
import d.c.c.c.n;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: InitHelper.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f2287a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile TTCustomController f2288b;

    /* renamed from: c  reason: collision with root package name */
    private static AtomicBoolean f2289c = new AtomicBoolean(false);

    public static void a(Context context) {
        if (!f2289c.get()) {
            synchronized (TTAdManagerFactory.class) {
                if (!f2289c.get()) {
                    c(context);
                    f2289c.set(true);
                }
            }
        }
    }

    private static void c(final Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        String intern = m1439("੩밄谶ﾋ੨및谳ﾏ\u0a45반").intern();
        Log.d(intern, m1439("\u0a49밄谶ﾋ\u0a00밙谫ﾞ\u0a52밞豥\uffdf").intern() + f2287a);
        n.a(StubApp.getOrigApplicationContext(context.getApplicationContext()));
        if (j.a()) {
            d.a(context);
            if (f2287a) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.k.1
                    /* renamed from: ًًٌٌٌٌٍٍُُّْْْٕٕٕٜٜٕٜٕٟٔٙٙٚٔٔٓٚٔٔٚٗٚٗٓ٘ٔ  reason: not valid java name and contains not printable characters */
                    private static int m1441(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-58489876);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ٌٌٌٌٌٍٍٍَُِِّّْْْٜٖٖٖٕٟٖٟٖٖٞٞٗ٘ٝٙٝٞٙٗٞٓٙ  reason: not valid java name and contains not printable characters */
                    private static String m1442(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 27712));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 20285));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 64291));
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
                        k.d(context);
                    }
                });
            } else {
                d(context);
            }
            Log.d(intern, m1439("\u0a49밄谶ﾋ\u0a00밅谩ﾚ\u0a52뱐豿").intern() + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        e(context);
        a();
        g(context);
        ad.a();
        n.h().a();
        ag.a(context);
        f(context);
        n.c().a();
        n.e().a();
        n.d().a();
        n.j().a();
        String a2 = i.a(context);
        if (!TextUtils.isEmpty(a2)) {
            n.g().a(a2);
        }
        r.b(a2);
        com.bytedance.sdk.openadsdk.downloadnew.a.d.a(context);
        b();
        a.a();
        com.bytedance.sdk.openadsdk.core.h.a.a().b();
        Log.d(m1439("੩밄谶ﾋ੨및谳ﾏ\u0a45반").intern(), m1439("\u0a44밅豿ﾞ\u0a53밓谱ﾜ\u0a00밞谾ﾌੋ뱐豿").intern() + (System.currentTimeMillis() - currentTimeMillis));
    }

    private static void e(Context context) {
        InitConfig initConfig = new InitConfig(String.valueOf(164362), m1439("\u0a55밄谶ﾐ\u0a4e밙谺ﾍ\u0a7f밙谳ﾞ\u0a52밎谾ﾍ\u0a7f밋谯ﾏੌ밅谸").intern());
        if (f2288b != null) {
            initConfig.setImeiEnable(f2288b.isCanUsePhoneState());
            if (!f2288b.isCanUsePhoneState()) {
                initConfig.setAppImei(f2288b.getDevImei());
            }
            initConfig.setMacEnable(f2288b.isCanUseWifiState());
        }
        initConfig.setUriConfig(0);
        AppLog.setEnableLog(s.c());
        AppLog.init(context, initConfig);
        v.a(context);
    }

    private static void f(Context context) {
        d.a(context).a(m1439("\u0a55밟谶ﾛ").intern(), UUID.randomUUID().toString());
    }

    private static void g(final Context context) {
        n.a(StubApp.getOrigApplicationContext(context.getApplicationContext()), new h() { // from class: com.bytedance.sdk.openadsdk.core.k.2
            /* renamed from: ًٌٍٍََُُُُُُُِْْٖٖٜٕٜٛٗٓٙ٘٘ٞٚٔٚٔٞٓٔٝٞٛٝٗ  reason: not valid java name and contains not printable characters */
            private static int m1443(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1425612383;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍََُُُُُِِّّْْٟٜٖٖٜٖٜٕٕٗٙٓٛٝٔٞ٘ٗٚٝٝٚٝٗ  reason: not valid java name and contains not printable characters */
            private static String m1444(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 33468));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 35488));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 60610));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.c.c.c.h
            public Map<String, Object> a() {
                HashMap hashMap = new HashMap();
                String a2 = i.a(context);
                if (!TextUtils.isEmpty(a2)) {
                    hashMap.put(m1444("苘諅\uecb4ﾖ苟諅\uec9dﾖ苘").intern(), a2);
                }
                hashMap.put(m1444("苝諃").intern(), u.f(context));
                hashMap.put(m1444("苝諉\ueca6").intern(), 164362);
                hashMap.put(m1444("苝諐\uecb2ﾠ苒諁\uecafﾚ").intern(), m1444("苉諎\uecabﾐ苒諓\ueca7ﾍ苣諓\uecaeﾞ苎諄\ueca3ﾍ苣諁\uecb2ﾏ苐諏\ueca5").intern());
                String f2 = af.f();
                if (!TextUtils.isEmpty(f2)) {
                    hashMap.put(m1444("苝諐\uecb2ﾠ苊諅\uecb0ﾌ苕諏\uecac").intern(), f2);
                }
                String e2 = af.e();
                if (!TextUtils.isEmpty(e2)) {
                    hashMap.put(m1444("苊諅\uecb0ﾌ苕諏\uecacﾠ苟諏\ueca6ﾚ").intern(), e2);
                    hashMap.put(m1444("苉諐\ueca6ﾞ苈諅\uec9dﾉ苙諒\uecb1ﾖ苓諎\uec9dﾜ苓諄\ueca7").intern(), e2);
                }
                hashMap.put(m1444("苊諅\uecb0ﾌ苕諏\uecacﾠ苒諁\uecafﾚ").intern(), m1444("芎誎\uecf5\uffd1芉誎\uecf6").intern());
                hashMap.put(m1444("苘諅\uecb4ﾖ苟諅\uec9dﾏ苐諁\uecb6ﾙ苓諒\uecaf").intern(), m1444("苝諎\ueca6ﾍ苓諉\ueca6").intern());
                hashMap.put(m1444("苓諓").intern(), m1444("苽諎\ueca6ﾍ苓諉\ueca6").intern());
                hashMap.put(m1444("苘諅\uecb4ﾖ苟諅\uec9dﾋ苅諐\ueca7").intern(), Build.MODEL);
                hashMap.put(m1444("苘諅\uecb4ﾖ苟諅\uec9dﾒ苓諄\ueca7").intern(), Build.MODEL);
                hashMap.put(m1444("苎諏\uecaf").intern(), aa.a());
                hashMap.put(m1444("苟諐\uecb7ﾠ苝諂\uecab").intern(), Build.CPU_ABI);
                hashMap.put(m1444("苘諅\uecb4ﾖ苟諅\uec9dﾝ苎諁\uecacﾛ").intern(), Build.BRAND);
                hashMap.put(m1444("苐諁\uecacﾘ苉諁\ueca5ﾚ").intern(), Locale.getDefault().getLanguage());
                hashMap.put(m1444("苓諓\uec9dﾞ苌諉").intern(), String.valueOf(Build.VERSION.SDK_INT));
                try {
                    String str = Build.VERSION.RELEASE;
                    if (str != null && str.length() > 10) {
                        str = str.substring(0, 10);
                    }
                    hashMap.put(m1444("苓諓\uec9dﾉ苙諒\uecb1ﾖ苓諎").intern(), str);
                } catch (Exception unused) {
                }
                hashMap.put(m1444("苓諐\ueca7ﾑ苉諄\uecabﾛ").intern(), i.c(context));
                hashMap.put(m1444("苘諐\uecab").intern(), String.valueOf(ag.e(context)));
                hashMap.put(m1444("苎諅\uecb1ﾐ苐諕\uecb6ﾖ苓諎").intern(), ag.b(context) + m1444("芖").intern() + ag.c(context));
                return hashMap;
            }

            @Override // d.c.c.c.h
            public String b() {
                return i.a(context);
            }

            @Override // d.c.c.c.h
            public String c() {
                return AppLog.getUserUniqueID();
            }

            @Override // d.c.c.c.h
            public String d() {
                return AppLog.getSsid();
            }

            @Override // d.c.c.c.h
            public Map<String, Integer> e() {
                return null;
            }

            @Override // d.c.c.c.h
            public List<String> f() {
                return null;
            }

            @Override // d.c.c.c.h
            public Map<String, Object> g() {
                HashMap hashMap = new HashMap();
                String d2 = h.b().d();
                if (TextUtils.isEmpty(d2)) {
                    d2 = String.valueOf(164362);
                }
                hashMap.put(m1444("苔諏\uecb1ﾋ苣諁\uecb2ﾏ苕諄").intern(), d2);
                hashMap.put(m1444("苏諄\ueca9ﾠ苊諅\uecb0ﾌ苕諏\uecac").intern(), m1444("芎誎\uecf5\uffd1芉誎\uecf6").intern());
                return hashMap;
            }
        }, true, false);
        n.a(new l() { // from class: com.bytedance.sdk.openadsdk.core.k.3
            /* renamed from: ٌٌٌٍٍََُُّّّّْْٖٟٕٟٕٕٗٝٓٓٙٙٞٛٓٞٞٚٔٙ٘ٛ٘ٝٔ  reason: not valid java name and contains not printable characters */
            private static String m1445(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 35089));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5572));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 27268));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٌٍٍََُُُِِِّْٜٕٕٕٖٔٞٓٛٔٝٝٔٝٔٙٗٔ٘ٓٛ  reason: not valid java name and contains not printable characters */
            private static int m1446(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-919178837);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.c.c.c.l
            public boolean a(Throwable th, Thread thread) {
                try {
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    String stringWriter2 = stringWriter.toString();
                    if (stringWriter2 != null) {
                        return stringWriter2.contains(AdSlot.class.getPackage().getName());
                    }
                    return false;
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
    }

    /* renamed from: ٌٍٍَََُُُِّّّْْٜٖٜٕٖٜٖٕٞٗٞ٘ٛٚٓٚٛٚٝ٘ٔ٘ٞٝٞ  reason: not valid java name and contains not printable characters */
    private static String m1439(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2592));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48234));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35935));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍُِِِّّْْْْْٕٖٖٖٟٜٚٛٗٗٓٞ٘ٔٚٙٗٓٔٔٗٔٙ  reason: not valid java name and contains not printable characters */
    private static int m1440(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 203176091;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static void b() {
        b.a().b();
    }

    private static void a() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName(m1439("ੁ밄谻ﾍ\u0a4f밃谻\uffd1\u0a43밅谱ﾋ\u0a45밄谫\uffd1\u0a50밇豱ﾯੁ밉谴ﾞੇ및谏ﾞ\u0a52밙谺ﾍ\u0a04밺谾ﾜੋ밋谸ﾚ").intern()).getDeclaredConstructor(String.class).setAccessible(true);
                Class<?> cls = Class.forName(m1439("ੁ밄谻ﾍ\u0a4f밃谻\uffd1ੁ밚谯\uffd1\u0a61밉谫ﾖ\u0a56밃谫ﾆੴ밂谭ﾚੁ밎").intern());
                Method declaredMethod = cls.getDeclaredMethod(m1439("\u0a43밟谭ﾍ\u0a45밄谫ﾾ\u0a43밞谶ﾉ\u0a49밞谦ﾫੈ반谺ﾞ\u0a44").intern(), new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField(m1439("੍밢谶ﾛ\u0a44및谱ﾾ\u0a50밃谈ﾞ\u0a52밄谶ﾑੇ밹谷ﾐ\u0a57밄").intern());
                declaredField.setAccessible(true);
                declaredField.setBoolean(invoke, true);
            } catch (Throwable unused) {
            }
        }
    }
}
