package androidx.sqlite.p004db;

/* renamed from: androidx.sqlite.db.SupportSQLiteQuery */
/* loaded from: classes3.dex */
public interface SupportSQLiteQuery {
    void bindTo(SupportSQLiteProgram supportSQLiteProgram);

    int getArgCount();

    String getSql();
}
