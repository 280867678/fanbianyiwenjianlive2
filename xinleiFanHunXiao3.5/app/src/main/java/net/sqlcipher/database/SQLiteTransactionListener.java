package net.sqlcipher.database;

/* loaded from: classes12.dex */
public interface SQLiteTransactionListener {
    void onBegin();

    void onCommit();

    void onRollback();
}
