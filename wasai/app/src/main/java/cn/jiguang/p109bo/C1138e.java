package cn.jiguang.p109bo;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Random;

/* renamed from: cn.jiguang.bo.e */
/* loaded from: classes.dex */
public class C1138e {

    /* renamed from: a */
    private static SharedPreferences f5974a;

    /* renamed from: a */
    private static long m19779a(long j) {
        long j2 = 2;
        if (j % 2 == 0) {
            j2 = 1;
        }
        return (j + j2) % 32767;
    }

    /* renamed from: a */
    private static long m19777a(Context context, long j) {
        long j2 = m19775c(context).getLong("next_rid", j);
        if (j2 == j) {
            return j2;
        }
        long a = m19779a(j2);
        m19775c(context).edit().putLong("next_rid", a).apply();
        return a;
    }

    /* renamed from: a */
    public static void m19778a(Context context) {
        f5974a = context.getSharedPreferences("cn.jpush.preferences.support.rid", 0);
    }

    /* renamed from: b */
    public static synchronized long m19776b(Context context) {
        long a;
        synchronized (C1138e.class) {
            a = m19777a(context, -1L);
            if (a == -1) {
                a = m19779a(Math.abs(new Random().nextInt(32767)));
                m19775c(context).edit().putLong("next_rid", a).apply();
            }
        }
        return a;
    }

    /* renamed from: c */
    private static SharedPreferences m19775c(Context context) {
        if (f5974a == null) {
            m19778a(context);
        }
        return f5974a;
    }
}
