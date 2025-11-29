package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.provider.BaseColumns;
import android.support.p019v4.content.CursorLoader;
import android.util.Log;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCUtil;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: co.tinode.tinodesdk.db.MessageDb */
/* loaded from: classes3.dex */
public class MessageDb implements BaseColumns {
    static final int COLUMN_IDX_CONTENT = 7;
    static final int COLUMN_IDX_ID = 0;
    static final int COLUMN_IDX_ORDER_ID = 8;
    static final int COLUMN_IDX_SENDER = 4;
    static final int COLUMN_IDX_SEQ = 6;
    static final int COLUMN_IDX_STATUS = 3;
    static final int COLUMN_IDX_TOPIC_ID = 1;
    static final int COLUMN_IDX_TS = 5;
    static final int COLUMN_IDX_TYPE = 9;
    static final int COLUMN_IDX_USER_ID = 2;
    static final int COLUMN_IDX_WORK_ORDER_ID = 10;
    private static final String COLUMN_NAME_CONTENT = "content";
    private static final String COLUMN_NAME_ORDER_ID = "order_id";
    private static final String COLUMN_NAME_SENDER = "sender";
    private static final String COLUMN_NAME_SEQ = "seq";
    private static final String COLUMN_NAME_STATUS = "status";
    private static final String COLUMN_NAME_TOPIC_ID = "topic_id";
    private static final String COLUMN_NAME_TS = "ts";
    private static final String COLUMN_NAME_TYPE = "type";
    private static final String COLUMN_NAME_USER_ID = "user_id";
    public static final String COLUMN_NAME_WORK_ORDER_ID = "work_order_id";
    static final String CREATE_INDEX = "CREATE INDEX message_topic_id_seq ON messages (topic_id,ts DESC)";
    static final String CREATE_TABLE = "CREATE TABLE messages (_id INTEGER PRIMARY KEY,topic_id REFERENCES topics(_id),user_id REFERENCES users(_id),status INT,sender TEXT,ts INT,seq INT,content TEXT,order_id TEXT,type INT,work_order_id TEXT)";
    static final String DROP_INDEX = "DROP INDEX IF EXISTS message_topic_id_seq";
    static final String DROP_TABLE = "DROP TABLE IF EXISTS messages";
    private static final String INDEX_NAME = "message_topic_id_seq";
    private static final String TAG = "MessageDb";
    private static final String TABLE_NAME = "messages";
    static final Uri CONTENT_URI = Uri.withAppendedPath(BaseDb.BASE_CONTENT_URI, TABLE_NAME);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long insert(SQLiteDatabase sQLiteDatabase, Topic topic, StoredMessage storedMessage) {
        int i;
        if (storedMessage.f3951id > 0) {
            return storedMessage.f3951id;
        }
        sQLiteDatabase.beginTransaction();
        try {
            try {
                if (storedMessage.topicId <= 0) {
                    storedMessage.topicId = ((StoredTopic) topic.getLocal()).f3953id;
                }
                if (storedMessage.userId <= 0) {
                    storedMessage.userId = UserDb.getId(sQLiteDatabase, storedMessage.from);
                }
            } catch (Exception e) {
                Log.e(TAG, "Insert failed", e);
            }
            if (storedMessage.userId > 0 && storedMessage.topicId > 0) {
                if (storedMessage.seq == 0) {
                    storedMessage.seq = TopicDb.getNextUnsentSeq(sQLiteDatabase, topic);
                    i = storedMessage.status == 0 ? 2 : storedMessage.status;
                } else {
                    i = 4;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("topic_id", Long.valueOf(storedMessage.topicId));
                contentValues.put("user_id", Long.valueOf(storedMessage.userId));
                contentValues.put("status", Integer.valueOf(i));
                contentValues.put(COLUMN_NAME_SENDER, storedMessage.from);
                contentValues.put("ts", Long.valueOf(storedMessage.f3987ts.getTime()));
                contentValues.put("seq", Integer.valueOf(storedMessage.seq));
                if (!JCCoreHttpInterface.isNull(storedMessage.orderId)) {
                    contentValues.put("order_id", storedMessage.orderId);
                }
                contentValues.put("type", Integer.valueOf(storedMessage.type));
                if (!JCCoreHttpInterface.isNull(storedMessage.workOrderId)) {
                    contentValues.put("work_order_id", storedMessage.workOrderId);
                }
                contentValues.put("content", BaseDb.serialize(storedMessage.content));
                storedMessage.f3951id = sQLiteDatabase.insertOrThrow(TABLE_NAME, null, contentValues);
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                return storedMessage.f3951id;
            }
            Log.w(TAG, "Failed to insert message " + storedMessage.seq);
            return -1L;
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean updateStatusAndContent(SQLiteDatabase sQLiteDatabase, long j, int i, Object obj) {
        ContentValues contentValues = new ContentValues();
        if (i != 0) {
            contentValues.put("status", Integer.valueOf(i));
        }
        if (obj != null) {
            contentValues.put("content", BaseDb.serialize(obj));
        }
        if (contentValues.size() <= 0) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        return sQLiteDatabase.update(TABLE_NAME, contentValues, sb.toString(), null) > 0;
    }

    static boolean delivered(SQLiteDatabase sQLiteDatabase, long j, Date date, int i) {
        return delivered(sQLiteDatabase, j, date, i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean delivered(SQLiteDatabase sQLiteDatabase, long j, Date date, int i, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        if (z) {
            contentValues.put("ts", Long.valueOf(date.getTime()));
        }
        contentValues.put("seq", Integer.valueOf(i));
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        return sQLiteDatabase.update(TABLE_NAME, contentValues, sb.toString(), null) > 0;
    }

    public static Cursor query(SQLiteDatabase sQLiteDatabase, long j, int i, int i2, int i3) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM messages WHERE topic_id=");
        sb.append(j);
        String str3 = "";
        if (i > 0) {
            str = " AND seq>" + i;
        } else {
            str = str3;
        }
        sb.append(str);
        if (i2 > 0) {
            str2 = " AND seq<=" + i2;
        } else {
            str2 = str3;
        }
        sb.append(str2);
        sb.append(" AND ");
        sb.append("status");
        sb.append("<=");
        sb.append(4);
        sb.append(" ORDER BY ");
        sb.append("ts");
        if (i3 > 0) {
            str3 = " LIMIT " + i3;
        }
        sb.append(str3);
        return sQLiteDatabase.rawQuery(sb.toString(), null);
    }

    public static Cursor query(SQLiteDatabase sQLiteDatabase, long j, int i, int i2) {
        return sQLiteDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND status<=4 ORDER BY ts DESC LIMIT " + (i * i2), null);
    }

    public static Cursor queryByworkOrderId(SQLiteDatabase sQLiteDatabase, String str, int i, int i2) {
        return sQLiteDatabase.rawQuery("SELECT * FROM messages WHERE work_order_id='" + str + "' AND status<=4 ORDER BY ts DESC LIMIT " + (i * i2), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getMessageById(SQLiteDatabase sQLiteDatabase, long j) {
        return sQLiteDatabase.rawQuery("SELECT * FROM messages WHERE _id=" + j, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getMessageNewlyByTopic(SQLiteDatabase sQLiteDatabase, long j) {
        return sQLiteDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " ORDER BY TS DESC,SEQ DESC LIMIT 0,1", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor queryUnsent(SQLiteDatabase sQLiteDatabase, long j) {
        return sQLiteDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND status=2 ORDER BY ts", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor queryDeleted(SQLiteDatabase sQLiteDatabase, long j, boolean z) {
        int i = z ? 5 : 6;
        return sQLiteDatabase.rawQuery("SELECT seq FROM messages WHERE topic_id=" + j + " AND status=" + i + " ORDER BY ts", null);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0113 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean deleteOrMarkDeleted(android.database.sqlite.SQLiteDatabase r5, boolean r6, long r7, int r9, int r10, java.util.List<java.lang.Integer> r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.p041db.MessageDb.deleteOrMarkDeleted(android.database.sqlite.SQLiteDatabase, boolean, long, int, int, java.util.List, boolean):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean markDeleted(SQLiteDatabase sQLiteDatabase, long j, List<Integer> list, boolean z) {
        return deleteOrMarkDeleted(sQLiteDatabase, false, j, Integer.MAX_VALUE, 0, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean markDeleted(SQLiteDatabase sQLiteDatabase, long j, int i, int i2, boolean z) {
        return deleteOrMarkDeleted(sQLiteDatabase, false, j, i, i2, null, z);
    }

    public static boolean delete(SQLiteDatabase sQLiteDatabase, long j, int i, int i2) {
        return deleteOrMarkDeleted(sQLiteDatabase, true, j, i, i2, null, false);
    }

    public static boolean delete(SQLiteDatabase sQLiteDatabase, long j, List<Integer> list) {
        return deleteOrMarkDeleted(sQLiteDatabase, true, j, Integer.MAX_VALUE, 0, list, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean delete(SQLiteDatabase sQLiteDatabase, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        return sQLiteDatabase.delete(TABLE_NAME, sb.toString(), null) > 0;
    }

    public static boolean deleteAll(SQLiteDatabase sQLiteDatabase, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("topic_id=");
        sb.append(j);
        return sQLiteDatabase.delete(TABLE_NAME, sb.toString(), null) > 0;
    }

    public static long getLocalId(Cursor cursor) {
        if (cursor.isClosed()) {
            return -1L;
        }
        return cursor.getLong(0);
    }

    public static List<StoredMessage> loadAllOrderMessage(Topic topic) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return arrayList;
        }
        long j = storedTopic.f3953id;
        if (j < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
        }
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND (status<=4 OR status=8 )  ORDER BY ts DESC ,seq DESC ", null);
        while (rawQuery.moveToNext()) {
            arrayList.add(StoredMessage.readMessage(rawQuery));
        }
        rawQuery.close();
        return arrayList;
    }

    public static int deleteTopicMessage(Topic topic) {
        SQLiteDatabase writableDatabase = BaseDb.getInstance().getWritableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return 0;
        }
        long j = storedTopic.f3953id;
        if (j < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            return 0;
        }
        return writableDatabase.delete(TABLE_NAME, "topic_id=" + j, null);
    }

    public static StoredMessage loadMessageById(Topic topic, long j) {
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        long j2 = ((StoredTopic) topic.getLocal()).f3953id;
        StoredMessage storedMessage = null;
        if (j2 < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            return null;
        }
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j2 + " AND (status<=4 OR status=8 )  AND " + TransferTable.f7658b + "=" + j, null);
        if (rawQuery.moveToFirst()) {
            storedMessage = StoredMessage.readMessage(rawQuery);
        }
        rawQuery.close();
        return storedMessage;
    }

    public static int getCustomerMessageCount(String str) {
        Cursor rawQuery = BaseDb.getInstance().getReadableDatabase().rawQuery("SELECT count(*) count FROM messages WHERE work_order_id='" + str + "' AND (status<=4 OR status=8 ) ", null);
        int i = rawQuery.moveToFirst() ? rawQuery.getInt(rawQuery.getColumnIndex("count")) : 0;
        rawQuery.close();
        return i;
    }

    public static StoredMessageContainer loadCustomerMessage(String str, long j) {
        String str2;
        StoredMessageContainer storedMessageContainer = new StoredMessageContainer();
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        if (j != -1) {
            str2 = " AND ts<" + j;
        } else {
            str2 = "";
        }
        StoredMessage storedMessage = null;
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE work_order_id='" + str + "' AND (status<=4 OR status=8 ) " + str2 + " ORDER BY ts DESC ,seq DESC ", null);
        int i = 0;
        while (rawQuery.moveToNext()) {
            StoredMessage readMessage = StoredMessage.readMessage(rawQuery);
            if (storedMessage != null && !JCUtil.isSameDay(storedMessage.f3987ts, readMessage.f3987ts)) {
                StoredMessage storedMessage2 = new StoredMessage();
                storedMessage2.msgType = -100;
                storedMessage2.f3987ts = storedMessage.f3987ts;
                arrayList.add(storedMessage2);
            }
            if (readMessage.msgType != 21) {
                arrayList.add(readMessage);
            }
            i++;
            storedMessage = readMessage;
        }
        storedMessageContainer.setList(arrayList);
        storedMessageContainer.setMessageCount(i);
        rawQuery.close();
        return storedMessageContainer;
    }

    public static List<StoredMessage> loadAllChatMessage(Topic topic, long j, int i) {
        String str;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            return arrayList;
        }
        long j2 = storedTopic.f3953id;
        if (j2 < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            return arrayList;
        }
        String str2 = "";
        if (j != -1) {
            str = " AND ts<" + j;
        } else {
            str = str2;
        }
        if (i > 0) {
            str2 = " LIMIT 0," + i;
        }
        String str3 = "SELECT * FROM messages WHERE topic_id=" + j2 + " AND (status<=4 OR status=8 ) " + str + " ORDER BY ts DESC ,seq DESC " + str2;
        Log.d("loadAllChatMessage", "Sql=[" + str3 + "]");
        Cursor rawQuery = readableDatabase.rawQuery(str3, null);
        while (rawQuery.moveToNext()) {
            arrayList.add(StoredMessage.readMessage(rawQuery));
        }
        rawQuery.close();
        return arrayList;
    }

    public static StoredMessageContainer loadChatMessage(Topic topic, long j, int i) {
        String str;
        StoredMessageContainer storedMessageContainer = new StoredMessageContainer();
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        int i2 = 0;
        if (storedTopic == null) {
            storedMessageContainer.setList(arrayList);
            storedMessageContainer.setMessageCount(0);
            return storedMessageContainer;
        }
        long j2 = storedTopic.f3953id;
        if (j2 < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            storedMessageContainer.setList(arrayList);
            storedMessageContainer.setMessageCount(0);
        }
        if (j != -1) {
            str = " AND ts<" + j;
        } else {
            str = "";
        }
        StoredMessage storedMessage = null;
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j2 + " AND (status<=4 OR status=8 ) " + str + " ORDER BY ts DESC ,seq DESC  LIMIT 0," + i, null);
        while (rawQuery.moveToNext()) {
            StoredMessage readMessage = StoredMessage.readMessage(rawQuery);
            if (storedMessage != null && !JCUtil.isSameDay(storedMessage.f3987ts, readMessage.f3987ts)) {
                StoredMessage storedMessage2 = new StoredMessage();
                storedMessage2.msgType = -100;
                storedMessage2.f3987ts = storedMessage.f3987ts;
                arrayList.add(storedMessage2);
            }
            arrayList.add(readMessage);
            i2++;
            storedMessage = readMessage;
        }
        storedMessageContainer.setList(arrayList);
        storedMessageContainer.setMessageCount(i2);
        rawQuery.close();
        return storedMessageContainer;
    }

    public static StoredMessageContainer loadChatMessageByMessage(Topic topic, StoredMessage storedMessage) {
        StoredMessageContainer storedMessageContainer = new StoredMessageContainer();
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null) {
            storedMessageContainer.setList(arrayList);
            storedMessageContainer.setMessageCount(0);
            return storedMessageContainer;
        }
        long j = storedTopic.f3953id;
        if (j < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            storedMessageContainer.setList(arrayList);
            storedMessageContainer.setMessageCount(0);
            return storedMessageContainer;
        }
        long time = storedMessage.f3987ts.getTime();
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND (status<=4 OR status=8 )  AND ts>=" + time + " ORDER BY ts DESC ,seq DESC ", null);
        while (rawQuery.moveToNext()) {
            arrayList.add(StoredMessage.readMessage(rawQuery));
        }
        rawQuery.close();
        StoredMessage storedMessage2 = null;
        Cursor rawQuery2 = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND (status<=4 OR status=8 )  AND ts<" + time + " ORDER BY ts DESC ,seq DESC  LIMIT 0,10", null);
        int i = 0;
        while (rawQuery2.moveToNext()) {
            StoredMessage readMessage = StoredMessage.readMessage(rawQuery2);
            if (storedMessage2 != null && !JCUtil.isSameDay(storedMessage2.f3987ts, readMessage.f3987ts)) {
                StoredMessage storedMessage3 = new StoredMessage();
                storedMessage3.msgType = -100;
                storedMessage3.f3987ts = storedMessage2.f3987ts;
                arrayList.add(storedMessage3);
            }
            arrayList.add(readMessage);
            i++;
            storedMessage2 = readMessage;
        }
        rawQuery2.close();
        storedMessageContainer.setList(arrayList);
        storedMessageContainer.setMessageCount(i);
        return storedMessageContainer;
    }

    public static StoredMessage loadNewlyMessage(Topic topic) {
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        StoredMessage storedMessage = null;
        if (storedTopic == null) {
            return null;
        }
        long j = storedTopic.f3953id;
        if (j < 0) {
            Log.w(TAG, "Topic not found '" + topic + "'");
            return null;
        }
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM messages WHERE topic_id=" + j + " AND (status<=4 OR status=8) ORDER BY ts DESC ,seq DESC LIMIT 0,1", null);
        if (rawQuery.moveToFirst()) {
            storedMessage = StoredMessage.readMessage(rawQuery);
        }
        rawQuery.close();
        return storedMessage;
    }

    public static List<StoredMessage> loadSearch(String str) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = BaseDb.getInstance().getReadableDatabase();
        long accountId = BaseDb.getInstance().getAccountId();
        String str2 = "select * from messages m left join topics t on  m.topic_id=t._id where t.account_id=" + accountId + " and  (m.status<=4 or m.status=8 )  and  (t.name like 'grp%' or (t.user_type=3 and t.userId not NULL)  or  (t.user_type=5 and t.userId  not NULL) )  and m.content like " + ("'co.tinode.tinodesdk.model.Drafty;{\"txt\":\"%" + str + "%\",%'");
        Log.d("loadSearch", "Sql=[" + str2 + "]");
        Cursor rawQuery = readableDatabase.rawQuery(str2, null);
        while (rawQuery.moveToNext()) {
            StoredMessage readMessageSearch = StoredMessage.readMessageSearch(rawQuery);
            Log.d("loadSearch", readMessageSearch.content.txt + "" + readMessageSearch.msgType);
            if (readMessageSearch.msgType == 0) {
                if (!(readMessageSearch.content == null || readMessageSearch.content.txt == null || !readMessageSearch.content.txt.contains(str))) {
                    arrayList.add(readMessageSearch);
                }
            } else if (readMessageSearch.msgType == 50) {
                String jsonString = readMessageSearch.getJsonString("title");
                if (jsonString == null || !jsonString.contains(str)) {
                    String jsonString2 = readMessageSearch.getJsonString("content");
                    if (jsonString2 != null && jsonString2.contains(str)) {
                        arrayList.add(readMessageSearch);
                    }
                } else {
                    arrayList.add(readMessageSearch);
                }
            }
        }
        rawQuery.close();
        return arrayList;
    }

    public static long getId(Cursor cursor) {
        return cursor.getLong(0);
    }

    /* renamed from: co.tinode.tinodesdk.db.MessageDb$Loader */
    /* loaded from: classes2.dex */
    public static class Loader extends CursorLoader {
        SQLiteDatabase mDb = BaseDb.getInstance().getReadableDatabase();
        private String orderId;
        private int pageCount;
        private int pageSize;
        private long topicId;
        private int type;
        private String userId;
        private String workOrderId;

        public Loader(Context context, String str, int i, int i2, String str2, int i3, String str3) {
            super(context);
            Topic topic;
            if (!JCCoreHttpInterface.isNull(str2)) {
                topic = Cache.getTinode().getTopicOrder(str, str2);
            } else if (i3 == 0 || JCCoreHttpInterface.isNull(str3)) {
                topic = Cache.getTinode().getTopic(str);
            } else {
                topic = Cache.getTinode().getTopicChat(str, i3, str3);
            }
            this.topicId = ((StoredTopic) topic.getLocal()).f3953id;
            this.pageCount = i;
            this.pageSize = i2;
            this.orderId = str2;
            this.type = i3;
            this.userId = str3;
            if (this.topicId < 0) {
                Log.w(MessageDb.TAG, "Topic not found '" + topic + "'");
            }
        }

        public Loader(Context context, String str, int i, int i2, String str2) {
            super(context);
            Topic topic;
            if (!JCCoreHttpInterface.isNull(str2)) {
                topic = Cache.getTinode().getTopicWork(str, str2);
            } else {
                topic = Cache.getTinode().getTopic(str);
            }
            this.topicId = ((StoredTopic) topic.getLocal()).f3953id;
            this.pageCount = i;
            this.pageSize = i2;
            this.workOrderId = str2;
            if (this.topicId < 0) {
                Log.w(MessageDb.TAG, "Topic not found '" + topic + "'");
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.support.p019v4.content.CursorLoader, android.support.p019v4.content.AsyncTaskLoader
        public Cursor loadInBackground() {
            if (!JCCoreHttpInterface.isNull(this.orderId)) {
                return MessageDb.query(this.mDb, this.topicId, this.pageCount, this.pageSize);
            }
            if (!JCCoreHttpInterface.isNull(this.workOrderId)) {
                return MessageDb.queryByworkOrderId(this.mDb, this.workOrderId, this.pageCount, this.pageSize);
            }
            return MessageDb.query(this.mDb, this.topicId, this.pageCount, this.pageSize);
        }
    }
}
