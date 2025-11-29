package com.huawei.hms.p329g;

import android.text.TextUtils;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.huawei.hms.g.aa */
/* loaded from: classes.dex */
public class C3327aa {
    /* renamed from: a */
    public static String m8738a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str2)) {
            return m8739a(str, str2, str3) ? str2 : str4;
        }
        C3385g.m8413c("hmsSdk", "checkStrParameter() Parameter verification failure! Parameter:" + str);
        return str4;
    }

    /* renamed from: a */
    public static boolean m8741a(String str) {
        return !m8740a("eventId", str, 256);
    }

    /* renamed from: a */
    public static boolean m8740a(String str, String str2, int i) {
        String str3;
        StringBuilder sb;
        String str4;
        if (TextUtils.isEmpty(str2)) {
            str3 = "hmsSdk";
            sb = new StringBuilder();
            str4 = "checkString() Parameter is empty : ";
        } else if (str2.length() <= i) {
            return true;
        } else {
            str3 = "hmsSdk";
            sb = new StringBuilder();
            str4 = "checkString() Failure of parameter length check! Parameter:";
        }
        sb.append(str4);
        sb.append(str);
        C3385g.m8413c(str3, sb.toString());
        return false;
    }

    /* renamed from: a */
    public static boolean m8739a(String str, String str2, String str3) {
        String str4;
        StringBuilder sb;
        String str5;
        if (TextUtils.isEmpty(str2)) {
            str4 = "hmsSdk";
            sb = new StringBuilder();
            str5 = "checkString() Parameter is null! Parameter:";
        } else if (Pattern.compile(str3).matcher(str2).matches()) {
            return true;
        } else {
            str4 = "hmsSdk";
            sb = new StringBuilder();
            str5 = "checkString() Parameter verification failure! Parameter:";
        }
        sb.append(str5);
        sb.append(str);
        C3385g.m8413c(str4, sb.toString());
        return false;
    }

    /* renamed from: a */
    public static boolean m8737a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            C3385g.m8413c("hmsSdk", "onEvent() mapValue has not data.so,The data will be empty");
            return false;
        } else if (map.size() == 1 && (map.get("constants") != null || map.get("_constants") != null)) {
            C3385g.m8413c("hmsSdk", "checkMap() the key can't be constants or _constants");
            return false;
        } else if (map.size() <= 2048 && map.toString().length() <= 204800) {
            return true;
        } else {
            C3385g.m8413c("hmsSdk", "checkMap Map data is too big! size: " + map.size() + " length: " + map.toString().length());
            return false;
        }
    }
}
