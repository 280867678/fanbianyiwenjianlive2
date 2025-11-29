package co.tinode.tinodesdk;

import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.Subscription;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public interface Storage {

    /* loaded from: classes3.dex */
    public interface Message {
        Object getContent();

        long getId();

        int getSeqId();

        boolean isDeleted();

        boolean isDeleted(boolean z);

        boolean isDraft();

        boolean isReady();

        boolean isSynced();
    }

    Range getCachedMessagesRange(Topic topic);

    String getDeviceToken();

    <T extends Message> T getMessageById(Topic topic, long j);

    <T extends Message> T getMessageNewlByTopic(Topic topic);

    String getMyUid();

    List<Integer> getQueuedMessageDeletes(Topic topic, boolean z);

    /* JADX WARN: Incorrect return type in method signature: <T::Ljava/util/Iterator<Lco/tinode/tinodesdk/Storage$Message;>;:Ljava/io/Closeable;>(Lco/tinode/tinodesdk/Topic;)TT; */
    Iterator getQueuedMessages(Topic topic);

    Collection<Subscription> getSubscriptions(Topic topic);

    boolean isReady();

    void logout();

    boolean msgDelete(Topic topic);

    boolean msgDelete(Topic topic, int i);

    boolean msgDelete(Topic topic, int i, int i2, int i3);

    boolean msgDelete(Topic topic, int i, List<Integer> list);

    boolean msgDelivered(Topic topic, long j, Date date, int i, boolean z);

    boolean msgDiscard(Topic topic, long j);

    long msgDraft(Topic topic, Drafty drafty);

    boolean msgDraftUpdate(Topic topic, long j, Drafty drafty);

    boolean msgMarkToDelete(Topic topic, int i, int i2, boolean z);

    boolean msgMarkToDelete(Topic topic, List<Integer> list, boolean z);

    boolean msgReadByRemote(Subscription subscription, int i);

    boolean msgReady(Topic topic, long j, Drafty drafty);

    long msgReceived(Topic topic, Subscription subscription, MsgServerData msgServerData);

    boolean msgRecvByRemote(Subscription subscription, int i);

    long msgSend(Topic topic, Drafty drafty);

    boolean msgSyncFail(Topic topic, long j);

    boolean msgSyncing(Topic topic, long j, boolean z);

    Topic readOneWorkOrderBig(Tinode tinode, long j, String str);

    Topic readOneWorkOrderBig(Tinode tinode, String str);

    void setMyUid(String str);

    boolean setRead(Topic topic, int i);

    boolean setReadLocal(Topic topic, int i);

    boolean setRecv(Topic topic, int i);

    void setTimeAdjustment(long j);

    long subAdd(Topic topic, Subscription subscription);

    boolean subDelete(Topic topic, Subscription subscription);

    long subNew(Topic topic, Subscription subscription);

    boolean subUpdate(Topic topic, Subscription subscription);

    long topicAdd(Topic topic);

    boolean topicDelete(Topic topic);

    Topic topicGet(Tinode tinode, String str);

    Topic[] topicGetAll(Tinode tinode);

    boolean topicUpdate(Topic topic);

    void updateDeviceToken(String str);

    long userAdd(User user);

    User userGet(String str);

    List<User> userGetAll();

    boolean userUpdate(User user);

    /* loaded from: classes2.dex */
    public static class Range {
        int max;
        int min;

        public Range(int i, int i2) {
            this.min = i;
            this.max = i2;
        }
    }
}
