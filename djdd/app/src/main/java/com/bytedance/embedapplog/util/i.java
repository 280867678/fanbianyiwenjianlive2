package com.bytedance.embedapplog.util;

import android.content.Context;
import android.os.Process;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static String f1490a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f1491b = ":push";

    public static String a(boolean z) {
        return z ? m714("苪瀤\u2bcf").intern() : m714("苽瀮").intern();
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean b(Context context) {
        String a2 = a(context);
        return a2 != null && a2.endsWith(f1491b);
    }

    /* renamed from: ًًًًًًٍَََُُّّْْْٖٟٖٜٖٜٕٟٖٗٔٗٛٙٗٓٞٝٔٔ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static int m713(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1079200577;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍٍٍََُُُُٟٕٜٕٕٜٕٜٕٕٖٝ٘ٙ٘ٛٝٙٗٗٙٝٛٓ  reason: not valid java name and contains not printable characters */
    private static String m714(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33427));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28737));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11196));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return a((Object) jSONObject, (Object) jSONObject2);
        }
        return jSONObject.toString().equals(jSONObject2.toString());
    }

    public static JSONObject b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        } catch (JSONException e2) {
            h.a(e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
        com.bytedance.embedapplog.util.i.f1490a = r1.processName;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r3) {
        /*
            java.lang.String r0 = com.bytedance.embedapplog.util.i.f1490a
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x0009
            return r0
        L_0x0009:
            int r0 = android.os.Process.myPid()     // Catch: Exception -> 0x003a
            java.lang.String r1 = "苲瀢\u2bc8ﾖ若瀨\u2bc8ﾆ"
            java.lang.String r1 = m714(r1)     // Catch: Exception -> 0x003a
            java.lang.String r1 = r1.intern()     // Catch: Exception -> 0x003a
            java.lang.Object r3 = r3.getSystemService(r1)     // Catch: Exception -> 0x003a
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3     // Catch: Exception -> 0x003a
            java.util.List r3 = r3.getRunningAppProcesses()     // Catch: Exception -> 0x003a
            java.util.Iterator r3 = r3.iterator()     // Catch: Exception -> 0x003a
        L_0x0025:
            boolean r1 = r3.hasNext()     // Catch: Exception -> 0x003a
            if (r1 == 0) goto L_0x003e
            java.lang.Object r1 = r3.next()     // Catch: Exception -> 0x003a
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: Exception -> 0x003a
            int r2 = r1.pid     // Catch: Exception -> 0x003a
            if (r2 != r0) goto L_0x0025
            java.lang.String r3 = r1.processName     // Catch: Exception -> 0x003a
            com.bytedance.embedapplog.util.i.f1490a = r3     // Catch: Exception -> 0x003a
            goto L_0x003e
        L_0x003a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x003e:
            java.lang.String r3 = a()
            com.bytedance.embedapplog.util.i.f1490a = r3
            boolean r3 = com.bytedance.embedapplog.util.h.f1489b
            if (r3 == 0) goto L_0x0067
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = "苴瀤\u2bc8ﾯ苡瀮\u2bdfﾚ苠瀲\u2bf2ﾞ苾瀤\u2b90\uffdf"
            java.lang.String r0 = m714(r0)
            java.lang.String r0 = r0.intern()
            r3.append(r0)
            java.lang.String r0 = com.bytedance.embedapplog.util.i.f1490a
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r0 = 0
            com.bytedance.embedapplog.util.h.a(r3, r0)
        L_0x0067:
            java.lang.String r3 = com.bytedance.embedapplog.util.i.f1490a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.util.i.a(android.content.Context):java.lang.String");
    }

    private static String a() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(m714("芼瀱\u2bceﾐ苰灮").intern() + Process.myPid() + m714("芼瀢\u2bd1ﾛ苿瀨\u2bd2ﾚ").intern()), m714("苺瀲\u2bd3ￒ芫灹\u2b89ￆ芾灰").intern()));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader.read();
                    if (read <= 0) {
                        break;
                    }
                    sb.append((char) read);
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                return sb2;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
    }

    public static String a(String str, HashMap<String, String> hashMap, String str2) {
        StringBuilder sb = new StringBuilder(str);
        for (String str3 : hashMap.keySet()) {
            String a2 = a(str3, str2);
            String str4 = hashMap.get(str3);
            String a3 = str4 != null ? a(str4, str2) : "";
            if (sb.length() > 0) {
                sb.append(m714("芵").intern());
            }
            sb.append(a2);
            sb.append(m714("芮").intern());
            sb.append(a3);
        }
        return sb.toString();
    }

    private static String a(String str, String str2) {
        if (str2 == null) {
            try {
                str2 = m714("苚瀒\u2bf3ￒ芫灹\u2b89ￆ芾灰").intern();
            } catch (UnsupportedEncodingException unused) {
                return "";
            }
        }
        return URLEncoder.encode(str, str2);
    }
}
