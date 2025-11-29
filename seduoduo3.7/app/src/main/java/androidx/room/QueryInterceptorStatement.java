package androidx.room;

import androidx.annotation.NonNull;
import androidx.room.QueryInterceptorStatement;
import androidx.room.RoomDatabase;
import androidx.sqlite.p009db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class QueryInterceptorStatement implements SupportSQLiteStatement {

    /* renamed from: a */
    public final SupportSQLiteStatement f5624a;

    /* renamed from: b */
    public final RoomDatabase.QueryCallback f5625b;

    /* renamed from: c */
    public final String f5626c;

    /* renamed from: d */
    public final List<Object> f5627d = new ArrayList();

    /* renamed from: e */
    public final Executor f5628e;

    public QueryInterceptorStatement(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull RoomDatabase.QueryCallback queryCallback, String str, @NonNull Executor executor) {
        this.f5624a = supportSQLiteStatement;
        this.f5625b = queryCallback;
        this.f5626c = str;
        this.f5628e = executor;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteStatement
    /* renamed from: G */
    public int mo36727G() {
        this.f5628e.execute(new Runnable() { // from class: a.a.p
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.this.m36885a();
            }
        });
        return this.f5624a.mo36727G();
    }

    /* renamed from: a */
    public /* synthetic */ void m36885a() {
        this.f5625b.m36855a(this.f5626c, this.f5627d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5624a.close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: d */
    public void mo36728d(int i) {
        m36884a(i, this.f5627d.toArray());
        this.f5624a.mo36728d(i);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36731a(int i, long j) {
        m36884a(i, Long.valueOf(j));
        this.f5624a.mo36731a(i, j);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36732a(int i, double d) {
        m36884a(i, Double.valueOf(d));
        this.f5624a.mo36732a(i, d);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36730a(int i, String str) {
        m36884a(i, (Object) str);
        this.f5624a.mo36730a(i, str);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36729a(int i, byte[] bArr) {
        m36884a(i, (Object) bArr);
        this.f5624a.mo36729a(i, bArr);
    }

    /* renamed from: a */
    public final void m36884a(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.f5627d.size()) {
            for (int size = this.f5627d.size(); size <= i2; size++) {
                this.f5627d.add(null);
            }
        }
        this.f5627d.set(i2, obj);
    }
}
