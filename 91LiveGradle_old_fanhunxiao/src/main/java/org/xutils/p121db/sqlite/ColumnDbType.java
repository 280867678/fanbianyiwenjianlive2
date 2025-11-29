package org.xutils.p121db.sqlite;

/* renamed from: org.xutils.db.sqlite.ColumnDbType */
public enum ColumnDbType {
    INTEGER("INTEGER"),
    REAL("REAL"),
    TEXT("TEXT"),
    BLOB("BLOB");
    
    private String value;

    private ColumnDbType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }
}
