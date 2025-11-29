package androidx.p043h.p044a.p045a;

import android.database.sqlite.SQLiteStatement;
import androidx.p043h.p044a.SupportSQLiteStatement;

/* renamed from: androidx.h.a.a.e */
/* loaded from: classes.dex */
class FrameworkSQLiteStatement extends FrameworkSQLiteProgram implements SupportSQLiteStatement {

    /* renamed from: a */
    private final SQLiteStatement f5437a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteStatement(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f5437a = sQLiteStatement;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteStatement
    /* renamed from: a */
    public void mo33548a() {
        this.f5437a.execute();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteStatement
    /* renamed from: b */
    public int mo33547b() {
        return this.f5437a.executeUpdateDelete();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteStatement
    /* renamed from: c */
    public long mo33546c() {
        return this.f5437a.executeInsert();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteStatement
    /* renamed from: e */
    public long mo33545e() {
        return this.f5437a.simpleQueryForLong();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteStatement
    /* renamed from: f */
    public String mo33544f() {
        return this.f5437a.simpleQueryForString();
    }
}
