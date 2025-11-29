package androidx.room;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.room.RoomDatabase;
import b.k.a.c;
import b.k.a.f;
import b.k.a.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: QueryInterceptorDatabase.java */
/* loaded from: classes.dex */
final class k1 implements c {
    private final c o0;
    private final RoomDatabase.e p0;
    private final Executor q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k1(@NonNull c cVar, @NonNull RoomDatabase.e eVar, @NonNull Executor executor) {
        this.o0 = cVar;
        this.p0 = eVar;
        this.q0 = executor;
    }

    @Override // b.k.a.c
    public void C() {
        this.q0.execute(new Runnable() { // from class: androidx.room.e0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.a();
            }
        });
        this.o0.C();
    }

    @Override // b.k.a.c
    @NonNull
    public List<Pair<String, String>> D() {
        return this.o0.D();
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public void E() {
        this.o0.E();
    }

    @Override // b.k.a.c
    public boolean F() {
        return this.o0.F();
    }

    @Override // b.k.a.c
    public long G() {
        return this.o0.G();
    }

    @Override // b.k.a.c
    public boolean H() {
        return this.o0.H();
    }

    @Override // b.k.a.c
    public void I() {
        this.q0.execute(new Runnable() { // from class: androidx.room.f0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.f();
            }
        });
        this.o0.I();
    }

    @Override // b.k.a.c
    public long J() {
        return this.o0.J();
    }

    @Override // b.k.a.c
    public void K() {
        this.q0.execute(new Runnable() { // from class: androidx.room.d0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.b();
            }
        });
        this.o0.K();
    }

    @Override // b.k.a.c
    public boolean L() {
        return this.o0.L();
    }

    @Override // b.k.a.c
    public boolean M() {
        return this.o0.M();
    }

    @Override // b.k.a.c
    public void N() {
        this.q0.execute(new Runnable() { // from class: androidx.room.c0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.e();
            }
        });
        this.o0.N();
    }

    @Override // b.k.a.c
    public boolean O() {
        return this.o0.O();
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public boolean P() {
        return this.o0.P();
    }

    public /* synthetic */ void a() {
        this.p0.a("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    public /* synthetic */ void b() {
        this.p0.a("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    @Override // b.k.a.c
    @NonNull
    public h c(@NonNull String str) {
        return new o1(this.o0.c(str), this.p0, str, this.q0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    public /* synthetic */ void d() {
        this.p0.a("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    public /* synthetic */ void e() {
        this.p0.a("END TRANSACTION", Collections.emptyList());
    }

    public /* synthetic */ void f() {
        this.p0.a("TRANSACTION SUCCESSFUL", Collections.emptyList());
    }

    @Override // b.k.a.c
    public void g(int i) {
        this.o0.g(i);
    }

    @Override // b.k.a.c
    public int getVersion() {
        return this.o0.getVersion();
    }

    @Override // b.k.a.c
    public boolean isOpen() {
        return this.o0.isOpen();
    }

    @Override // b.k.a.c
    public boolean isReadOnly() {
        return this.o0.isReadOnly();
    }

    @Override // b.k.a.c
    public boolean j(long j) {
        return this.o0.j(j);
    }

    @Override // b.k.a.c
    public long k(long j) {
        return this.o0.k(j);
    }

    @Override // b.k.a.c
    public void l(long j) {
        this.o0.l(j);
    }

    @Override // b.k.a.c
    @NonNull
    public String t() {
        return this.o0.t();
    }

    public /* synthetic */ void c() {
        this.p0.a("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    @Override // b.k.a.c
    public void a(@NonNull SQLiteTransactionListener sQLiteTransactionListener) {
        this.q0.execute(new Runnable() { // from class: androidx.room.i0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.c();
            }
        });
        this.o0.a(sQLiteTransactionListener);
    }

    @Override // b.k.a.c
    public void b(@NonNull SQLiteTransactionListener sQLiteTransactionListener) {
        this.q0.execute(new Runnable() { // from class: androidx.room.h0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.d();
            }
        });
        this.o0.b(sQLiteTransactionListener);
    }

    @Override // b.k.a.c
    @NonNull
    public Cursor d(@NonNull final String str) {
        this.q0.execute(new Runnable() { // from class: androidx.room.y
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.e(str);
            }
        });
        return this.o0.d(str);
    }

    @Override // b.k.a.c
    public void e(int i) {
        this.o0.e(i);
    }

    @Override // b.k.a.c
    public boolean f(int i) {
        return this.o0.f(i);
    }

    public /* synthetic */ void e(String str) {
        this.p0.a(str, Collections.emptyList());
    }

    @Override // b.k.a.c
    @NonNull
    public Cursor a(@NonNull final String str, @NonNull Object[] objArr) {
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(objArr));
        this.q0.execute(new Runnable() { // from class: androidx.room.g0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.b(str, arrayList);
            }
        });
        return this.o0.a(str, objArr);
    }

    public /* synthetic */ void b(String str, List list) {
        this.p0.a(str, list);
    }

    public /* synthetic */ void b(f fVar, n1 n1Var) {
        this.p0.a(fVar.c(), n1Var.a());
    }

    @Override // b.k.a.c
    @NonNull
    public Cursor a(@NonNull final f fVar) {
        final n1 n1Var = new n1();
        fVar.a(n1Var);
        this.q0.execute(new Runnable() { // from class: androidx.room.a0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.a(fVar, n1Var);
            }
        });
        return this.o0.a(fVar);
    }

    @Override // b.k.a.c
    public void b(@NonNull final String str) throws SQLException {
        this.q0.execute(new Runnable() { // from class: androidx.room.z
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.a(str);
            }
        });
        this.o0.b(str);
    }

    @Override // b.k.a.c
    public void b(@NonNull final String str, @NonNull Object[] objArr) throws SQLException {
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(objArr));
        this.q0.execute(new Runnable() { // from class: androidx.room.b0
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.a(str, arrayList);
            }
        });
        this.o0.b(str, arrayList.toArray());
    }

    public /* synthetic */ void a(f fVar, n1 n1Var) {
        this.p0.a(fVar.c(), n1Var.a());
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public void b(boolean z) {
        this.o0.b(z);
    }

    @Override // b.k.a.c
    @NonNull
    public Cursor a(@NonNull final f fVar, @NonNull CancellationSignal cancellationSignal) {
        final n1 n1Var = new n1();
        fVar.a(n1Var);
        this.q0.execute(new Runnable() { // from class: androidx.room.x
            @Override // java.lang.Runnable
            public final void run() {
                k1.this.b(fVar, n1Var);
            }
        });
        return this.o0.a(fVar);
    }

    @Override // b.k.a.c
    public long a(@NonNull String str, int i, @NonNull ContentValues contentValues) throws SQLException {
        return this.o0.a(str, i, contentValues);
    }

    @Override // b.k.a.c
    public int a(@NonNull String str, @NonNull String str2, @NonNull Object[] objArr) {
        return this.o0.a(str, str2, objArr);
    }

    @Override // b.k.a.c
    public int a(@NonNull String str, int i, @NonNull ContentValues contentValues, @NonNull String str2, @NonNull Object[] objArr) {
        return this.o0.a(str, i, contentValues, str2, objArr);
    }

    public /* synthetic */ void a(String str) {
        this.p0.a(str, new ArrayList(0));
    }

    public /* synthetic */ void a(String str, List list) {
        this.p0.a(str, list);
    }

    @Override // b.k.a.c
    public void a(@NonNull Locale locale) {
        this.o0.a(locale);
    }
}
