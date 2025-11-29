package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class ListenerCallQueue<L> {

    /* renamed from: a */
    public static final Logger f26593a = Logger.getLogger(ListenerCallQueue.class.getName());

    /* renamed from: b */
    public final List<PerListenerQueue<L>> f26594b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface Event<L> {
        /* renamed from: a */
        void mo16736a(L l);
    }

    /* renamed from: b */
    public void m16787b() {
        for (int i = 0; i < this.f26594b.size(); i++) {
            this.f26594b.get(i).m16786a();
        }
    }

    /* renamed from: a */
    public void m16789a(Event<L> event) {
        m16788a(event, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class PerListenerQueue<L> implements Runnable {

        /* renamed from: a */
        public final L f26595a;

        /* renamed from: b */
        public final Executor f26596b;

        /* renamed from: c */
        public final Queue<Event<L>> f26597c;

        /* renamed from: d */
        public final Queue<Object> f26598d;

        /* renamed from: e */
        public boolean f26599e;

        /* renamed from: a */
        public synchronized void m16785a(Event<L> event, Object obj) {
            this.f26597c.add(event);
            this.f26598d.add(obj);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004d -> B:16:0x004e). Please submit an issue!!! */
        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            Event<L> poll;
            Object poll2;
            while (true) {
                boolean z = true;
                try {
                    synchronized (this) {
                        try {
                            Preconditions.m19019b(this.f26599e);
                            poll = this.f26597c.poll();
                            poll2 = this.f26598d.poll();
                            if (poll == null) {
                                this.f26599e = false;
                                try {
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    try {
                        poll.mo16736a(this.f26595a);
                    } catch (RuntimeException e) {
                        Logger logger = ListenerCallQueue.f26593a;
                        Level level = Level.SEVERE;
                        logger.log(level, "Exception while executing callback: " + this.f26595a + " " + poll2, (Throwable) e);
                    }
                } catch (Throwable th4) {
                    if (z) {
                        synchronized (this) {
                            this.f26599e = false;
                        }
                    }
                    throw th4;
                }
            }
        }

        /* renamed from: a */
        public void m16786a() {
            boolean z;
            synchronized (this) {
                z = true;
                if (!this.f26599e) {
                    this.f26599e = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                try {
                    this.f26596b.execute(this);
                } catch (RuntimeException e) {
                    synchronized (this) {
                        this.f26599e = false;
                        Logger logger = ListenerCallQueue.f26593a;
                        Level level = Level.SEVERE;
                        logger.log(level, "Exception while running callbacks for " + this.f26595a + " on " + this.f26596b, (Throwable) e);
                        throw e;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m16788a(Event<L> event, Object obj) {
        Preconditions.m19034a(event, "event");
        Preconditions.m19034a(obj, "label");
        synchronized (this.f26594b) {
            for (PerListenerQueue<L> perListenerQueue : this.f26594b) {
                perListenerQueue.m16785a(event, obj);
            }
        }
    }
}
