package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.util.Map;

/* loaded from: classes5.dex */
public class Bugly {
    public static final String SDK_IS_DEV = "false";

    /* renamed from: a */
    private static boolean f41295a = false;
    public static Context applicationContext = null;

    /* renamed from: b */
    private static String[] f41296b = {"BuglyCrashModule", "BuglyRqdModule", "BuglyBetaModule"};

    /* renamed from: c */
    private static String[] f41297c = {"BuglyRqdModule", "BuglyCrashModule", "BuglyBetaModule"};
    public static boolean enable = true;
    public static Boolean isDev;

    public static void init(Context context, String str, boolean z) {
        init(context, str, z, null);
    }

    public static synchronized void init(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        String[] strArr;
        synchronized (Bugly.class) {
            if (!f41295a) {
                f41295a = true;
                Context a = C12300z.m30546a(context);
                applicationContext = a;
                if (a == null) {
                    Log.e(C12296x.f41959a, "init arg 'context' should not be null!");
                    return;
                }
                if (isDev()) {
                    f41296b = f41297c;
                }
                for (String str2 : f41296b) {
                    if (str2.equals("BuglyCrashModule")) {
                        C12198b.m31068a(CrashModule.getInstance());
                    } else if (!str2.equals("BuglyBetaModule") && !str2.equals("BuglyRqdModule")) {
                        str2.equals("BuglyFeedbackModule");
                    }
                }
                C12198b.f41321a = enable;
                C12198b.m31069a(applicationContext, str, z, buglyStrategy);
            }
        }
    }

    public static synchronized String getAppChannel() {
        byte[] bArr;
        synchronized (Bugly.class) {
            C12213a b = C12213a.m30989b();
            if (b == null) {
                return null;
            }
            if (TextUtils.isEmpty(b.f41446m)) {
                C12283p a = C12283p.m30661a();
                if (a == null) {
                    return b.f41446m;
                }
                Map<String, byte[]> a2 = a.m30658a(556, (AbstractC12282o) null, true);
                if (!(a2 == null || (bArr = a2.get("app_channel")) == null)) {
                    return new String(bArr);
                }
            }
            return b.f41446m;
        }
    }

    public static boolean isDev() {
        if (isDev == null) {
            isDev = Boolean.valueOf(Boolean.parseBoolean(SDK_IS_DEV.replace("@", "")));
        }
        return isDev.booleanValue();
    }
}
