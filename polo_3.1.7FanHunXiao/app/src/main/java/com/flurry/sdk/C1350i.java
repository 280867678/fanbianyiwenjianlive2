package com.flurry.sdk;

import com.flurry.sdk.AbstractC1320h;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* renamed from: com.flurry.sdk.i */
/* loaded from: classes.dex */
public class C1350i extends AbstractC1320h {

    /* renamed from: a */
    public final Deque<AbstractC1320h.C1322a> f3044a = new LinkedList();

    /* renamed from: b */
    public AbstractC1320h.C1322a f3045b;

    public C1350i(String str, AbstractC1320h hVar, boolean z) {
        super(str, hVar, z);
    }

    /* renamed from: a */
    private synchronized void m19348a() {
        if (this.concurrent) {
            while (this.f3044a.size() > 0) {
                AbstractC1320h.C1322a remove = this.f3044a.remove();
                if (!remove.isDone()) {
                    this.f3045b = remove;
                    if (!onActive(remove)) {
                        this.f3045b = null;
                        this.f3044a.addFirst(remove);
                        return;
                    }
                }
            }
        } else if (this.f3045b == null && this.f3044a.size() > 0) {
            AbstractC1320h.C1322a remove2 = this.f3044a.remove();
            if (!remove2.isDone()) {
                this.f3045b = remove2;
                if (!onActive(remove2)) {
                    this.f3045b = null;
                    this.f3044a.addFirst(remove2);
                }
            }
        }
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public void cleanupTask(Runnable runnable) {
        synchronized (this) {
            if (this.f3045b == runnable) {
                this.f3045b = null;
            }
        }
        m19348a();
    }

    public boolean onActive(AbstractC1320h.C1322a aVar) {
        AbstractC1320h hVar = this.target;
        if (hVar == null) {
            return true;
        }
        hVar.runAsync(aVar);
        return true;
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public Future<Void> runAfter(Runnable runnable, long j) {
        AbstractC1320h.C1322a aVar;
        if (runnable instanceof AbstractC1320h.C1322a) {
            aVar = (AbstractC1320h.C1322a) runnable;
        } else {
            aVar = new AbstractC1320h.C1322a(this, this, runnable) { // from class: com.flurry.sdk.i.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, runnable);
                    this.getClass();
                }

                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f3013b.cleanupTask(this);
                }
            };
        }
        AbstractC1320h hVar = this.target;
        if (hVar != null) {
            hVar.runAfter(aVar, j);
        }
        return aVar;
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public Future<Void> runAsync(Runnable runnable) {
        AbstractC1320h.C1322a aVar;
        if (runnable instanceof AbstractC1320h.C1322a) {
            aVar = (AbstractC1320h.C1322a) runnable;
        } else {
            aVar = new AbstractC1320h.C1322a(this, this, runnable) { // from class: com.flurry.sdk.i.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, runnable);
                    this.getClass();
                }

                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f3013b.cleanupTask(this);
                }
            };
        }
        synchronized (this) {
            this.f3044a.add(aVar);
            m19348a();
        }
        return aVar;
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public void runSync(Runnable runnable) throws CancellationException {
        AbstractC1320h.C1322a aVar = new AbstractC1320h.C1322a(this, AbstractC1320h.f3011c);
        synchronized (this) {
            this.f3044a.add(aVar);
            m19348a();
        }
        if (this.syncFlush) {
            for (AbstractC1320h hVar = this.target; hVar != null; hVar = hVar.target) {
                hVar.flush(aVar);
            }
        }
        while (!aVar.isDone()) {
            try {
                aVar.get();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
        if (!wrapRunnable(runnable)) {
            wrapNextRunnable(runnable);
        }
        cleanupTask(aVar);
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public boolean wrapRunnable(Runnable runnable) {
        return false;
    }
}
