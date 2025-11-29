package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import co.tinode.tinodesdk.User;
import co.tinode.tinodesdk.model.Subscription;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: co.tinode.tinodesdk.db.UserDb */
/* loaded from: classes2.dex */
public class UserDb implements BaseColumns {
    static final int COLUMN_IDX_ACCOUNT_ID = 1;
    static final int COLUMN_IDX_DELETED = 4;
    static final int COLUMN_IDX_ID = 0;
    static final int COLUMN_IDX_PUBLIC = 5;
    static final int COLUMN_IDX_UID = 2;
    static final int COLUMN_IDX_UPDATED = 3;
    public static final String COLUMN_NAME_ACCOUNT_ID = "account_id";
    public static final String COLUMN_NAME_DELETED = "deleted";
    public static final String COLUMN_NAME_PUBLIC = "pub";
    public static final String COLUMN_NAME_UID = "uid";
    public static final String COLUMN_NAME_UPDATED = "updated";
    static final String CREATE_INDEX = "CREATE UNIQUE INDEX user_account_name ON users (account_id,uid)";
    static final String CREATE_TABLE = "CREATE TABLE users (_id INTEGER PRIMARY KEY,account_id REFERENCES accounts(_id),uid TEXT,updated INT,deleted INT,pub TEXT)";
    static final String DROP_INDEX = "DROP INDEX IF EXISTS user_account_name";
    static final String DROP_TABLE = "DROP TABLE IF EXISTS users";
    public static final String INDEX_NAME = "user_account_name";
    public static final String TABLE_NAME = "users";
    private static final String TAG = "UserDb";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long insert(SQLiteDatabase sQLiteDatabase, Subscription subscription) {
        return insert(sQLiteDatabase, subscription.user, subscription.updated, subscription.pub);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long insert(SQLiteDatabase sQLiteDatabase, String str, Date date, Object obj) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_id", Long.valueOf(BaseDb.getInstance().getAccountId()));
        contentValues.put("uid", str);
        contentValues.put("updated", Long.valueOf(date == null ? 0L : date.getTime()));
        if (obj != null) {
            contentValues.put("pub", BaseDb.serialize(obj));
        }
        return sQLiteDatabase.insert(TABLE_NAME, null, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <Pu> long insert(SQLiteDatabase sQLiteDatabase, User<Pu> user) {
        long insert = insert(sQLiteDatabase, user.uid, user.updated, user.pub);
        if (insert > 0) {
            StoredUser storedUser = new StoredUser();
            storedUser.f3954id = insert;
            user.setLocal(storedUser);
        }
        return insert;
    }

    public static boolean update(SQLiteDatabase sQLiteDatabase, Subscription subscription) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        return storedSubscription != null && storedSubscription.userId > 0 && update(sQLiteDatabase, storedSubscription.userId, subscription.updated, subscription.pub);
    }

    public static boolean update(SQLiteDatabase sQLiteDatabase, User user) {
        StoredUser storedUser = (StoredUser) user.getLocal();
        return storedUser != null && storedUser.f3954id > 0 && update(sQLiteDatabase, storedUser.f3954id, user.updated, user.pub);
    }

    public static boolean update(SQLiteDatabase sQLiteDatabase, long j, Date date, Object obj) {
        ContentValues contentValues = new ContentValues();
        if (date != null) {
            contentValues.put("updated", Long.valueOf(date.getTime()));
        }
        if (obj != null) {
            contentValues.put("pub", BaseDb.serialize(obj));
        }
        if (contentValues.size() > 0) {
            if (sQLiteDatabase.update(TABLE_NAME, contentValues, "_id=" + j, null) <= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long getId(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT _id FROM users WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND uid='" + str + "'", null);
        long j = -1;
        if (rawQuery != null && rawQuery.getCount() > 0) {
            if (rawQuery.moveToFirst()) {
                j = rawQuery.getLong(0);
            }
            rawQuery.close();
        }
        return j;
    }

    public static <Pu> User<Pu> readOne(SQLiteDatabase sQLiteDatabase, String str) {
        User<Pu> user = null;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM users WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND uid='" + str + "'", null);
        if (rawQuery != null && rawQuery.getCount() > 0) {
            user = new User<>(str);
            if (rawQuery.moveToFirst()) {
                StoredUser.deserialize(user, rawQuery);
            }
            rawQuery.close();
        }
        return user;
    }

    public static <Pu> User<Pu> readOne(SQLiteDatabase sQLiteDatabase, long j) {
        User<Pu> user = null;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM users WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND " + TransferTable.f7658b + "=" + j, null);
        if (rawQuery != null && rawQuery.getCount() > 0) {
            user = new User<>();
            if (rawQuery.moveToFirst()) {
                StoredUser.deserialize(user, rawQuery);
            }
            rawQuery.close();
        }
        return user;
    }

    public static <Pu> List<User> readAll(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM users WHERE account_id=" + BaseDb.getInstance().getAccountId(), null);
        if (rawQuery != null && rawQuery.getCount() > 0) {
            while (rawQuery.moveToNext()) {
                User user = new User();
                StoredUser.deserialize(user, rawQuery);
                arrayList.add(user);
            }
            rawQuery.close();
        }
        return arrayList;
    }
}
