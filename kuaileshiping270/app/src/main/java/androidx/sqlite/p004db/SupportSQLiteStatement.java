package androidx.sqlite.p004db;

/* renamed from: androidx.sqlite.db.SupportSQLiteStatement */
/* loaded from: classes3.dex */
public interface SupportSQLiteStatement extends SupportSQLiteProgram {
    void execute();

    long executeInsert();

    int executeUpdateDelete();

    long simpleQueryForLong();

    String simpleQueryForString();
}
