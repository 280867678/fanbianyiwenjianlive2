package androidx.sqlite.p009db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.p009db.SupportSQLiteProgram;

/* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteProgram */
/* loaded from: classes.dex */
public class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    /* renamed from: a */
    public final SQLiteProgram f5830a;

    public FrameworkSQLiteProgram(SQLiteProgram sQLiteProgram) {
        this.f5830a = sQLiteProgram;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36731a(int i, long j) {
        this.f5830a.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5830a.close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: d */
    public void mo36728d(int i) {
        this.f5830a.bindNull(i);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36732a(int i, double d) {
        this.f5830a.bindDouble(i, d);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36730a(int i, String str) {
        this.f5830a.bindString(i, str);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36729a(int i, byte[] bArr) {
        this.f5830a.bindBlob(i, bArr);
    }
}
