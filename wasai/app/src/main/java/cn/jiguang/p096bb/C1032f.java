package cn.jiguang.p096bb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p136z.C1290a;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bb.f */
/* loaded from: classes.dex */
public class C1032f {

    /* renamed from: a */
    private static final String f5592a = C1290a.m18826b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, Byte.MAX_VALUE, 118, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 96, 32, 31, 83, 109, 105, 98, 100, 67});

    /* renamed from: b */
    private static AtomicBoolean f5593b = new AtomicBoolean(false);

    /* renamed from: c */
    private static long f5594c = 0;

    /* renamed from: d */
    private static Boolean f5595d = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.bb.f$a */
    /* loaded from: classes.dex */
    public static class C1033a extends AbstractRunnableC1142b {

        /* renamed from: a */
        private Context f5596a;

        C1033a(Context context) {
            this.f5596a = context;
            this.f5980h = "JBannedConfig";
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0091 A[Catch: Throwable -> 0x015b, TryCatch #0 {Throwable -> 0x015b, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0013, B:11:0x002e, B:13:0x0034, B:15:0x004d, B:17:0x0091, B:19:0x0099, B:21:0x00d2, B:22:0x00d5, B:23:0x00f1, B:24:0x00f5, B:26:0x00fb, B:28:0x010c, B:29:0x0115, B:31:0x0135), top: B:35:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0099 A[Catch: Throwable -> 0x015b, TryCatch #0 {Throwable -> 0x015b, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0013, B:11:0x002e, B:13:0x0034, B:15:0x004d, B:17:0x0091, B:19:0x0099, B:21:0x00d2, B:22:0x00d5, B:23:0x00f1, B:24:0x00f5, B:26:0x00fb, B:28:0x010c, B:29:0x0115, B:31:0x0135), top: B:35:0x0001 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int m20358a(android.content.Context r14) {
            /*
                Method dump skipped, instructions count: 356
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p096bb.C1032f.C1033a.m20358a(android.content.Context):int");
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            C1037c.m20344c("JBannedConfig", "start request sdk banned config");
            int a = m20358a(this.f5596a);
            if (a != 0) {
                C1037c.m20337g("JBannedConfig", "request banned config failed, code: " + a);
            }
        }
    }

    /* renamed from: a */
    private static void m20364a(Context context, String str) {
        try {
            C1037c.m20344c("JSDKBannedHelper", "save sdk banned status: " + str);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_banned_status", str).apply();
        } catch (Throwable th) {
            C1037c.m20337g("JSDKBannedHelper", "[saveBannedConfigJson] parse json error, " + th.getMessage());
        }
    }

    /* renamed from: a */
    private static void m20362a(Context context, boolean z, long j) {
        f5594c = j;
        if (f5593b.get() != z) {
            C1037c.m20344c("JSDKBannedHelper", "sdk banned status changed, update status, sdkBanned: " + z);
            if (!z) {
                f5593b = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            C1037c.m20335i("JSDKBannedHelper", "sdk is banned...");
        }
        f5593b = new AtomicBoolean(z);
        C1037c.m20340e("JSDKBannedHelper", "sdk banned status, banned: " + z + ", nextTime: " + f5594c);
    }

    /* renamed from: a */
    public static boolean m20366a() {
        Context appContext;
        if (f5595d != null || (appContext = JConstants.getAppContext(null)) == null) {
            return f5593b.get();
        }
        C1037c.m20344c("JSDKBannedHelper", "[isSDKBanned] first request banned config");
        return m20365a(appContext);
    }

    /* renamed from: a */
    public static synchronized boolean m20365a(Context context) {
        synchronized (C1032f.class) {
            if (f5595d != null) {
                return f5593b.get();
            }
            f5595d = true;
            m20360b(context);
            if (System.currentTimeMillis() > f5594c) {
                C1146d.m19767a("FUTURE_TASK", new C1033a(context), 0, false);
            } else {
                if (f5593b.get()) {
                    C1037c.m20335i("JSDKBannedHelper", "sdk is banned...");
                }
                C1037c.m20344c("JSDKBannedHelper", "request sdk banned config not time up, not request");
            }
            return f5593b.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m20359b(Context context, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("values");
                if (optJSONObject != null) {
                    boolean equals = "banned".equals(optJSONObject.optString("status"));
                    long optLong = optJSONObject.optLong("nexttime", 43200L);
                    C1037c.m20344c("JSDKBannedHelper", "from server sdk banned status: " + equals + ", next request time: " + optLong);
                    if (optLong <= 0) {
                        optLong = 0;
                    }
                    if (optLong >= 86400) {
                        optLong = 86400;
                    }
                    long currentTimeMillis = System.currentTimeMillis() + (optLong * 1000);
                    m20364a(context, equals + "," + currentTimeMillis);
                    m20362a(context, equals, currentTimeMillis);
                }
            } catch (Throwable th) {
                C1037c.m20337g("JSDKBannedHelper", "parse sdk banned config failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    private static boolean m20360b(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_banned_status", "");
            C1037c.m20340e("JSDKBannedHelper", "local sdk banned config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] split = string.split(",");
                boolean parseBoolean = Boolean.parseBoolean(split[0]);
                long parseLong = Long.parseLong(split[1]);
                C1037c.m20344c("JSDKBannedHelper", "local banned config, isBanned: " + parseBoolean + ", nextReqTime: " + parseLong);
                f5594c = parseLong;
                f5593b = new AtomicBoolean(parseBoolean);
                return true;
            }
        } catch (Throwable th) {
            C1037c.m20337g("JSDKBannedHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }
}
