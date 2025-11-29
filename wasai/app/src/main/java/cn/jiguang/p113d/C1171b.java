package cn.jiguang.p113d;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;

/* renamed from: cn.jiguang.d.b */
/* loaded from: classes.dex */
public class C1171b {

    /* renamed from: a */
    private static volatile Long f6068a;

    /* renamed from: b */
    private static volatile Long f6069b;

    /* renamed from: a */
    public static long m19578a(Context context, long j) {
        return (j + m19575c(context)) / 1000;
    }

    /* renamed from: a */
    public static boolean m19579a(Context context) {
        String str;
        String str2;
        if (((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue() <= 0) {
            str = "SpHelper";
            str2 = "isValidRegistered uid <= 0";
        } else if (!TextUtils.isEmpty((String) C1193b.m19325a(context, C1192a.m19349g()))) {
            return true;
        } else {
            str = "SpHelper";
            str2 = "isValidRegistered regId is empty";
        }
        C1037c.m20348a(str, str2);
        return false;
    }

    /* renamed from: b */
    public static long m19577b(Context context) {
        return m19578a(context, System.currentTimeMillis());
    }

    /* renamed from: b */
    public static void m19576b(Context context, long j) {
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            f6068a = Long.valueOf(j);
            f6069b = Long.valueOf(currentTimeMillis);
            C1193b.m19321a(context, C1192a.m19342k().m19365a((C1192a<Long>) Long.valueOf(j)), C1192a.m19343j().m19365a((C1192a<Long>) Long.valueOf(currentTimeMillis)));
        }
    }

    /* renamed from: c */
    public static long m19575c(Context context) {
        if (f6068a != null && f6069b != null) {
            return f6068a.longValue() - f6069b.longValue();
        }
        long longValue = ((Long) C1193b.m19325a(context, C1192a.m19343j())).longValue();
        long longValue2 = ((Long) C1193b.m19325a(context, C1192a.m19342k())).longValue();
        if (longValue == 0 || longValue2 == 0) {
            return 0L;
        }
        f6068a = Long.valueOf(longValue2);
        f6069b = Long.valueOf(longValue);
        return longValue2 - longValue;
    }
}
