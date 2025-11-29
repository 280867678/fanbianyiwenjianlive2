package cn.jiguang.p096bb;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1053a;
import cn.jiguang.p116f.C1180a;
import cn.jpush.android.service.JCommonService;
import java.util.List;

/* renamed from: cn.jiguang.bb.d */
/* loaded from: classes.dex */
public class C1030d {

    /* renamed from: a */
    private static final Object f5586a = new Object();

    /* renamed from: b */
    private static volatile C1030d f5587b;

    /* renamed from: c */
    private static String f5588c;

    /* renamed from: d */
    private static String f5589d;

    /* renamed from: a */
    public static C1030d m20379a() {
        if (f5587b == null) {
            synchronized (f5586a) {
                if (f5587b == null) {
                    f5587b = new C1030d();
                }
            }
        }
        return f5587b;
    }

    /* renamed from: a */
    public static String m20378a(Context context) {
        String str = f5589d;
        if (str != null) {
            return str;
        }
        String b = m20376b(context);
        if (TextUtils.isEmpty(b)) {
            f5589d = "";
        } else {
            f5589d = C1180a.m19501a(context, b);
            C1037c.m20344c("JCommonServiceHelper", "user serviceProcess is:" + f5589d);
        }
        return f5589d;
    }

    /* renamed from: b */
    public static String m20376b(Context context) {
        ComponentInfo a;
        try {
        } catch (Throwable th) {
            C1037c.m20344c("JCommonServiceHelper", "getUserServiceClass failed:" + th);
        }
        if (f5588c != null) {
            return f5588c;
        }
        Intent intent = new Intent();
        intent.setAction(JConstants.USER_SERVICE_ACTION);
        intent.setPackage(context.getPackageName());
        List<String> a2 = C1180a.m19503a(context, intent, "");
        if (a2 != null && a2.size() >= 1 && JCommonService.class.isAssignableFrom(Class.forName(a2.get(0)))) {
            f5588c = a2.get(0);
            C1037c.m20338f("JCommonServiceHelper", "found userServiceClass :" + f5588c + " by getCommonServiceNames");
        }
        if (TextUtils.isEmpty(f5588c) && (a = C1180a.m19499a(context, context.getPackageName(), JCommonService.class)) != null) {
            f5588c = a.name;
            C1037c.m20338f("JCommonServiceHelper", "found userServiceClass :" + f5588c + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(f5588c)) {
            f5588c = "";
        }
        return f5588c;
    }

    /* renamed from: a */
    public void m20377a(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            C1037c.m20344c("JCommonServiceHelper", sb.toString());
            String b = m20376b(context);
            if (TextUtils.isEmpty(b)) {
                C0909a.m20884b(context, str, bundle);
            } else {
                C1031e.m20374a().m20371a(context, b, str, bundle);
            }
        } catch (Throwable th) {
            C1037c.m20339e("JCommonServiceHelper", "onAction failed", th);
        }
    }

    /* renamed from: b */
    public void m20375b(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("callAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            C1037c.m20340e("JCommonServiceHelper", sb.toString());
            C1053a.m20256a(JConstants.getAppContext(context), str, bundle);
        } catch (Throwable th) {
            C1037c.m20339e("JCommonServiceHelper", "callAction failed", th);
        }
    }
}
