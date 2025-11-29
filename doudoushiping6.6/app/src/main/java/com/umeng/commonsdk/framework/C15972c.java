package com.umeng.commonsdk.framework;

import android.content.Context;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.statistics.C16181e;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p408b.C16141b;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.framework.c */
/* loaded from: classes3.dex */
public class C15972c {
    /* renamed from: a */
    public static long m24680a(Context context) {
        if (context == null) {
            return 0L;
        }
        return C15973d.m24659i(context.getApplicationContext());
    }

    /* renamed from: a */
    public static boolean m24679a(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        boolean z = false;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            boolean b = C15973d.m24668b(applicationContext);
            int c = C15973d.m24666c(applicationContext);
            if (b && !C15973d.m24673a(applicationContext, uMBusinessType)) {
                z = true;
            }
            if (b && c > 0) {
                C15977f.m24643b();
            }
        }
        return z;
    }

    /* renamed from: a */
    public static JSONObject m24677a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        C16138j.m23897b("--->>> buildEnvelopeFile Enter.");
        return new C16181e().m23738a(context.getApplicationContext(), jSONObject, jSONObject2);
    }

    /* renamed from: a */
    public static String m24678a(Context context, String str, String str2) {
        return context == null ? str2 : C16141b.m23858a(context.getApplicationContext()).m23851b().m23839a(str, str2);
    }

    /* renamed from: b */
    public static long m24676b(Context context) {
        if (context == null) {
            return 0L;
        }
        return C16181e.m23740a(context.getApplicationContext());
    }
}
