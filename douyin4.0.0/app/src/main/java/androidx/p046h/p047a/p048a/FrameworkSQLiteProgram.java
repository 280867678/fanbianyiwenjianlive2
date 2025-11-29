package androidx.p046h.p047a.p048a;

import android.database.sqlite.SQLiteProgram;
import androidx.p046h.p047a.SupportSQLiteProgram;

/* renamed from: androidx.h.a.a.d */
/* loaded from: classes.dex */
class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    /* renamed from: a */
    private final SQLiteProgram f6889a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteProgram(SQLiteProgram sQLiteProgram) {
        this.f6889a = sQLiteProgram;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35874a(int i) {
        this.f6889a.bindNull(i);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35872a(int i, long j) {
        this.f6889a.bindLong(i, j);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35873a(int i, double d) {
        this.f6889a.bindDouble(i, d);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35871a(int i, String str) {
        this.f6889a.bindString(i, str);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: a */
    public void mo35870a(int i, byte[] bArr) {
        this.f6889a.bindBlob(i, bArr);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteProgram
    /* renamed from: d */
    public void mo35869d() {
        this.f6889a.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6889a.close();
    }
}
