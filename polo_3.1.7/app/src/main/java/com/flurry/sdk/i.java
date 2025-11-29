package com.flurry.sdk;

import com.flurry.sdk.h;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class i extends h {

    /* renamed from: a  reason: collision with root package name */
    public final Deque<h.a> f2217a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public h.a f2218b;

    public i(String str, h hVar, boolean z) {
        super(str, hVar, z);
    }

    private synchronized void a() {
        if (this.concurrent) {
            while (this.f2217a.size() > 0) {
                h.a remove = this.f2217a.remove();
                if (!remove.isDone()) {
                    this.f2218b = remove;
                    if (!onActive(remove)) {
                        this.f2218b = null;
                        this.f2217a.addFirst(remove);
                        return;
                    }
                }
            }
        } else if (this.f2218b == null && this.f2217a.size() > 0) {
            h.a remove2 = this.f2217a.remove();
            if (!remove2.isDone()) {
                this.f2218b = remove2;
                if (!onActive(remove2)) {
                    this.f2218b = null;
                    this.f2217a.addFirst(remove2);
                }
            }
        }
    }

    @Override // com.flurry.sdk.h
    public void cleanupTask(Runnable runnable) {
        synchronized (this) {
            if (this.f2218b == runnable) {
                this.f2218b = null;
            }
        }
        a();
    }

    public boolean onActive(h.a aVar) {
        h hVar = this.target;
        if (hVar == null) {
            return true;
        }
        hVar.runAsync(aVar);
        return true;
    }

    @Override // com.flurry.sdk.h
    public Future<Void> runAfter(Runnable runnable, long j) {
        h.a aVar;
        if (runnable instanceof h.a) {
            aVar = (h.a) runnable;
        } else {
            aVar = new h.a(this, this, runnable) { // from class: com.flurry.sdk.i.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, runnable);
                    this.getClass();
                }

                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f2193b.cleanupTask(this);
                }
            };
        }
        h hVar = this.target;
        if (hVar != null) {
            hVar.runAfter(aVar, j);
        }
        return aVar;
    }

    @Override // com.flurry.sdk.h
    public Future<Void> runAsync(Runnable runnable) {
        h.a aVar;
        if (runnable instanceof h.a) {
            aVar = (h.a) runnable;
        } else {
            aVar = new h.a(this, this, runnable) { // from class: com.flurry.sdk.i.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, runnable);
                    this.getClass();
                }

                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f2193b.cleanupTask(this);
                }
            };
        }
        synchronized (this) {
            this.f2217a.add(aVar);
            a();
        }
        return aVar;
    }

    @Override // com.flurry.sdk.h
    public void runSync(Runnable runnable) throws CancellationException {
        h.a aVar = new h.a(this, h.f2191c);
        synchronized (this) {
            this.f2217a.add(aVar);
            a();
        }
        if (this.syncFlush) {
            for (h hVar = this.target; hVar != null; hVar = hVar.target) {
                hVar.flush(aVar);
            }
        }
        while (!aVar.isDone()) {
            try {
                aVar.get();
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
        if (!wrapRunnable(runnable)) {
            wrapNextRunnable(runnable);
        }
        cleanupTask(aVar);
    }

    @Override // com.flurry.sdk.h
    public boolean wrapRunnable(Runnable runnable) {
        return false;
    }
}
