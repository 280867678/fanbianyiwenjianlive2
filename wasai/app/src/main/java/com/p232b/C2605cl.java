package com.p232b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.p232b.C2629de;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AuthUtil.java */
/* renamed from: com.b.cl */
/* loaded from: classes.dex */
public final class C2605cl {

    /* renamed from: A */
    private static int f12883A = 0;

    /* renamed from: B */
    private static int f12884B = 0;

    /* renamed from: C */
    private static boolean f12885C = true;

    /* renamed from: D */
    private static int f12886D = 1000;

    /* renamed from: E */
    private static int f12887E = 200;

    /* renamed from: F */
    private static boolean f12888F = false;

    /* renamed from: G */
    private static int f12889G = 20;

    /* renamed from: H */
    private static boolean f12890H = true;

    /* renamed from: I */
    private static boolean f12891I = true;

    /* renamed from: J */
    private static int f12892J = -1;

    /* renamed from: K */
    private static long f12893K = 0;

    /* renamed from: Q */
    private static String f12899Q = null;

    /* renamed from: R */
    private static String f12900R = null;

    /* renamed from: a */
    public static boolean f12909a = true;

    /* renamed from: b */
    static boolean f12924b = false;

    /* renamed from: j */
    private static boolean f12932j = false;

    /* renamed from: k */
    private static String f12933k = "提示信息";

    /* renamed from: l */
    private static String f12934l = "确认";

    /* renamed from: m */
    private static String f12935m = "取消";

    /* renamed from: n */
    private static String f12936n = "";

    /* renamed from: o */
    private static String f12937o = "";

    /* renamed from: p */
    private static String f12938p = "";

    /* renamed from: q */
    private static boolean f12939q = false;

    /* renamed from: r */
    private static long f12940r = 0;

    /* renamed from: s */
    private static long f12941s = 0;

    /* renamed from: t */
    private static long f12942t = 5000;

    /* renamed from: u */
    private static boolean f12943u = false;

    /* renamed from: v */
    private static int f12944v = 0;

    /* renamed from: w */
    private static boolean f12945w = false;

    /* renamed from: x */
    private static int f12946x = 0;

    /* renamed from: y */
    private static boolean f12947y = false;

    /* renamed from: z */
    private static int f12948z = 3600000;

    /* renamed from: L */
    private static ArrayList<String> f12894L = new ArrayList<>();

    /* renamed from: M */
    private static boolean f12895M = false;

    /* renamed from: N */
    private static int f12896N = -1;

    /* renamed from: O */
    private static long f12897O = 0;

    /* renamed from: P */
    private static ArrayList<String> f12898P = new ArrayList<>();

    /* renamed from: S */
    private static boolean f12901S = false;

    /* renamed from: T */
    private static boolean f12902T = false;

    /* renamed from: U */
    private static int f12903U = 3000;

    /* renamed from: V */
    private static int f12904V = 3000;

    /* renamed from: W */
    private static boolean f12905W = true;

    /* renamed from: X */
    private static long f12906X = 300000;

    /* renamed from: Y */
    private static boolean f12907Y = false;

    /* renamed from: c */
    static boolean f12925c = false;

    /* renamed from: Z */
    private static List<OtherServiceEntity> f12908Z = new ArrayList();

    /* renamed from: aa */
    private static boolean f12910aa = false;

    /* renamed from: ab */
    private static long f12911ab = 0;

    /* renamed from: ac */
    private static int f12912ac = 0;

    /* renamed from: ad */
    private static int f12913ad = 0;

    /* renamed from: ae */
    private static List<String> f12914ae = new ArrayList();

    /* renamed from: af */
    private static boolean f12915af = true;

    /* renamed from: ag */
    private static int f12916ag = 80;

    /* renamed from: d */
    static int f12926d = 3600000;

    /* renamed from: ah */
    private static boolean f12917ah = false;

    /* renamed from: ai */
    private static boolean f12918ai = true;

    /* renamed from: e */
    static long f12927e = 0;

    /* renamed from: f */
    static long f12928f = 0;

    /* renamed from: g */
    static boolean f12929g = false;

    /* renamed from: h */
    static boolean f12930h = true;

    /* renamed from: aj */
    private static boolean f12919aj = false;

    /* renamed from: ak */
    private static boolean f12920ak = true;

    /* renamed from: al */
    private static boolean f12921al = false;

    /* renamed from: am */
    private static int f12922am = -1;

    /* renamed from: i */
    static boolean f12931i = false;

