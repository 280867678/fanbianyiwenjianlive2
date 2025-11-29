package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.util.Map;

/* renamed from: com.tencent.bugly.Bugly */
/* loaded from: classes.dex */
public class BUGLY {
    public static final String SDK_IS_DEV = "false";

    /* renamed from: a */
    private static boolean f17969a = false;
    public static Context applicationContext = null;

    /* renamed from: b */
    private static String[] f17970b = {"BuglyCrashModule", "BuglyRqdModule", "BuglyBetaModule"};

    /* renamed from: c */
    private static String[] f17971c = {"BuglyRqdModule", "BuglyCrashModule", "BuglyBetaModule"};
    public static boolean enable = true;
    public static Boolean isDev;

    public static void init(Context context, String str, boolean z) {
        init(context, str, z, null);
    }

    public static synchronized void init(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        String[] strArr;
        synchronized (BUGLY.class) {
            if (!f17969a) {
                f17969a = true;
                Context a = C3975z.m5843a(context);
                applicationContext = a;
                if (a == null) {
                    Log.e(C3971x.f18608a, "init arg 'context' should not be null!");
                    return;
                }
                if (isDev()) {
                    f17970b = f17971c;
                }
                for (String str2 : f17970b) {
                    if (str2.equals("BuglyCrashModule")) {
                        C3874b.m6318a(CrashModule.getInstance());
                    } else if (!str2.equals("BuglyBetaModule") && !str2.equals("BuglyRqdModule")) {
                        str2.equals("BuglyFeedbackModule");
                    }
                }
                C3874b.f17999a = enable;
                C3874b.m6319a(applicationContext, str, z, buglyStrategy);
            }
        }
    }

    public static synchronized String getAppChannel() {
        byte[] bArr;
        synchronized (BUGLY.class) {
            C3888a b = C3888a.m6258b();
            if (b == null) {
                return null;
            }
            if (TextUtils.isEmpty(b.f18110l)) {
                C3958p a = C3958p.m5937a();
                if (a == null) {
                    return b.f18110l;
                }
                Map<String, byte[]> a2 = a.m5934a(556, (AbstractC3957o) null, true);
                if (!(a2 == null || (bArr = a2.get("app_channel")) == null)) {
                    return new String(bArr);
                }
            }
            return b.f18110l;
        }
    }

    public static boolean isDev() {
        if (isDev == null) {
            isDev = Boolean.valueOf(Boolean.parseBoolean(SDK_IS_DEV.replace("@", "")));
        }
        return isDev.booleanValue();
    }
}
