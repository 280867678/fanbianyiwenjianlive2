package androidx.sqlite.p009db.framework;

import android.database.sqlite.SQLiteStatement;
import androidx.sqlite.p009db.SupportSQLiteStatement;

/* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteStatement */
/* loaded from: classes.dex */
public class FrameworkSQLiteStatement extends FrameworkSQLiteProgram implements SupportSQLiteStatement {

    /* renamed from: b */
    public final SQLiteStatement f5831b;

    public FrameworkSQLiteStatement(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f5831b = sQLiteStatement;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteStatement
    /* renamed from: G */
    public int mo36727G() {
        return this.f5831b.executeUpdateDelete();
    }
}
