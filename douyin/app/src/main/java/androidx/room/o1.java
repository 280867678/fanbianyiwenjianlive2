package androidx.room;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import b.k.a.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: QueryInterceptorStatement.java */
/* loaded from: classes.dex */
final class o1 implements h {
    private final h o0;
    private final RoomDatabase.e p0;
    private final String q0;
    private final List<Object> r0 = new ArrayList();
    private final Executor s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o1(@NonNull h hVar, @NonNull RoomDatabase.e eVar, String str, @NonNull Executor executor) {
        this.o0 = hVar;
        this.p0 = eVar;
        this.q0 = str;
        this.s0 = executor;
    }

    public /* synthetic */ void a() {
        this.p0.a(this.q0, this.r0);
    }

    @Override // b.k.a.h
    public void b() {
        this.s0.execute(new Runnable() { // from class: androidx.room.n0
            @Override // java.lang.Runnable
            public final void run() {
                o1.this.a();
            }
        });
        this.o0.b();
    }

    public /* synthetic */ void c() {
        this.p0.a(this.q0, this.r0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    public /* synthetic */ void d() {
        this.p0.a(this.q0, this.r0);
    }

    public /* synthetic */ void e() {
        this.p0.a(this.q0, this.r0);
    }

    public /* synthetic */ void f() {
        this.p0.a(this.q0, this.r0);
    }

    @Override // b.k.a.h
    public long u() {
        this.s0.execute(new Runnable() { // from class: androidx.room.l0
            @Override // java.lang.Runnable
            public final void run() {
                o1.this.e();
            }
        });
        return this.o0.u();
    }

    @Override // b.k.a.h
    public int v() {
        this.s0.execute(new Runnable() { // from class: androidx.room.k0
            @Override // java.lang.Runnable
            public final void run() {
                o1.this.d();
            }
        });
        return this.o0.v();
    }

    @Override // b.k.a.h
    public String w() {
        this.s0.execute(new Runnable() { // from class: androidx.room.m0
            @Override // java.lang.Runnable
            public final void run() {
                o1.this.f();
            }
        });
        return this.o0.w();
    }

    @Override // b.k.a.e
    public void x() {
        this.r0.clear();
        this.o0.x();
    }

    @Override // b.k.a.h
    public long y() {
        this.s0.execute(new Runnable() { // from class: androidx.room.j0
            @Override // java.lang.Runnable
            public final void run() {
                o1.this.c();
            }
        });
        return this.o0.y();
    }

    @Override // b.k.a.e
    public void a(int i, long j) {
        a(i, Long.valueOf(j));
        this.o0.a(i, j);
    }

    @Override // b.k.a.e
    public void d(int i) {
        a(i, this.r0.toArray());
        this.o0.d(i);
    }

    @Override // b.k.a.e
    public void a(int i, double d2) {
        a(i, Double.valueOf(d2));
        this.o0.a(i, d2);
    }

    @Override // b.k.a.e
    public void a(int i, String str) {
        a(i, (Object) str);
        this.o0.a(i, str);
    }

    @Override // b.k.a.e
    public void a(int i, byte[] bArr) {
        a(i, (Object) bArr);
        this.o0.a(i, bArr);
    }

    private void a(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.r0.size()) {
            for (int size = this.r0.size(); size <= i2; size++) {
                this.r0.add(null);
            }
        }
        this.r0.set(i2, obj);
    }
}
