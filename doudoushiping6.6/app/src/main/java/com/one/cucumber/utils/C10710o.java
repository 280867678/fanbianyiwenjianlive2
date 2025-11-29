package com.one.cucumber.utils;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3702s;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.p292ui.main.MainActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.one.cucumber.utils.o */
/* loaded from: classes3.dex */
public class C10710o implements Thread.UncaughtExceptionHandler {

    /* renamed from: b */
    private static final String f36368b = "CrashHandler";

    /* renamed from: c */
    private static final String f36369c = ".log";

    /* renamed from: d */
    private static C10710o f36370d;

    /* renamed from: a */
    String f36371a;

    /* renamed from: e */
    private Context f36372e;

    /* renamed from: f */
    private SimpleDateFormat f36373f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    /* renamed from: g */
    private Map<String, String> f36374g = new LinkedHashMap();

    /* renamed from: h */
    private String f36375h = "";

    /* renamed from: i */
    private Handler f36376i = new Handler() { // from class: com.one.cucumber.utils.o.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    };

    /* renamed from: a */
    public static C10710o m36132a() {
        if (f36370d == null) {
            f36370d = new C10710o();
        }
        return f36370d;
    }

    /* renamed from: a */
    public void m36131a(Context context) {
        this.f36372e = context;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C10624ag.m36653d(f36368b, th);
        m36129a(th);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            C10624ag.m36653d(f36368b, "error : " + e);
        }
    }

    /* renamed from: a */
    public void m36130a(String str) {
        this.f36371a = str;
    }

    /* renamed from: a */
    private String m36129a(Throwable th) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        this.f36374g.put("APP", C10680c.m36346a(C8607R.string.app_name));
        double maxMemory = Runtime.getRuntime().maxMemory();
        Double.isNaN(maxMemory);
        float f = (float) ((maxMemory * 1.0d) / 1048576.0d);
        double d = Runtime.getRuntime().totalMemory();
        Double.isNaN(d);
        float f2 = (float) ((d * 1.0d) / 1048576.0d);
        double freeMemory = Runtime.getRuntime().freeMemory();
        Double.isNaN(freeMemory);
        float f3 = (float) ((freeMemory * 1.0d) / 1048576.0d);
        if (!TextUtils.isEmpty(this.f36371a)) {
            this.f36374g.put(C8911g.f28996F, this.f36371a);
        }
        this.f36374g.put(C8911g.f29066b, C10633an.m36595a().m36566f(C8911g.f29066b));
        this.f36374g.put(C8911g.f29069e, "" + C10680c.m36267s());
        this.f36374g.put(C8911g.f29070f, C10680c.m36265t());
        this.f36374g.put("channel", C10680c.m36277n());
        this.f36374g.put(C8911g.f29080p, C3702s.m58242f());
        this.f36374g.put(C8911g.f29081q, "client_android");
        this.f36374g.put(C8911g.f29082r, "android");
        this.f36374g.put(C8911g.f29083s, C10680c.m36287i());
        this.f36374g.put(C8911g.f29085u, C10680c.m36283k());
        this.f36374g.put(C8911g.f29086v, C10714r.m36100d());
        this.f36374g.put("maxMemory", f + "");
        this.f36374g.put("totalMemory", f2 + "");
        this.f36374g.put("freeMemory", f3 + "");
        this.f36374g.put("Data", this.f36373f.format(new Date()));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f36374g.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("\r\n");
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        while (th != null) {
            th.printStackTrace(printWriter);
            th = th.getCause();
        }
        printWriter.close();
        sb.append(stringWriter.toString());
        this.f36375h = sb.toString();
        File file = new File(C10723w.m36006o().getPath() + File.separator + ("crash_" + this.f36373f.format(new Date()) + f36369c));
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th3) {
            th2 = th3;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(this.f36375h.getBytes());
            fileOutputStream.flush();
            String str = this.f36375h;
            try {
                fileOutputStream.close();
            } catch (Exception unused) {
            }
            return str;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                th2.printStackTrace();
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                return null;
            } catch (Throwable th5) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th5;
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: b */
    private void m36128b() {
        ((AlarmManager) this.f36372e.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 1000, PendingIntent.getActivity(this.f36372e.getApplicationContext(), 0, new Intent(this.f36372e, MainActivity.class), 335544320));
        C10680c.m36262v();
    }
}
