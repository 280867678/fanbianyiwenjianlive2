package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import android.util.Log;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.model.LastSeen;
import co.tinode.tinodesdk.model.Subscription;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;

/* renamed from: co.tinode.tinodesdk.db.SubscriberDb */
/* loaded from: classes2.dex */
public class SubscriberDb implements BaseColumns {
    private static final int COLUMN_IDX_CLEAR = 9;
    private static final int COLUMN_IDX_DELETED = 6;
    private static final int COLUMN_IDX_ID = 0;
    private static final int COLUMN_IDX_LAST_SEEN = 10;
    private static final int COLUMN_IDX_MODE = 4;
    private static final int COLUMN_IDX_READ = 7;
    private static final int COLUMN_IDX_RECV = 8;
    private static final int COLUMN_IDX_STATUS = 3;
    private static final int COLUMN_IDX_TOPIC_ID = 1;
    private static final int COLUMN_IDX_UPDATED = 5;
    private static final int COLUMN_IDX_USER_AGENT = 11;
    private static final int COLUMN_IDX_USER_ID = 2;
    public static final String COLUMN_NAME_CLEAR = "clear";
    public static final String COLUMN_NAME_DELETED = "deleted";
    public static final String COLUMN_NAME_LAST_SEEN = "last_seen";
    public static final String COLUMN_NAME_MODE = "mode";
    public static final String COLUMN_NAME_READ = "read";
    public static final String COLUMN_NAME_RECV = "recv";
    public static final String COLUMN_NAME_STATUS = "status";
    public static final String COLUMN_NAME_TOPIC_ID = "topic_id";
    public static final String COLUMN_NAME_UPDATED = "updated";
    public static final String COLUMN_NAME_USER_AGENT = "user_agent";
    public static final String COLUMN_NAME_USER_ID = "user_id";
    static final String CREATE_INDEX = "CREATE INDEX subscription_topic_id ON subscriptions (topic_id)";
    static final String CREATE_TABLE = "CREATE TABLE subscriptions (_id INTEGER PRIMARY KEY,topic_id REFERENCES topics(_id),user_id REFERENCES users(_id),status INT,mode TEXT,updated INT,deleted INT,read INT,recv INT,clear INT,last_seen INT,user_agent TEXT)";
    static final String DROP_INDEX = "DROP INDEX IF EXISTS subscription_topic_id";
    static final String DROP_TABLE = "DROP TABLE IF EXISTS subscriptions";
    public static final String INDEX_NAME = "subscription_topic_id";
    private static final int JOIN_TOPIC_COLUMN_IDX_SEQ = 15;
    private static final int JOIN_TOPIC_COLUMN_IDX_TOPIC = 14;
    private static final int JOIN_USER_COLUMN_IDX_PUBLIC = 13;
    private static final int JOIN_USER_COLUMN_IDX_UID = 12;
    public static final String TABLE_NAME = "subscriptions";
    private static final String TAG = "SubscriberDb";

