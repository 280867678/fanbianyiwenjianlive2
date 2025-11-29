package com.gen.p172mh.webapp_extensions.task;

import android.support.annotation.AbstractC0208af;
import com.gen.p172mh.webapp_extensions.task.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.gen.mh.webapp_extensions.task.b */
/* loaded from: classes4.dex */
public class C5351b {

    /* renamed from: d */
    private static C5351b f15747d;

    /* renamed from: a */
    private ExecutorService f15748a;

    /* renamed from: b */
    private List<Task> f15749b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    private List<Task> f15750c = Collections.synchronizedList(new ArrayList());

    private C5351b() {
    }

    /* renamed from: a */
    public static C5351b m52138a() {
        if (f15747d == null) {
            synchronized (C5351b.class) {
                if (f15747d == null) {
                    f15747d = new C5351b();
                }
            }
        }
        return f15747d;
    }

    /* renamed from: b */
    private ExecutorService m52135b() {
        if (this.f15748a == null) {
            this.f15748a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), m52136a("download dispatcher", false));
        }
        return this.f15748a;
    }

    /* renamed from: a */
    public synchronized boolean m52137a(Task task) {
        if (this.f15749b.contains(task)) {
            return false;
        }
        if (task == null) {
            return false;
        }
        if (this.f15749b.size() < 3) {
            this.f15749b.add(task);
            m52135b().execute(task);
        } else {
            task.m52145a(Task.STATE.PENDING);
            this.f15749b.add(task);
        }
        return true;
    }

    /* renamed from: b */
    public synchronized void m52134b(Task task) {
        if (task != null) {
            if (task.m52141d() == Task.STATE.FINISHED && this.f15749b.remove(task)) {
                this.f15750c.add(task);
                m52133c();
            }
        }
    }

    /* renamed from: c */
    private synchronized void m52133c() {
        for (Task task : this.f15749b) {
            if (task.m52141d() == Task.STATE.PENDING) {
                m52135b().execute(task);
                return;
            }
        }
    }

    /* renamed from: a */
    private ThreadFactory m52136a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.gen.mh.webapp_extensions.task.b.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@AbstractC0208af Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }
}
