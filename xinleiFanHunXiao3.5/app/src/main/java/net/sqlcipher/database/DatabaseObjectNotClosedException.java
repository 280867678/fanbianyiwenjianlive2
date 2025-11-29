package net.sqlcipher.database;

/* loaded from: classes12.dex */
public class DatabaseObjectNotClosedException extends RuntimeException {

    /* renamed from: s */
    private static final String f4535s = "Application did not close the cursor or database object that was opened here";

    public DatabaseObjectNotClosedException() {
        super(f4535s);
    }
}
