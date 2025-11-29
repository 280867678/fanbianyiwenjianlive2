package cn.jiguang.p099be;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p103bi.C1104g;
import cn.jiguang.p103bi.C1106h;

/* renamed from: cn.jiguang.be.a */
/* loaded from: classes.dex */
public class C1053a {

    /* renamed from: a */
    private static boolean f5640a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static synchronized void m20257a(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p099be.C1053a.m20257a(android.content.Context):void");
    }

    /* renamed from: a */
    public static void m20256a(Context context, String str, Bundle bundle) {
        String string;
        m20257a(context);
        if (TextUtils.isEmpty(str)) {
            C1037c.m20336h("JCoreActionImpl", "handleAction Failed,action is empty");
            return;
        }
        C1037c.m20344c("JCoreActionImpl", "handleAction action:" + str);
        String str2 = "";
        if (bundle != null) {
            str2 = bundle.getString("sdk_type");
        }
        if (str.equals("a1")) {
            if (bundle != null) {
                try {
                    string = bundle.getString("report_data");
                } catch (Throwable th) {
                    C1037c.m20337g("JCoreActionImpl", "report failed:" + th.getMessage());
                    return;
                }
            } else {
                string = null;
            }
            C1054b.m20250a(context, (Object) string);
        } else if (str.startsWith("tcp_")) {
            C1106h.m19962a().m19959a(context, str, bundle);
        } else if (str.equals("a2")) {
            C1104g.m19970a().m19968a(context, true);
        } else if (str.equals("a3")) {
            C1099b.m19994a().m19988a(context, str2, bundle);
        } else if (str.equals("a4")) {
            C1054b.m20251a(context, bundle);
        }
    }
}