    public static long insert(SQLiteDatabase sQLiteDatabase, long j, int i, Subscription subscription) {
        StoredSubscription storedSubscription;
        Log.d(TAG, "Inserting sub for " + j + "/" + subscription.user);
        try {
            sQLiteDatabase.beginTransaction();
            storedSubscription = new StoredSubscription();
            storedSubscription.userId = UserDb.getId(sQLiteDatabase, subscription.user);
            if (storedSubscription.userId <= 0) {
                storedSubscription.userId = UserDb.insert(sQLiteDatabase, subscription);
                if (storedSubscription.userId > 0) {
                    Cache.getTinode().registerUser(UserDb.readOne(sQLiteDatabase, storedSubscription.userId));
                }
            }
        } catch (SQLException e) {
            Log.e(TAG, "Exception while inserting", e);
        }
        if (storedSubscription.userId <= 0) {
            Log.e(TAG, "Failed to insert user: " + storedSubscription.userId);
            sQLiteDatabase.endTransaction();
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        storedSubscription.topicId = j;
        contentValues.put("topic_id", Long.valueOf(storedSubscription.topicId));
        contentValues.put("user_id", Long.valueOf(storedSubscription.userId));
        storedSubscription.status = i;
        contentValues.put("status", Integer.valueOf(storedSubscription.status));
        contentValues.put("mode", BaseDb.serializeMode(subscription.acs));
        contentValues.put("updated", Long.valueOf((subscription.updated != null ? subscription.updated : new Date()).getTime()));
        contentValues.put("read", Integer.valueOf(subscription.read));
        contentValues.put("recv", Integer.valueOf(subscription.recv));
        contentValues.put("clear", Integer.valueOf(subscription.clear));
        if (subscription.seen != null) {
            if (subscription.seen.when != null) {
                contentValues.put(COLUMN_NAME_LAST_SEEN, Long.valueOf(subscription.seen.when.getTime()));
            }
            if (subscription.seen.f3972ua != null) {
                contentValues.put("user_agent", subscription.seen.f3972ua);
            }
        }
        storedSubscription.f3952id = sQLiteDatabase.insert(TABLE_NAME, null, contentValues);
        sQLiteDatabase.setTransactionSuccessful();
        subscription.setLocal(storedSubscription);
        sQLiteDatabase.endTransaction();
        return -1L;
    }

    public static boolean update(SQLiteDatabase sQLiteDatabase, Subscription subscription) {
        StoredSubscription storedSubscription;
        int i = -1;
        try {
            storedSubscription = (StoredSubscription) subscription.getLocal();
        } catch (SQLException e) {
            Log.e(TAG, "Exception while updating subscription", e);
        }
        if (storedSubscription != null && storedSubscription.f3952id >= 0) {
            sQLiteDatabase.beginTransaction();
            int i2 = storedSubscription.status;
            UserDb.update(sQLiteDatabase, subscription);
            ContentValues contentValues = new ContentValues();
            contentValues.put("mode", BaseDb.serializeMode(subscription.acs));
            if (subscription.updated != null) {
                contentValues.put("updated", Long.valueOf(subscription.updated.getTime()));
            }
            if (storedSubscription.status != 4) {
                contentValues.put("status", (Integer) 4);
                i2 = 4;
            }
            contentValues.put("read", Integer.valueOf(subscription.read));
            contentValues.put("recv", Integer.valueOf(subscription.recv));
            contentValues.put("clear", Integer.valueOf(subscription.clear));
            if (subscription.seen != null) {
                if (subscription.seen.when != null) {
                    contentValues.put(COLUMN_NAME_LAST_SEEN, Long.valueOf(subscription.seen.when.getTime()));
                }
                if (subscription.seen.f3972ua != null) {
                    contentValues.put("user_agent", subscription.seen.f3972ua);
                }
            }
            i = sQLiteDatabase.update(TABLE_NAME, contentValues, "_id=" + storedSubscription.f3952id, null);
            sQLiteDatabase.setTransactionSuccessful();
            storedSubscription.status = i2;
            sQLiteDatabase.endTransaction();
            return i > 0;
        }
        return false;
    }

    public static boolean delete(SQLiteDatabase sQLiteDatabase, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        return sQLiteDatabase.delete(TABLE_NAME, sb.toString(), null) > 0;
    }

    public static boolean deleteForTopic(SQLiteDatabase sQLiteDatabase, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("topic_id=");
        sb.append(j);
        return sQLiteDatabase.delete(TABLE_NAME, sb.toString(), null) > 0;
    }

    private static int getNextSenderIndex(SQLiteDatabase sQLiteDatabase, long j) {
        return ((int) sQLiteDatabase.compileStatement("SELECT count(*) FROM subscriptions WHERE topic_id=" + j).simpleQueryForLong()) + 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Cursor query(SQLiteDatabase sQLiteDatabase, long j) {
        return sQLiteDatabase.rawQuery("SELECT subscriptions._id,subscriptions.topic_id,subscriptions.user_id,subscriptions.status,subscriptions.mode,subscriptions.updated,subscriptions.deleted,subscriptions.read,subscriptions.recv,subscriptions.clear,subscriptions.last_seen,subscriptions.user_agent,users.uid,users.pub,topics.name,topics.seq FROM subscriptions LEFT JOIN users ON user_id=users._id LEFT JOIN topics ON topic_id=topics._id WHERE topic_id=" + j, null);
    }

    protected static Cursor queryByTopicIdUserId(SQLiteDatabase sQLiteDatabase, long j, long j2) {
        return sQLiteDatabase.rawQuery("SELECT subscriptions._id,subscriptions.topic_id,subscriptions.user_id,subscriptions.status,subscriptions.mode,subscriptions.updated,subscriptions.deleted,subscriptions.read,subscriptions.recv,subscriptions.clear,subscriptions.last_seen,subscriptions.user_agent,users.uid,users.pub,topics.name,topics.seq FROM subscriptions LEFT JOIN users ON user_id=users._id LEFT JOIN topics ON topic_id=topics._id WHERE topic_id=" + j + " AND user_id=" + j2, null);
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object, SP] */
    public static Subscription readOne(Cursor cursor) {
        StoredSubscription storedSubscription = new StoredSubscription();
        storedSubscription.f3952id = cursor.getLong(0);
        storedSubscription.topicId = cursor.getLong(1);
        storedSubscription.userId = cursor.getLong(2);
        storedSubscription.status = cursor.getInt(3);
        Subscription subscription = new Subscription();
        subscription.acs = BaseDb.deserializeMode(cursor.getString(4));
        subscription.updated = new Date(cursor.getLong(5));
        subscription.read = cursor.getInt(7);
        subscription.recv = cursor.getInt(8);
        subscription.clear = cursor.getInt(9);
        subscription.seen = new LastSeen(new Date(cursor.getLong(10)), cursor.getString(11));
        subscription.user = cursor.getString(12);
        subscription.pub = BaseDb.deserialize(cursor.getString(13));
        subscription.topic = cursor.getString(14);
        subscription.seq = cursor.getInt(15);
        subscription.setLocal(storedSubscription);
        return subscription;
    }

    public static Collection<Subscription> readAll(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        do {
            Subscription readOne = readOne(cursor);
            if (readOne != null) {
                linkedList.add(readOne);
            }
        } while (cursor.moveToNext());
        return linkedList;
    }

    public static boolean updateRead(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, TABLE_NAME, "read", j, i);
    }

    public static boolean updateRecv(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, TABLE_NAME, "recv", j, i);
    }
}
