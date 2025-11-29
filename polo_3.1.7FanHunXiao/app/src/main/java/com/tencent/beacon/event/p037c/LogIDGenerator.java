package com.tencent.beacon.event.p037c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.annotation.NonNull;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.tencent.beacon.event.c.e */
/* loaded from: classes2.dex */
public class LogIDGenerator {

    /* renamed from: a */
    public static final Map<String, LogIDGenerator> f10079a = new ConcurrentHashMap(5);

    /* renamed from: b */
    public static volatile Handler f10080b;

    /* renamed from: f */
    public final Context f10084f;

    /* renamed from: g */
    public final String f10085g;

    /* renamed from: h */
    public String f10086h;

    /* renamed from: l */
    public SharedPreferences f10090l;

    /* renamed from: c */
    public final String f10081c = "normal_log_id";

    /* renamed from: d */
    public final String f10082d = "realtime_log_id";

    /* renamed from: e */
    public final String f10083e = "on_date";

    /* renamed from: i */
    public AtomicLong f10087i = new AtomicLong(0);

    /* renamed from: j */
    public AtomicLong f10088j = new AtomicLong(0);

    /* renamed from: k */
    public final List<String> f10089k = new ArrayList();

    /* renamed from: m */
    public boolean f10091m = false;

    /* renamed from: n */
    public final Runnable f10092n = new RunnableC3301a();

    /* compiled from: LogIDGenerator.java */
    /* renamed from: com.tencent.beacon.event.c.e$a */
    /* loaded from: classes2.dex */
    public class RunnableC3301a implements Runnable {

        /* renamed from: b */
        public volatile long f10093b = 0;

        /* renamed from: c */
        public volatile long f10094c = 0;

        public RunnableC3301a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (LogIDGenerator.this) {
                long j = LogIDGenerator.this.f10088j.get();
                long j2 = LogIDGenerator.this.f10087i.get();
                if (this.f10093b != j || this.f10094c != j2) {
                    this.f10093b = j;
                    this.f10094c = j2;
                    LogIDGenerator.this.m12660a(LogIDGenerator.this.f10084f).edit().putString("on_date", LogIDGenerator.this.f10086h).putLong("realtime_log_id", this.f10093b).putLong("normal_log_id", this.f10094c).apply();
                }
            }
        }
    }

    public LogIDGenerator(Context context, String str) {
        this.f10084f = context;
        this.f10085g = str;
    }

    /* renamed from: b */
    private void m12655b() {
        m12661a();
        this.f10089k.add("rqd_model");
        this.f10089k.add("rqd_appresumed");
        m12653c();
    }

    /* renamed from: c */
    private void m12653c() {
        SharedPreferences a = m12660a(this.f10084f);
        this.f10086h = a.getString("on_date", "");
        this.f10088j.set(a.getLong("realtime_log_id", 0L));
        this.f10087i.set(a.getLong("normal_log_id", 0L));
        ELog.m12910a("[LogID " + this.f10085g + "]", " load LogID from sp, date: %s , realtime: %d, normal: %d", this.f10086h, Long.valueOf(this.f10088j.get()), Long.valueOf(this.f10087i.get()));
    }

    /* renamed from: a */
    public static synchronized LogIDGenerator m12659a(Context context, @NonNull String str) {
        LogIDGenerator eVar;
        synchronized (LogIDGenerator.class) {
            eVar = f10079a.get(str);
            if (eVar == null) {
                eVar = new LogIDGenerator(context, str);
                f10079a.put(str, eVar);
            }
        }
        return eVar;
    }

    /* renamed from: a */
    public synchronized String m12656a(String str, boolean z) {
        String str2;
        if (!this.f10091m) {
            m12655b();
            this.f10091m = true;
        }
        if (this.f10089k.contains(str)) {
            return "";
        }
        if (z) {
            str2 = String.valueOf(this.f10088j.incrementAndGet());
        } else {
            str2 = String.valueOf(this.f10087i.incrementAndGet());
        }
        ELog.m12910a("[stat " + this.f10085g + "]", "type: %s, code: %s, logID: %s.", Boolean.valueOf(z), str, str2);
        f10080b.post(this.f10092n);
        return str2;
    }

    /* renamed from: a */
    private void m12661a() {
        synchronized (LogIDGenerator.class) {
            if (f10080b == null) {
                f10080b = AbsAsyncTask.m13063a().mo13052a(113);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public SharedPreferences m12660a(Context context) {
        if (this.f10090l == null) {
            this.f10090l = context.getSharedPreferences("b_log_ID_" + AppInfo.m13025c(context) + "_" + this.f10085g, 0);
        }
        return this.f10090l;
    }
}
