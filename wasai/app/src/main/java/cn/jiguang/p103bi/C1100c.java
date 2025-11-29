package cn.jiguang.p103bi;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;

/* renamed from: cn.jiguang.bi.c */
/* loaded from: classes.dex */
public class C1100c {
    /* renamed from: a */
    public static boolean m19975a(Context context) {
        String str = (String) C1193b.m19325a(context, C1192a.m19385F());
        String e = C1170a.m19588e(context);
        C1037c.m20344c("InitHelper", "appkey=" + e + " last=" + str);
        if (!C1189g.m19424a(str) && !"null".equals(str) && str.equalsIgnoreCase(e)) {
            return false;
        }
        C1193b.m19321a(context, C1192a.m19385F().m19365a((C1192a<String>) e));
        C1037c.m20342d("InitHelper", "We found the appKey is changed or register appkey is empty. Will re-register.");
        C1054b.m20255a(context);
        return true;
    }

    /* renamed from: b */
    public static void m19974b(Context context) {
        String str = (String) C1193b.m19325a(context, C1192a.m19327z());
        if ((TextUtils.isEmpty(str) || str.startsWith("1.")) && BuildConfig.VERSION_NAME.startsWith("2.")) {
            C1054b.m20236d(context);
        }
        if (TextUtils.isEmpty(str) || !BuildConfig.VERSION_NAME.equals(str)) {
            C1193b.m19321a(context, C1192a.m19327z().m19365a((C1192a<String>) BuildConfig.VERSION_NAME));
        }
    }
}
