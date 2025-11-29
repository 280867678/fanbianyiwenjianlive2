package com.tencent.beacon.p023a.p028e;

import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.charset.Charset;

/* renamed from: com.tencent.beacon.a.e.f */
/* loaded from: classes2.dex */
public class StringUtil {
    /* renamed from: a */
    public static String m12887a(String str) {
        return str.trim().replace(ConstantUtils.PLACEHOLDER_STR_ONE, "").replace("\t", "").replace("&", "").replace(":", "").replace("=", "").replace(";", "");
    }

    /* renamed from: b */
    public static boolean m12885b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Charset.forName("ISO-8859-1").newEncoder().canEncode(str);
        } catch (Exception e) {
            ELog.m12908a(e);
            return false;
        }
    }

    /* renamed from: a */
    public static void m12886a(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i] == null) {
                strArr[i] = "";
            }
        }
    }
}
