package cn.jiguang.p099be;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p115e.C1177a;
import com.pili.pldroid.player.AVOptions;
import java.util.Map;

/* renamed from: cn.jiguang.be.b */
/* loaded from: classes.dex */
public class C1054b {

    /* renamed from: a */
    public static boolean f5641a = false;

    /* renamed from: b */
    public static int f5642b;

    /* renamed from: a */
    public static void m20255a(Context context) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 38, null, null, new Object[0]);
    }

    /* renamed from: a */
    public static void m20254a(Context context, int i) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 57, null, null, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static void m20253a(Context context, long j) {
        if (j > 0) {
            JCoreManager.onEvent(context, JConstants.SDK_TYPE, 37, null, null, Long.valueOf(j));
        }
    }

    /* renamed from: a */
    public static void m20252a(Context context, long j, String str, String str2) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 35, null, null, Long.valueOf(j), str, str2);
    }

    /* renamed from: a */
    public static void m20251a(Context context, Bundle bundle) {
        if (bundle != null) {
            f5641a = bundle.getBoolean("foreground");
            f5642b = bundle.getInt("user_type");
            if (f5642b == -1) {
                f5642b = f5641a ? 1 : 0;
            }
            C1037c.m20344c("JCoreManagerInternal", "changeForeGroundStat:" + f5641a + ", userActiveType:" + f5642b);
            if (f5641a) {
                if (C1106h.m19962a().m19935f() >= 120) {
                    C1106h.m19962a().m19929i();
                }
                C1177a.m19532b().m19531b(context);
            }
        }
    }

    /* renamed from: a */
    public static void m20250a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 39, null, null, obj);
    }

    /* renamed from: a */
    public static void m20249a(Context context, String str) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 36, null, null, str);
    }

    /* renamed from: a */
    public static void m20248a(Context context, String str, int i, int i2, long j, long j2, byte[] bArr) {
        m20247a(context, str, i, i2, j, j2, bArr, true);
    }

    /* renamed from: a */
    private static void m20247a(Context context, String str, int i, int i2, long j, long j2, byte[] bArr, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("cmd", i);
        bundle.putInt("ver", i2);
        bundle.putLong("rid", j);
        bundle.putLong(AVOptions.KEY_PREPARE_TIMEOUT, j2);
        bundle.putByteArray("body", bArr);
        JCoreManager.onEvent(context, str, z ? 17 : 16, null, bundle, new Object[0]);
    }

    /* renamed from: a */
    public static void m20246a(Context context, String str, long j) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 44, null, null, str, Long.valueOf(j));
    }

    /* renamed from: a */
    public static void m20245a(Runnable runnable, int i, int... iArr) {
        JCoreManager.onEvent(null, null, 83, null, null, runnable, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static void m20244a(Runnable runnable, int... iArr) {
        JCoreManager.onEvent(null, null, 78, null, null, runnable);
    }

    /* renamed from: a */
    public static void m20243a(String str) {
        JCoreManager.onEvent(null, null, 13, str, null, new Object[0]);
    }

    /* renamed from: b */
    public static Map m20242b(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 45, null, null, new Object[0]);
        if (onEvent instanceof Map) {
            return (Map) onEvent;
        }
        return null;
    }

    /* renamed from: b */
    public static void m20241b(Context context, int i) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 51, "", null, Integer.valueOf(i));
    }

    /* renamed from: b */
    public static void m20240b(Context context, String str, int i, int i2, long j, long j2, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putInt("cmd", i);
        bundle.putInt("ver", i2);
        bundle.putLong("rid", j);
        bundle.putLong(AVOptions.KEY_PREPARE_TIMEOUT, 0L);
        bundle.putByteArray("body", bArr);
        bundle.putLong("uid", j2);
        JCoreManager.onEvent(context, str, 59, null, bundle, new Object[0]);
    }

    /* renamed from: b */
    public static void m20239b(Runnable runnable, int... iArr) {
        JCoreManager.onEvent(null, null, 75, null, null, runnable);
    }

    /* renamed from: c */
    public static int m20238c(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 47, null, null, new Object[0]);
        if (onEvent instanceof Integer) {
            return ((Integer) onEvent).intValue();
        }
        return 1;
    }

    /* renamed from: c */
    public static void m20237c(Runnable runnable, int... iArr) {
        JCoreManager.onEvent(null, null, 77, null, null, runnable);
    }

    /* renamed from: d */
    public static void m20236d(Context context) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 48, null, null, new Object[0]);
    }

    /* renamed from: d */
    public static void m20235d(Runnable runnable, int... iArr) {
        JCoreManager.onEvent(null, null, 76, null, null, runnable);
    }
}
