package com.bytedance.sdk.openadsdk.core;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.c.b;
import com.bytedance.sdk.openadsdk.c.e;
import com.bytedance.sdk.openadsdk.c.f;
import com.bytedance.sdk.openadsdk.c.g;
import com.bytedance.sdk.openadsdk.c.m;
import com.bytedance.sdk.openadsdk.c.o;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.i.k;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.f.b.d;
import com.bytedance.sdk.openadsdk.i.g;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.Method;

/* compiled from: InternalContainer.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b<com.bytedance.sdk.openadsdk.c.a> f2303a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile b<c.a> f2304b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile b<c.a> f2305c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile o<com.bytedance.sdk.openadsdk.c.a> f2306d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile com.bytedance.sdk.openadsdk.i.a f2307e;

    /* renamed from: f  reason: collision with root package name */
    private static volatile com.bytedance.sdk.openadsdk.f.b.a f2308f;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: g  reason: collision with root package name */
    private static volatile Context f2309g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile l f2310h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile k f2311i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InternalContainer.java */
    /* loaded from: classes.dex */
    public static class a {
        @SuppressLint({"StaticFieldLeak"})

        /* renamed from: a  reason: collision with root package name */
        private static volatile Application f2313a;

        static {
            String intern = m1461("\uea09㟺䀨ﾏ\uea34㟯䀀ﾜ\uea25㟷䀀ﾐ\uea2a").intern();
            try {
                Object b2 = b();
                f2313a = (Application) b2.getClass().getMethod(m1461("\uea23㟦䀝ﾾ\uea34㟳䀅ﾖ\uea27㟢䀝ﾖ\uea2b㟭").intern(), new Class[0]).invoke(b2, new Object[0]);
                s.e(intern, m1461("\uea25㟳䀙ﾓ\uea2d㟠䀈ﾋ\uea2d㟬䀇\uffdf\uea23㟦䀝\uffdf\uea37㟶䀊ﾜ\uea21㟰䀚").intern());
            } catch (Throwable th) {
                s.c(intern, m1461("\uea25㟳䀙ﾓ\uea2d㟠䀈ﾋ\uea2d㟬䀇\uffdf\uea23㟦䀝\uffdf\uea22㟢䀀ﾓ\uea21㟧").intern(), th);
            }
        }

        @h0
        public static Application a() {
            return f2313a;
        }

        private static Object b() {
            try {
                Method method = Class.forName(m1461("\uea25㟭䀍ﾍ\uea2b㟪䀍\uffd1\uea25㟳䀙\uffd1\uea05㟠䀝ﾖ\uea32㟪䀝ﾆ\uea10㟫䀛ﾚ\uea25㟧").intern()).getMethod(m1461("\uea27㟶䀛ﾍ\uea21㟭䀝ﾾ\uea27㟷䀀ﾉ\uea2d㟷䀐ﾫ\uea2c㟱䀌ﾞ\uea20").intern(), new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                s.c(m1461("\uea09㟺䀨ﾏ\uea34㟯䀀ﾜ\uea25㟷䀀ﾐ\uea2a").intern(), m1461("\uea05㟠䀝ﾖ\uea32㟪䀝ﾆ\uea10㟫䀛ﾚ\uea25㟧䁉ﾘ\uea21㟷䁉ﾚ\uea36㟱䀆ﾍ\uea68㞣䀄ﾞ\uea3d㟡䀌\uffdf\uea25㟳䀀\uffdf\uea28㟦䀟ﾚ\uea28㞣䁕ￂ\uea64㞷䁇ￍ\uea6a㞱").intern(), th);
                return null;
            }
        }

        /* renamed from: ٌََُِّْٜٕٖٕٖٟٟٖٟٖٕٕٖٖٛٝٛٞٝٞٛٝٓٔٙٗٞ٘ٚٛٗٗٞ  reason: not valid java name and contains not printable characters */
        private static String m1461(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59972));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14211));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16489));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََُُُِّّْْْٕٕٜٖٖٕٟٜٟٖٚٔٚٓ٘٘ٗٛ٘ٔٚٗ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m1462(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-111129771);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public static Context a() {
        if (f2309g == null) {
            a(null);
        }
        return f2309g;
    }

    public static void b() {
        f2303a = null;
        f2307e = null;
        f2308f = null;
    }

    public static b<com.bytedance.sdk.openadsdk.c.a> c() {
        if (!j.a()) {
            return b.c();
        }
        if (f2303a == null) {
            synchronized (n.class) {
                if (f2303a == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f2303a = new com.bytedance.sdk.openadsdk.c.c();
                    } else {
                        f2303a = new b<>(new f(f2309g), f(), k(), b(f2309g));
                    }
                }
            }
        }
        return f2303a;
    }

    public static b<c.a> d() {
        if (!j.a()) {
            return b.d();
        }
        if (f2305c == null) {
            synchronized (n.class) {
                if (f2305c == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f2305c = new m(false);
                    } else {
                        f2305c = a(m1458("䔲㞈Ἕﾛ䔙㞞\u1f17ﾠ䔤㞝Ἀﾜ䔮㞣Ἇﾋ䔧㞈Ἇ").intern(), m1458("䔇㞘Ἧﾋ䔧㞈Ἇﾺ䔰㞙ἒﾋ䔄㞝Ἀﾜ䔮㞨ἔﾍ䔣㞝Ἐ").intern(), false);
                    }
                }
            }
        }
        return f2305c;
    }

    public static b<c.a> e() {
        if (!j.a()) {
            return b.d();
        }
        if (f2304b == null) {
            synchronized (n.class) {
                if (f2304b == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f2304b = new m(true);
                    } else {
                        f2304b = a(m1458("䔲㞈Ἕﾛ䔙㞞\u1f17ﾠ䔵㞈Ἕﾋ䔵").intern(), m1458("䔇㞘Ἧﾋ䔧㞈Ἇﾺ䔰㞙ἒﾋ䔒㞔Ἆﾚ䔧㞘").intern(), true);
                    }
                }
            }
        }
        return f2304b;
    }

    public static o<com.bytedance.sdk.openadsdk.c.a> f() {
        if (f2306d == null) {
            synchronized (n.class) {
                if (f2306d == null) {
                    f2306d = new p(f2309g);
                }
            }
        }
        return f2306d;
    }

    public static com.bytedance.sdk.openadsdk.i.a g() {
        if (!j.a()) {
            return com.bytedance.sdk.openadsdk.i.b.c();
        }
        if (f2307e == null) {
            synchronized (com.bytedance.sdk.openadsdk.i.a.class) {
                if (f2307e == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f2307e = new com.bytedance.sdk.openadsdk.i.c();
                    } else {
                        f2307e = new com.bytedance.sdk.openadsdk.i.b(f2309g, new g(f2309g));
                    }
                }
            }
        }
        return f2307e;
    }

    public static l h() {
        if (f2310h == null) {
            synchronized (l.class) {
                if (f2310h == null) {
                    f2310h = new l();
                }
            }
        }
        return f2310h;
    }

    public static k i() {
        if (f2311i == null) {
            synchronized (l.class) {
                if (f2311i == null) {
                    f2311i = new k();
                    f2311i.b();
                }
            }
        }
        return f2311i;
    }

    public static com.bytedance.sdk.openadsdk.f.b.a j() {
        if (!j.a()) {
            return c.c();
        }
        if (f2308f == null) {
            synchronized (c.class) {
                if (f2308f == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f2308f = new d();
                    } else {
                        f2308f = new c();
                    }
                }
            }
        }
        return f2308f;
    }

    private static g.b k() {
        return g.b.a();
    }

    /* renamed from: ًًٍٍٍَََِِِّّّْٕٜٟٕٖٜٟٟٚٞٚٗٗٝٝٔٙٗٗٙٓٓٔٝٔ  reason: not valid java name and contains not printable characters */
    private static int m1457(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1086867487;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍََُُُِّّّْْْْْْٖٟٜٕٖٟٕٕٟٖٕ٘ٞٝٓ٘ٞ٘ٝٛٛ  reason: not valid java name and contains not printable characters */
    private static String m1458(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17734));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14332));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8060));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static synchronized void a(Context context) {
        synchronized (n.class) {
            if (f2309g == null) {
                if (a.a() != null) {
                    try {
                        f2309g = a.a();
                        if (f2309g != null) {
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (context != null) {
                    f2309g = StubApp.getOrigApplicationContext(context.getApplicationContext());
                }
            }
        }
    }

    private static g.a b(final Context context) {
        return new g.a() { // from class: com.bytedance.sdk.openadsdk.core.n.1
            /* renamed from: ًًًٌٌٍٍٍٍََُِِِِّّّّْْْٟٖٜٜٖٟ٘ٛٔٝٗٚٙٙٚٔٞ  reason: not valid java name and contains not printable characters */
            private static String m1459(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 10747));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5281));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61503));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍٍََََُُُّّّْْٟٖٟٕٖٜٕٚٙٗٝٙٗٞٚ٘ٚ٘ٚٚٞ  reason: not valid java name and contains not printable characters */
            private static int m1460(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 345563650;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.c.g.a
            public boolean a() {
                Context context2 = context;
                if (context2 == null) {
                    context2 = n.a();
                }
                return u.a(context2);
            }
        };
    }

    public static b<c.a> a(String str, String str2, boolean z) {
        e eVar;
        g.b bVar;
        if (z) {
            eVar = new com.bytedance.sdk.openadsdk.c.n(f2309g);
            bVar = g.b.a();
        } else {
            bVar = g.b.b();
            eVar = new com.bytedance.sdk.openadsdk.c.l(f2309g);
        }
        g.a b2 = b(f2309g);
        return new b<>(eVar, null, bVar, b2, new o(str, str2, eVar, null, bVar, b2));
    }
}
