package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.rtmp.TXLiveConstants;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.p445b.p446a.C16666b;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p447b.C16670a;
import com.xiaomi.push.service.C17138ao;
import com.xiaomi.push.service.C17139ap;
import com.xiaomi.push.service.C17219s;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.dq */
/* loaded from: classes2.dex */
public class C16903dq {

    /* renamed from: a */
    private static AbstractC16904a f53087a;

    /* renamed from: b */
    private static Map<String, EnumC17032hp> f53088b;

    /* renamed from: com.xiaomi.push.dq$a */
    /* loaded from: classes3.dex */
    public interface AbstractC16904a {
        /* renamed from: a */
        void mo20799a(Context context, C17026hj hjVar);
    }

    /* renamed from: a */
    public static int m20805a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof EnumC17022hf) {
                return r1.ordinal() + 1001;
            }
            if (r1 instanceof EnumC17032hp) {
                return r1.ordinal() + TXLiveConstants.PLAY_EVT_CONNECT_SUCC;
            }
            if (r1 instanceof EnumC16943ev) {
                return r1.ordinal() + 3001;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static C16666b m20808a(Context context, String str, String str2, int i, long j, String str3) {
        C16666b a = m20804a(str);
        a.f52403a = str2;
        a.f52404b = i;
        a.f52405c = j;
        a.f52406d = str3;
        return a;
    }

    /* renamed from: a */
    public static C16666b m20804a(String str) {
        C16666b bVar = new C16666b();
        bVar.f52415e = 1000;
        bVar.f52417g = 1001;
        bVar.f52416f = str;
        return bVar;
    }

    /* renamed from: a */
    public static C16667c m20815a() {
        C16667c cVar = new C16667c();
        cVar.f52415e = 1000;
        cVar.f52417g = 1000;
        cVar.f52416f = "P100000";
        return cVar;
    }

    /* renamed from: a */
    public static C16667c m20812a(Context context, int i, long j, long j2) {
        C16667c a = m20815a();
        a.f52408a = i;
        a.f52409b = j;
        a.f52410c = j2;
        return a;
    }

    /* renamed from: a */
    public static C17026hj m20809a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d("category_client_report_data");
        hjVar.m20290a("push_sdk_channel");
        hjVar.m20293a(1L);
        hjVar.m20282b(str);
        hjVar.m20287a(true);
        hjVar.m20283b(System.currentTimeMillis());
        hjVar.m20267g(context.getPackageName());
        hjVar.m20271e("com.xiaomi.xmsf");
        hjVar.m20269f(C17138ao.m19424a());
        hjVar.m20278c("quality_support");
        return hjVar;
    }

    /* renamed from: a */
    public static String m20814a(int i) {
        return i == 1000 ? "E100000" : i == 3000 ? "E100002" : i == 2000 ? "E100001" : i == 6000 ? "E100003" : "";
    }

    /* renamed from: a */
    public static void m20811a(Context context, C16664a aVar) {
        C16670a.m21977a(context, aVar, new C16901do(context), new C16902dp(context));
    }

    /* renamed from: a */
    private static void m20810a(Context context, C17026hj hjVar) {
        if (m20813a(context.getApplicationContext())) {
            C17139ap.m19417a(context.getApplicationContext(), hjVar);
            return;
        }
        AbstractC16904a aVar = f53087a;
        if (aVar != null) {
            aVar.mo20799a(context, hjVar);
        }
    }

    /* renamed from: a */
    public static void m20807a(Context context, List<String> list) {
        if (list != null) {
            try {
                for (String str : list) {
                    C17026hj a = m20809a(context, str);
                    if (!C17138ao.m19422a(a, false)) {
                        m20810a(context, a);
                    }
                }
            } catch (Throwable th) {
                AbstractC16662c.m22013d(th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m20806a(AbstractC16904a aVar) {
        f53087a = aVar;
    }

    /* renamed from: a */
    public static boolean m20813a(Context context) {
        return context != null && !TextUtils.isEmpty(context.getPackageName()) && "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    /* renamed from: b */
    public static int m20803b(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    /* renamed from: b */
    public static EnumC17032hp m20801b(String str) {
        EnumC17032hp[] values;
        if (f53088b == null) {
            synchronized (EnumC17032hp.class) {
                if (f53088b == null) {
                    f53088b = new HashMap();
                    for (EnumC17032hp hpVar : EnumC17032hp.values()) {
                        f53088b.put(hpVar.f53842a.toLowerCase(), hpVar);
                    }
                }
            }
        }
        EnumC17032hp hpVar2 = f53088b.get(str.toLowerCase());
        return hpVar2 != null ? hpVar2 : EnumC17032hp.Invalid;
    }

    /* renamed from: b */
    public static void m20802b(Context context) {
        C16670a.m21974b(context, m20800c(context));
    }

    /* renamed from: c */
    public static C16664a m20800c(Context context) {
        boolean a = C17219s.m19098a(context).m19099a(EnumC17027hk.PerfUploadSwitch.m20262a(), false);
        boolean a2 = C17219s.m19098a(context).m19099a(EnumC17027hk.EventUploadNewSwitch.m20262a(), false);
        int a3 = C17219s.m19098a(context).m19101a(EnumC17027hk.PerfUploadFrequency.m20262a(), 86400);
        return C16664a.m22009a().m21994b(a2).m21996b(C17219s.m19098a(context).m19101a(EnumC17027hk.EventUploadFrequency.m20262a(), 86400)).m21991c(a).m21993c(a3).m22000a(context);
    }
}
