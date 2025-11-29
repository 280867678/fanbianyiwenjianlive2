package org.eclipse.jetty.server;

import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.util.BlockingQueueC20929f;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.e */
/* loaded from: classes.dex */
public class C20717e extends C20799r {

    /* renamed from: a */
    private static final AbstractC20904e f64451a = C20902d.m3444a(C20717e.class);

    /* renamed from: b */
    private final BlockingQueue<String> f64452b;

    /* renamed from: c */
    private transient C20718a f64453c;

    /* renamed from: d */
    private boolean f64454d;

    public C20717e() {
        this(null, null);
    }

    public C20717e(BlockingQueue<String> blockingQueue) {
        this(null, blockingQueue);
    }

    public C20717e(String str) {
        this(str, null);
    }

    public C20717e(String str, BlockingQueue<String> blockingQueue) {
        super(str);
        this.f64452b = blockingQueue == null ? new BlockingQueueC20929f<>(1024) : blockingQueue;
    }

    /* renamed from: org.eclipse.jetty.server.e$a */
    /* loaded from: classes.dex */
    private class C20718a extends Thread {
        C20718a() {
            setName("AsyncNCSARequestLog@" + Integer.toString(C20717e.this.hashCode(), 16));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (C20717e.this.isRunning()) {
                try {
                    String str = (String) C20717e.this.f64452b.poll(10L, TimeUnit.SECONDS);
                    if (str != null) {
                        C20717e.super.mo4226a(str);
                    }
                    while (!C20717e.this.f64452b.isEmpty()) {
                        String str2 = (String) C20717e.this.f64452b.poll();
                        if (str2 != null) {
                            C20717e.super.mo4226a(str2);
                        }
                    }
                } catch (IOException e) {
                    C20717e.f64451a.mo3407a(e);
                } catch (InterruptedException e2) {
                    C20717e.f64451a.mo3390d(e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.C20799r, org.eclipse.jetty.util.p573b.AbstractC20884a
    public synchronized void doStart() throws Exception {
        super.doStart();
        this.f64453c = new C20718a();
        this.f64453c.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.C20799r, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64453c.interrupt();
        this.f64453c.join();
        super.doStop();
        this.f64453c = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.C20799r
    /* renamed from: a */
    public void mo4226a(String str) throws IOException {
        if (!this.f64452b.offer(str)) {
            if (this.f64454d) {
                f64451a.mo3414a("Log Queue overflow", new Object[0]);
            }
            this.f64454d = true;
        }
    }
}
