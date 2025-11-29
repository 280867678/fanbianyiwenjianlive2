package com.bytedance.embedapplog.d;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.util.UriConfig;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static JSONObject f1425a;

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f1427c;

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f1428d;

    /* renamed from: e  reason: collision with root package name */
    static final String[] f1429e;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f1426b = {m668("᱗υ嶖").intern(), m668("᱀Ϗ嶑ﾫ").intern()};

    /* renamed from: f  reason: collision with root package name */
    private static UriConfig f1430f = UriConfig.creatUriConfig(0);

    static {
        String intern = m668("ᱱϩ嶦").intern();
        String intern2 = m668("ᱤϴ嶝ﾛᱱϴ嶣").intern();
        f1428d = new String[]{intern, m668("ᱱϰ嶲ﾠᱦϥ嶰ﾌᱹϯ嶬").intern(), intern2, m668("ᱴϥ嶴ﾖᱳϥ嶝ﾖᱴ").intern()};
        String intern3 = m668("ᱴϥ嶴ﾖᱳϥ嶝ﾏᱼϡ嶶ﾙ᱿ϲ嶯").intern();
        f1429e = new String[]{intern, m668("ᱦϥ嶰ﾌᱹϯ嶬ﾠᱳϯ嶦ﾚ").intern(), m668("ᱱϢ嶝ﾜᱼϩ嶧ﾑᱤ").intern(), m668("ᱱϢ嶝ﾉᱵϲ嶱ﾖ᱿Ϯ").intern(), m668("ᱱϢ嶝ﾙᱵϡ嶶ﾊᱢϥ").intern(), m668("ᱱϢ嶝ﾘᱢϯ嶷ﾏ").intern(), m668("ᱹϩ嶦").intern(), intern3};
        f1427c = new String[]{intern2, intern3};
    }

    private static String a(String str) {
        String[] strArr;
        if (TextUtils.isEmpty(str) || !AppLog.getEncryptAndCompress()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : f1428d) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (Pair pair : arrayList) {
            buildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        buildUpon.appendQueryParameter(m668("ᱤϴ嶝ﾖ᱾Ϧ嶭").intern(), new String(Base64.encode(AppLog.toEncryptByte(query), 8)));
        return buildUpon.build().toString();
    }

    public static boolean b(String str, JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder(str);
        float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
        if (rawOffset < -12.0f) {
            rawOffset = -12.0f;
        }
        if (rawOffset > 12.0f) {
            rawOffset = 12.0f;
        }
        a(sb, m668("ᱤϩ嶯ﾚᱪϯ嶬ﾚ").intern(), rawOffset + "");
        String intern = m668("ᱣϩ嶯ﾠᱣϥ嶰ﾖᱱϬ嶝ﾑᱥϭ嶠ﾚᱢ").intern();
        JSONArray optJSONArray = jSONObject.optJSONArray(intern);
        if (optJSONArray != null) {
            try {
                String optString = ((JSONObject) optJSONArray.get(0)).optString(intern);
                for (int i2 = 1; i2 < optJSONArray.length(); i2++) {
                    optString = optString + m668("᰼").intern() + ((JSONObject) optJSONArray.get(i2)).optString(intern);
                }
                a(sb, intern, optString);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        JSONObject jSONObject2 = null;
        String a2 = a(0, a(sb.toString()), null, null);
        if (a2 != null) {
            try {
                jSONObject2 = new JSONObject(a2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        if (jSONObject2 != null) {
            if (m668("ᱣϵ嶡ﾜᱵϳ嶱").intern().equals(jSONObject2.optString(m668("ᱽϥ嶱ﾌᱱϧ嶧").intern(), ""))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if (m668("ᱣϳ嶝ﾞᱠϰ嶝ﾓ᱿ϧ").intern().equals(r4.optString(m668("ᱽϡ嶥ﾖᱳϟ嶶ﾞᱷ").intern(), "")) != false) goto L_0x003f;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject c(java.lang.String r3, org.json.JSONObject r4) {
        /*
            java.lang.String r4 = r4.toString()
            byte[] r4 = r4.getBytes()
            r0 = 1
            r1 = 0
            java.lang.String r3 = a(r0, r3, r1, r4)
            if (r3 == 0) goto L_0x001a
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: JSONException -> 0x0016
            r4.<init>(r3)     // Catch: JSONException -> 0x0016
            goto L_0x001b
        L_0x0016:
            r3 = move-exception
            r3.printStackTrace()
        L_0x001a:
            r4 = r1
        L_0x001b:
            if (r4 == 0) goto L_0x003e
            java.lang.String r3 = "ᱽϡ嶥ﾖᱳϟ嶶ﾞᱷ"
            java.lang.String r3 = m668(r3)
            java.lang.String r3 = r3.intern()
            java.lang.String r2 = ""
            java.lang.String r3 = r4.optString(r3, r2)
            java.lang.String r2 = "ᱣϳ嶝ﾞᱠϰ嶝ﾓ᱿ϧ"
            java.lang.String r2 = m668(r2)
            java.lang.String r2 = r2.intern()
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            if (r0 == 0) goto L_0x0050
            java.lang.String r3 = "ᱳϯ嶬ﾙᱹϧ"
            java.lang.String r3 = m668(r3)
            java.lang.String r3 = r3.intern()
            org.json.JSONObject r3 = r4.optJSONObject(r3)
            return r3
        L_0x0050:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.d.a.c(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if (m668("ᱣϵ嶡ﾜᱵϳ嶱").intern().equals(r4.optString(m668("ᱽϥ嶱ﾌᱱϧ嶧").intern(), "")) != false) goto L_0x003f;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject d(java.lang.String r3, org.json.JSONObject r4) {
        /*
            java.lang.String r4 = r4.toString()
            byte[] r4 = r4.getBytes()
            r0 = 1
            r1 = 0
            java.lang.String r3 = a(r0, r3, r1, r4)
            if (r3 == 0) goto L_0x001a
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: JSONException -> 0x0016
            r4.<init>(r3)     // Catch: JSONException -> 0x0016
            goto L_0x001b
        L_0x0016:
            r3 = move-exception
            r3.printStackTrace()
        L_0x001a:
            r4 = r1
        L_0x001b:
            if (r4 == 0) goto L_0x003e
            java.lang.String r3 = "ᱽϥ嶱ﾌᱱϧ嶧"
            java.lang.String r3 = m668(r3)
            java.lang.String r3 = r3.intern()
            java.lang.String r2 = ""
            java.lang.String r3 = r4.optString(r3, r2)
            java.lang.String r2 = "ᱣϵ嶡ﾜᱵϳ嶱"
            java.lang.String r2 = m668(r2)
            java.lang.String r2 = r2.intern()
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            if (r0 == 0) goto L_0x0050
            java.lang.String r3 = "ᱴϡ嶶ﾞ"
            java.lang.String r3 = m668(r3)
            java.lang.String r3 = r3.intern()
            org.json.JSONObject r3 = r4.optJSONObject(r3)
            return r3
        L_0x0050:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.d.a.d(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    /* renamed from: ًٍٍٍٍَُُِِّّّّْٜٟٟٕٟٕٝٛٙ٘ٚٝٔٛٔٔٛٚٓٚٓٓٝٓٝ  reason: not valid java name and contains not printable characters */
    private static int m667(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1260581251);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍٍٍِّّّّْٖٖٜٖٜٖٜٜٖٞٞٓ٘ٔٞٚٙٓٗٚٙٛٗٞ٘ٝٔٚٙٙٗ  reason: not valid java name and contains not printable characters */
    private static String m668(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7184));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 896));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24002));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        HashMap hashMap = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                hashMap.put(str2, queryParameter);
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (String str3 : hashMap.keySet()) {
            buildUpon.appendQueryParameter(str3, (String) hashMap.get(str3));
        }
        return buildUpon.build().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(int r7, java.lang.String r8, java.util.HashMap<java.lang.String, java.lang.String> r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.d.a.a(int, java.lang.String, java.util.HashMap, byte[]):java.lang.String");
    }

    public static void a(int i2) {
        f1430f = UriConfig.creatUriConfig(i2);
    }

    public static UriConfig a() {
        return f1430f;
    }

    public static JSONObject a(String str, JSONObject jSONObject) {
        HashMap hashMap = new HashMap(2);
        boolean encryptAndCompress = AppLog.getEncryptAndCompress();
        String intern = m668("᱓ϯ嶬ﾋᱵϮ嶶ￒ᱄Ϲ嶲ﾚ").intern();
        if (encryptAndCompress) {
            hashMap.put(intern, m668("ᱱϰ嶲ﾓᱹϣ嶣ﾋᱹϯ嶬\uffd0᱿ϣ嶶ﾚᱤέ嶱ﾋᱢϥ嶣ﾒᰫϴ嶶ￒᱴϡ嶶ﾞᰭϡ").intern());
        } else {
            hashMap.put(intern, m668("ᱱϰ嶲ﾓᱹϣ嶣ﾋᱹϯ嶬\uffd0ᱺϳ嶭ﾑᰫΠ嶡ﾗᱱϲ嶱ﾚᱤν嶷ﾋᱶέ巺").intern());
        }
        String a2 = a(1, a(str), hashMap, AppLog.toEncryptByte(jSONObject.toString()));
        if (a2 == null) {
            return null;
        }
        try {
            return new JSONObject(a2);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    protected static void a(StringBuilder sb, String str, String str2) {
        if (sb != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (sb.toString().indexOf(63) < 0) {
                sb.append(m668("ᰯ").intern());
            } else {
                sb.append(m668("ᰶ").intern());
            }
            sb.append(str);
            sb.append(m668("ᰭ").intern());
            sb.append(Uri.encode(str2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.String[] r9, byte[] r10, com.bytedance.embedapplog.c.h r11) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.d.a.a(java.lang.String[], byte[], com.bytedance.embedapplog.c.h):int");
    }
}
