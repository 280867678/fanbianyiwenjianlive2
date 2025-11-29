package org.apache.http.pool;

import java.util.concurrent.TimeUnit;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public abstract class PoolEntry<T, C> {

    /* renamed from: a */
    public final String f44150a;

    /* renamed from: b */
    public final T f44151b;

    /* renamed from: c */
    public final C f44152c;

    /* renamed from: d */
    public final long f44153d;

    /* renamed from: e */
    public final long f44154e;

    /* renamed from: f */
    public long f44155f;

    /* renamed from: g */
    public long f44156g;

    /* renamed from: h */
    public volatile Object f44157h;

    public PoolEntry(String str, T t, C c, long j, TimeUnit timeUnit) {
        Args.m475a(t, "Route");
        Args.m475a(c, "Connection");
        Args.m475a(timeUnit, "Time unit");
        this.f44150a = str;
        this.f44151b = t;
        this.f44152c = c;
        this.f44153d = System.currentTimeMillis();
        long j2 = this.f44153d;
        this.f44155f = j2;
        if (j > 0) {
            long millis = j2 + timeUnit.toMillis(j);
            this.f44154e = millis <= 0 ? Long.MAX_VALUE : millis;
        } else {
            this.f44154e = Long.MAX_VALUE;
        }
        this.f44156g = this.f44154e;
    }

    /* renamed from: a */
    public abstract void mo574a();

    /* renamed from: a */
    public void m571a(Object obj) {
        this.f44157h = obj;
    }

    /* renamed from: b */
    public C m570b() {
        return this.f44152c;
    }

    /* renamed from: c */
    public synchronized long m569c() {
        return this.f44156g;
    }

    /* renamed from: d */
    public String m568d() {
        return this.f44150a;
    }

    /* renamed from: e */
    public T m567e() {
        return this.f44151b;
    }

    /* renamed from: f */
    public Object m566f() {
        return this.f44157h;
    }

    /* renamed from: g */
    public synchronized long m565g() {
        return this.f44155f;
    }

    /* renamed from: h */
    public abstract boolean mo564h();

    public String toString() {
        return "[id:" + this.f44150a + "][route:" + this.f44151b + "][state:" + this.f44157h + "]";
    }

    /* renamed from: a */
    public synchronized void m572a(long j, TimeUnit timeUnit) {
        Args.m475a(timeUnit, "Time unit");
        this.f44155f = System.currentTimeMillis();
        this.f44156g = Math.min(j > 0 ? this.f44155f + timeUnit.toMillis(j) : Long.MAX_VALUE, this.f44154e);
    }

    /* renamed from: a */
    public synchronized boolean mo573a(long j) {
        return j >= this.f44156g;
    }

    public PoolEntry(String str, T t, C c) {
        this(str, t, c, 0L, TimeUnit.MILLISECONDS);
    }
}
