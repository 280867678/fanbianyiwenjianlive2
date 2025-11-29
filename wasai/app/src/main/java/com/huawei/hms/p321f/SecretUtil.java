package com.huawei.hms.p321f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3157b;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3159d;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3160e;

/* renamed from: com.huawei.hms.f.d */
/* loaded from: classes.dex */
public abstract class SecretUtil {

    /* renamed from: a */
    private static C3159d f15633a;

    /* renamed from: a */
    private static C3159d m9002a(Context context, PushPreferences pVar) {
        if (f15633a == null) {
            if (!TextUtils.isEmpty(pVar.m8967b("Jarvis"))) {
                f15633a = C3159d.m9545a(pVar.m8967b("CaptainA"), pVar.m8967b("IronMan"), pVar.m8967b("CaptainM"), pVar.m8967b("SpokesMan"));
            } else {
                m9001b(context);
            }
        }
        return f15633a;
    }

    /* renamed from: a */
    public static String m9003a(Context context) {
        PushPreferences pVar = new PushPreferences(context, "LocalAvengers");
        return C3160e.m9540b(pVar.m8967b("Jarvis"), m9002a(context, pVar));
    }

    /* renamed from: b */
    public static void m9001b(Context context) {
        PushPreferences pVar = new PushPreferences(context, "LocalAvengers");
        if (TextUtils.isEmpty(pVar.m8967b("Jarvis"))) {
            byte[] a = C3157b.m9549a(32);
            byte[] a2 = C3157b.m9549a(32);
            byte[] a3 = C3157b.m9549a(32);
            byte[] a4 = C3157b.m9549a(32);
            String a5 = BaseUtil.m9006a(a);
            String a6 = BaseUtil.m9006a(a2);
            String a7 = BaseUtil.m9006a(a3);
            f15633a = C3159d.m9544a(a5, a6, a7, a4);
            pVar.m8968a("CaptainA", a5);
            pVar.m8968a("IronMan", a6);
            pVar.m8968a("CaptainM", a7);
            pVar.m8968a("SpokesMan", BaseUtil.m9006a(a4));
            pVar.m8968a("Jarvis", C3160e.m9541a(BaseUtil.m9006a(C3157b.m9549a(32)), f15633a));
        }
    }
}
