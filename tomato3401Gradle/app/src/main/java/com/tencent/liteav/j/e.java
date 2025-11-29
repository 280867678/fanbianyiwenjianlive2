package com.tencent.liteav.j;

import com.tencent.liteav.c.g;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: TimeProvider.java */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static e f1229a;

    /* renamed from: b  reason: collision with root package name */
    private AtomicLong f1230b = new AtomicLong(0);
    private AtomicLong c = new AtomicLong(0);
    private AtomicLong d = new AtomicLong(0);
    private AtomicLong e = new AtomicLong(0);
    private AtomicLong f = new AtomicLong(0);
    private AtomicLong g = new AtomicLong(0);

    public static e a() {
        if (f1229a == null) {
            f1229a = new e();
        }
        return f1229a;
    }

    private e() {
    }

    public static long a(com.tencent.liteav.d.e eVar) {
        if (g.a().b()) {
            return eVar.u();
        }
        return eVar.t();
    }

    public void a(long j) {
        this.f1230b.set(j);
    }

    public void b(long j) {
        this.c.set(j);
    }

    public void c(long j) {
        this.d.set(j);
    }

    public void d(long j) {
        this.e.set(j);
    }

    public void e(long j) {
        this.f.set(j);
    }

    public void f(long j) {
        this.g.set(j);
    }

    public void b() {
        this.f1230b.set(0L);
        this.c.set(0L);
        this.d.set(0L);
        this.e.set(0L);
        this.f.set(0L);
        this.g.set(0L);
    }
}
