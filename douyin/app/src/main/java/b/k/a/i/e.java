package b.k.a.i;

import android.database.sqlite.SQLiteStatement;
import b.k.a.h;

/* compiled from: FrameworkSQLiteStatement.java */
/* loaded from: classes.dex */
class e extends d implements h {
    private final SQLiteStatement p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.p0 = sQLiteStatement;
    }

    @Override // b.k.a.h
    public void b() {
        this.p0.execute();
    }

    @Override // b.k.a.h
    public long u() {
        return this.p0.simpleQueryForLong();
    }

    @Override // b.k.a.h
    public int v() {
        return this.p0.executeUpdateDelete();
    }

    @Override // b.k.a.h
    public String w() {
        return this.p0.simpleQueryForString();
    }

    @Override // b.k.a.h
    public long y() {
        return this.p0.executeInsert();
    }
}
