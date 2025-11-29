package b.k.a.i;

import android.database.sqlite.SQLiteProgram;
import b.k.a.e;

/* compiled from: FrameworkSQLiteProgram.java */
/* loaded from: classes.dex */
class d implements e {
    private final SQLiteProgram o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(SQLiteProgram sQLiteProgram) {
        this.o0 = sQLiteProgram;
    }

    @Override // b.k.a.e
    public void a(int i, long j) {
        this.o0.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o0.close();
    }

    @Override // b.k.a.e
    public void d(int i) {
        this.o0.bindNull(i);
    }

    @Override // b.k.a.e
    public void x() {
        this.o0.clearBindings();
    }

    @Override // b.k.a.e
    public void a(int i, double d2) {
        this.o0.bindDouble(i, d2);
    }

    @Override // b.k.a.e
    public void a(int i, String str) {
        this.o0.bindString(i, str);
    }

    @Override // b.k.a.e
    public void a(int i, byte[] bArr) {
        this.o0.bindBlob(i, bArr);
    }
}
