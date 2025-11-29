package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.util.ListenerSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class ListenerSet<T> {

    /* renamed from: a */
    public final Clock f19473a;

    /* renamed from: b */
    public final HandlerWrapper f19474b;

    /* renamed from: c */
    public final IterationFinishedEvent<T> f19475c;

    /* renamed from: d */
    public final CopyOnWriteArraySet<ListenerHolder<T>> f19476d;

    /* renamed from: e */
    public final ArrayDeque<Runnable> f19477e;

    /* renamed from: f */
    public final ArrayDeque<Runnable> f19478f;

    /* renamed from: g */
    public boolean f19479g;

    /* loaded from: classes.dex */
    public interface Event<T> {
        /* renamed from: a */
        void mo25605a(T t);
    }

    /* loaded from: classes.dex */
    public interface IterationFinishedEvent<T> {
        /* renamed from: a */
        void mo25604a(T t, ExoFlags exoFlags);
    }

    public ListenerSet(Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent);
    }

    @CheckResult
    /* renamed from: a */
    public ListenerSet<T> m25613a(Looper looper, IterationFinishedEvent<T> iterationFinishedEvent) {
        return new ListenerSet<>(this.f19476d, looper, this.f19473a, iterationFinishedEvent);
    }

    /* renamed from: b */
    public void m25607b(T t) {
        Iterator<ListenerHolder<T>> it = this.f19476d.iterator();
        while (it.hasNext()) {
            ListenerHolder<T> next = it.next();
            if (next.f19480a.equals(t)) {
                next.m25601b(this.f19475c);
                this.f19476d.remove(next);
            }
        }
    }

    /* renamed from: c */
    public void m25606c(int i, Event<T> event) {
        m25608b(i, event);
        m25615a();
    }

    public ListenerSet(CopyOnWriteArraySet<ListenerHolder<T>> copyOnWriteArraySet, Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent) {
        this.f19473a = clock;
        this.f19476d = copyOnWriteArraySet;
        this.f19475c = iterationFinishedEvent;
        this.f19477e = new ArrayDeque<>();
        this.f19478f = new ArrayDeque<>();
        this.f19474b = clock.mo25417a(looper, new Handler.Callback() { // from class: c.b.a.a.p.f
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ListenerSet.this.m25612a(message);
            }
        });
    }

    /* renamed from: a */
    public void m25611a(T t) {
        if (!this.f19479g) {
            Assertions.m25717a(t);
            this.f19476d.add(new ListenerHolder<>(t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ListenerHolder<T> {

        /* renamed from: a */
        public final T f19480a;

        /* renamed from: b */
        public ExoFlags.Builder f19481b = new ExoFlags.Builder();

        /* renamed from: c */
        public boolean f19482c;

        /* renamed from: d */
        public boolean f19483d;

        public ListenerHolder(T t) {
            this.f19480a = t;
        }

        /* renamed from: a */
        public void m25603a(int i, Event<T> event) {
            if (!this.f19483d) {
                if (i != -1) {
                    this.f19481b.m25637a(i);
                }
                this.f19482c = true;
                event.mo25605a(this.f19480a);
            }
        }

        /* renamed from: b */
        public void m25601b(IterationFinishedEvent<T> iterationFinishedEvent) {
            this.f19483d = true;
            if (this.f19482c) {
                iterationFinishedEvent.mo25604a(this.f19480a, this.f19481b.m25638a());
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ListenerHolder.class != obj.getClass()) {
                return false;
            }
            return this.f19480a.equals(((ListenerHolder) obj).f19480a);
        }

        public int hashCode() {
            return this.f19480a.hashCode();
        }

        /* renamed from: a */
        public void m25602a(IterationFinishedEvent<T> iterationFinishedEvent) {
            if (!this.f19483d && this.f19482c) {
                ExoFlags a = this.f19481b.m25638a();
                this.f19481b = new ExoFlags.Builder();
                this.f19482c = false;
                iterationFinishedEvent.mo25604a(this.f19480a, a);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m25610a(CopyOnWriteArraySet copyOnWriteArraySet, int i, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m25603a(i, event);
        }
    }

    /* renamed from: b */
    public void m25608b(final int i, final Event<T> event) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f19476d);
        this.f19478f.add(new Runnable() { // from class: c.b.a.a.p.a
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.m25610a(copyOnWriteArraySet, i, event);
            }
        });
    }

    /* renamed from: a */
    public void m25615a() {
        if (!this.f19478f.isEmpty()) {
            if (!this.f19474b.mo25403b(0)) {
                this.f19474b.mo25413a(0).mo25399a();
            }
            boolean z = !this.f19477e.isEmpty();
            this.f19477e.addAll(this.f19478f);
            this.f19478f.clear();
            if (!z) {
                while (!this.f19477e.isEmpty()) {
                    this.f19477e.peekFirst().run();
                    this.f19477e.removeFirst();
                }
            }
        }
    }

    /* renamed from: b */
    public void m25609b() {
        Iterator<ListenerHolder<T>> it = this.f19476d.iterator();
        while (it.hasNext()) {
            it.next().m25601b(this.f19475c);
        }
        this.f19476d.clear();
        this.f19479g = true;
    }

    /* renamed from: a */
    public void m25614a(int i, Event<T> event) {
        this.f19474b.mo25410a(1, i, 0, event).mo25399a();
    }

    /* renamed from: a */
    public final boolean m25612a(Message message) {
        int i = message.what;
        if (i == 0) {
            Iterator<ListenerHolder<T>> it = this.f19476d.iterator();
            while (it.hasNext()) {
                it.next().m25602a(this.f19475c);
                if (this.f19474b.mo25403b(0)) {
                    break;
                }
            }
        } else if (i == 1) {
            m25606c(message.arg1, (Event) message.obj);
            m25609b();
        }
        return true;
    }
}
