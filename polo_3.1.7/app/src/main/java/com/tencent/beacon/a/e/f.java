package com.tencent.beacon.a.e;

import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.charset.Charset;

/* compiled from: StringUtil.java */
/* loaded from: classes2.dex */
public class f {
    public static String a(String str) {
        return str.trim().replace(ConstantUtils.PLACEHOLDER_STR_ONE, "").replace("\t", "").replace("&", "").replace(":", "").replace("=", "").replace(";", "");
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Charset.forName("ISO-8859-1").newEncoder().canEncode(str);
        } catch (Exception e2) {
            c.a(e2);
            return false;
        }
    }

    public static void a(String[] strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2] == null) {
                strArr[i2] = "";
            }
        }
    }
}
