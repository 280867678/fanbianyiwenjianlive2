package com.bytedance.sdk.openadsdk.component.splash;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.a;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.b;
import d.c.b.a.e.p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: SplashUtils.java */
/* loaded from: classes.dex */
public class c {
    public static void a(k kVar, int i2) {
        int c2 = u.c(n.a());
        int i3 = 4;
        if (c2 == 2) {
            i3 = 2;
        } else if (c2 == 3) {
            i3 = 3;
        } else if (c2 == 4) {
            i3 = 1;
        } else if (c2 != 5) {
            i3 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(m1210("ጕˍ欈ﾞጕ˕欻ﾌጎ˒欓ﾠጒ˄欔ﾚ").intern(), Integer.valueOf(i2));
        hashMap.put(m1210("ገ˘欐ﾈጉˏ欏ﾠጕˉ欅ﾋጓˎ").intern(), Integer.valueOf(i3));
        d.h(n.a(), kVar, m1210("ጕˍ欈ﾞጕ˕欻ﾞጂ").intern(), m1210("ገ˘欐ﾈጉˏ欏ﾠጒ˄欔ﾚ").intern(), hashMap);
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.e.n nVar) {
        return (nVar.a() == null || !nVar.a().T() || nVar.b() == null || nVar.b().length == 0) ? false : true;
    }

    /* renamed from: ًًًًٌٌٌٌٍٍُُِِِِّْْٜٜٜٟٛٔٙٓٓٗٚٓٛٔ٘ٝٚٓٛٙٛ  reason: not valid java name and contains not printable characters */
    private static int m1209(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1425038776;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌََََُُِْْْٕٟٜٟٜٟٜٖٟٚٓٞٚٙٙٛٓٔٛٛٛٞٝٔٗ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m1210(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4966));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 701));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27492));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean b(a aVar) {
        return (aVar == null || aVar.c() == null || aVar.c().isEmpty() || aVar.c().get(0) == null) ? false : true;
    }

    public static void a(AdSlot adSlot, boolean z, long j2, long j3) {
        int i2 = z ? 2 : 1;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(m1210("ጇˋ欅ﾖጊ˜欆ﾓጃˢ欐ﾆ\u1316˘").intern(), Integer.valueOf(i2));
            jSONObject.putOpt(m1210("ጅˏ欁ﾞጒ˔欒ﾚጹ˞欌ﾚጅ˖欻ﾛጓˏ欅ﾋጏ˒權").intern(), Long.valueOf(j3));
            com.bytedance.sdk.openadsdk.f.a.a().n(com.bytedance.sdk.openadsdk.f.a.d.b().a(3).c(adSlot.getCodeId()).b(Long.valueOf(j2).intValue()).b(jSONObject.toString()));
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context) {
        try {
            a.a(context).e();
        } catch (Throwable unused) {
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.f.a.d dVar, String str) {
        com.bytedance.sdk.openadsdk.f.a.a().f(dVar.b(-7).g(g.a(-7)).i(str));
    }

    public static void a(long j2, boolean z, boolean z2, k kVar, long j3, p pVar) {
        d.c.b.a.f.a aVar;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j2;
        String intern = z ? z2 ? m1210("ጊ˒欅ﾛጹˋ欍ﾛጃ˒欻ﾌጓ˞欇ﾚጕˎ").intern() : m1210("ጊ˒欅ﾛጹˋ欍ﾛጃ˒欻ﾚጔˏ欋ﾍ").intern() : z2 ? m1210("ጂ˒欓ﾑጊ˒欅ﾛጹˋ欍ﾛጃ˒欻ﾖጋ˜欃ﾚጹˎ欑ﾜጅ˘欗ﾌ").intern() : m1210("ጂ˒欓ﾑጊ˒欅ﾛጹˋ欍ﾛጃ˒欻ﾖጋ˜欃ﾚጹ˛欅ﾖጊ").intern();
        String str = null;
        if (!z2 && pVar != null && (aVar = pVar.f7464c) != null) {
            str = aVar.getMessage();
        }
        String intern2 = m1210("ጕˍ欈ﾞጕ˕欻ﾞጂ").intern();
        String intern3 = m1210("ጕˍ欈ﾞጕ˕欻ﾌጎ˒欓ﾠጒ˄欔ﾚ").intern();
        if (z) {
            Map<String, Object> a2 = af.a(z2, kVar, elapsedRealtime, j3, str);
            a2.put(intern3, 1);
            d.m(n.a(), kVar, intern2, intern, a2);
            return;
        }
        Map<String, Object> b2 = af.b(z2, kVar, elapsedRealtime, j3, str);
        b2.put(intern3, 2);
        d.l(n.a(), kVar, intern2, intern, b2);
    }

    public static void a(final a aVar) {
        if (b(aVar)) {
            final k kVar = aVar.c().get(0);
            int d2 = af.d(kVar.J());
            r t = kVar.t();
            if (t != null) {
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                String g2 = t.g();
                if (g2 == null) {
                    a(elapsedRealtime, true, false, kVar, -1L, null);
                    return;
                }
                a(kVar, 1);
                final String j2 = t.j();
                if (TextUtils.isEmpty(j2)) {
                    j2 = j.a(g2);
                }
                final File a2 = a(n.a(), a.a(n.a()).a(String.valueOf(d2), b.b()), j2);
                if (!n.h().e(String.valueOf(d2)) || u.d(n.a())) {
                    e.a(n.a()).a(g2, new b.AbstractC0187b() { // from class: com.bytedance.sdk.openadsdk.component.splash.c.1
                        /* renamed from: ًًًًٌٍٍُُُِِّّّْْٟٕٟٜٜٟٟٟ٘ٝٞٓٗٗٗٓ٘ٛٞٓٞٓٔ  reason: not valid java name and contains not printable characters */
                        private static int m1211(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1266905420);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٌٌٌٍٍٍَََُُُِِّْْْٜٜٜٖٟ٘ٗٙٙٛٓٚٙٓ٘ٛ٘ٙ٘ٝ  reason: not valid java name and contains not printable characters */
                        private static String m1212(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 65281));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 1091));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 34759));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // d.c.b.a.b.b.AbstractC0187b
                        public File a(String str) {
                            try {
                                File parentFile = a2.getParentFile();
                                if (parentFile == null || !parentFile.exists()) {
                                    return null;
                                }
                                return h.b().o().a(j2, parentFile);
                            } catch (IOException e2) {
                                s.e(m1212("ｒг螫ﾞｲЫ螒ﾋｨЯ螴").intern(), m1212("･Т螳ﾞｲз螨ﾍ､Є螢ﾋＡз螯ﾍｮд蟧ﾶｎІ螿ﾜ､г螳ﾖｮЭ蟧ￅＡ").intern() + e2.toString());
                                return null;
                            }
                        }

                        @Override // d.c.b.a.b.c.a
                        public void a(long j3, long j4) {
                        }

                        @Override // d.c.b.a.b.b.AbstractC0187b
                        public File b(String str) {
                            return a2;
                        }

                        @Override // d.c.b.a.e.p.a
                        public void b(p<File> pVar) {
                            c.a(elapsedRealtime, true, false, kVar, pVar == null ? -2L : pVar.f7468g, pVar);
                        }

                        @Override // d.c.b.a.b.b.AbstractC0187b
                        public void a(String str, File file) {
                            if (file != null) {
                                a.a(n.a()).a(file);
                            }
                        }

                        @Override // d.c.b.a.e.p.a
                        public void a(p<File> pVar) {
                            if (pVar == null || pVar.f7462a == null) {
                                c.a(elapsedRealtime, true, false, kVar, pVar == null ? -3L : pVar.f7468g, pVar);
                                return;
                            }
                            a.a(n.a()).b(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                            a.a(n.a()).a(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                            c.a(elapsedRealtime, true, true, kVar, 0L, pVar);
                        }
                    });
                } else if (j2 != null && a2.exists()) {
                    s.b(m1210("\u1316ˏ欁ﾳጉ˜欀ﾩጏ˙欁ﾐ").intern(), m1210("萸ˊ欍ﾙጏ焒㏧ó五綮〼複䝪ˈ欖ﾓ既譻\uf3f5驸嶐䳢ോ감嶃昐๚襻").intern());
                    a.a(n.a()).b(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                }
            }
        }
    }

    public static void a(k kVar) {
        if (!(kVar == null || kVar.r() == null)) {
            if (kVar.T() && kVar.z() != null && !kVar.z().isEmpty()) {
                for (com.bytedance.sdk.openadsdk.core.e.j jVar : kVar.z()) {
                    if (!TextUtils.isEmpty(jVar.a())) {
                        e.a(n.a()).f().a(jVar.a(), com.bytedance.sdk.openadsdk.g.a.b.a(), jVar.b(), jVar.c());
                    }
                }
            }
            com.bytedance.sdk.openadsdk.core.e.j w = kVar.w();
            if (!(w == null || TextUtils.isEmpty(w.a()))) {
                e.a(n.a()).f().a(w.a(), com.bytedance.sdk.openadsdk.g.a.b.a(), w.b(), w.c());
            }
        }
    }

    public static boolean a(com.bytedance.sdk.openadsdk.core.e.n nVar) {
        return (nVar == null || nVar.a() == null) ? false : true;
    }

    public static void a(Context context) {
        try {
            a.a(context).d();
        } catch (Throwable unused) {
        }
    }

    public static File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
