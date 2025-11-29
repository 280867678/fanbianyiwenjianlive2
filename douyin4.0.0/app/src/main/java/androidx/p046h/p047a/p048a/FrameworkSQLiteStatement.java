package androidx.p046h.p047a.p048a;

import android.database.sqlite.SQLiteStatement;
import androidx.p046h.p047a.SupportSQLiteStatement;

/* renamed from: androidx.h.a.a.e */
/* loaded from: classes.dex */
class FrameworkSQLiteStatement extends FrameworkSQLiteProgram implements SupportSQLiteStatement {

    /* renamed from: a */
    private final SQLiteStatement f6890a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteStatement(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f6890a = sQLiteStatement;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteStatement
    /* renamed from: a */
    public void mo37229a() {
        this.f6890a.execute();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteStatement
    /* renamed from: b */
    public int mo37228b() {
        return this.f6890a.executeUpdateDelete();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteStatement
    /* renamed from: c */
    public long mo37227c() {
        return this.f6890a.executeInsert();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteStatement
    /* renamed from: e */
    public long mo37226e() {
        return this.f6890a.simpleQueryForLong();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteStatement
    /* renamed from: f */
    public String mo37225f() {
        return this.f6890a.simpleQueryForString();
    }
}
