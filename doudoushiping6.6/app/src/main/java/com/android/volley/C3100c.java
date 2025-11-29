package com.android.volley;

import android.os.Process;
import com.android.volley.AbstractC3098b;
import java.util.concurrent.BlockingQueue;

/* renamed from: com.android.volley.c */
/* loaded from: classes2.dex */
public class C3100c extends Thread {

    /* renamed from: a */
    private static final boolean f9294a = C3117m.f9344b;

    /* renamed from: b */
    private final BlockingQueue<Request<?>> f9295b;

    /* renamed from: c */
    private final BlockingQueue<Request<?>> f9296c;

    /* renamed from: d */
    private final AbstractC3098b f9297d;

    /* renamed from: e */
    private final AbstractC3115k f9298e;

    /* renamed from: f */
    private volatile boolean f9299f = false;

    public C3100c(BlockingQueue<Request<?>> blockingQueue, BlockingQueue<Request<?>> blockingQueue2, AbstractC3098b bVar, AbstractC3115k kVar) {
        this.f9295b = blockingQueue;
        this.f9296c = blockingQueue2;
        this.f9297d = bVar;
        this.f9298e = kVar;
    }

    /* renamed from: a */
    public void m61727a() {
        this.f9299f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f9294a) {
            C3117m.m61701a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f9297d.mo61599a();
        while (true) {
            try {
                final Request<?> take = this.f9295b.take();
                take.m61754a("cache-queue-take");
                if (take.mo61673j()) {
                    take.m61748b("cache-discard-canceled");
                } else {
                    AbstractC3098b.C3099a a = this.f9297d.mo61598a(take.m61742g());
                    if (a == null) {
                        take.m61754a("cache-miss");
                        this.f9296c.put(take);
                    } else if (a.m61729a()) {
                        take.m61754a("cache-hit-expired");
                        take.m61758a(a);
                        this.f9296c.put(take);
                    } else {
                        take.m61754a("cache-hit");
                        C3112j<?> a2 = take.mo61587a(new C3108h(a.f9288a, a.f9293f));
                        take.m61754a("cache-hit-parsed");
                        if (!a.m61728b()) {
                            this.f9298e.mo61707a(take, a2);
                        } else {
                            take.m61754a("cache-hit-refresh-needed");
                            take.m61758a(a);
                            a2.f9342d = true;
                            this.f9298e.mo61706a(take, a2, new Runnable() { // from class: com.android.volley.c.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        C3100c.this.f9296c.put(take);
                                    } catch (InterruptedException unused) {
                                    }
                                }
                            });
                        }
                    }
                }
            } catch (InterruptedException unused) {
                if (this.f9299f) {
                    return;
                }
            }
        }
    }
}
