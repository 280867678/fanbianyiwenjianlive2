package com.bytedance.embedapplog.d;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.IAppParam;
import com.bytedance.embedapplog.util.d;
import com.bytedance.embedapplog.util.h;
import com.bytedance.embedapplog.util.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f1431a;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f1432b;

    static {
        String intern = m669("䢌鼃Ｐﾉ䢈鼓＜ﾖ䢂鼏").intern();
        String intern2 = m669("䢉鼄９ﾖ䢎鼄Ｐﾝ䢟鼀！ﾛ").intern();
        String intern3 = m669("䢁鼀！ﾘ䢘鼀（ﾚ").intern();
        String intern4 = m669("䢂鼒Ｐﾞ䢝鼈").intern();
        String intern5 = m669("䢟鼄＜ﾐ䢁鼔；ﾖ䢂鼏").intern();
        String intern6 = m669("䢊鼎\uff00ﾘ䢁鼄Ｐﾞ䢄鼅").intern();
        String intern7 = m669("䢏鼔＆ﾓ䢉鼾＜ﾚ䢟鼈．ﾓ").intern();
        f1431a = new String[]{intern, intern2, intern3, intern4, intern5, intern6, intern7, m669("䢎鼀＝ﾍ䢄鼄＝").intern(), m669("䢄鼏＜ﾋ䢌鼍＃ﾠ䢄鼅").intern(), m669("䢝鼀，ﾔ䢌鼆＊").intern(), m669("䢌鼑？ﾠ䢛鼄＝ﾌ䢄鼎！").intern(), m669("䢉鼄９ﾖ䢎鼄Ｐﾒ䢂鼅＊ﾓ").intern(), m669("䢘鼅＆ﾛ").intern(), m669("䢉鼄！ﾌ䢄鼕６ﾠ䢉鼑＆").intern(), m669("䢌鼍＆ﾆ䢘鼏Ｐﾊ䢘鼈＋").intern(), m669("䢀鼂，ﾠ䢀鼏，").intern(), m669("䢞鼈＂ﾠ䢟鼄（ﾖ䢂鼏").intern(), m669("䢌鼃Ｐﾜ䢁鼈＊ﾑ䢙").intern(), m669("䢌鼃Ｐﾘ䢟鼎：ﾏ").intern(), m669("䢌鼃Ｐﾙ䢈鼀；ﾊ䢟鼄").intern(), m669("䢉鼄９ﾖ䢎鼄Ｐﾖ䢉").intern(), m669("䢂鼑＊ﾑ䢘鼅＆ﾛ").intern(), m669("䢎鼍＆ﾚ䢃鼕：ﾛ䢄鼅").intern(), m669("䢌鼈＋").intern()};
        f1432b = new String[]{intern, intern2, intern3, intern4, intern5, intern6, intern7, m669("䢎鼀＝ﾍ䢄鼄＝").intern(), m669("䢄鼈＋").intern(), m669("䢌鼑？ﾠ䢃鼀＂ﾚ").intern(), m669("䢛鼄＝ﾌ䢄鼎！ﾠ䢃鼀＂ﾚ").intern(), m669("䢉鼄９ﾖ䢎鼄Ｐﾋ䢔鼑＊").intern(), m669("䢘鼔＆ﾛ").intern(), m669("䢉鼑＆").intern(), m669("䢌鼍＆ﾆ䢘鼏Ｐﾊ䢘鼈＋").intern(), m669("䢀鼂，ﾠ䢀鼏，").intern(), m669("䢞鼈＂ﾠ䢟鼄（ﾖ䢂鼏").intern(), m669("䢌鼃Ｐﾜ䢁鼈＊ﾑ䢙").intern(), m669("䢌鼃Ｐﾘ䢟鼎：ﾏ").intern(), m669("䢌鼃Ｐﾙ䢈鼀；ﾊ䢟鼄").intern(), m669("䢉鼄９ﾖ䢎鼄Ｐﾖ䢉").intern(), m669("䢂鼑＊ﾑ䢘鼅＆ﾛ").intern(), m669("䢎鼍＆ﾚ䢃鼕：ﾛ䢄鼅").intern(), m669("䢌鼈＋").intern()};
    }

    public static String a(Context context, JSONObject jSONObject, String str, boolean z, IAppParam iAppParam) {
        HashMap<String, String> appSSIDs;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap hashMap = new HashMap(f1431a.length + 10);
        int i2 = 0;
        while (true) {
            String[] strArr = f1431a;
            if (i2 >= strArr.length) {
                break;
            }
            String optString = jSONObject.optString(strArr[i2], null);
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put(f1432b[i2], optString);
            }
            i2++;
        }
        if (iAppParam != null) {
            try {
                appSSIDs = iAppParam.getAppSSIDs(context);
            } catch (Exception e2) {
                h.a(e2);
            }
        } else {
            appSSIDs = null;
        }
        if (i.b(context) && appSSIDs != null) {
            hashMap.putAll(appSSIDs);
        }
        try {
            HashMap<String, String> extraParams = AppLog.getExtraParams() == null ? null : AppLog.getExtraParams().getExtraParams();
            if (extraParams != null) {
                hashMap.putAll(extraParams);
            }
        } catch (Exception e3) {
            h.a(e3);
        }
        if (AppLog.sCustomNetParams.size() > 0) {
            hashMap.putAll(AppLog.sCustomNetParams);
        }
        if (z) {
            hashMap.put(m669("䢞鼒＂ﾖ䢕").intern(), m669("䢌").intern());
        }
        String c2 = d.c(context);
        if (!TextUtils.isEmpty(c2)) {
            hashMap.put(m669("䢌鼂").intern(), c2);
        }
        String str2 = (String) AppLog.getHeaderValue(m669("䢙鼖＊ﾞ䢆鼄＋ﾠ䢎鼉．ﾑ䢃鼄＃").intern(), "");
        boolean isEmpty = TextUtils.isEmpty(str2);
        String intern = m669("䢎鼉．ﾑ䢃鼄＃").intern();
        if (isEmpty) {
            str2 = (String) AppLog.getHeaderValue(intern, "");
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(intern, str2);
        }
        String intern2 = m669("䢂鼒Ｐﾉ䢈鼓＜ﾖ䢂鼏").intern();
        String optString2 = jSONObject.optString(intern2, null);
        if (optString2 != null && optString2.length() > 10) {
            optString2 = optString2.substring(0, 10);
        }
        hashMap.put(intern2, optString2);
        hashMap.put(m669("䢲鼓；ﾖ䢎鼊＊ﾋ").intern(), String.valueOf(System.currentTimeMillis()));
        hashMap.put(m669("䢉鼄９ﾖ䢎鼄Ｐﾏ䢁鼀；ﾙ䢂鼓＂").intern(), m669("䢌鼏＋ﾍ䢂鼈＋").intern());
        String intern3 = m669("䢛鼄＝ﾌ䢄鼎！ﾠ䢎鼎＋ﾚ").intern();
        int intValue = ((Integer) AppLog.getHeaderValue(intern3, -1)).intValue();
        if (intValue != -1) {
            hashMap.put(intern3, String.valueOf(intValue));
        }
        String intern4 = m669("䢀鼀！ﾖ䢋鼄＜ﾋ䢲鼗＊ﾍ䢞鼈\uff00ﾑ䢲鼂\uff00ﾛ䢈").intern();
        int intValue2 = ((Integer) AppLog.getHeaderValue(intern4, -1)).intValue();
        if (intValue2 != -1) {
            hashMap.put(intern4, String.valueOf(intValue2));
        }
        String intern5 = m669("䢘鼑＋ﾞ䢙鼄Ｐﾉ䢈鼓＜ﾖ䢂鼏Ｐﾜ䢂鼅＊").intern();
        int intValue3 = ((Integer) AppLog.getHeaderValue(intern5, -1)).intValue();
        if (intValue3 != -1) {
            hashMap.put(intern5, String.valueOf(intValue3));
        }
        String intern6 = m669("䢂鼀＆ﾛ").intern();
        String a2 = com.bytedance.embed_device_register.b.a(jSONObject.optJSONObject(intern6));
        if (!TextUtils.isEmpty(a2)) {
            hashMap.put(intern6, a2);
        }
        String intern7 = m669("䢎鼅＆ﾛ").intern();
        String optString3 = jSONObject.optString(intern7);
        if (!TextUtils.isEmpty(optString3)) {
            hashMap.put(intern7, optString3);
        }
        String intern8 = m669("䣂").intern();
        if (!str.endsWith(intern8)) {
            str = str + intern8;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        char c3 = '?';
        if (str.indexOf(63) >= 0) {
            c3 = '&';
        }
        sb.append(c3);
        return i.a(sb.toString(), hashMap, m669("䢸鼵Ｉￒ䣕").intern());
    }

    public static String b(Context context, JSONObject jSONObject) {
        String intern = AppLog.getEncryptAndCompress() ? m669("䣂鼒＊ﾍ䢛鼈，ﾚ䣂齓｀ﾞ䢝鼑Ｐﾓ䢂鼆｀\uffc0䢙鼕Ｐﾛ䢌鼕．ￂ䢌").intern() : m669("䣂鼒＊ﾍ䢛鼈，ﾚ䣂齓｀ﾞ䢝鼑Ｐﾓ䢂鼆｀\uffc0").intern();
        return a(context, jSONObject, a.a().getSuccRateUri() + intern, true, AppLog.getIAppParam());
    }

    /* renamed from: ًًًًًًٌٌٌٌٍٍٍٍُّْٟٜٟٜٜٕٖٛٞٚٞٝٚٗٓٚ٘٘ٞٚ٘ٓٓ  reason: not valid java name and contains not printable characters */
    private static String m669(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18669));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40801));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65391));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍََِْْْٖٜٟٖٜٟٕٖٓٙٛٝٛٚٓٓٓ٘٘٘ٗٔ٘ٔٗٗ٘ٚٓٞ  reason: not valid java name and contains not printable characters */
    private static int m670(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-402513007);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String[] a(Context context, JSONObject jSONObject) {
        String[] strArr = new String[a.a().getSendHeadersUris().length];
        String intern = AppLog.getEncryptAndCompress() ? m669("䣂鼒＊ﾍ䢛鼈，ﾚ䣂齓｀ﾞ䢝鼑Ｐﾓ䢂鼆｀\uffc0䢙鼕Ｐﾛ䢌鼕．ￂ䢌").intern() : m669("䣂鼒＊ﾍ䢛鼈，ﾚ䣂齓｀ﾞ䢝鼑Ｐﾓ䢂鼆｀\uffc0").intern();
        for (int i2 = 0; i2 < a.a().getSendHeadersUris().length; i2++) {
            strArr[i2] = a(context, jSONObject, a.a().getSendHeadersUris()[i2] + intern, true, AppLog.getIAppParam());
            strArr[i2] = a.a(strArr[i2], a.f1429e);
        }
        return strArr;
    }
}
