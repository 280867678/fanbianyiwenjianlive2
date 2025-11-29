package androidx.room;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.room.QueryInterceptorDatabase;
import androidx.room.RoomDatabase;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class QueryInterceptorDatabase implements SupportSQLiteDatabase {

    /* renamed from: a */
    public final SupportSQLiteDatabase f5614a;

    /* renamed from: b */
    public final RoomDatabase.QueryCallback f5615b;

    /* renamed from: c */
    public final Executor f5616c;

    public QueryInterceptorDatabase(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, @NonNull RoomDatabase.QueryCallback queryCallback, @NonNull Executor executor) {
        this.f5614a = supportSQLiteDatabase;
        this.f5615b = queryCallback;
        this.f5616c = executor;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    /* renamed from: F */
    public String mo36751F() {
        return this.f5614a.mo36751F();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: I */
    public void mo36750I() {
        this.f5616c.execute(new Runnable() { // from class: a.a.n
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36895a();
            }
        });
        this.f5614a.mo36750I();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    /* renamed from: J */
    public List<Pair<String, String>> mo36749J() {
        return this.f5614a.mo36749J();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: K */
    public void mo36748K() {
        this.f5616c.execute(new Runnable() { // from class: a.a.o
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36888d();
            }
        });
        this.f5614a.mo36748K();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: L */
    public void mo36747L() {
        this.f5616c.execute(new Runnable() { // from class: a.a.m
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36892b();
            }
        });
        this.f5614a.mo36747L();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: M */
    public void mo36746M() {
        this.f5616c.execute(new Runnable() { // from class: a.a.l
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36889c();
            }
        });
        this.f5614a.mo36746M();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: N */
    public boolean mo36745N() {
        return this.f5614a.mo36745N();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: O */
    public boolean mo36744O() {
        return this.f5614a.mo36744O();
    }

    /* renamed from: a */
    public /* synthetic */ void m36895a() {
        this.f5615b.m36855a("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    /* renamed from: b */
    public /* synthetic */ void m36892b() {
        this.f5615b.m36855a("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    /* renamed from: c */
    public /* synthetic */ void m36889c() {
        this.f5615b.m36855a("END TRANSACTION", Collections.emptyList());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5614a.close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    /* renamed from: d */
    public SupportSQLiteStatement mo36739d(@NonNull String str) {
        return new QueryInterceptorStatement(this.f5614a.mo36739d(str), this.f5615b, str, this.f5616c);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    public boolean isOpen() {
        return this.f5614a.isOpen();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    public Cursor query(@NonNull final String str) {
        this.f5616c.execute(new Runnable() { // from class: a.a.i
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36890b(str);
            }
        });
        return this.f5614a.query(str);
    }

    /* renamed from: d */
    public /* synthetic */ void m36888d() {
        this.f5615b.m36855a("TRANSACTION SUCCESSFUL", Collections.emptyList());
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    /* renamed from: a */
    public Cursor mo36742a(@NonNull final SupportSQLiteQuery supportSQLiteQuery) {
        final QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        supportSQLiteQuery.mo36752a(queryInterceptorProgram);
        this.f5616c.execute(new Runnable() { // from class: a.a.k
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36894a(supportSQLiteQuery, queryInterceptorProgram);
            }
        });
        return this.f5614a.mo36742a(supportSQLiteQuery);
    }

    /* renamed from: b */
    public /* synthetic */ void m36890b(String str) {
        this.f5615b.m36855a(str, Collections.emptyList());
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo36740c(@NonNull final String str) throws SQLException {
        this.f5616c.execute(new Runnable() { // from class: a.a.j
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36893a(str);
            }
        });
        this.f5614a.mo36740c(str);
    }

    /* renamed from: b */
    public /* synthetic */ void m36891b(SupportSQLiteQuery supportSQLiteQuery, QueryInterceptorProgram queryInterceptorProgram) {
        this.f5615b.m36855a(supportSQLiteQuery.mo36753a(), queryInterceptorProgram.m36887a());
    }

    /* renamed from: a */
    public /* synthetic */ void m36894a(SupportSQLiteQuery supportSQLiteQuery, QueryInterceptorProgram queryInterceptorProgram) {
        this.f5615b.m36855a(supportSQLiteQuery.mo36753a(), queryInterceptorProgram.m36887a());
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    @NonNull
    /* renamed from: a */
    public Cursor mo36741a(@NonNull final SupportSQLiteQuery supportSQLiteQuery, @NonNull CancellationSignal cancellationSignal) {
        final QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        supportSQLiteQuery.mo36752a(queryInterceptorProgram);
        this.f5616c.execute(new Runnable() { // from class: a.a.h
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.this.m36891b(supportSQLiteQuery, queryInterceptorProgram);
            }
        });
        return this.f5614a.mo36742a(supportSQLiteQuery);
    }

    /* renamed from: a */
    public /* synthetic */ void m36893a(String str) {
        this.f5615b.m36855a(str, new ArrayList(0));
    }
}
