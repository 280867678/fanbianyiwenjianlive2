package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.x0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.q;
import com.bytedance.sdk.openadsdk.core.i.e;
import com.bytedance.sdk.openadsdk.core.i.f;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.d;
import com.bytedance.sdk.openadsdk.utils.i;
import com.bytedance.sdk.openadsdk.utils.o;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.p;
import d.c.b.a.f.h;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetApiImpl.java */
/* loaded from: classes.dex */
public class p implements o<com.bytedance.sdk.openadsdk.c.a> {

    /* renamed from: g  reason: collision with root package name */
    private static boolean f2363g = true;

    /* renamed from: a  reason: collision with root package name */
    private final Context f2364a;

    /* renamed from: e  reason: collision with root package name */
    private long f2368e;

    /* renamed from: f  reason: collision with root package name */
    private int f2369f;

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f2366c = Executors.newFixedThreadPool(1);

    /* renamed from: b  reason: collision with root package name */
    private final boolean f2365b = g();

    /* renamed from: d  reason: collision with root package name */
    private final String f2367d = j();

    /* compiled from: NetApiImpl.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final int f2388a;

        /* renamed from: b  reason: collision with root package name */
        final long f2389b;

        /* renamed from: c  reason: collision with root package name */
        final long f2390c;

        /* renamed from: d  reason: collision with root package name */
        final int f2391d;

        /* renamed from: e  reason: collision with root package name */
        final int f2392e;

        /* renamed from: f  reason: collision with root package name */
        final String f2393f;
        @h0

        /* renamed from: g  reason: collision with root package name */
        public final com.bytedance.sdk.openadsdk.core.e.a f2394g;

        /* renamed from: h  reason: collision with root package name */
        final String f2395h;

        private a(String str, int i2, int i3, int i4, String str2, @h0 com.bytedance.sdk.openadsdk.core.e.a aVar, long j2, long j3) {
            this.f2388a = i2;
            this.f2391d = i3;
            this.f2393f = str2;
            this.f2394g = aVar;
            this.f2395h = str;
            this.f2392e = i4;
            this.f2389b = j2;
            this.f2390c = j3;
        }

        public static a a(JSONObject jSONObject) {
            return a(jSONObject, null);
        }

