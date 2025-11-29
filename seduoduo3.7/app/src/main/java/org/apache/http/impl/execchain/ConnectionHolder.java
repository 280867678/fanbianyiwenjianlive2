package org.apache.http.impl.execchain;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.logging.Log;
import org.apache.http.HttpClientConnection;
import org.apache.http.concurrent.Cancellable;
import org.apache.http.conn.ConnectionReleaseTrigger;
import org.apache.http.conn.HttpClientConnectionManager;

/* loaded from: classes3.dex */
public class ConnectionHolder implements ConnectionReleaseTrigger, Cancellable, Closeable {

    /* renamed from: a */
    public final Log f43911a;

    /* renamed from: b */
    public final HttpClientConnectionManager f43912b;

    /* renamed from: c */
    public final HttpClientConnection f43913c;

    /* renamed from: d */
    public final AtomicBoolean f43914d = new AtomicBoolean(false);

    /* renamed from: e */
    public volatile boolean f43915e;

    /* renamed from: f */
    public volatile Object f43916f;

    /* renamed from: g */
    public volatile long f43917g;

    /* renamed from: h */
    public volatile TimeUnit f43918h;

    public ConnectionHolder(Log log, HttpClientConnectionManager httpClientConnectionManager, HttpClientConnection httpClientConnection) {
        this.f43911a = log;
        this.f43912b = httpClientConnectionManager;
        this.f43913c = httpClientConnection;
    }

    /* renamed from: a */
    public void m833a(Object obj) {
        this.f43916f = obj;
    }

    /* renamed from: b */
    public void m830b(long j, TimeUnit timeUnit) {
        synchronized (this.f43913c) {
            this.f43917g = j;
            this.f43918h = timeUnit;
        }
    }

    /* renamed from: c */
    public boolean m829c() {
        return this.f43914d.get();
    }

    @Override // org.apache.http.concurrent.Cancellable
    public boolean cancel() {
        boolean z = this.f43914d.get();
        this.f43911a.mo2143a("Cancelling request execution");
        mo834a();
        return !z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m832a(false);
    }

    /* renamed from: d */
    public boolean m828d() {
        return this.f43915e;
    }

    /* renamed from: e */
    public void m827e() {
        this.f43915e = false;
    }

    /* renamed from: y */
    public void m826y() {
        this.f43915e = true;
    }

    /* renamed from: a */
    public final void m832a(boolean z) {
        if (this.f43914d.compareAndSet(false, true)) {
            synchronized (this.f43913c) {
                if (z) {
                    this.f43912b.mo1006a(this.f43913c, this.f43916f, this.f43917g, this.f43918h);
                } else {
                    try {
                        this.f43913c.close();
                        this.f43911a.mo2143a("Connection discarded");
                        this.f43912b.mo1006a(this.f43913c, (Object) null, 0L, TimeUnit.MILLISECONDS);
                    } catch (IOException e) {
                        if (this.f43911a.mo2133c()) {
                            this.f43911a.mo2135b(e.getMessage(), e);
                        }
                        this.f43912b.mo1006a(this.f43913c, (Object) null, 0L, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: b */
    public void mo831b() {
        m832a(this.f43915e);
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: a */
    public void mo834a() {
        if (this.f43914d.compareAndSet(false, true)) {
            synchronized (this.f43913c) {
                try {
                    this.f43913c.shutdown();
                    this.f43911a.mo2143a("Connection discarded");
                    this.f43912b.mo1006a(this.f43913c, (Object) null, 0L, TimeUnit.MILLISECONDS);
                } catch (IOException e) {
                    if (this.f43911a.mo2133c()) {
                        this.f43911a.mo2135b(e.getMessage(), e);
                    }
                    this.f43912b.mo1006a(this.f43913c, (Object) null, 0L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }
}
