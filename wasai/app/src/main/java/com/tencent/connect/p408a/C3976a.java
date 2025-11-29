package com.tencent.connect.p408a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.C4235f;
import java.lang.reflect.Method;

/* compiled from: ProGuard */
/* renamed from: com.tencent.connect.a.a */
/* loaded from: classes.dex */
public class C3976a {

    /* renamed from: a */
    private static Class<?> f18637a = null;

    /* renamed from: b */
    private static Class<?> f18638b = null;

    /* renamed from: c */
    private static Method f18639c = null;

    /* renamed from: d */
    private static Method f18640d = null;

    /* renamed from: e */
    private static Method f18641e = null;

    /* renamed from: f */
    private static Method f18642f = null;

    /* renamed from: g */
    private static boolean f18643g = false;

    /* renamed from: a */
    public static boolean m5806a(Context context, QQToken qQToken) {
        return C4235f.m5498a(context, qQToken.getAppId()).m5490b("Common_ta_enable");
    }

    /* renamed from: b */
    public static void m5804b(Context context, QQToken qQToken) {
        try {
            if (m5806a(context, qQToken)) {
                f18642f.invoke(f18637a, true);
            } else {
                f18642f.invoke(f18637a, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m5803c(Context context, QQToken qQToken) {
        String str = "Aqc" + qQToken.getAppId();
        try {
            f18637a = Class.forName("com.tencent.stat.StatConfig");
            f18638b = Class.forName("com.tencent.stat.StatService");
            f18639c = f18638b.getMethod("reportQQ", Context.class, String.class);
            f18640d = f18638b.getMethod("trackCustomEvent", Context.class, String.class, String[].class);
            f18641e = f18638b.getMethod("commitEvents", Context.class, Integer.TYPE);
            f18642f = f18637a.getMethod("setEnableStatService", Boolean.TYPE);
            m5804b(context, qQToken);
            f18637a.getMethod("setAutoExceptionCaught", Boolean.TYPE).invoke(f18637a, false);
            f18637a.getMethod("setEnableSmartReporting", Boolean.TYPE).invoke(f18637a, true);
            f18637a.getMethod("setSendPeriodMinutes", Integer.TYPE).invoke(f18637a, 1440);
            Class<?> cls = Class.forName("com.tencent.stat.StatReportStrategy");
            f18637a.getMethod("setStatSendStrategy", cls).invoke(f18637a, cls.getField("PERIOD").get(null));
            f18638b.getMethod("startStatService", Context.class, String.class, String.class).invoke(f18638b, context, str, Class.forName("com.tencent.stat.common.StatConstants").getField("VERSION").get(null));
            f18643g = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m5802d(Context context, QQToken qQToken) {
        if (!TextUtils.isEmpty(qQToken.getOpenId())) {
            C4204d.m5562a().m5559a(qQToken.getOpenId(), qQToken.getAppId(), "2", "1", Constants.VIA_REPORT_TYPE_SHARE_TO_QZONE, "0", "0", "0");
        }
        if (f18643g) {
            m5804b(context, qQToken);
            if (qQToken.getOpenId() != null) {
                try {
                    f18639c.invoke(f18638b, context, qQToken.getOpenId());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m5805a(Context context, QQToken qQToken, String str, String... strArr) {
        if (f18643g) {
            m5804b(context, qQToken);
            try {
                f18640d.invoke(f18638b, context, str, strArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
