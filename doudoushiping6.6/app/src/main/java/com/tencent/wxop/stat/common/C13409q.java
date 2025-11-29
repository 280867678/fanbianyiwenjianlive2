package com.tencent.wxop.stat.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* renamed from: com.tencent.wxop.stat.common.q */
/* loaded from: classes5.dex */
public class C13409q {

    /* renamed from: a */
    private static SharedPreferences f46927a;

    /* renamed from: a */
    public static int m26205a(Context context, String str, int i) {
        return m26206a(context).getInt(C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str), i);
    }

    /* renamed from: a */
    public static long m26204a(Context context, String str, long j) {
        return m26206a(context).getLong(C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str), j);
    }

    /* renamed from: a */
    static synchronized SharedPreferences m26206a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (C13409q.class) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(".mta-wxop", 0);
            f46927a = sharedPreferences2;
            if (sharedPreferences2 == null) {
                f46927a = PreferenceManager.getDefaultSharedPreferences(context);
            }
            sharedPreferences = f46927a;
        }
        return sharedPreferences;
    }

    /* renamed from: a */
    public static String m26203a(Context context, String str, String str2) {
        return m26206a(context).getString(C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str), str2);
    }

    /* renamed from: b */
    public static void m26202b(Context context, String str, int i) {
        String a = C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str);
        SharedPreferences.Editor edit = m26206a(context).edit();
        edit.putInt(a, i);
        edit.commit();
    }

    /* renamed from: b */
    public static void m26201b(Context context, String str, long j) {
        String a = C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str);
        SharedPreferences.Editor edit = m26206a(context).edit();
        edit.putLong(a, j);
        edit.commit();
    }

    /* renamed from: b */
    public static void m26200b(Context context, String str, String str2) {
        String a = C13404l.m26251a(context, StatConstants.MTA_COOPERATION_TAG + str);
        SharedPreferences.Editor edit = m26206a(context).edit();
        edit.putString(a, str2);
        edit.commit();
    }
}
