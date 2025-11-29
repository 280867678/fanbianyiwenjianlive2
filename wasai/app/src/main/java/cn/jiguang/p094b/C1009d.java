package cn.jiguang.p094b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.wasai.apk.socket.ConnectManager;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.regex.PatternSyntaxException;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.d */
/* loaded from: classes.dex */
public class C1009d implements Thread.UncaughtExceptionHandler {

    /* renamed from: b */
    private static C1009d f5523b = new C1009d();

    /* renamed from: c */
    private static int f5524c = NTLMConstants.FLAG_UNIDENTIFIED_4;

    /* renamed from: a */
    public boolean f5525a;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f5526d = null;

    /* renamed from: e */
    private final Object f5527e = new Object();

    private C1009d() {
        this.f5525a = true;
        this.f5525a = ((Boolean) C1193b.m19325a(JConstants.getAppContext(null), C1192a.m19353e())).booleanValue();
    }

    /* renamed from: a */
    public static C1009d m20498a() {
        return f5523b;
    }

    /* renamed from: a */
    private JSONArray m20495a(Context context, Throwable th) {
        String d = C1184c.m19447d(C1184c.m19460a(context, "jpush_uncaughtexception_file"));
        JSONArray jSONArray = null;
        int i = 0;
        if (!TextUtils.isEmpty(d)) {
            try {
                jSONArray = new JSONArray(d);
                try {
                    i = d.length();
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
            }
        }
        return m20493a(context, jSONArray, i, th);
    }

    /* renamed from: a */
    private JSONArray m20493a(Context context, JSONArray jSONArray, int i, Throwable th) {
        JSONObject jSONObject;
        long currentTimeMillis = System.currentTimeMillis() + C1171b.m19575c(context);
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        int i2 = 0;
        while (true) {
            jSONObject = null;
            try {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                jSONObject = jSONArray.optJSONObject(i2);
                if (jSONObject != null && stringWriter2.equals(jSONObject.getString("stacktrace"))) {
                    jSONObject.put(AlbumLoader.COLUMN_COUNT, jSONObject.getInt(AlbumLoader.COLUMN_COUNT) + 1);
                    jSONObject.put("crashtime", currentTimeMillis);
                    break;
                }
                i2++;
            } catch (Throwable unused) {
            }
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("crashtime", currentTimeMillis);
            jSONObject2.put("stacktrace", stringWriter2);
            jSONObject2.put(ConnectManager.MESSAGE, m20489b(th));
            jSONObject2.put(AlbumLoader.COLUMN_COUNT, 1);
            jSONObject2.put("networktype", C1180a.m19470n(context));
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName == null ? "null" : packageInfo.versionName;
                jSONObject2.put("versionname", str);
                jSONObject2.put("versioncode", packageInfo.versionCode + "");
            }
            if (i + jSONObject2.toString().length() < f5524c) {
                jSONArray.put(jSONObject2);
            } else {
                long j = -1;
                int i3 = 0;
                for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i4);
                    if (optJSONObject != null) {
                        long optLong = optJSONObject.optLong("crashtime");
                        if (j == -1 || optLong < j) {
                            i3 = i4;
                            j = optLong;
                        }
                    }
                }
                jSONArray.put(i3, jSONObject2);
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    private void m20494a(Context context, JSONArray jSONArray) {
        File a;
        String jSONArray2 = jSONArray != null ? jSONArray.toString() : null;
        if (!TextUtils.isEmpty(jSONArray2) && (a = C1184c.m19460a(context, "jpush_uncaughtexception_file")) != null) {
            C1184c.m19450b(a, jSONArray2);
        }
    }

    /* renamed from: a */
    private void m20492a(Throwable th) {
        if (this.f5525a) {
            Context appContext = JConstants.getAppContext(null);
            if (appContext != null) {
                JSONArray a = m20495a(appContext, th);
                m20487d(appContext);
                m20494a(appContext, a);
                return;
            }
            C1037c.m20335i("JPushCrashHandler", "handleException failed: context is null");
        }
    }

    /* renamed from: b */
    private String m20489b(Throwable th) {
        String th2 = th.toString();
        try {
            String[] split = th2.split(":");
            if (split.length <= 1) {
                return th2;
            }
            for (int length = split.length - 1; length >= 0; length--) {
                if (!split[length].endsWith("Exception") && !split[length].endsWith("Error")) {
                }
                return split[length];
            }
            return th2;
        } catch (NullPointerException | PatternSyntaxException unused) {
            return th2;
        }
    }

    /* renamed from: c */
    public static JSONArray m20488c(Context context) {
        String d = C1184c.m19447d(C1184c.m19460a(context, "jpush_uncaughtexception_file"));
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        try {
            return new JSONArray(d);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static void m20487d(Context context) {
        if (context == null) {
            C1037c.m20337g("JPushCrashHandler", "Action - deleteCrashLog context is null");
        } else {
            C1184c.m19458a(C1184c.m19460a(context, "jpush_uncaughtexception_file"));
        }
    }

    /* renamed from: a */
    public final void m20497a(long j) {
        synchronized (this.f5527e) {
            long currentTimeMillis = System.currentTimeMillis();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException("timeout value is negative");
            } else if (i == 0) {
                while (C1146d.m19765b("FUTURE_TASK")) {
                    this.f5527e.wait(0L);
                }
            } else {
                long j2 = 0;
                while (C1146d.m19765b("FUTURE_TASK")) {
                    long j3 = j - j2;
                    if (j3 <= 0) {
                        break;
                    }
                    this.f5527e.wait(j3);
                    j2 = System.currentTimeMillis() - currentTimeMillis;
                }
            }
        }
    }

    /* renamed from: a */
    public void m20496a(Context context) {
        if (!this.f5525a) {
            this.f5525a = true;
            C1037c.m20344c("JPushCrashHandler", "init caughtException");
            C1193b.m19321a(JConstants.getAppContext(context), C1192a.m19353e().m19365a((C1192a<Boolean>) true));
        }
    }

    /* renamed from: b */
    public void m20491b() {
        if (this.f5526d == null) {
            this.f5526d = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: b */
    public void m20490b(Context context) {
        if (this.f5525a) {
            C1037c.m20344c("JPushCrashHandler", "stop caughtException");
            this.f5525a = false;
            C1193b.m19321a(JConstants.getAppContext(context), C1192a.m19353e().m19365a((C1192a<Boolean>) false));
        }
    }

    /* renamed from: e */
    public void m20486e(Context context) {
        if (context == null) {
            C1037c.m20337g("JPushCrashHandler", "Action - reportCrashLog context is null");
        } else if (C1171b.m19579a(context)) {
            try {
                C1146d.m19769a("FUTURE_TASK", new C1010e());
            } catch (Throwable th) {
                C1037c.m20335i("JPushCrashHandler", "report crash e:" + th);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (this.f5525a) {
            C1037c.m20348a("JPushCrashHandler", "enable crash report");
            m20492a(th);
            try {
                C1146d.m19769a("FUTURE_TASK", new C1010e());
                m20497a(2000L);
            } catch (Throwable th2) {
                C1037c.m20335i("JPushCrashHandler", "report crash e:" + th2);
            }
        } else {
            C1037c.m20348a("JPushCrashHandler", "disable crash report");
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f5526d;
        if (uncaughtExceptionHandler != this && uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
