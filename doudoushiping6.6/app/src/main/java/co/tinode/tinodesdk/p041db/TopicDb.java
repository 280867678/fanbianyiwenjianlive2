package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Date;

/* renamed from: co.tinode.tinodesdk.db.TopicDb */
/* loaded from: classes2.dex */
public class TopicDb implements BaseColumns {
    static final int COLUMN_IDX_ACCESSMODE = 13;
    static final int COLUMN_IDX_ACCOUNT_ID = 1;
    static final int COLUMN_IDX_CLEAR = 11;
    static final int COLUMN_IDX_CREATED = 6;
    static final int COLUMN_IDX_DEFACS = 14;
    static final int COLUMN_IDX_ID = 0;
    static final int COLUMN_IDX_LASTUSED = 15;
    static final int COLUMN_IDX_MAX_DEL = 12;
    static final int COLUMN_IDX_MAX_LOCAL_SEQ = 17;
    static final int COLUMN_IDX_MIN_LOCAL_SEQ = 16;
    static final int COLUMN_IDX_NEXT_UNSENT_SEQ = 18;
    static final int COLUMN_IDX_ORDER_ID = 22;
    static final int COLUMN_IDX_PRIVATE = 21;
    static final int COLUMN_IDX_PUBLIC = 20;
    static final int COLUMN_IDX_READ = 8;
    static final int COLUMN_IDX_READ_LOCAL = 26;
    static final int COLUMN_IDX_RECV = 9;
    static final int COLUMN_IDX_SEQ = 10;
    static final int COLUMN_IDX_STATUS = 2;
    static final int COLUMN_IDX_TAGS = 19;
    static final int COLUMN_IDX_TOPIC = 3;
    static final int COLUMN_IDX_TYPE = 4;
    static final int COLUMN_IDX_UPDATED = 7;
    static final int COLUMN_IDX_USERID = 24;
    static final int COLUMN_IDX_USER_TYPE = 23;
    static final int COLUMN_IDX_VISIBLE = 5;
    static final int COLUMN_IDX_WORK_ORDER_ID = 25;
    public static final String COLUMN_NAME_ACCESSMODE = "mode";
    public static final String COLUMN_NAME_ACCOUNT_ID = "account_id";
    public static final String COLUMN_NAME_CLEAR = "clear";
    public static final String COLUMN_NAME_CREATED = "created";
    public static final String COLUMN_NAME_DEFACS = "defacs";
    public static final String COLUMN_NAME_LASTUSED = "last_used";
    public static final String COLUMN_NAME_MAX_DEL = "max_del";
    public static final String COLUMN_NAME_MAX_LOCAL_SEQ = "max_local_seq";
    public static final String COLUMN_NAME_MIN_LOCAL_SEQ = "min_local_seq";
    public static final String COLUMN_NAME_NEXT_UNSENT_SEQ = "next_unsent_seq";
    public static final String COLUMN_NAME_ORDER_ID = "order_id";
    public static final String COLUMN_NAME_PRIVATE = "priv";
    public static final String COLUMN_NAME_PUBLIC = "pub";
    public static final String COLUMN_NAME_READ = "read";
    public static final String COLUMN_NAME_READ_LOCAL = "read_local";
    public static final String COLUMN_NAME_RECV = "recv";
    public static final String COLUMN_NAME_SEQ = "seq";
    public static final String COLUMN_NAME_STATUS = "status";
    public static final String COLUMN_NAME_TAGS = "tags";
    public static final String COLUMN_NAME_TOPIC = "name";
    public static final String COLUMN_NAME_TYPE = "type";
    public static final String COLUMN_NAME_UPDATED = "updated";
    public static final String COLUMN_NAME_USERID = "userId";
    public static final String COLUMN_NAME_USER_TYPE = "user_type";
    public static final String COLUMN_NAME_VISIBLE = "visible";
    public static final String COLUMN_NAME_WORK_ORDER_ID = "work_order_id";
    static final String CREATE_INDEX = "CREATE UNIQUE INDEX topic_account_name_orderId ON topics (account_id,name,order_id)";
    static final String CREATE_TABLE = "CREATE TABLE topics (_id INTEGER PRIMARY KEY,account_id REFERENCES accounts(_id),status INT,name TEXT,type INT,visible INT,created INT,updated INT,read INT,recv INT,seq INT,clear INT,max_del INT,mode TEXT,defacs TEXT,last_used INT,min_local_seq INT,max_local_seq INT,next_unsent_seq INT,tags TEXT,pub TEXT,priv TEXT,order_id TEXT,user_type INT,userId TEXT,work_order_id TEXT,read_local INT)";
    static final String DROP_INDEX = "DROP INDEX IF EXISTS topic_account_name_orderId";
    static final String DROP_TABLE = "DROP TABLE IF EXISTS topics";
    public static final String INDEX_NAME = "topic_account_name_orderId";
    public static final String TABLE_NAME = "topics";
    private static final String TAG = "TopicsDb";
    private static final int UNSENT_ID_START = 2000000000;

