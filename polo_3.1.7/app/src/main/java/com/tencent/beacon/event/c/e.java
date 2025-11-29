package com.tencent.beacon.event.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.annotation.NonNull;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.e.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LogIDGenerator.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, e> f6148a = new ConcurrentHashMap(5);

    /* renamed from: b  reason: collision with root package name */
    public static volatile Handler f6149b;

    /* renamed from: f  reason: collision with root package name */
    public final Context f6153f;

    /* renamed from: g  reason: collision with root package name */
    public final String f6154g;

    /* renamed from: h  reason: collision with root package name */
    public String f6155h;
    public SharedPreferences l;

    /* renamed from: c  reason: collision with root package name */
    public final String f6150c = "normal_log_id";

    /* renamed from: d  reason: collision with root package name */
    public final String f6151d = "realtime_log_id";

    /* renamed from: e  reason: collision with root package name */
    public final String f6152e = "on_date";

    /* renamed from: i  reason: collision with root package name */
    public AtomicLong f6156i = new AtomicLong(0);
    public AtomicLong j = new AtomicLong(0);
    public final List<String> k = new ArrayList();
    public boolean m = false;
    public final Runnable n = new a();

    /* compiled from: LogIDGenerator.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public volatile long f6157b = 0;

        /* renamed from: c  reason: collision with root package name */
        public volatile long f6158c = 0;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (e.this) {
                long j = e.this.j.get();
                long j2 = e.this.f6156i.get();
                if (this.f6157b != j || this.f6158c != j2) {
                    this.f6157b = j;
                    this.f6158c = j2;
                    e.this.a(e.this.f6153f).edit().putString("on_date", e.this.f6155h).putLong("realtime_log_id", this.f6157b).putLong("normal_log_id", this.f6158c).apply();
                }
            }
        }
    }

    public e(Context context, String str) {
        this.f6153f = context;
        this.f6154g = str;
    }

    private void b() {
        a();
        this.k.add("rqd_model");
        this.k.add("rqd_appresumed");
        c();
    }

    private void c() {
        SharedPreferences a2 = a(this.f6153f);
        this.f6155h = a2.getString("on_date", "");
        this.j.set(a2.getLong("realtime_log_id", 0L));
        this.f6156i.set(a2.getLong("normal_log_id", 0L));
        c.a("[LogID " + this.f6154g + "]", " load LogID from sp, date: %s , realtime: %d, normal: %d", this.f6155h, Long.valueOf(this.j.get()), Long.valueOf(this.f6156i.get()));
    }

    public static synchronized e a(Context context, @NonNull String str) {
        e eVar;
        synchronized (e.class) {
            eVar = f6148a.get(str);
            if (eVar == null) {
                eVar = new e(context, str);
                f6148a.put(str, eVar);
            }
        }
        return eVar;
    }

    public synchronized String a(String str, boolean z) {
        String str2;
        if (!this.m) {
            b();
            this.m = true;
        }
        if (this.k.contains(str)) {
            return "";
        }
        if (z) {
            str2 = String.valueOf(this.j.incrementAndGet());
        } else {
            str2 = String.valueOf(this.f6156i.incrementAndGet());
        }
        c.a("[stat " + this.f6154g + "]", "type: %s, code: %s, logID: %s.", Boolean.valueOf(z), str, str2);
        f6149b.post(this.n);
        return str2;
    }

    private void a() {
        synchronized (e.class) {
            if (f6149b == null) {
                f6149b = com.tencent.beacon.a.b.a.a().a(113);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences a(Context context) {
        if (this.l == null) {
            this.l = context.getSharedPreferences("b_log_ID_" + b.c(context) + "_" + this.f6154g, 0);
        }
        return this.l;
    }
}
