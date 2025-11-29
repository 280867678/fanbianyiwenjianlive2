package androidx.p043h.p044a.p045a;

import android.database.sqlite.SQLiteProgram;
import androidx.p043h.p044a.SupportSQLiteProgram;

/* renamed from: androidx.h.a.a.d */
/* loaded from: classes.dex */
class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    /* renamed from: a */
    private final SQLiteProgram f5436a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteProgram(SQLiteProgram sQLiteProgram) {
        this.f5436a = sQLiteProgram;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31877a(int i) {
        this.f5436a.bindNull(i);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31875a(int i, long j) {
        this.f5436a.bindLong(i, j);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31876a(int i, double d) {
        this.f5436a.bindDouble(i, d);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31874a(int i, String str) {
        this.f5436a.bindString(i, str);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo31873a(int i, byte[] bArr) {
        this.f5436a.bindBlob(i, bArr);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteProgram
    /* renamed from: d */
    public void mo31872d() {
        this.f5436a.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5436a.close();
    }
}
