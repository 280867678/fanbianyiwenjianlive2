package com.amap.api.p213a.p214a;

import android.content.Context;
import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;

/* renamed from: com.amap.api.a.a.do */
/* loaded from: classes.dex */
public class AuthLogUtil {

    /* renamed from: a */
    static String f9339a;

    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        }
        f9339a = sb.toString();
    }

    /* renamed from: a */
    public static void m15577a(Context context) {
        m15575b(f9339a);
        if (context != null) {
            m15576a("key:" + AppInfo.m15053f(context));
        }
        m15575b("鉴权失败，当前key没有自定义纹理的使用权限，自定义纹理相关内容，将不会呈现！");
        m15575b(f9339a);
    }

    /* renamed from: a */
    static void m15576a(String str) {
        if (str.length() < 78) {
            StringBuilder sb = new StringBuilder();
            sb.append("|");
            sb.append(str);
            for (int i = 0; i < 78 - str.length(); i++) {
                sb.append(" ");
            }
            sb.append("|");
            m15575b(sb.toString());
            return;
        }
        String substring = str.substring(0, 78);
        m15575b("|" + substring + "|");
        m15576a(str.substring(78));
    }

    /* renamed from: b */
    private static void m15575b(String str) {
        Log.i("authErrLog", str);
    }
}
