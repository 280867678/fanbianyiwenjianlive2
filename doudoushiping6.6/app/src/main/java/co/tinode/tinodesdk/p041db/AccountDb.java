package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;

/* renamed from: co.tinode.tinodesdk.db.AccountDb */
/* loaded from: classes2.dex */
public class AccountDb implements BaseColumns {
    private static final String COLUMN_NAME_ACTIVE = "last_active";
    private static final String COLUMN_NAME_DEVICE_ID = "device_id";
    private static final String COLUMN_NAME_UID = "uid";
    static final String CREATE_INDEX_1 = "CREATE UNIQUE INDEX accounts_uid ON accounts (uid)";
    static final String CREATE_INDEX_2 = "CREATE INDEX accounts_active ON accounts (last_active)";
    static final String CREATE_TABLE = "CREATE TABLE accounts (_id INTEGER PRIMARY KEY,uid TEXT,last_active INTEGER,device_id TEXT)";
    static final String DROP_INDEX_1 = "DROP INDEX IF EXISTS accounts_uid";
    static final String DROP_INDEX_2 = "DROP INDEX IF EXISTS accounts_active";
    static final String DROP_TABLE = "DROP TABLE IF EXISTS accounts";
    private static final String INDEX_ACTIVE = "accounts_active";
    private static final String INDEX_UID = "accounts_uid";
    static final String TABLE_NAME = "accounts";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StoredAccount addOrActivateAccount(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.beginTransaction();
        try {
            deactivateAll(sQLiteDatabase);
            StoredAccount storedAccount = new StoredAccount();
            storedAccount.uid = str;
            storedAccount.f3950id = Long.valueOf(getByUid(sQLiteDatabase, str));
            if (storedAccount.f3950id.longValue() >= 0) {
                sQLiteDatabase.execSQL("UPDATE accounts SET last_active=1 WHERE _id=" + storedAccount.f3950id);
            } else {
                ContentValues contentValues = new ContentValues();
                contentValues.put("uid", str);
                contentValues.put(COLUMN_NAME_ACTIVE, (Integer) 1);
                storedAccount.f3950id = Long.valueOf(sQLiteDatabase.insert(TABLE_NAME, null, contentValues));
            }
            if (storedAccount.f3950id.longValue() < 0) {
                storedAccount = null;
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            return storedAccount;
        } catch (SQLException unused) {
            sQLiteDatabase.endTransaction();
            return null;
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StoredAccount getActiveAccount(SQLiteDatabase sQLiteDatabase) {
        StoredAccount storedAccount;
        Cursor query = sQLiteDatabase.query(TABLE_NAME, new String[]{TransferTable.f7658b, "uid"}, "last_active=1", null, null, null, null);
        if (query.moveToFirst()) {
            storedAccount = new StoredAccount();
            storedAccount.f3950id = Long.valueOf(query.getLong(0));
            storedAccount.uid = query.getString(1);
        } else {
            storedAccount = null;
        }
        query.close();
        return storedAccount;
    }

    private static long getByUid(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query(TABLE_NAME, new String[]{TransferTable.f7658b}, "uid=?", new String[]{str}, null, null, null);
        long j = query.moveToFirst() ? query.getLong(0) : -1L;
        query.close();
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void deactivateAll(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("UPDATE accounts SET last_active=0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean updateDeviceToken(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("device_id", str);
        return sQLiteDatabase.update(TABLE_NAME, contentValues, "last_active=1", null) > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getDeviceToken(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query(TABLE_NAME, new String[]{"device_id"}, "last_active=1", null, null, null, null);
        String string = query.moveToFirst() ? query.getString(0) : null;
        query.close();
        return string;
    }
}