        /* renamed from: ًًُّّّّْْْٕٜٖٕٟٜٟٜٚٞٗ٘ٝٞٓٗٗٙٛٞٔٚٛ٘ٗٓٙٙٓٔ  reason: not valid java name and contains not printable characters */
        private static String m1525(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51060));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59171));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28257));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍََُِّّّْْْْْٖٟٖٜٕٖٕٜٞٞ٘ٓٗٙٔ٘ٞٔٛٗٞٛ  reason: not valid java name and contains not printable characters */
        private static int m1526(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1969650772);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot) {
            String optString = jSONObject.optString(m1525("윐\ue74a清").intern());
            int optInt = jSONObject.optInt(m1525("위\ue751渎ﾜ윑\ue750渒ﾖ윚\ue744渾ﾋ윝\ue74e渄ﾠ윙\ue750").intern());
            long optLong = jSONObject.optLong(m1525("윇\ue77c渓ﾚ윗\ue746済ﾉ윑\ue77c渕ﾌ").intern());
            long optLong2 = jSONObject.optLong(m1525("윇\ue77c渒ﾚ윚\ue747渾ﾋ윇").intern());
            int optInt2 = jSONObject.optInt(m1525("윇\ue757渀ﾋ윁\ue750渾ﾜ윛\ue747渄").intern());
            String optString2 = jSONObject.optString(m1525("윆\ue746渐ﾊ윑\ue750渕ﾠ윝\ue747").intern());
            int optInt3 = jSONObject.optInt(m1525("윆\ue746渀ﾌ윛\ue74d").intern());
            com.bytedance.sdk.openadsdk.core.e.a a2 = com.bytedance.sdk.openadsdk.core.c.a(jSONObject, adSlot);
            if (a2 != null) {
                a2.a(jSONObject.optLong(m1525("윆\ue746渐ﾊ윑\ue750渕ﾠ윕\ue745渕ﾚ윆").intern()));
            }
            return new a(optString, optInt, optInt2, optInt3, optString2, a2, optLong, optLong2);
        }
    }

    /* compiled from: NetApiImpl.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2396a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2397b;

        private b(int i2, boolean z) {
            this.f2396a = i2;
            this.f2397b = z;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optInt(m1527("玒ዢકﾐ玅ዏ\u0a84ﾐ玓ድ").intern()), jSONObject.optBoolean(m1527("玅ድઔﾊ玛ዤ").intern()));
        }

        /* renamed from: ًٌٍٍََُِِِّّّْْْٟٖٖٜٟٕٙٛٙ٘ٚٗٞٚٛٓٚٛ٘ٔٗٔٙٝ  reason: not valid java name and contains not printable characters */
        private static String m1527(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29687));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4752));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2791));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍٍَُُُِِِّّّّْْٕٟٕٖٜٟٟٕٚٓٗٚٗٞٚٛٔ٘ٗٞٞ  reason: not valid java name and contains not printable characters */
        private static int m1528(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-534401950);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: NetApiImpl.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f2398a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2399b;

        /* renamed from: c  reason: collision with root package name */
        public final q f2400c;

        private c(int i2, boolean z, q qVar) {
            this.f2398a = i2;
            this.f2399b = z;
            this.f2400c = qVar;
        }

        public static c a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt(m1530("휽樵즩ﾚ").intern());
            boolean optBoolean = jSONObject.optBoolean(m1530("휨樿즿ﾖ휸樣").intern());
            JSONObject optJSONObject = jSONObject.optJSONObject(m1530("휺樻즹ﾞ").intern());
            q qVar = new q();
            if (optJSONObject != null) {
                try {
                    qVar.a(optJSONObject.optInt(m1530("휬樿즬ﾌ휱樴").intern()));
                    qVar.b(optJSONObject.optInt(m1530("휽樵즿ﾏ휁樮즴ﾏ휻").intern()));
                    qVar.c(optJSONObject.optInt(m1530("휬樿즺ﾞ휬樾즒ﾞ휳樵즸ﾑ휪").intern()));
                    qVar.a(optJSONObject.optString(m1530("휬樿즺ﾞ휬樾즒ﾑ휿樷즨").intern()));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return new c(optInt, optBoolean, qVar);
        }

        /* renamed from: ًًًًٌٌٍٍٍٍَََُُُُِّّْٜٖٜٟٟٖٝٗٝٙٚ٘ٗٚٓٞ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static int m1529(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1500396295;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍَُٜٟٕٖٜٜٟٟٖٞٝٙٚٔٙٚ٘ٗٓٞٙ٘ٝٗٓٛٗ٘ٛٝٝٔٞ  reason: not valid java name and contains not printable characters */
        private static String m1530(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55134));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27226));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51661));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context) {
        this.f2364a = context;
    }

    private int a(int i2) {
        return 10000;
    }

    private static String b(int i2) {
        String intern = m1511("秢묁⅒ﾖ").intern();
        return i2 != 120 ? i2 != 160 ? i2 != 240 ? i2 != 320 ? i2 != 480 ? i2 != 640 ? intern : m1511("秷묝⅚ﾗ秫묕⅋").intern() : m1511("秷묝⅊ﾛ秿묌").intern() : m1511("秷묍ⅆﾏ秦").intern() : m1511("秧묁⅒ﾖ").intern() : intern : m1511("秣묁⅒ﾖ").intern();
    }

    private boolean b(String str) {
        return !TextUtils.isEmpty(str);
    }

    @g0
    private Map<String, String> c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(m1511("秌묊⅌ﾋ秪묋⅖ￒ秛묜⅒ﾚ").intern(), m1511("秮묕⅒ﾓ秦묆⅃ﾋ秦묊⅌\uffd0秥묖⅍ﾑ禴뭅⅁ﾗ秮묗⅑ﾚ移뭘⅗ﾋ秩뭈ℚ").intern());
        if (b(str)) {
            hashMap.put(m1511("秌묊⅌ﾋ秪묋⅖ￒ秊묋⅁ﾐ秫묌⅌ﾘ").intern(), m1511("秺묋⅋ﾐ秡묺⅑ﾛ秤묺ⅇﾑ秬묊ⅆﾚ").intern());
        }
        return hashMap;
    }

    private JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, m1511("秤묀⅛ﾈ秠묗ⅆﾌ").intern(), h.b().g());
            JSONArray a2 = o.a(this.f2364a, this.f2366c);
            if (a2 != null) {
                jSONObject.put(m1511("秮묕⅒ﾠ秣묌⅑ﾋ").intern(), a2);
            }
            a(jSONObject, m1511("秫묄⅖ﾞ").intern(), h.b().h());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private String e() {
        return i.a(true);
    }

    @SuppressLint({"HardwareIds"})
    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1511("秺묄").intern(), q.f2401a);
            jSONObject.put(m1511("秺묁⅋ﾛ").intern(), i.d(this.f2364a));
            jSONObject.put(m1511("秠묕ⅇﾑ秺묁⅋ﾛ").intern(), i.c(this.f2364a));
            jSONObject.put(m1511("秠묄⅋ﾛ").intern(), v.a());
            jSONObject.put(m1511("秮묁ⅽﾌ秫묎ⅽﾉ秪묗⅑ﾖ秠묋").intern(), m1511("禽뭋ℕ\uffd1禺뭋№").intern());
            jSONObject.put(m1511("秼묌⅏ﾠ秠묕").intern(), a(this.f2364a));
            jSONObject.put(m1511("秽묊⅍ﾋ").intern(), this.f2365b ? 1 : 0);
            jSONObject.put(m1511("移묌⅏ﾚ秵묊⅌ﾚ").intern(), i());
            jSONObject.put(m1511("秮묆⅁ﾚ秼묖").intern(), u.f(this.f2364a));
            jSONObject.put(m1511("秠묖").intern(), m1511("秎묋ⅆﾍ秠묌ⅆ").intern());
            jSONObject.put(m1511("秠묖ⅽﾉ秪묗⅑ﾖ秠묋").intern(), Build.VERSION.RELEASE);
            jSONObject.put(m1511("秠묖ⅽﾞ秿묌").intern(), Build.VERSION.SDK_INT);
            jSONObject.put(m1511("秫묀⅔ﾖ秬묀ⅽﾋ秶묕ⅇ").intern(), this.f2367d);
            jSONObject.put(m1511("秫묀⅔ﾖ秬묀ⅽﾒ秠묁ⅇﾓ").intern(), Build.MODEL);
            jSONObject.put(m1511("秫묀⅔ﾖ秬묀ⅽﾝ秽묄⅌ﾛ").intern(), Build.BRAND);
            jSONObject.put(m1511("秫묀⅔ﾖ秬묀ⅽﾒ秮묋⅗ﾙ秮묆⅖ﾊ秽묀⅐").intern(), Build.MANUFACTURER);
            jSONObject.put(m1511("秣묄⅌ﾘ秺묄ⅅﾚ").intern(), Locale.getDefault().getLanguage());
            String intern = m1511("秽묀⅑ﾐ秣묐⅖ﾖ秠묋").intern();
            jSONObject.put(intern, ag.c(this.f2364a) + m1511("秷").intern() + ag.b(this.f2364a));
            jSONObject.put(m1511("秫묌⅑ﾏ秣묄⅛ﾠ秫묀⅌ﾌ秦묑⅛").intern(), b(ag.e(this.f2364a)));
            jSONObject.put(m1511("秫묀⅌ﾌ秦묑⅛ﾠ秫묕⅋").intern(), ag.e(this.f2364a));
            jSONObject.put(m1511("秢묆").intern(), c());
            jSONObject.put(m1511("秫묀⅔ﾖ秬묀ⅽﾖ秫").intern(), i.a(this.f2364a));
            jSONObject.put(m1511("秮묌ⅆ").intern(), m1511("禾뭖ℕￎ").intern());
            jSONObject.put(m1511("秽묊⅏").intern(), h());
            jSONObject.put(m1511("秬묕⅗ﾠ秮묇⅋").intern(), Build.CPU_ABI);
            jSONObject.put(m1511("秭묐⅋ﾓ秫묺⅑ﾚ秽묌⅃ﾓ").intern(), i.i(this.f2364a));
            jSONObject.put(m1511("秺묑").intern(), this.f2369f);
            jSONObject.put(m1511("秺묌ⅆ").intern(), this.f2368e);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean g() {
        try {
            if (!new File(m1511("禠묖⅛ﾌ移묀⅏\uffd0秭묌⅌\uffd0秼묐").intern()).exists()) {
                if (!new File(m1511("禠묖⅛ﾌ移묀⅏\uffd0秷묇⅋ﾑ禠묖⅗").intern()).exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String h() {
        StringBuilder sb = new StringBuilder();
        try {
            if (aa.e()) {
                sb.append(m1511("秂묬ⅷﾶ禢").intern());
            } else if (aa.b()) {
                sb.append(m1511("秉묩ⅻﾲ秊뭈").intern());
            } else {
                String n = aa.n();
                if (aa.a(n)) {
                    sb.append(m1511("秊묨ⅷﾶ禢").intern());
                }
                if (!TextUtils.isEmpty(n)) {
                    sb.append(n);
                    sb.append(m1511("禢").intern());
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private static int i() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String j() {
        return i.b(this.f2364a) ? m1511("移묓").intern() : i.a(this.f2364a) ? m1511("秮묋ⅆﾍ秠묌ⅆﾠ秿묄ⅆ").intern() : m1511("秮묋ⅆﾍ秠묌ⅆ").intern();
    }

    private String k() {
        String a2 = com.bytedance.sdk.openadsdk.core.a.a();
        return a2 == null ? com.bytedance.sdk.openadsdk.core.b.a() : a2;
    }

    /* renamed from: ٌٌٍٍٍَُُُِِِِّْْٜٟٜٟٜٖ٘ٓٛٚٚٝ٘ٓٝٚ٘ٙٓ٘ٔٛٓٚ  reason: not valid java name and contains not printable characters */
    private static String m1511(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31119));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47973));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8482));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍََُُِِّّٟٕٖٖٖٞٗٙٙ٘٘ٓٞٞٝٞٓٔ٘ٔٔٗٙ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m1512(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 261176470;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private JSONObject b(@g0 k kVar, List<FilterWord> list) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.utils.c a2 = d.a(this.f2364a);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1511("秮묆⅖ﾖ秠묋").intern(), m1511("秫묌⅑ﾓ秦묎ⅇ").intern());
            jSONObject2.put(m1511("移묌⅏ﾚ秼묑⅃ﾒ秿").intern(), System.currentTimeMillis());
            jSONObject2.put(m1511("秮묁ⅽﾌ秫묎ⅽﾉ秪묗⅑ﾖ秠묋").intern(), m1511("禽뭋ℕ\uffd1禺뭋№").intern());
            if (a2 != null) {
                jSONObject2.put(m1511("秣묄⅖ﾖ移묐ⅆﾚ").intern(), a2.f3496a);
                jSONObject2.put(m1511("秣묊⅌ﾘ秦묑⅗ﾛ秪").intern(), a2.f3497b);
            }
            jSONObject2.put(m1511("秪묝⅖ﾍ秮").intern(), kVar.J());
            jSONObject2.put(m1511("秩묌ⅎﾋ秪묗ⅽﾈ秠묗ⅆﾌ").intern(), b(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put(m1511("秮묆⅖ﾖ秠묋⅑").intern(), jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x005e
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public org.json.JSONObject e(org.json.JSONObject r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return r6
            boolean r0 = com.bytedance.sdk.openadsdk.core.p.f2363g     // Catch: Exception -> 0x005e
            if (r0 == 0) goto L_0x005e     // Catch: Exception -> 0x005e
            java.lang.String r0 = "秬묜⅒ﾗ秪묗"     // Catch: Exception -> 0x005e
            m1511(r0)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            r0.intern()     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            r1 = -1     // Catch: Exception -> 0x005e
            r6.optInt(r0, r1)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            java.lang.String r1 = "秢묀⅑ﾌ秮묂ⅇ"     // Catch: Exception -> 0x005e
            m1511(r1)     // Catch: Exception -> 0x005e
            r1 = move-result     // Catch: Exception -> 0x005e
            r1.intern()     // Catch: Exception -> 0x005e
            r1 = move-result     // Catch: Exception -> 0x005e
            r6.optString(r1)     // Catch: Exception -> 0x005e
            r1 = move-result     // Catch: Exception -> 0x005e
            r2 = 1     // Catch: Exception -> 0x005e
            if (r0 != r2) goto L_0x0030     // Catch: Exception -> 0x005e
            com.bytedance.sdk.openadsdk.core.b.a()     // Catch: Exception -> 0x005e
            r3 = move-result     // Catch: Exception -> 0x005e
            com.bytedance.sdk.openadsdk.core.a.b(r1, r3)     // Catch: Exception -> 0x005e
            r3 = move-result     // Catch: Exception -> 0x005e
            goto L_0x0031     // Catch: Exception -> 0x005e
            r3 = r1     // Catch: Exception -> 0x005e
            r4 = 2     // Catch: Exception -> 0x005e
            if (r0 != r4) goto L_0x0052     // Catch: Exception -> 0x005e
            android.text.TextUtils.isEmpty(r1)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            if (r0 != 0) goto L_0x0052     // Catch: Exception -> 0x005e
            r1.length()     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            r4 = 17     // Catch: Exception -> 0x005e
            if (r0 < r4) goto L_0x0052     // Catch: Exception -> 0x005e
            r1.substring(r2, r4)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            r5.d(r0)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            r1.substring(r4)     // Catch: Exception -> 0x005e
            r1 = move-result     // Catch: Exception -> 0x005e
            com.bytedance.sdk.openadsdk.core.a.b(r1, r0)     // Catch: Exception -> 0x005e
            r3 = move-result     // Catch: Exception -> 0x005e
            android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x005e
            r0 = move-result     // Catch: Exception -> 0x005e
            if (r0 != 0) goto L_0x005e
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r3)
            goto L_0x005f
        L_0x005e:
            r0 = r6
            boolean r1 = com.bytedance.sdk.openadsdk.core.p.f2363g
            if (r1 == 0) goto L_0x0064
            r6 = r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p.e(org.json.JSONObject):org.json.JSONObject");
    }

    private String c() {
        return i.a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:2|(2:45|3)|(15:8|10|(1:(1:15))(2:16|(1:21))|43|22|(1:26)|27|(1:29)|30|(1:33)|34|35|(1:37)(1:38)|39|40)|9|10|(0)(0)|43|22|(2:24|26)|27|(0)|30|(1:33)|34|35|(0)(0)|39|40) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6 A[Catch: Exception -> 0x01d2, TryCatch #1 {Exception -> 0x01d2, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0033, B:9:0x0036, B:13:0x0049, B:15:0x004d, B:19:0x0059, B:21:0x005d, B:27:0x00aa, B:29:0x00d6, B:30:0x00e7, B:33:0x015f, B:34:0x016f, B:37:0x01bd, B:38:0x01c4, B:39:0x01cf), top: B:45:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01bd A[Catch: Exception -> 0x01d2, TRY_ENTER, TryCatch #1 {Exception -> 0x01d2, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0033, B:9:0x0036, B:13:0x0049, B:15:0x004d, B:19:0x0059, B:21:0x005d, B:27:0x00aa, B:29:0x00d6, B:30:0x00e7, B:33:0x015f, B:34:0x016f, B:37:0x01bd, B:38:0x01c4, B:39:0x01cf), top: B:45:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c4 A[Catch: Exception -> 0x01d2, TryCatch #1 {Exception -> 0x01d2, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0033, B:9:0x0036, B:13:0x0049, B:15:0x004d, B:19:0x0059, B:21:0x005d, B:27:0x00aa, B:29:0x00d6, B:30:0x00e7, B:33:0x015f, B:34:0x016f, B:37:0x01bd, B:38:0x01c4, B:39:0x01cf), top: B:45:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject a(com.bytedance.sdk.openadsdk.AdSlot r11, com.bytedance.sdk.openadsdk.core.e.l r12, int r13) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p.a(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.e.l, int):org.json.JSONObject");
    }

    private void c(JSONObject jSONObject) {
        try {
            jSONObject.put(m1511("秿묄⅁ﾔ秮묂ⅇﾠ秡묄⅏ﾚ").intern(), af.d());
            jSONObject.put(m1511("秹묀⅐ﾌ秦묊⅌ﾠ秬묊ⅆﾚ").intern(), af.e());
            jSONObject.put(m1511("秹묀⅐ﾌ秦묊⅌").intern(), af.f());
        } catch (Exception unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.utils.c a2 = d.a(this.f2364a);
        if (a2 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m1511("秣묄⅖ﾖ移묐ⅆﾚ").intern(), a2.f3496a);
                jSONObject2.put(m1511("秣묊⅌ﾘ秦묑⅗ﾛ秪").intern(), a2.f3497b);
                jSONObject.put(m1511("秨묀⅍").intern(), jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    private String d(String str) {
        String a2 = com.bytedance.sdk.openadsdk.core.a.a(str);
        if (str != null) {
            return a2;
        }
        String a3 = com.bytedance.sdk.openadsdk.core.b.a();
        return a3.concat(a3).substring(8, 24);
    }

    private JSONArray b(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (FilterWord filterWord : list) {
            jSONArray.put(filterWord.getId());
        }
        return jSONArray;
    }

    private boolean b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(m1511("秢묀⅑ﾌ秮묂ⅇ").intern()).equalsIgnoreCase(m1511("秼묐⅁ﾜ秪묖⅑").intern());
        } catch (Throwable unused) {
            return false;
        }
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1511("秮묕⅒ﾖ秫").intern(), h.b().d());
            jSONObject.put(m1511("秡묄⅏ﾚ").intern(), h.b().e());
            c(jSONObject);
            d(jSONObject);
            jSONObject.put(m1511("秦묖ⅽﾏ秮묌ⅆﾠ秮묕⅒").intern(), h.b().f());
            jSONObject.put(m1511("秮묕ⅉﾠ秼묌ⅅﾑ").intern(), r.b(i.a(this.f2364a)).a());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject f(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String a2 = com.bytedance.sdk.openadsdk.core.a.a(jSONObject.toString(), com.bytedance.sdk.openadsdk.core.b.a());
            boolean b2 = b(a2);
            String intern = m1511("秢묀⅑ﾌ秮묂ⅇ").intern();
            String intern2 = m1511("秬묌⅒ﾗ秪묗").intern();
            if (b2) {
                jSONObject2.put(intern2, 1);
                jSONObject2.put(intern, a2);
            } else {
                jSONObject2.put(intern2, 0);
                jSONObject2.put(intern, jSONObject.toString());
            }
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    private void a(JSONObject jSONObject, l lVar) {
        JSONArray jSONArray;
        if (!(lVar == null || (jSONArray = lVar.f2091d) == null)) {
            try {
                jSONObject.put(m1511("秼묊⅗ﾍ秬묀ⅽﾋ秪묈⅃ﾖ秐묕⅐ﾐ秫묐⅁ﾋ秐묌ⅆﾌ").intern(), jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    private boolean a(String str) {
        if (com.bytedance.sdk.openadsdk.core.c.b.a()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.c.b.a(str)) {
            return false;
        }
        String b2 = com.bytedance.sdk.openadsdk.core.c.b.b();
        if (!TextUtils.isEmpty(b2)) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f2364a, b2, System.currentTimeMillis());
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(final AdSlot adSlot, final l lVar, final int i2, final o.b bVar) {
        if (j.a()) {
            com.bytedance.sdk.openadsdk.core.i.i.a((e) null).c();
            f.a().b();
            com.bytedance.sdk.openadsdk.core.i.b.a().b();
            if (bVar != null) {
                if (a(adSlot.getCodeId())) {
                    bVar.a(-8, g.a(-8));
                    return;
                }
                final JSONObject a2 = a(adSlot, lVar, i2);
                if (a2 == null) {
                    bVar.a(-9, g.a(-9));
                    return;
                }
                final long currentTimeMillis = System.currentTimeMillis();
                final AtomicLong atomicLong = new AtomicLong(currentTimeMillis);
                final AtomicLong atomicLong2 = new AtomicLong(currentTimeMillis);
                new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅃ﾏ秦뭊⅃ﾛ禠묐⅌ﾖ秠묋ℍﾌ秫묎ℍﾘ秪묑ⅽﾞ秫묖ℍ").intern(), a2, new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.1
                    /* renamed from: ًٌٌٌٍٍٍٍَّٕٕٕٖٖٜٟٖٟٜٛٚٞٚ٘ٗٚ٘ٞٔٓٞٛٗٙٚٚٛٗٙ  reason: not valid java name and contains not printable characters */
                    private static int m1513(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-731097757);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًٌٌٌٍََُِِّْْٜٕٖٟٜٕٕٜٖٟٜٞٔٙٙٙٞ٘ٗٗٞٙٚٙٗٔ٘  reason: not valid java name and contains not printable characters */
                    private static String m1514(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 13257));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 15525));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 28711));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // d.c.b.a.e.p.a
                    public void a(d.c.b.a.e.p<JSONObject> pVar) {
                        atomicLong.set(System.currentTimeMillis());
                        JSONObject e2 = p.this.e(pVar.f7462a);
                        if (e2 == null) {
                            p.this.a(bVar);
                            p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, null, -1, m1514("㎤㳄灓ﾚ㏩㳕灆ﾍ㎺㳀灸ﾙ㎨㳌灋").intern());
                            return;
                        }
                        try {
                            a a3 = a.a(e2, adSlot);
                            i.a(p.this.f2364a, a3.f2395h);
                            if (a3.f2391d != 20000) {
                                bVar.a(a3.f2391d, g.a(a3.f2391d));
                                p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, a3, a3.f2391d, String.valueOf(a3.f2392e));
                            } else if (a3.f2394g == null) {
                                p.this.a(bVar);
                                p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, a3, -1, m1514("㎹㳄灕ﾌ㎬㳺灁ﾞ㎠㳉").intern());
                            } else {
                                a3.f2394g.c(e2.toString());
                                atomicLong2.set(System.currentTimeMillis());
                                bVar.a(a3.f2394g);
                                if (a3.f2394g.c() != null && !a3.f2394g.c().isEmpty()) {
                                    k kVar = a3.f2394g.c().get(0);
                                    String b2 = af.b(i2);
                                    HashMap hashMap = new HashMap();
                                    if (lVar != null && lVar.f2093f > 0) {
                                        hashMap.put(m1514("㎪㳉灎ﾚ㎧㳑灸ﾌ㎽㳄灕ﾋ㎖㳑灎ﾒ㎬").intern(), Long.valueOf(currentTimeMillis - lVar.f2093f));
                                        hashMap.put(m1514("㎥㳊灆ﾛ㎖㳑灔").intern(), Long.valueOf(lVar.f2093f));
                                        hashMap.put(m1514("㎽㳊灓ﾞ㎥㳺灓ﾖ㎤㳀").intern(), Long.valueOf(atomicLong2.get() - lVar.f2093f));
                                    }
                                    hashMap.put(m1514("㎻㳀灖ﾊ㎬㳖灓ﾠ㎽㳖").intern(), Long.valueOf(currentTimeMillis));
                                    hashMap.put(m1514("㎺㳺灕ﾚ㎿㳌灄ﾚ㎖㳑灔").intern(), Long.valueOf(a3.f2389b));
                                    hashMap.put(m1514("㎺㳺灔ﾚ㎧㳁灸ﾋ㎺").intern(), Long.valueOf(a3.f2390c));
                                    hashMap.put(m1514("㎪㳺灕ﾚ㎿㳌灄ﾚ㎖㳑灔").intern(), Long.valueOf(atomicLong.get()));
                                    hashMap.put(m1514("㎪㳺灂ﾑ㎭㳺灓ﾌ").intern(), Long.valueOf(atomicLong2.get()));
                                    hashMap.put(m1514("㎧㳀灓ﾈ㎦㳗灌ﾠ㎽㳌灊ﾚ").intern(), Long.valueOf(pVar.f7467f));
                                    hashMap.put(m1514("㎮㳊灸ﾋ㎠㳈灂").intern(), Long.valueOf(a3.f2389b - currentTimeMillis));
                                    hashMap.put(m1514("㎺㳀灑ﾚ㎻㳺灓ﾖ㎤㳀").intern(), Integer.valueOf(a3.f2388a));
                                    hashMap.put(m1514("㎫㳄灄ﾔ㎖㳑灎ﾒ㎬").intern(), Long.valueOf(atomicLong.get() - a3.f2390c));
                                    hashMap.put(m1514("㎪㳉灎ﾚ㎧㳑灸ﾚ㎧㳁灸ﾋ㎠㳈灂").intern(), Long.valueOf(atomicLong2.get() - atomicLong.get()));
                                    com.bytedance.sdk.openadsdk.c.d.a(kVar, b2, hashMap);
                                }
                            }
                        } catch (Throwable th) {
                            s.c(m1514("㎇㳀灓ﾾ㎹㳌灮ﾒ㎹㳉").intern(), m1514("㎮㳀灓\uffdf㎨㳁瀇ﾚ㎻㳗灈ﾍ㏳㲅").intern(), th);
                            p.this.a(bVar);
                            p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, null, -1, m1514("㎹㳄灕ﾌ㎬㳺灁ﾞ㎠㳉").intern());
                        }
                    }

                    @Override // d.c.b.a.e.p.a
                    public void b(d.c.b.a.e.p<JSONObject> pVar) {
                        int i3;
                        d.c.b.a.f.a aVar = pVar.f7464c;
                        if (aVar instanceof d.c.b.a.f.f) {
                            p.this.a(bVar);
                            p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, null, -1, g.a(-1));
                            return;
                        }
                        String a3 = g.a(-2);
                        if (aVar == null || pVar == null) {
                            i3 = -2;
                        } else {
                            i3 = (int) pVar.f7468g;
                            a3 = aVar.getMessage();
                        }
                        bVar.a(i3, a3);
                        p.this.a(pVar.f7466e, adSlot.getCodeId(), i2, null, i3, aVar instanceof h ? m1514("㎚㳊灄ﾔ㎬㳑灳ﾖ㎤㳀灈ﾊ㎽").intern() : a3);
                    }
                }) { // from class: com.bytedance.sdk.openadsdk.core.p.2
                    /* renamed from: ًٌٌٌٍٍٍٍَُُّْْٜٟٖٖٟٖٜٜٕٖٕٓٞٓٛٚٙٔٝٔٛٗٙٚٗ٘  reason: not valid java name and contains not printable characters */
                    private static String m1515(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 16119));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 37628));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 44595));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًٌٌٌٍٍَُِّّْْْْْٟٟٜٟٕٔٓٚٞٙٓٓٗٗٝٙٛ٘ٙٛٝٗ  reason: not valid java name and contains not printable characters */
                    private static int m1516(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-728417527);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // d.c.b.a.e.c
                    public Map<String, String> getHeaders() throws d.c.b.a.f.b {
                        HashMap hashMap = new HashMap();
                        hashMap.put(m1515("㺄銏긞ﾌ㺞銛깝").intern(), r.b(i.a(p.this.f2364a)).d(a2.toString()));
                        return hashMap;
                    }
                }.setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(a(i2)).b(0)).setUserAgent(q.f2401a).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).e());
            }
        } else if (bVar != null) {
            bVar.a(1000, m1511("⟰\uef2f\uaad5鎽⚏\uea16糐꺌\uec62뭉\uaad5羫մ섚絓諍Ȯ콣畺").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e A[Catch: all -> 0x00b4, TryCatch #1 {all -> 0x00b4, blocks: (B:10:0x002d, B:12:0x0031, B:14:0x0039, B:16:0x0045, B:21:0x0074, B:24:0x007c, B:26:0x0080, B:27:0x0086, B:29:0x008e, B:30:0x0092, B:32:0x00aa, B:34:0x00b0), top: B:42:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00b4, TryCatch #1 {all -> 0x00b4, blocks: (B:10:0x002d, B:12:0x0031, B:14:0x0039, B:16:0x0045, B:21:0x0074, B:24:0x007c, B:26:0x0080, B:27:0x0086, B:29:0x008e, B:30:0x0092, B:32:0x00aa, B:34:0x00b0), top: B:42:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r4, java.lang.String r6, int r7, com.bytedance.sdk.openadsdk.core.p.a r8, int r9, java.lang.String r10) {
        /*
            r3 = this;
            boolean r0 = com.bytedance.sdk.openadsdk.core.i.j.a()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L_0x0011
            java.lang.String r10 = com.bytedance.sdk.openadsdk.core.g.a(r9)
        L_0x0011:
            com.bytedance.sdk.openadsdk.f.a.c r0 = new com.bytedance.sdk.openadsdk.f.a.c
            r0.<init>()
            com.bytedance.sdk.openadsdk.f.a.d r7 = r0.a(r7)
            com.bytedance.sdk.openadsdk.f.a.c r7 = (com.bytedance.sdk.openadsdk.f.a.c) r7
            com.bytedance.sdk.openadsdk.f.a.d r7 = r7.b(r9)
            com.bytedance.sdk.openadsdk.f.a.c r7 = (com.bytedance.sdk.openadsdk.f.a.c) r7
            com.bytedance.sdk.openadsdk.f.a.d r7 = r7.g(r10)
            com.bytedance.sdk.openadsdk.f.a.c r7 = (com.bytedance.sdk.openadsdk.f.a.c) r7
            r9 = 0
            java.lang.String r10 = ""
            if (r8 == 0) goto L_0x0072
            com.bytedance.sdk.openadsdk.core.e.a r0 = r8.f2394g     // Catch: all -> 0x00b4
            if (r0 == 0) goto L_0x0072
            com.bytedance.sdk.openadsdk.core.e.a r0 = r8.f2394g     // Catch: all -> 0x00b4
            java.util.List r0 = r0.c()     // Catch: all -> 0x00b4
            if (r0 == 0) goto L_0x0072
            com.bytedance.sdk.openadsdk.core.e.a r0 = r8.f2394g     // Catch: all -> 0x00b4
            java.util.List r0 = r0.c()     // Catch: all -> 0x00b4
            int r0 = r0.size()     // Catch: all -> 0x00b4
            if (r0 <= 0) goto L_0x0072
            com.bytedance.sdk.openadsdk.core.e.a r9 = r8.f2394g     // Catch: all -> 0x00b4
            java.util.List r9 = r9.c()     // Catch: all -> 0x00b4
            r0 = 0
            java.lang.Object r9 = r9.get(r0)     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.core.e.k r9 = (com.bytedance.sdk.openadsdk.core.e.k) r9     // Catch: all -> 0x00b4
            java.lang.String r0 = r9.J()     // Catch: all -> 0x00b4
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: all -> 0x00b4
            if (r1 != 0) goto L_0x0070
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: all -> 0x0070
            r1.<init>(r0)     // Catch: all -> 0x0070
            java.lang.String r2 = "秽묀⅓ﾠ秦묁"
            java.lang.String r2 = m1511(r2)     // Catch: all -> 0x0070
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x0070
            java.lang.String r1 = r1.getString(r2)     // Catch: all -> 0x0070
            goto L_0x0074
        L_0x0070:
            r1 = r10
            goto L_0x0074
        L_0x0072:
            r0 = r10
            r1 = r0
        L_0x0074:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x00b4
            if (r2 == 0) goto L_0x0086
            if (r8 == 0) goto L_0x0086
            com.bytedance.sdk.openadsdk.core.e.a r2 = r8.f2394g     // Catch: all -> 0x00b4
            if (r2 == 0) goto L_0x0086
            com.bytedance.sdk.openadsdk.core.e.a r1 = r8.f2394g     // Catch: all -> 0x00b4
            java.lang.String r1 = r1.a()     // Catch: all -> 0x00b4
        L_0x0086:
            com.bytedance.sdk.openadsdk.f.a.d r1 = r7.f(r1)     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.c r1 = (com.bytedance.sdk.openadsdk.f.a.c) r1     // Catch: all -> 0x00b4
            if (r9 == 0) goto L_0x0092
            java.lang.String r10 = r9.G()     // Catch: all -> 0x00b4
        L_0x0092:
            com.bytedance.sdk.openadsdk.f.a.d r9 = r1.d(r10)     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.c r9 = (com.bytedance.sdk.openadsdk.f.a.c) r9     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.d r9 = r9.h(r0)     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.c r9 = (com.bytedance.sdk.openadsdk.f.a.c) r9     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.d r6 = r9.c(r6)     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.c r6 = (com.bytedance.sdk.openadsdk.f.a.c) r6     // Catch: all -> 0x00b4
            com.bytedance.sdk.openadsdk.f.a.c r4 = r6.a(r4)     // Catch: all -> 0x00b4
            if (r8 == 0) goto L_0x00ae
            int r5 = r8.f2388a     // Catch: all -> 0x00b4
            long r5 = (long) r5     // Catch: all -> 0x00b4
            goto L_0x00b0
        L_0x00ae:
            r5 = 0
        L_0x00b0:
            r4.b(r5)     // Catch: all -> 0x00b4
            goto L_0x00cc
        L_0x00b4:
            r4 = move-exception
            java.lang.String r5 = "私묀⅖ﾾ秿묌Ⅻﾒ秿묉"
            java.lang.String r5 = m1511(r5)
            java.lang.String r5 = r5.intern()
            java.lang.String r6 = "秺묕ⅎﾐ秮묁Ⅳﾛ秛묜⅒ﾚ秛묌⅏ﾚ秀묐⅖ﾺ秹묀⅌ﾋ禯묑⅊ﾍ秠묒⅑\uffdf秪묝⅁ﾚ秿묑⅋ﾐ秡뭅"
            java.lang.String r6 = m1511(r6)
            java.lang.String r6 = r6.intern()
            com.bytedance.sdk.openadsdk.utils.s.c(r5, r6, r4)
        L_0x00cc:
            com.bytedance.sdk.openadsdk.f.a r4 = com.bytedance.sdk.openadsdk.f.a.a()
            r4.e(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p.a(long, java.lang.String, int, com.bytedance.sdk.openadsdk.core.p$a, int, java.lang.String):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    @x0
    public com.bytedance.sdk.openadsdk.c.h a(List<com.bytedance.sdk.openadsdk.c.a> list) {
        String str;
        d.c.b.a.f.a aVar;
        d.c.b.a.e.p pVar = null;
        if (!j.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        try {
            a(list.get(0));
            jSONObject.put(m1511("秧묀⅃ﾛ秪묗").intern(), f());
            JSONArray jSONArray = new JSONArray();
            for (com.bytedance.sdk.openadsdk.c.a aVar2 : list) {
                jSONArray.put(aVar2.f1698b);
            }
            jSONObject.put(m1511("秪묓ⅇﾑ移").intern(), jSONArray);
            jSONObject.put(m1511("秐묂ⅇﾑ秐묑⅋ﾒ秪").intern(), System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String a2 = com.bytedance.sdk.openadsdk.core.a.a(jSONObject.toString(), com.bytedance.sdk.openadsdk.core.b.b());
        if (!b(a2)) {
            a2 = jSONObject.toString();
        }
        s.b(m1511("秮묁ⅇﾉ秪묋⅖").intern(), m1511("秮묁ⅇﾉ秪묋⅖\uffdf秦묖ℂￅ").intern() + jSONObject.toString());
        final Map<String, String> c2 = c(a2);
        d.c.b.a.b.i a3 = d.c.b.a.b.i.a();
        new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秪묝⅖ﾓ秠묂ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅑ﾚ秽묓⅋ﾜ秪뭊ℐ\uffd0秮묕⅒ﾠ秣묊ⅅ\uffd0").intern(), a2, a3) { // from class: com.bytedance.sdk.openadsdk.core.p.3
            /* renamed from: ًًًٌٍٍََُُُِِّّٟٜٟٖٜٟٕٖٜٟ٘ٚ٘ٛٞٚٛٓٚٞ٘ٓ٘ٞ٘  reason: not valid java name and contains not printable characters */
            private static String m1517(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14128));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5632));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49284));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٍٍَُُِِّْْٜٖٟٜٖٖٜٟٗٞٙٙٝٝ٘ٚٓٗ٘٘ٓٓٛ  reason: not valid java name and contains not printable characters */
            private static int m1518(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1500425125;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.c.b.a.e.c
            public Map<String, String> getHeaders() throws d.c.b.a.f.b {
                return c2;
            }
        }.setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000)).setUserAgent(q.f2401a).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        try {
            pVar = a3.get();
        } catch (Throwable unused2) {
        }
        boolean z2 = pVar != null && b((JSONObject) pVar.f7462a);
        int i2 = pVar != null ? (int) pVar.f7468g : 0;
        if (z2 || i2 != 200) {
            str = (pVar == null || (aVar = pVar.f7464c) == null) ? m1511("秪묗⅐ﾐ秽뭅⅗ﾑ秤묋⅍ﾈ秡").intern() : aVar.getMessage();
        } else {
            str = m1511("秼묀⅐ﾉ秪묗ℂﾌ秮묜ℂﾑ秠묑ℂﾌ秺묆⅁ﾚ秼묖").intern();
            z = true;
        }
        return new com.bytedance.sdk.openadsdk.c.h(z2, i2, str, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(@g0 k kVar, List<FilterWord> list) {
        JSONObject b2;
        if (j.a() && (b2 = b(kVar, list)) != null) {
            new d.c.b.a.b.h(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅃ﾏ秦뭊⅃ﾛ禠묐⅌ﾖ秠묋ℍﾛ秦묖ⅎﾖ秤묀ⅽﾚ秹묀⅌ﾋ禠").intern(), af.a(b2), null).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.b bVar) {
        bVar.a(-1, g.a(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.c cVar) {
        cVar.a(-1, g.a(-1));
    }

    private void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put(str, str2);
        }
    }

    private JSONObject a(AdSlot adSlot, int i2, l lVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1511("秦묁").intern(), adSlot.getCodeId());
            jSONObject.put(m1511("秮묁⅖ﾆ秿묀").intern(), i2);
            String intern = m1511("秽묀⅌ﾛ秪묗ⅽﾒ秪묑⅊ﾐ秫").intern();
            if (lVar != null) {
                jSONObject.put(intern, lVar.f2092e);
            } else {
                jSONObject.put(intern, 1);
            }
            jSONObject.put(m1511("秿묑⅒ﾓ秐묌ⅆﾌ").intern(), n.h().h(adSlot.getCodeId()));
            jSONObject.put(m1511("秿묊⅑").intern(), AdSlot.getPosition(i2));
            a(jSONObject, m1511("秮묆⅁ﾚ秿묑ⅇﾛ秐묖⅋ﾅ秪").intern(), adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            jSONObject.put(m1511("秦묖ⅽﾌ秺묕⅒ﾐ秽묑ⅽﾛ秿묉").intern(), adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i2 == 9 || i2 == 5) {
                jSONObject.put(m1511("秦묖ⅽﾐ秽묌ⅅﾖ秡묺⅃ﾛ").intern(), true);
            }
            int adCount = adSlot.getAdCount();
            if (adCount < 1) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i2 == 7 || i2 == 8) {
                adCount = 1;
            }
            if (!(lVar == null || lVar.f2091d == null)) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put(m1511("秮묁ⅽﾜ秠묐⅌ﾋ").intern(), adCount);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, String str, int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject2.put(m1511("秸묌ⅆﾋ秧").intern(), i2);
                jSONObject2.put(m1511("秧묀⅋ﾘ秧묑").intern(), i3);
                jSONArray.put(jSONObject2);
                jSONObject.put(str, jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    private void a(com.bytedance.sdk.openadsdk.c.a aVar) {
        JSONObject jSONObject;
        if (aVar != null && (jSONObject = aVar.f1698b) != null) {
            String optString = jSONObject.optString(m1511("秣묊ⅅﾠ秪묝⅖ﾍ秮").intern(), "");
            long e2 = af.e(optString);
            int f2 = af.f(optString);
            if (e2 == 0) {
                e2 = this.f2368e;
            }
            this.f2368e = e2;
            if (f2 == 0) {
                f2 = this.f2369f;
            }
            this.f2369f = f2;
        }
    }

    private static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m1511("秿묍⅍ﾑ秪").intern());
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(JSONObject jSONObject, final o.c cVar) {
        if (!j.a()) {
            if (cVar != null) {
                cVar.a(1000, m1511("⟰\uef2f\uaad5鎽⚏\uea16糐꺌\uec62뭉\uaad5羫մ섚絓諍Ȯ콣畺").intern());
            }
        } else if (jSONObject != null && cVar != null) {
            new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅃ﾏ秦뭊⅃ﾛ禠묐⅌ﾖ秠묋ℍﾌ秫묎ℍﾍ秪묒⅃ﾍ秫묺⅔ﾖ秫묀⅍\uffd0秽묀⅕ﾞ秽묁ℍ").intern(), f(jSONObject), new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.4
                /* renamed from: ًًًٌٌٍَُُُُِّْٕٕٖٕٕٟٓٓٚٞٔٗٝٔٝٛ٘ٙٛٞٔٔٙٚ٘٘  reason: not valid java name and contains not printable characters */
                private static String m1519(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 16999));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 27765));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 45059));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٍٍََُُُّْٟٜٖٜٜٕٜٟٖٜٟٜٕٙٞٙٚٗٝٔٗٗٚٗٛٔ٘ٗٙٚ  reason: not valid java name and contains not printable characters */
                private static int m1520(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-933317893);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // d.c.b.a.e.p.a
                public void a(d.c.b.a.e.p<JSONObject> pVar) {
                    JSONObject jSONObject2;
                    if (pVar == null || (jSONObject2 = pVar.f7462a) == null) {
                        p.this.a(cVar);
                        return;
                    }
                    c a2 = c.a(jSONObject2);
                    int i2 = a2.f2398a;
                    if (i2 != 20000) {
                        cVar.a(i2, g.a(i2));
                    } else if (a2.f2400c == null) {
                        p.this.a(cVar);
                    } else {
                        cVar.a(a2);
                    }
                }

                @Override // d.c.b.a.e.p.a
                public void b(d.c.b.a.e.p<JSONObject> pVar) {
                    d.c.b.a.f.a aVar;
                    int i2 = -2;
                    String a2 = g.a(-2);
                    if (pVar != null) {
                        i2 = (int) pVar.f7468g;
                    }
                    if (!(pVar == null || (aVar = pVar.f7464c) == null)) {
                        a2 = aVar.getMessage();
                    }
                    cVar.a(i2, a2);
                }
            }).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(int i2, String str, String str2, Bitmap bitmap) {
        final File a2;
        if (j.a() && bitmap != null && (a2 = a(bitmap)) != null) {
            String path = a2.getPath();
            com.bytedance.sdk.openadsdk.g.b bVar = new com.bytedance.sdk.openadsdk.g.b(m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅗ﾑ秦묊⅌\uffd0秼묀⅐ﾉ秦묆ⅇ\uffd0秼묁ⅉ\uffd0秺묕ⅎﾐ秮묁ℍ").intern(), new p.a<String>() { // from class: com.bytedance.sdk.openadsdk.core.p.5
                /* renamed from: ًًًًًًًٌٌٌٍٍٍٍِِْْْٖٖٟٕٕٜٕٝٗٗٞ٘ٞٝٝٓ٘٘ٔٚٔ  reason: not valid java name and contains not printable characters */
                private static int m1521(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-961085207);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٍَََُُِّّّّْْٟٜٖٕٟٟٜٖٟٟٕٖٓٔٝٞٛٓٔٛٛٔ٘ٔ  reason: not valid java name and contains not printable characters */
                private static String m1522(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 58047));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 16871));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 2065));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // d.c.b.a.e.p.a
                public void a(d.c.b.a.e.p<String> pVar) {
                    com.bytedance.sdk.openadsdk.utils.k.c(a2);
                }

                @Override // d.c.b.a.e.p.a
                public void b(d.c.b.a.e.p<String> pVar) {
                    com.bytedance.sdk.openadsdk.utils.k.c(a2);
                }
            });
            bVar.a(m1511("秽묌⅖").intern(), String.valueOf(i2));
            bVar.a(m1511("秽묀⅓ﾠ秦묁").intern(), str);
            bVar.a(m1511("秮묁ⅽﾖ秫").intern(), str2);
            bVar.a(m1511("秼묌ⅅﾑ").intern(), com.bytedance.sdk.openadsdk.utils.j.b(str + m1511("禵").intern() + i2));
            bVar.b(m1511("秦묈⅃ﾘ秪").intern(), path);
            bVar.setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000));
            bVar.build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        }
    }

    public File a(Bitmap bitmap) {
        Context context = this.f2364a;
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        String intern = m1511("秼묍⅍ﾋ").intern();
        sb.append(intern);
        File a2 = com.bytedance.sdk.openadsdk.utils.k.a(context, b2, intern, sb.toString());
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(a2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return a2;
    }

    private JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            String a2 = com.bytedance.sdk.openadsdk.core.a.a(str, com.bytedance.sdk.openadsdk.core.b.a());
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String upperCase = com.bytedance.sdk.openadsdk.utils.j.a(m1511("秦묁℟").intern() + a2 + m1511("禩묑⅋ﾒ秪묖⅖ﾞ秢묕℟").intern() + currentTimeMillis + m1511("禩묀⅚ﾋ禲").intern() + str2).toUpperCase();
            jSONObject.put(m1511("秦묁").intern(), a2);
            jSONObject.put(m1511("移묌⅏ﾚ秼묑⅃ﾒ秿").intern(), currentTimeMillis);
            jSONObject.put(m1511("秼묌ⅅﾑ").intern(), upperCase);
            jSONObject.put(m1511("秪묝⅖").intern(), str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(String str, String str2, final o.a aVar) {
        if (!j.a()) {
            if (aVar != null) {
                aVar.a(false, -1L, 0L);
            }
        } else if (str != null && str2 != null && aVar != null) {
            new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅃ﾏ秦뭊⅃ﾛ禠묐⅌ﾖ秠묋ℍﾌ秫묎ℍﾒ秮묑ⅇﾍ秦묄ⅎ\uffd0秬묍ⅇﾜ秤뭊").intern(), af.a(a(str, str2)), new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.6
                /* renamed from: ٌٌٌٌَُُُُِِّْْٖٖٜٜٟٟٜٕٖٜٙٔٙٙٝٚٗٗٗٝٞٞٞ٘ٙٙ  reason: not valid java name and contains not printable characters */
                private static int m1523(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1467151274;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٍٍٍَُُِِِّّٟٟٕٖٖٜٖٜٞٚٛٗٛٙ٘ٗٞٗ٘ٚٓ٘ٙٓٓ  reason: not valid java name and contains not printable characters */
                private static String m1524(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 11296));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 10240));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 49512));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // d.c.b.a.e.p.a
                public void a(d.c.b.a.e.p<JSONObject> pVar) {
                    long j2;
                    long j3;
                    boolean z;
                    JSONObject jSONObject = pVar.f7462a;
                    if (jSONObject != null) {
                        b a2 = b.a(jSONObject);
                        j3 = a2.f2396a;
                        long j4 = pVar.f7467f;
                        z = a2.f2397b;
                        j2 = j4;
                    } else {
                        j3 = -1;
                        j2 = 0;
                        z = false;
                    }
                    aVar.a(z, j3, j2);
                }

                @Override // d.c.b.a.e.p.a
                public void b(d.c.b.a.e.p<JSONObject> pVar) {
                    long j2 = pVar.f7468g;
                    if (j2 == 0) {
                        j2 = -1;
                    }
                    aVar.a(false, j2, pVar.f7467f);
                }
            }).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(800)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.c.h a(JSONObject jSONObject) {
        boolean z;
        d.c.b.a.e.p b2;
        if (!j.a() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        d.c.b.a.b.i a2 = d.c.b.a.b.i.a();
        boolean z2 = true;
        new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦묖ℌﾌ秡묖⅑ﾛ秤뭋⅁ﾐ秢뭊⅃ﾏ秦뭊⅃ﾛ禠묐⅌ﾖ秠묋ℍﾌ秫묎ℍﾌ移묄⅖ﾌ禠묇⅃ﾋ秬묍ℍ").intern(), af.a(jSONObject), a2).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000)).setUserAgent(q.f2401a).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        String intern = m1511("秪묗⅐ﾐ秽뭅⅗ﾑ秤묋⅍ﾈ秡").intern();
        int i2 = 0;
        try {
            b2 = a2.get();
        } catch (Throwable unused) {
            z2 = false;
            z = false;
        }
        if (b2 == null) {
            return new com.bytedance.sdk.openadsdk.c.h(false, 0, intern, false);
        }
        if (b2.f7462a != 0) {
            int optInt = ((JSONObject) b2.f7462a).optInt(m1511("秬묊ⅆﾚ").intern(), -1);
            intern = ((JSONObject) b2.f7462a).optString(m1511("秫묄⅖ﾞ").intern(), "");
            z = optInt == 20000;
            if (optInt != 60005) {
                z2 = false;
            }
        } else {
            z2 = false;
            z = false;
        }
        try {
            i2 = (int) b2.f7468g;
            if (b2.f7464c != null) {
                intern = b2.f7464c.getMessage();
            }
        } catch (Throwable unused2) {
        }
        return new com.bytedance.sdk.openadsdk.c.h(z, i2, intern, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public boolean a(JSONObject jSONObject, int i2) {
        String intern = m1511("秼묐⅁ﾜ秪묖⅑").intern();
        if (!j.a()) {
            return false;
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return true;
        }
        d.c.b.a.b.i a2 = d.c.b.a.b.i.a();
        new d.c.b.a.b.f(1, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秦뭋⅑ﾑ秼묖ⅆﾔ禡묆⅍ﾒ禠묌⅌ﾌ秿묀⅁ﾋ禠묄ⅇﾘ秦묖ℍﾜ秣묌ⅇﾑ移뭊⅒ﾞ秨묀ℍ").intern(), jSONObject, a2).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000).b(i2)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        try {
            d.c.b.a.e.p b2 = a2.get();
            if (b2 == null || b2.f7462a == 0) {
                return false;
            }
            return intern.equals(((JSONObject) b2.f7462a).optString(m1511("秼묑⅃ﾋ秺묖").intern(), intern));
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.core.e.o a() {
        d.c.b.a.e.p pVar;
        if (!j.a()) {
            return null;
        }
        d.c.b.a.b.i a2 = d.c.b.a.b.i.a();
        new d.c.b.a.b.j(0, m1511("秧묑⅖ﾏ秼뭟ℍ\uffd0秼묃ℑￒ移묑⅁ﾛ秡뭈⅖ﾐ秼뭋⅒ﾌ移묄⅖ﾏ禡묆⅍ﾒ禠묊⅀ﾕ禠묄ⅆￒ秿묄⅖ﾋ秪묗⅌\uffd0秽묀⅌ﾛ秪묗ⅇﾍ禠묕⅃ﾜ秤묄ⅅﾚ禡묏⅑ﾐ秡").intern(), a2).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().a(10000)).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f2364a).d());
        try {
            pVar = a2.get();
        } catch (Exception unused) {
            pVar = null;
        }
        if (pVar == null || !pVar.a()) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.core.e.o.d((String) pVar.f7462a);
    }
}
