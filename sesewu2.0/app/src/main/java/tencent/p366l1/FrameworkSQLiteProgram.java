package tencent.p366l1;

import android.database.sqlite.SQLiteProgram;
import tencent.p335k1.SupportSQLiteProgram;

/* renamed from: tencent.l1.d */
/* loaded from: classes.dex */
public class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    /* renamed from: a */
    public final SQLiteProgram f13046a;

    public FrameworkSQLiteProgram(SQLiteProgram sQLiteProgram) {
        this.f13046a = sQLiteProgram;
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: O */
    public void mo7261O(int i, long j) {
        this.f13046a.bindLong(i, j);
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: X */
    public void mo7260X(int i, byte[] bArr) {
        this.f13046a.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13046a.close();
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: o */
    public void mo7259o(int i, String str) {
        this.f13046a.bindString(i, str);
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: t */
    public void mo7258t(int i) {
        this.f13046a.bindNull(i);
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: v */
    public void mo7257v(int i, double d) {
        this.f13046a.bindDouble(i, d);
    }
}
