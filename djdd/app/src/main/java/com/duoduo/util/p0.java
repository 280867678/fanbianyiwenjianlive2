package com.duoduo.util;

import android.content.pm.PackageInfo;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;
import d.e.b.g.f;
import d.e.b.g.q;
import g.s;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserActionTracker.java */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4932a = "UserActionTracker";

    /* compiled from: UserActionTracker.java */
    /* loaded from: classes.dex */
    static class a extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ JSONObject f4933e;

        a(JSONObject jSONObject) {
            this.f4933e = jSONObject;
        }

        /* renamed from: ًٍَُُُُُِِِِْْْٖٜٖٟٖٕٟٚٚٔٛٔ٘ٓ٘ٔٝٓٛٗٙٔٛٔٔ  reason: not valid java name and contains not printable characters */
        private static int m4029(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1800758221;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٍََََُّّّْْٖٖٟٜٟٖٜٗٚٗٓٞٚ٘ٓٛٝٙٛٗٛٝٚ  reason: not valid java name and contains not printable characters */
        private static String m4030(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58274));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18883));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61680));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            p0.a(m4030("\ue3d0䦦\uf080ﾐ\ue3d0䦷\uf0afﾝ\ue3d7䦤").intern(), this.f4933e);
        }
    }

    private p0() {
    }

    private static String a() {
        return d.e.b.a.e() + m4028("ぞ쳱ꥰ\uffd0〝쳨ꤣ\uffd1、쳯ꤴ").intern();
    }

    private static String b() {
        return f.b().a(m4028("〤쳷ꤣﾍ【쳣ꤡ").intern(), m4028("〵쳢ꤪﾖ〔쳣ꤔﾚ〃쳪꤭ﾌ。쳮꤫ﾑ〴쳩ꤥﾝ〝쳢").intern(), 1) != 1 ? m4028("〕쳭ꥱ").intern() : m4028("〕쳭ꥷ").intern();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static void c() {
        try {
            JSONArray jSONArray = new JSONArray();
            List<PackageInfo> installedPackages = App.d().getPackageManager().getInstalledPackages(0);
            for (int i2 = 0; i2 < installedPackages.size(); i2++) {
                PackageInfo packageInfo = installedPackages.get(i2);
                if ((packageInfo.applicationInfo.flags & 1) == 0) {
                    jSONArray.put(packageInfo.packageName);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m4028("〰쳷ꤴﾶ〕").intern(), m4028("〕쳭ꤠﾛ").intern());
            jSONObject.put(m4028("〽쳮ꤷﾋ").intern(), jSONArray);
            a(m4028("【쳷ꤴﾓ〘쳴ꤰ").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: ًًٍٍٍٍََُِِِّّْٕٜٕٖٖٟٕٕٖٙٛٝٚٗ٘٘ٙٗٛٝٚٙٙ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m4027(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 793978284;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍََُُُِّّْٖٜٕٕٕٕٜٚٝٞٔ٘ٛٝٗٗٚٓٚٔ٘ٞٞٞٛٚ٘  reason: not valid java name and contains not printable characters */
    private static String m4028(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12401));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52359));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43332));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(String str, int i2, String str2, String str3, String str4, String str5) {
        com.duoduo.util.v0.a.b(m4028("〤쳴ꤡﾍ〰쳤ꤰﾖ〞쳩ꤐﾍ【쳤꤯ﾚ〃").intern(), m4028("【쳤ꤰﾖ〞쳩\ua97e").intern() + str + m4028("そ쳥꤫ﾐ〚쳎ꤠￅ").intern() + i2);
        int c2 = q.k().c();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4028("〸쳳ꤡﾒ〸쳣").intern(), i2);
            jSONObject.put(m4028("〤쳮ꤠ").intern(), c2);
            jSONObject.put(m4028("〴쳿ꤰ").intern(), str5);
            jSONObject.put(m4028("〢쳵ꤧ").intern(), str2);
            jSONObject.put(m4028("〥쳾ꤴﾚ").intern(), str3);
            jSONObject.put(m4028("〢쳲ꤦﾫ〈쳷ꤡ").intern(), str4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a(str, jSONObject);
    }

    public static void a(String str, int i2, String str2, String str3, String str4) {
        a(str, i2, str2, str3, str4, "");
    }

    public static void a(int i2, String str, int i3, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4028("〸쳣").intern(), i2);
            jSONObject.put(m4028("〨쳬ꤍﾛ").intern(), str);
            jSONObject.put(m4028("〲쳨ꤠﾚ").intern(), i3);
            jSONObject.put(m4028("〸쳩ꤢﾐ").intern(), str2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a(m4028("〜쳱ꤛﾏ〝쳦ꤽﾠ〔쳵ꤶﾐ〃").intern(), jSONObject);
    }

    public static void a(String str, JSONObject jSONObject) {
        s.a aVar = new s.a();
        aVar.a(m4028("【쳤ꤰ").intern(), str);
        aVar.a(m4028("〕쳦ꤰﾞ").intern(), com.duoduo.util.s0.c.h(jSONObject.toString()));
        String str2 = a() + m4028("ぎ쳦ꤧﾋが").intern() + str + m4028("し쳣ꤥﾋ【첺").intern() + d.e.b.c.a(jSONObject) + m4028("し쳢ꤼﾋ〃쳦ꥹ").intern() + d.e.b.c.b();
        q.a(a(), aVar);
    }

    public static void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4028("〵쳮ꤠ").intern(), h.a());
            jSONObject.put(m4028("〢쳃꤇ﾞ〃쳣").intern(), str);
            jSONObject.put(m4028("〲쳯ꤥﾑ〟쳢ꤨ").intern(), b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a(m4028("、쳢ꤶﾒ〘쳴ꤷﾖ〞쳩").intern(), jSONObject);
    }

    public static void a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4028("〵쳮ꤠ").intern(), h.a());
            jSONObject.put(m4028("〢쳃꤇ﾞ〃쳣").intern(), str);
            jSONObject.put(m4028("〡쳯꤫ﾑ〔쳔ꤰﾞ々쳢").intern(), str2);
            jSONObject.put(m4028("〲쳯ꤥﾑ〟쳢ꤨ").intern(), b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a(m4028("、쳢ꤶﾒ〘쳴ꤷﾖ〞쳩").intern(), jSONObject);
    }

    public static void a(String str, String str2, String str3, Exception exc) {
        int a2 = f.b().a(m4028("〳쳲ꤣﾭ〔쳷꤫ﾍ々").intern(), m4028("〸쳴꤁ﾑ【쳥ꤨﾚ").intern(), 0);
        int a3 = f0.a(m4028("。쳷ꤛﾍ〔쳷꤫ﾍ々쳘ꤦﾊ〖").intern(), 0);
        if (a2 == 1 || a3 == 1) {
            JSONObject jSONObject = new JSONObject();
            try {
                String intern = m4028("〰쳷ꤴﾩ〔쳵").intern();
                jSONObject.put(intern, b.UMENG_CHANNEL + m4028("〮").intern() + b.VERSION_CODE);
                jSONObject.put(m4028("〾쳔ꤒﾚ〃").intern(), h.OS_VERSION);
                jSONObject.put(m4028("〵쳢ꤲﾖ〒쳢").intern(), h.MODEL_NAME);
                jSONObject.put(m4028("〤쳮ꤠ").intern(), q.k().c());
                jSONObject.put(m4028("〤쳉ꤥﾒ〔").intern(), q.k().b());
                jSONObject.put(m4028("〲쳨ꤠﾚ").intern(), str2);
                jSONObject.put(m4028("〿쳢ꤰﾾ〇쳦꤭ﾓ【쳥ꤨﾚ").intern(), NetworkStateUtil.l());
                jSONObject.put(m4028("〿쳢ꤰﾫ〈쳷ꤡ").intern(), NetworkStateUtil.f());
                jSONObject.put(m4028("〥쳾ꤴﾚ").intern(), str);
                jSONObject.put(m4028("〴쳿ꤰﾍ【").intern(), str3);
                if (exc != null) {
                    jSONObject.put(m4028("〴쳿ꤧﾚ、쳳꤭ﾐ〟").intern(), exc.getMessage());
                    jSONObject.put(m4028("〢쳳ꤥﾜ〚쳓ꤶﾞ〒쳢").intern(), k0.a(exc));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            c.b().a(new a(jSONObject));
        }
    }
}
