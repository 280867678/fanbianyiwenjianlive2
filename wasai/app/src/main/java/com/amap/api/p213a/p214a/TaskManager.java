package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.amap.api.a.a.aq */
/* loaded from: classes.dex */
public class TaskManager {

    /* renamed from: a */
    private static TaskManager f8674a;

    /* renamed from: b */
    private ThreadPool f8675b;

    /* renamed from: c */
    private LinkedHashMap<String, ThreadTask> f8676c = new LinkedHashMap<>();

    /* renamed from: d */
    private boolean f8677d = true;

    /* renamed from: a */
    public static TaskManager m16071a(int i) {
        return m16068a(true, i);
    }

    /* renamed from: a */
    private static synchronized TaskManager m16068a(boolean z, int i) {
        TaskManager aqVar;
        synchronized (TaskManager.class) {
            if (f8674a == null) {
                f8674a = new TaskManager(z, i);
            } else if (z && f8674a.f8675b == null) {
                f8674a.f8675b = ThreadPool.m14318a(i);
            }
            aqVar = f8674a;
        }
        return aqVar;
    }

    private TaskManager(boolean z, int i) {
        if (z) {
            try {
                this.f8675b = ThreadPool.m14318a(i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m16072a() {
        synchronized (this.f8676c) {
            if (this.f8676c.size() >= 1) {
                for (Map.Entry<String, ThreadTask> entry : this.f8676c.entrySet()) {
                    entry.getKey();
                    ((OfflineMapDownloadTask) entry.getValue()).m16083a();
                }
                this.f8676c.clear();
            }
        }
    }

    /* renamed from: a */
    public void m16070a(TaskItem apVar) {
        synchronized (this.f8676c) {
            OfflineMapDownloadTask amVar = (OfflineMapDownloadTask) this.f8676c.get(apVar.mo16073b());
            if (amVar != null) {
                amVar.m16083a();
                this.f8676c.remove(apVar.mo16073b());
            }
        }
    }

    /* renamed from: a */
    public void m16069a(TaskItem apVar, Context context, AMap aMap) throws AMapCoreException {
        ThreadPool kcVar = this.f8675b;
        if (!this.f8676c.containsKey(apVar.mo16073b())) {
            OfflineMapDownloadTask amVar = new OfflineMapDownloadTask((IDownloadItem) apVar, context.getApplicationContext(), aMap);
            synchronized (this.f8676c) {
                this.f8676c.put(apVar.mo16073b(), amVar);
            }
        }
        this.f8675b.m14316a(this.f8676c.get(apVar.mo16073b()));
    }

    /* renamed from: b */
    public void m16067b() {
        m16072a();
        ThreadPool.m14319a();
        this.f8675b = null;
        m16065c();
    }

    /* renamed from: c */
    public static void m16065c() {
        f8674a = null;
    }

    /* renamed from: b */
    public void m16066b(TaskItem apVar) {
        OfflineMapDownloadTask amVar = (OfflineMapDownloadTask) this.f8676c.get(apVar.mo16073b());
        if (amVar != null) {
            synchronized (this.f8676c) {
                amVar.m16082b();
                this.f8676c.remove(apVar.mo16073b());
            }
        }
    }
}