    /* renamed from: an */
    private static boolean f12923an = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthUtil.java */
    /* renamed from: com.b.cl$a */
    /* loaded from: classes.dex */
    public static class C2606a {

        /* renamed from: a */
        boolean f12949a = false;

        /* renamed from: b */
        String f12950b = "0";

        /* renamed from: c */
        boolean f12951c = false;

        /* renamed from: d */
        int f12952d = 5;

        C2606a() {
        }
    }

    /* renamed from: A */
    public static boolean m12154A() {
        boolean z = f12929g;
        if (!z) {
            return z;
        }
        f12929g = false;
        return true;
    }

    /* renamed from: B */
    public static boolean m12153B() {
        return f12930h;
    }

    /* renamed from: C */
    public static boolean m12152C() {
        return f12919aj;
    }

    /* renamed from: D */
    public static boolean m12151D() {
        return f12921al;
    }

    /* renamed from: E */
    public static boolean m12150E() {
        return f12920ak;
    }

    /* renamed from: F */
    public static int m12149F() {
        return f12922am;
    }

    /* renamed from: G */
    public static boolean m12148G() {
        return f12931i;
    }

    /* renamed from: H */
    public static boolean m12147H() {
        return f12923an;
    }

    /* renamed from: a */
    private static C2606a m12140a(JSONObject jSONObject, String str) {
        C2606a aVar;
        Throwable th;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 != null) {
                    aVar = new C2606a();
                    try {
                        aVar.f12949a = C2629de.m11846a(jSONObject2.optString(HmsInstanceIdEx.f15351a), false);
                        aVar.f12950b = jSONObject2.optString("t");
                        aVar.f12951c = C2629de.m11846a(jSONObject2.optString("st"), false);
                        aVar.f12952d = jSONObject2.optInt("i", 0);
                        return aVar;
                    } catch (Throwable th2) {
                        th = th2;
                        C2607cm.m12093a(th, "AuthUtil", "getLocateObj");
                        return aVar;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                aVar = null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m12146a() {
        return f12943u;
    }

    /* renamed from: a */
    public static boolean m12145a(long j) {
        long b = C2613cu.m11989b();
        return f12939q && b - f12941s <= f12940r && b - j >= f12942t;
    }

    /* renamed from: a */
    public static boolean m12144a(Context context) {
        f12890H = true;
        boolean z = false;
        try {
            f12932j = C2611ct.m12014b(context, "pref", "oda", false);
            C2629de.C2630a a = C2629de.m11849a(context, C2607cm.m12092b(), C2607cm.m12090c(), f12932j);
            if (a != null) {
                z = m12141a(context, a);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AuthUtil", "getConfig");
        }
        f12928f = C2613cu.m11989b();
        f12927e = C2613cu.m11989b();
        return z;
    }

    /* renamed from: a */
    public static boolean m12143a(Context context, long j) {
        if (!f12902T) {
            return false;
        }
        long a = C2613cu.m12012a();
        if (a - j < f12903U) {
            return false;
        }
        if (f12904V == -1) {
            return true;
        }
        if (!C2613cu.m11976c(a, C2611ct.m12016b(context, "pref", "ngpsTime", 0L))) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("pref", 0).edit();
                edit.putLong("ngpsTime", a);
                edit.putInt("ngpsCount", 0);
                C2611ct.m12018a(edit);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AuthUtil", "resetPrefsNGPS");
            }
            C2611ct.m12022a(context, "pref", "ngpsCount", 1);
            return true;
        }
        int b = C2611ct.m12017b(context, "pref", "ngpsCount", 0);
        if (b >= f12904V) {
            return false;
        }
        C2611ct.m12022a(context, "pref", "ngpsCount", b + 1);
        return true;
    }

    /* renamed from: a */
    private static boolean m12142a(Context context, C2629de.C2630a.C2632b bVar, String str, String str2) {
        if (bVar != null) {
            try {
                boolean z = bVar.f13154a;
                String str3 = bVar.f13155b;
                String str4 = bVar.f13156c;
                String str5 = bVar.f13157d;
                boolean z2 = bVar.f13158e;
                C2651dn a = C2607cm.m12094a(str, str2);
                if (z) {
                    if (z2 && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str5)) {
                        C2683w wVar = new C2683w(str3, str4);
                        wVar.m11598a(f12932j);
                        C2684x.m11585b(context, wVar, a);
                    }
                } else if (ReportUtil.m12048a(context, a)) {
                    RollBackDynamic.m12027a(context, str, "config|get dex able is false");
                }
                return z && z2;
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AuthUtil", "downLoadPluginDex");
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02e3 A[Catch: Throwable -> 0x035a, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x037b A[Catch: Throwable -> 0x03e7, TRY_LEAVE, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0398 A[Catch: Throwable -> 0x03e7, TRY_LEAVE, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03bf A[Catch: Throwable -> 0x03e7, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03f3 A[Catch: Throwable -> 0x041e, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x042a A[Catch: Throwable -> 0x045a, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0466 A[Catch: Throwable -> 0x0471, TRY_LEAVE, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x047d A[Catch: Throwable -> 0x0576, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0582 A[Catch: Throwable -> 0x059d, TryCatch #7 {Throwable -> 0x0678, blocks: (B:95:0x02a3, B:196:0x05a5, B:191:0x057e, B:193:0x0582, B:195:0x0592, B:135:0x03ef, B:137:0x03f3, B:139:0x0403, B:141:0x040b, B:142:0x0410, B:143:0x0414, B:61:0x01b8, B:63:0x01bc, B:65:0x01eb, B:66:0x01ed, B:68:0x0231, B:70:0x023b, B:72:0x0243, B:77:0x0251, B:83:0x025e, B:114:0x0363, B:116:0x0367, B:118:0x0373, B:120:0x037b, B:122:0x0390, B:124:0x0398, B:126:0x03b1, B:128:0x03b5, B:129:0x03b7, B:131:0x03bf, B:133:0x03c5, B:134:0x03d2, B:125:0x03a0, B:121:0x037f, B:97:0x02a7, B:99:0x02ab, B:101:0x02bb, B:103:0x02c3, B:17:0x00c3, B:19:0x00c7, B:21:0x00e1, B:25:0x00e8, B:27:0x00ee, B:29:0x010a, B:32:0x0111, B:34:0x0117, B:35:0x0123, B:37:0x0127, B:39:0x012d, B:41:0x013d, B:198:0x05a9, B:200:0x05b1, B:202:0x05cb, B:204:0x0607, B:206:0x060d, B:208:0x0613, B:212:0x0626, B:214:0x062a, B:215:0x0636, B:217:0x0642, B:218:0x0649, B:150:0x0462, B:152:0x0466, B:42:0x0149, B:44:0x014d, B:46:0x015d, B:48:0x0179, B:51:0x0180, B:53:0x0186, B:54:0x0192, B:56:0x0196, B:58:0x019c, B:60:0x01ac, B:3:0x0005, B:7:0x0037, B:9:0x0047, B:5:0x0009, B:6:0x0020, B:12:0x005a, B:153:0x0479, B:155:0x047d, B:157:0x04ab, B:162:0x04b5, B:165:0x04bb, B:166:0x04c2, B:182:0x054f, B:185:0x0558, B:187:0x055e, B:189:0x056e, B:84:0x0269, B:86:0x0272, B:88:0x027e, B:90:0x0284, B:93:0x028b, B:94:0x0297, B:144:0x0426, B:146:0x042a, B:148:0x043a, B:149:0x0447, B:104:0x02df, B:106:0x02e3, B:108:0x030a, B:109:0x030c, B:111:0x0312, B:112:0x0314), top: B:236:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0259  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m12141a(android.content.Context r16, com.p232b.C2629de.C2630a r17) {
        /*
            Method dump skipped, instructions count: 1657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2605cl.m12141a(android.content.Context, com.b.de$a):boolean");
    }

    /* renamed from: b */
    public static int m12139b() {
        return f12944v;
    }

    /* renamed from: b */
    public static boolean m12138b(long j) {
        if (!f12905W) {
            return false;
        }
        long a = C2613cu.m12012a() - j;
        long j2 = f12906X;
        return j2 < 0 || a < j2;
    }

    /* renamed from: b */
    public static boolean m12137b(Context context) {
        if (!f12891I) {
            return false;
        }
        if (f12892J == -1 || f12893K == 0) {
            return true;
        }
        if (!C2613cu.m11985b(f12893K, C2611ct.m12016b(context, "pref", "nowtime", 0L))) {
            m12123i(context);
            C2611ct.m12022a(context, "pref", AlbumLoader.COLUMN_COUNT, 1);
            return true;
        }
        int b = C2611ct.m12017b(context, "pref", AlbumLoader.COLUMN_COUNT, 0);
        if (b >= f12892J) {
            return false;
        }
        C2611ct.m12022a(context, "pref", AlbumLoader.COLUMN_COUNT, b + 1);
        return true;
    }

    /* renamed from: c */
    public static boolean m12136c() {
        return f12945w;
    }

    /* renamed from: c */
    public static boolean m12135c(Context context) {
        if (!f12895M) {
            return false;
        }
        if (f12896N == -1 || f12897O == 0) {
            return true;
        }
        if (!C2613cu.m11985b(f12897O, C2611ct.m12016b(context, "pref", "pushSerTime", 0L))) {
            m12121j(context);
            C2611ct.m12022a(context, "pref", "pushCount", 1);
            return true;
        }
        int b = C2611ct.m12017b(context, "pref", "pushCount", 0);
        if (b >= f12896N) {
            return false;
        }
        C2611ct.m12022a(context, "pref", "pushCount", b + 1);
        return true;
    }

    /* renamed from: d */
    public static int m12134d() {
        return f12946x;
    }

    /* renamed from: d */
    public static boolean m12133d(Context context) {
        int i;
        int i2;
        int b;
        if (!f12901S || (i = f12884B) <= 0 || (i2 = f12883A) <= 0 || i > i2) {
            return false;
        }
        long b2 = C2611ct.m12016b(context, "abcd", "lct", 0L);
        long b3 = C2611ct.m12016b(context, "abcd", "lst", 0L);
        long b4 = C2613cu.m11989b();
        if (b4 < b2) {
            C2611ct.m12021a(context, "abcd", "lct", b4);
            return false;
        }
        if (b4 - b2 > JConstants.DAY) {
            C2611ct.m12021a(context, "abcd", "lct", b4);
            C2611ct.m12022a(context, "abcd", "t", 0);
        }
        if (b4 - b3 < f12948z || (b = C2611ct.m12017b(context, "abcd", "t", 0) + 1) > f12883A) {
            return false;
        }
        C2611ct.m12021a(context, "abcd", "lst", b4);
        C2611ct.m12022a(context, "abcd", "t", b);
        return true;
    }

    /* renamed from: e */
    public static void m12131e(Context context) {
        try {
            f12885C = C2611ct.m12014b(context, "pref", "exception", f12885C);
            m12129f(context);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            f12886D = C2611ct.m12017b(context, "pref", "fn", f12886D);
            f12887E = C2611ct.m12017b(context, "pref", "mpn", f12887E);
            f12888F = C2611ct.m12014b(context, "pref", "igu", f12888F);
            f12889G = C2611ct.m12017b(context, "pref", "ms", f12889G);
            C2554ay.m12431a(f12886D, f12888F, f12889G);
        } catch (Throwable unused) {
        }
        try {
            f12905W = C2611ct.m12014b(context, "pref", "ca", f12905W);
            f12906X = C2611ct.m12016b(context, "pref", "ct", f12906X);
        } catch (Throwable unused2) {
        }
        try {
            f12930h = C2611ct.m12014b(context, "pref", "fr", f12930h);
        } catch (Throwable unused3) {
        }
        try {
            f12919aj = C2611ct.m12014b(context, "pref", "ok0", f12919aj);
            f12931i = C2611ct.m12014b(context, "pref", "ok1", f12931i);
            f12920ak = C2611ct.m12014b(context, "pref", "ok2", f12920ak);
            f12921al = C2611ct.m12014b(context, "pref", "ok3", f12921al);
        } catch (Throwable unused4) {
        }
        try {
            f12923an = C2611ct.m12014b(context, "pref", "asw", f12923an);
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: e */
    public static boolean m12132e() {
        return f12947y;
    }

    /* renamed from: f */
    public static String m12130f() {
        return f12933k;
    }

    /* renamed from: f */
    public static void m12129f(Context context) {
        try {
            C2651dn b = C2607cm.m12092b();
            b.m11752a(f12885C);
            C2664k.m11681a(context, b);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    public static String m12128g() {
        return f12934l;
    }

    /* renamed from: g */
    public static boolean m12127g(Context context) {
        int i = f12912ac;
        boolean z = i != -1 && i < f12913ad;
        if (!(!f12910aa || f12912ac == 0 || f12913ad == 0 || f12911ab == 0 || z)) {
            List<String> list = f12914ae;
            if (list != null && list.size() > 0) {
                for (String str : f12914ae) {
                    if (C2613cu.m11983b(context, str)) {
                        return false;
                    }
                }
            }
            if (f12912ac == -1 && f12913ad == -1) {
                return true;
            }
            long b = C2611ct.m12016b(context, "pref", "ots", 0L);
            long b2 = C2611ct.m12016b(context, "pref", "otsh", 0L);
            int b3 = C2611ct.m12017b(context, "pref", "otn", 0);
            int b4 = C2611ct.m12017b(context, "pref", "otnh", 0);
            if (f12912ac != -1) {
                if (!C2613cu.m11985b(f12911ab, b)) {
                    try {
                        SharedPreferences.Editor edit = context.getSharedPreferences("pref", 0).edit();
                        edit.putLong("ots", f12911ab);
                        edit.putLong("otsh", f12911ab);
                        edit.putInt("otn", 0);
                        edit.putInt("otnh", 0);
                        C2611ct.m12018a(edit);
                    } catch (Throwable th) {
                        C2607cm.m12093a(th, "AuthUtil", "resetPrefsBind");
                    }
                    C2611ct.m12022a(context, "pref", "otn", 1);
                    C2611ct.m12022a(context, "pref", "otnh", 1);
                    return true;
                } else if (b3 < f12912ac) {
                    if (f12913ad == -1) {
                        C2611ct.m12022a(context, "pref", "otn", b3 + 1);
                        C2611ct.m12022a(context, "pref", "otnh", 0);
                        return true;
                    } else if (!C2613cu.m12006a(f12911ab, b2)) {
                        C2611ct.m12021a(context, "pref", "otsh", f12911ab);
                        C2611ct.m12022a(context, "pref", "otn", b3 + 1);
                        C2611ct.m12022a(context, "pref", "otnh", 1);
                        return true;
                    } else if (b4 < f12913ad) {
                        C2611ct.m12022a(context, "pref", "otn", b3 + 1);
                        C2611ct.m12022a(context, "pref", "otnh", b4 + 1);
                        return true;
                    }
                }
            }
            if (f12912ac == -1) {
                C2611ct.m12022a(context, "pref", "otn", 0);
                if (f12913ad == -1) {
                    C2611ct.m12022a(context, "pref", "otnh", 0);
                    return true;
                } else if (!C2613cu.m12006a(f12911ab, b2)) {
                    C2611ct.m12021a(context, "pref", "otsh", f12911ab);
                    C2611ct.m12022a(context, "pref", "otnh", 1);
                    return true;
                } else if (b4 < f12913ad) {
                    C2611ct.m12022a(context, "pref", "otnh", b4 + 1);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String m12126h() {
        return f12935m;
    }

    /* renamed from: h */
    public static boolean m12125h(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (C2613cu.m11989b() - f12928f >= f12926d) {
                f12929g = true;
                return true;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "isConfigNeedUpdate");
        }
        return false;
    }

    /* renamed from: i */
    public static String m12124i() {
        return f12936n;
    }

    /* renamed from: i */
    private static void m12123i(Context context) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences("pref", 0).edit();
            edit.putLong("nowtime", f12893K);
            edit.putInt(AlbumLoader.COLUMN_COUNT, 0);
            C2611ct.m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AuthUtil", "resetPrefsBind");
        }
    }

    /* renamed from: j */
    public static String m12122j() {
        return f12937o;
    }

    /* renamed from: j */
    private static void m12121j(Context context) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences("pref", 0).edit();
            edit.putLong("pushSerTime", f12897O);
            edit.putInt("pushCount", 0);
            C2611ct.m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AuthUtil", "resetPrefsBind");
        }
    }

    /* renamed from: k */
    public static String m12120k() {
        return f12938p;
    }

    /* renamed from: l */
    public static boolean m12119l() {
        return f12924b;
    }

    /* renamed from: m */
    public static ArrayList<String> m12118m() {
        return f12894L;
    }

    /* renamed from: n */
    public static ArrayList<String> m12117n() {
        return f12898P;
    }

    /* renamed from: o */
    public static boolean m12116o() {
        return f12885C;
    }

    /* renamed from: p */
    public static int m12115p() {
        return f12887E;
    }

    /* renamed from: q */
    public static boolean m12114q() {
        return f12890H;
    }

    /* renamed from: r */
    public static void m12113r() {
        f12890H = false;
    }

    /* renamed from: s */
    public static boolean m12112s() {
        return f12902T;
    }

    /* renamed from: t */
    public static long m12111t() {
        return f12906X;
    }

    /* renamed from: u */
    public static boolean m12110u() {
        return f12905W;
    }

    /* renamed from: v */
    public static boolean m12109v() {
        return f12907Y;
    }

    /* renamed from: w */
    public static List<OtherServiceEntity> m12108w() {
        return f12908Z;
    }

    /* renamed from: x */
    public static boolean m12107x() {
        return f12915af;
    }

    /* renamed from: y */
    public static int m12106y() {
        return f12916ag;
    }

    /* renamed from: z */
    public static boolean m12105z() {
        return f12918ai;
    }
}