    public static long insert(SQLiteDatabase sQLiteDatabase, Topic topic) {
        int i = topic.isNew() ? 2 : 4;
        Date touched = topic.getTouched() != null ? topic.getTouched() : new Date(1414213562373L);
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_id", Long.valueOf(BaseDb.getInstance().getAccountId()));
        contentValues.put("status", Integer.valueOf(i));
        contentValues.put("name", topic.getName());
        Topic.TopicType topicType = topic.getTopicType();
        contentValues.put("type", Integer.valueOf(topicType.val()));
        contentValues.put(COLUMN_NAME_VISIBLE, Integer.valueOf((topicType == Topic.TopicType.GRP || topicType == Topic.TopicType.P2P) ? 1 : 0));
        contentValues.put(COLUMN_NAME_CREATED, Long.valueOf(touched.getTime()));
        if (topic.getUpdated() != null) {
            contentValues.put("updated", Long.valueOf(topic.getUpdated().getTime()));
        }
        contentValues.put("read", Integer.valueOf(topic.getRead()));
        contentValues.put("recv", Integer.valueOf(topic.getRecv()));
        contentValues.put(COLUMN_NAME_SEQ, Integer.valueOf(topic.getSeq()));
        contentValues.put("clear", Integer.valueOf(topic.getClear()));
        contentValues.put(COLUMN_NAME_MAX_DEL, Integer.valueOf(topic.getMaxDel()));
        contentValues.put("mode", BaseDb.serializeMode(topic.getAccessMode()));
        contentValues.put(COLUMN_NAME_DEFACS, BaseDb.serializeDefacs(topic.getDefacs()));
        contentValues.put("tags", BaseDb.serializeTags(topic.getTags()));
        contentValues.put("pub", BaseDb.serialize(topic.getPub()));
        contentValues.put(COLUMN_NAME_PRIVATE, BaseDb.serialize(topic.getPriv()));
        contentValues.put(COLUMN_NAME_LASTUSED, Long.valueOf(touched.getTime()));
        contentValues.put(COLUMN_NAME_MIN_LOCAL_SEQ, (Integer) 0);
        contentValues.put(COLUMN_NAME_MAX_LOCAL_SEQ, (Integer) 0);
        contentValues.put(COLUMN_NAME_NEXT_UNSENT_SEQ, Integer.valueOf((int) UNSENT_ID_START));
        contentValues.put(COLUMN_NAME_READ_LOCAL, (Integer) 0);
        if (!JCCoreHttpInterface.isNull(topic.getOrderId())) {
            contentValues.put(COLUMN_NAME_ORDER_ID, topic.getOrderId());
        }
        contentValues.put(COLUMN_NAME_USER_TYPE, Integer.valueOf(topic.getUserType()));
        if (!JCCoreHttpInterface.isNull(topic.getUserId())) {
            contentValues.put(COLUMN_NAME_USERID, topic.getUserId());
        }
        if (!JCCoreHttpInterface.isNull(topic.getWorkOrderId())) {
            contentValues.put("work_order_id", topic.getWorkOrderId());
            StoredTopic storedTopic = (StoredTopic) topic.getLocal();
            if (storedTopic != null) {
                if (storedTopic.lastUsed != null) {
                    contentValues.put(COLUMN_NAME_LASTUSED, Long.valueOf(storedTopic.lastUsed.getTime()));
                }
                contentValues.put(COLUMN_NAME_MIN_LOCAL_SEQ, Integer.valueOf(storedTopic.minLocalSeq));
                contentValues.put(COLUMN_NAME_MAX_LOCAL_SEQ, Integer.valueOf(storedTopic.maxLocalSeq));
                contentValues.put(COLUMN_NAME_NEXT_UNSENT_SEQ, Integer.valueOf(storedTopic.nextUnsentId));
            }
        }
        long insert = sQLiteDatabase.insert("topics", null, contentValues);
        if (insert > 0) {
            StoredTopic storedTopic2 = new StoredTopic();
            storedTopic2.f3953id = insert;
            storedTopic2.lastUsed = touched;
            storedTopic2.nextUnsentId = UNSENT_ID_START;
            storedTopic2.status = i;
            topic.setLocal(storedTopic2);
        }
        return insert;
    }

