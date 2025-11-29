package co.tinode.tinodesdk.p041db;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.Storage;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.User;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.Subscription;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* renamed from: co.tinode.tinodesdk.db.SqlStore */
/* loaded from: classes2.dex */
public class SqlStore implements Storage {
    private static final String TAG = "SqlStore";
    private BaseDb mDbh;
    private long mMyId = -1;
    private long mTimeAdjustment = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SqlStore(BaseDb baseDb) {
        this.mDbh = baseDb;
    }

    @Override // co.tinode.tinodesdk.Storage
    public String getMyUid() {
        return this.mDbh.getUid();
    }

    @Override // co.tinode.tinodesdk.Storage
    public void setMyUid(String str) {
        this.mDbh.setUid(str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public void updateDeviceToken(String str) {
        AccountDb.updateDeviceToken(this.mDbh.getWritableDatabase(), str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public String getDeviceToken() {
        return AccountDb.getDeviceToken(this.mDbh.getReadableDatabase());
    }

    @Override // co.tinode.tinodesdk.Storage
    public void setTimeAdjustment(long j) {
        this.mTimeAdjustment = j;
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean isReady() {
        return this.mDbh.isReady();
    }

    @Override // co.tinode.tinodesdk.Storage
    public void logout() {
        AccountDb.deactivateAll(this.mDbh.getWritableDatabase());
        this.mDbh.setUid(null);
    }

    @Override // co.tinode.tinodesdk.Storage
    public Topic[] topicGetAll(Tinode tinode) {
        Cursor query = TopicDb.query(this.mDbh.getReadableDatabase());
        if (query == null || !query.moveToFirst()) {
            return null;
        }
        Topic[] topicArr = new Topic[query.getCount()];
        int i = 0;
        while (true) {
            Topic readOne = TopicDb.readOne(tinode, query);
            StoredMessage storedMessage = (StoredMessage) getMessageNewlByTopic(readOne);
            if (storedMessage != null) {
                readOne.setContent(storedMessage.getSeqId(), storedMessage.content);
            }
            i++;
            topicArr[i] = readOne;
            if (!query.moveToNext()) {
                return topicArr;
            }
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public Topic topicGet(Tinode tinode, String str) {
        return TopicDb.readOne(this.mDbh.getReadableDatabase(), tinode, str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public long topicAdd(Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        return storedTopic == null ? TopicDb.insert(this.mDbh.getWritableDatabase(), topic) : storedTopic.f3953id;
    }

    @Override // co.tinode.tinodesdk.Storage
    public Topic readOneWorkOrderBig(Tinode tinode, String str) {
        return TopicDb.readOneWorkOrderBig(this.mDbh.getReadableDatabase(), tinode, str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public Topic readOneWorkOrderBig(Tinode tinode, long j, String str) {
        return TopicDb.readOneWorkOrderBig(this.mDbh.getReadableDatabase(), tinode, j, str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean topicUpdate(Topic topic) {
        return TopicDb.update(this.mDbh.getWritableDatabase(), topic);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean topicDelete(Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        boolean z = false;
        if (storedTopic != null) {
            Log.d(TAG, "deleting topic " + topic.getName() + ConstantUtils.PLACEHOLDER_STR_TWO + storedTopic.f3953id);
            SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                MessageDb.delete(writableDatabase, storedTopic.f3953id, 0, -1);
                SubscriberDb.deleteForTopic(writableDatabase, storedTopic.f3953id);
                TopicDb.delete(writableDatabase, storedTopic.f3953id);
                writableDatabase.setTransactionSuccessful();
                z = true;
            } catch (SQLException unused) {
            }
            writableDatabase.endTransaction();
        }
        return z;
    }

    @Override // co.tinode.tinodesdk.Storage
    public Storage.Range getCachedMessagesRange(Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic != null) {
            return new Storage.Range(storedTopic.minLocalSeq, storedTopic.maxLocalSeq);
        }
        return null;
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean setRead(Topic topic, int i) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null || storedTopic.f3953id <= 0) {
            return false;
        }
        return TopicDb.updateRead(this.mDbh.getWritableDatabase(), storedTopic.f3953id, i);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean setReadLocal(Topic topic, int i) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null || storedTopic.f3953id <= 0) {
            return false;
        }
        return TopicDb.updateReadLocal(this.mDbh.getWritableDatabase(), storedTopic.f3953id, i);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean setRecv(Topic topic, int i) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null || storedTopic.f3953id <= 0) {
            return false;
        }
        return TopicDb.updateRecv(this.mDbh.getWritableDatabase(), storedTopic.f3953id, i);
    }

    @Override // co.tinode.tinodesdk.Storage
    public long subAdd(Topic topic, Subscription subscription) {
        return SubscriberDb.insert(this.mDbh.getWritableDatabase(), ((StoredTopic) topic.getLocal()).f3953id, 4, subscription);
    }

    @Override // co.tinode.tinodesdk.Storage
    public long subNew(Topic topic, Subscription subscription) {
        return SubscriberDb.insert(this.mDbh.getWritableDatabase(), ((StoredTopic) topic.getLocal()).f3953id, 2, subscription);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean subUpdate(Topic topic, Subscription subscription) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        if (storedSubscription == null || storedSubscription.f3952id <= 0) {
            return false;
        }
        return SubscriberDb.update(this.mDbh.getWritableDatabase(), subscription);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean subDelete(Topic topic, Subscription subscription) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        if (storedSubscription == null || storedSubscription.f3952id <= 0) {
            return false;
        }
        return SubscriberDb.delete(this.mDbh.getWritableDatabase(), storedSubscription.f3952id);
    }

    @Override // co.tinode.tinodesdk.Storage
    public Collection<Subscription> getSubscriptions(Topic topic) {
        Cursor query = SubscriberDb.query(this.mDbh.getReadableDatabase(), StoredTopic.getId(topic));
        if (query == null) {
            return null;
        }
        Collection<Subscription> readAll = SubscriberDb.readAll(query);
        query.close();
        return readAll;
    }

    @Override // co.tinode.tinodesdk.Storage
    public User userGet(String str) {
        return UserDb.readOne(this.mDbh.getReadableDatabase(), str);
    }

    @Override // co.tinode.tinodesdk.Storage
    public List<User> userGetAll() {
        return UserDb.readAll(this.mDbh.getReadableDatabase());
    }

    @Override // co.tinode.tinodesdk.Storage
    public long userAdd(User user) {
        long insert = UserDb.insert(this.mDbh.getWritableDatabase(), user);
        if (insert > 0) {
            Cache.getTinode().registerUser(UserDb.readOne(this.mDbh.getReadableDatabase(), insert));
        }
        return insert;
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean userUpdate(User user) {
        return UserDb.update(this.mDbh.getWritableDatabase(), user);
    }

    /* JADX WARN: Finally extract failed */
    @Override // co.tinode.tinodesdk.Storage
    public long msgReceived(Topic topic, Subscription subscription, MsgServerData msgServerData) {
        long j;
        long j2;
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        StoredSubscription storedSubscription = subscription != null ? (StoredSubscription) subscription.getLocal() : null;
        if (storedSubscription == null) {
            Log.d(TAG, "Message from an unknown subscriber " + msgServerData.from);
            j2 = ((StoredTopic) topic.getLocal()).f3953id;
            j = UserDb.getId(writableDatabase, msgServerData.from);
            if (j < 0) {
                if (subscription != null) {
                    j = UserDb.insert(writableDatabase, subscription);
                    if (j > 0) {
                        Cache.getTinode().registerUser(UserDb.readOne(this.mDbh.getReadableDatabase(), j));
                    }
                } else {
                    j = UserDb.insert(writableDatabase, msgServerData.from, msgServerData.f3987ts, null);
                    if (j > 0) {
                        Cache.getTinode().registerUser(UserDb.readOne(this.mDbh.getReadableDatabase(), j));
                    }
                }
            }
        } else {
            j2 = storedSubscription.topicId;
            j = storedSubscription.userId;
        }
        if (j2 < 0 || j < 0) {
            Log.d(TAG, "Failed to save message, topicId=" + j2 + ", userId=" + j);
            return -1L;
        }
        StoredMessage storedMessage = new StoredMessage(msgServerData);
        storedMessage.topicId = j2;
        storedMessage.userId = j;
        try {
            try {
                writableDatabase.beginTransaction();
                storedMessage.f3951id = MessageDb.insert(writableDatabase, topic, storedMessage);
                if (storedMessage.f3951id > 0 && TopicDb.msgReceived(writableDatabase, topic, storedMessage.f3987ts, storedMessage.seq)) {
                    writableDatabase.setTransactionSuccessful();
                }
            } catch (SQLException e) {
                Log.d(TAG, "Failed to save message", e);
            }
            writableDatabase.endTransaction();
            return storedMessage.f3951id;
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    private long insertMessage(Topic topic, Drafty drafty, int i) {
        StoredMessage storedMessage = new StoredMessage();
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        storedMessage.topic = topic.getName();
        storedMessage.from = getMyUid();
        storedMessage.f3987ts = new Date(new Date().getTime() + this.mTimeAdjustment);
        storedMessage.seq = 0;
        storedMessage.status = i;
        storedMessage.content = drafty;
        storedMessage.topicId = ((StoredTopic) topic.getLocal()).f3953id;
        if (this.mMyId < 0) {
            this.mMyId = UserDb.getId(writableDatabase, storedMessage.from);
            if (this.mMyId < 0) {
                this.mMyId = UserDb.insert(this.mDbh.getWritableDatabase(), storedMessage.from, null, null);
                if (this.mMyId > 0) {
                    Cache.getTinode().registerUser(UserDb.readOne(this.mDbh.getReadableDatabase(), this.mMyId));
                }
            }
        }
        storedMessage.userId = this.mMyId;
        storedMessage.orderId = topic.getOrderId();
        storedMessage.type = drafty.getType().intValue();
        storedMessage.workOrderId = drafty.getWorkOrderId();
        return MessageDb.insert(writableDatabase, topic, storedMessage);
    }

    @Override // co.tinode.tinodesdk.Storage
    public long msgSend(Topic topic, Drafty drafty) {
        return insertMessage(topic, drafty, 3);
    }

    @Override // co.tinode.tinodesdk.Storage
    public long msgDraft(Topic topic, Drafty drafty) {
        return insertMessage(topic, drafty, 1);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDraftUpdate(Topic topic, long j, Drafty drafty) {
        return MessageDb.updateStatusAndContent(this.mDbh.getWritableDatabase(), j, 0, drafty);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgReady(Topic topic, long j, Drafty drafty) {
        return MessageDb.updateStatusAndContent(this.mDbh.getWritableDatabase(), j, 2, drafty);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgSyncing(Topic topic, long j, boolean z) {
        return MessageDb.updateStatusAndContent(this.mDbh.getWritableDatabase(), j, z ? 3 : 2, null);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgSyncFail(Topic topic, long j) {
        return MessageDb.updateStatusAndContent(this.mDbh.getWritableDatabase(), j, 8, null);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDiscard(Topic topic, long j) {
        return MessageDb.delete(this.mDbh.getWritableDatabase(), j);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDelivered(Topic topic, long j, Date date, int i, boolean z) {
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        boolean z2 = false;
        try {
            try {
                writableDatabase.beginTransaction();
                if (MessageDb.delivered(this.mDbh.getWritableDatabase(), j, date, i, z) && TopicDb.msgReceived(writableDatabase, topic, date, i)) {
                    writableDatabase.setTransactionSuccessful();
                    z2 = true;
                }
            } catch (SQLException e) {
                Log.d(TAG, "Exception while updating message", e);
            }
            return z2;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgMarkToDelete(Topic topic, int i, int i2, boolean z) {
        return MessageDb.markDeleted(this.mDbh.getWritableDatabase(), ((StoredTopic) topic.getLocal()).f3953id, i, i2, z);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgMarkToDelete(Topic topic, List<Integer> list, boolean z) {
        return MessageDb.markDeleted(this.mDbh.getWritableDatabase(), ((StoredTopic) topic.getLocal()).f3953id, list, z);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDelete(Topic topic, int i, int i2, int i3) {
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        boolean z = false;
        try {
            try {
                writableDatabase.beginTransaction();
                if (TopicDb.msgDeleted(writableDatabase, topic, i) && MessageDb.delete(this.mDbh.getWritableDatabase(), storedTopic.f3953id, i2, i3)) {
                    writableDatabase.setTransactionSuccessful();
                    z = true;
                }
            } catch (SQLException e) {
                Log.d(TAG, "Exception while deleting message range", e);
            }
            return z;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDelete(Topic topic) {
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        boolean z = false;
        try {
            try {
                writableDatabase.beginTransaction();
                if (MessageDb.deleteAll(this.mDbh.getWritableDatabase(), storedTopic.f3953id)) {
                    writableDatabase.setTransactionSuccessful();
                    z = true;
                }
            } catch (SQLException e) {
                Log.d(TAG, "Exception while deleting message range", e);
            }
            return z;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDelete(Topic topic, int i) {
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        boolean z = false;
        try {
            try {
                writableDatabase.beginTransaction();
                if (TopicDb.msgDeleted(writableDatabase, topic, i) && MessageDb.deleteAll(this.mDbh.getWritableDatabase(), storedTopic.f3953id)) {
                    writableDatabase.setTransactionSuccessful();
                    z = true;
                }
            } catch (SQLException e) {
                Log.d(TAG, "Exception while deleting message range", e);
            }
            return z;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgDelete(Topic topic, int i, List<Integer> list) {
        SQLiteDatabase writableDatabase = this.mDbh.getWritableDatabase();
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        boolean z = false;
        try {
            try {
                writableDatabase.beginTransaction();
                if (TopicDb.msgDeleted(writableDatabase, topic, i) && MessageDb.delete(this.mDbh.getWritableDatabase(), storedTopic.f3953id, list)) {
                    writableDatabase.setTransactionSuccessful();
                    z = true;
                }
            } catch (SQLException e) {
                Log.d(TAG, "Exception while deleting message list", e);
            }
            return z;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgRecvByRemote(Subscription subscription, int i) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        if (storedSubscription == null || storedSubscription.f3952id <= 0) {
            return false;
        }
        return SubscriberDb.updateRecv(this.mDbh.getWritableDatabase(), storedSubscription.f3952id, i);
    }

    @Override // co.tinode.tinodesdk.Storage
    public boolean msgReadByRemote(Subscription subscription, int i) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        if (storedSubscription == null || storedSubscription.f3952id <= 0) {
            return false;
        }
        return SubscriberDb.updateRead(this.mDbh.getWritableDatabase(), storedSubscription.f3952id, i);
    }

    @Override // co.tinode.tinodesdk.Storage
    public <T extends Storage.Message> T getMessageById(Topic topic, long j) {
        Cursor messageById = MessageDb.getMessageById(this.mDbh.getReadableDatabase(), j);
        if (messageById == null || !messageById.moveToFirst()) {
            return null;
        }
        StoredMessage readMessage = StoredMessage.readMessage(messageById);
        messageById.close();
        return readMessage;
    }

    @Override // co.tinode.tinodesdk.Storage
    public <T extends Storage.Message> T getMessageNewlByTopic(Topic topic) {
        Cursor messageNewlyByTopic;
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        long j = storedTopic == null ? -1L : storedTopic.f3953id;
        if (j < 1 || (messageNewlyByTopic = MessageDb.getMessageNewlyByTopic(this.mDbh.getReadableDatabase(), j)) == null || !messageNewlyByTopic.moveToFirst()) {
            return null;
        }
        StoredMessage readMessage = StoredMessage.readMessage(messageNewlyByTopic);
        messageNewlyByTopic.close();
        return readMessage;
    }

    /* JADX WARN: Incorrect return type in method signature: <R::Ljava/util/Iterator<Lco/tinode/tinodesdk/Storage$Message;>;:Ljava/io/Closeable;>(Lco/tinode/tinodesdk/Topic;)TR; */
    @Override // co.tinode.tinodesdk.Storage
    public Iterator getQueuedMessages(Topic topic) {
        Cursor queryUnsent;
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null || storedTopic.f3953id <= 0 || (queryUnsent = MessageDb.queryUnsent(this.mDbh.getReadableDatabase(), storedTopic.f3953id)) == null) {
            return null;
        }
        return new MessageList(queryUnsent);
    }

    @Override // co.tinode.tinodesdk.Storage
    public List<Integer> getQueuedMessageDeletes(Topic topic, boolean z) {
        Cursor queryDeleted;
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic == null || storedTopic.f3953id <= 0 || (queryDeleted = MessageDb.queryDeleted(this.mDbh.getReadableDatabase(), storedTopic.f3953id, z)) == null || !queryDeleted.moveToFirst()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(queryDeleted.getCount());
        do {
            arrayList.add(Integer.valueOf(StoredMessage.readSeqId(queryDeleted)));
        } while (queryDeleted.moveToNext());
        queryDeleted.close();
        return arrayList;
    }

    /* renamed from: co.tinode.tinodesdk.db.SqlStore$MessageList */
    /* loaded from: classes2.dex */
    private static class MessageList implements Closeable, Iterator<Storage.Message> {
        private Cursor mCursor;

        MessageList(Cursor cursor) {
            this.mCursor = cursor;
            this.mCursor.moveToFirst();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.mCursor.close();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.mCursor.isAfterLast();
        }

        @Override // java.util.Iterator
        /* renamed from: next */
        public Storage.Message next2() {
            StoredMessage readMessage = StoredMessage.readMessage(this.mCursor);
            this.mCursor.moveToNext();
            return readMessage;
        }
    }
}