    public static boolean update(SQLiteDatabase sQLiteDatabase, Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return false;
        }
        int i = storedTopic.status;
        ContentValues contentValues = new ContentValues();
        if (storedTopic.status == 2 && !topic.isNew()) {
            i = 4;
            contentValues.put("status", (Integer) 4);
            contentValues.put("name", topic.getName());
        }
        if (topic.getUpdated() != null) {
            contentValues.put("updated", Long.valueOf(topic.getUpdated().getTime()));
        }
        contentValues.put("read", Integer.valueOf(topic.getRead()));
        contentValues.put("recv", Integer.valueOf(topic.getRecv()));
        contentValues.put(COLUMN_NAME_SEQ, Integer.valueOf(topic.getSeq()));
        contentValues.put("clear", Integer.valueOf(topic.getClear()));
        contentValues.put("mode", BaseDb.serializeMode(topic.getAccessMode()));
        contentValues.put(COLUMN_NAME_DEFACS, BaseDb.serializeDefacs(topic.getDefacs()));
        contentValues.put("tags", BaseDb.serializeTags(topic.getTags()));
        contentValues.put("pub", BaseDb.serialize(topic.getPub()));
        contentValues.put(COLUMN_NAME_PRIVATE, BaseDb.serialize(topic.getPriv()));
        contentValues.put(COLUMN_NAME_USER_TYPE, Integer.valueOf(topic.getUserType()));
        contentValues.put(COLUMN_NAME_USERID, topic.getUserId());
        Date touched = topic.getTouched() != null ? topic.getTouched() : new Date();
        contentValues.put(COLUMN_NAME_LASTUSED, Long.valueOf(touched.getTime()));
        contentValues.put(COLUMN_NAME_MIN_LOCAL_SEQ, Integer.valueOf(storedTopic.minLocalSeq));
        int update = sQLiteDatabase.update("topics", contentValues, "_id=" + storedTopic.f3953id, null);
        if (update > 0) {
            storedTopic.lastUsed = touched;
            storedTopic.status = i;
        }
        if (!JCCoreHttpInterface.isNull(topic.getWorkOrderId())) {
            contentValues.put("work_order_id", topic.getWorkOrderId());
        }
        return update > 0;
    }

    public static boolean msgReceived(SQLiteDatabase sQLiteDatabase, Topic topic, Date date, int i) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        if (i > storedTopic.maxLocalSeq) {
            contentValues.put(COLUMN_NAME_MAX_LOCAL_SEQ, Integer.valueOf(i));
            contentValues.put("recv", Integer.valueOf(i));
        }
        if (i > 0 && (storedTopic.minLocalSeq == 0 || i < storedTopic.minLocalSeq)) {
            contentValues.put(COLUMN_NAME_MIN_LOCAL_SEQ, Integer.valueOf(i));
        }
        if (i > topic.getSeq()) {
            contentValues.put(COLUMN_NAME_SEQ, Integer.valueOf(i));
        }
        if (date.after(storedTopic.lastUsed)) {
            contentValues.put(COLUMN_NAME_LASTUSED, Long.valueOf(date.getTime()));
        }
        if (contentValues.size() <= 0) {
            return true;
        }
        if (sQLiteDatabase.update("topics", contentValues, "_id=" + storedTopic.f3953id, null) <= 0) {
            return false;
        }
        if (!date.after(storedTopic.lastUsed)) {
            date = storedTopic.lastUsed;
        }
        storedTopic.lastUsed = date;
        storedTopic.minLocalSeq = (i <= 0 || (storedTopic.minLocalSeq != 0 && i >= storedTopic.minLocalSeq)) ? storedTopic.minLocalSeq : i;
        if (i <= storedTopic.maxLocalSeq) {
            i = storedTopic.maxLocalSeq;
        }
        storedTopic.maxLocalSeq = i;
        return true;
    }

    public static boolean msgDeleted(SQLiteDatabase sQLiteDatabase, Topic topic, int i) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return false;
        }
        if (i <= topic.getMaxDel()) {
            return true;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME_MAX_DEL, Integer.valueOf(topic.getMaxDel()));
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(storedTopic.f3953id);
        return sQLiteDatabase.update("topics", contentValues, sb.toString(), null) > 0;
    }

    public static Cursor query(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase.rawQuery("SELECT * FROM topics WHERE account_id=" + BaseDb.getInstance().getAccountId() + " ORDER BY " + COLUMN_NAME_LASTUSED + " DESC", null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Topic readOne(Tinode tinode, Cursor cursor) {
        Topic newTopic = Tinode.newTopic(tinode, cursor.getString(3), null);
        StoredTopic.deserialize(newTopic, cursor);
        return newTopic;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Topic readOne(SQLiteDatabase sQLiteDatabase, Tinode tinode, String str) {
        Topic topic = null;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM topics WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND name='" + str + "'", null);
        if (rawQuery != null) {
            if (rawQuery.moveToFirst()) {
                topic = readOne(tinode, rawQuery);
            }
            rawQuery.close();
        }
        return topic;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Topic readOneWorkOrderBig(SQLiteDatabase sQLiteDatabase, Tinode tinode, String str) {
        Topic topic = null;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM topics WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND work_order_id='" + str + "' ORDER BY " + COLUMN_NAME_MAX_LOCAL_SEQ + " DESC", null);
        if (rawQuery != null) {
            if (rawQuery.moveToFirst()) {
                topic = readOne(tinode, rawQuery);
            }
            rawQuery.close();
        }
        return topic;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Topic readOneWorkOrderBig(SQLiteDatabase sQLiteDatabase, Tinode tinode, long j, String str) {
        Topic topic = null;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM topics WHERE account_id=" + BaseDb.getInstance().getAccountId() + " AND " + TransferTable.f7658b + "!=" + j + " AND work_order_id='" + str + "' ORDER BY " + COLUMN_NAME_MAX_LOCAL_SEQ + " DESC", null);
        if (rawQuery != null) {
            if (rawQuery.moveToFirst()) {
                topic = readOne(tinode, rawQuery);
            }
            rawQuery.close();
        }
        return topic;
    }

    public static boolean delete(SQLiteDatabase sQLiteDatabase, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        return sQLiteDatabase.delete("topics", sb.toString(), null) > 0;
    }

    public static int getNextUnsentSeq(SQLiteDatabase sQLiteDatabase, Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic != null) {
            storedTopic.nextUnsentId++;
            ContentValues contentValues = new ContentValues();
            contentValues.put(COLUMN_NAME_NEXT_UNSENT_SEQ, Integer.valueOf(storedTopic.nextUnsentId));
            sQLiteDatabase.update("topics", contentValues, "_id=" + storedTopic.f3953id, null);
            return storedTopic.nextUnsentId;
        }
        throw new IllegalArgumentException("Stored topic undefined " + topic.getName());
    }

    public static boolean updateRead(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, "topics", "read", j, i);
    }

    public static boolean updateReadLocal(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, "topics", COLUMN_NAME_READ_LOCAL, j, i);
    }

    public static boolean updateRecv(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, "topics", "recv", j, i);
    }

    public static boolean updateSeq(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, "topics", COLUMN_NAME_SEQ, j, i);
    }

    public static boolean updateClear(SQLiteDatabase sQLiteDatabase, long j, int i) {
        return BaseDb.updateCounter(sQLiteDatabase, "topics", "clear", j, i);
    }
}
