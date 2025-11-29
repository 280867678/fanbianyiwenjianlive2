package co.tinode.tinodesdk;

import android.util.Log;
import co.tinode.tinodesdk.LocalData;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Storage;
import co.tinode.tinodesdk.model.AccessChange;
import co.tinode.tinodesdk.model.Acs;
import co.tinode.tinodesdk.model.AcsHelper;
import co.tinode.tinodesdk.model.Defacs;
import co.tinode.tinodesdk.model.Description;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.GroupMenberBean;
import co.tinode.tinodesdk.model.GroupMeta;
import co.tinode.tinodesdk.model.LastSeen;
import co.tinode.tinodesdk.model.MetaSetDesc;
import co.tinode.tinodesdk.model.MetaSetSub;
import co.tinode.tinodesdk.model.MsgDelRange;
import co.tinode.tinodesdk.model.MsgGetMeta;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.MsgSetMeta;
import co.tinode.tinodesdk.model.PromisedMessage;
import co.tinode.tinodesdk.model.Sender;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;
import co.tinode.tinodesdk.model.VCard;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes3.dex */
public class Topic<DP, DR, SP, SR> implements LocalData, Comparable<Topic> {
    private static final String TAG = "tinodesdk.Topic";
    protected String fastId;
    protected GroupMeta groupMeta;
    protected boolean mAttached;
    protected Description<DP, DR> mDesc;
    protected long mLastKeyPress;
    protected LastSeen mLastSeen;
    protected JcTopicListener<DP, DR, SP, SR> mListener;
    private LocalData.Payload mLocal;
    protected int mMaxDel;
    protected String mName;
    protected boolean mOnline;
    Storage mStore;
    protected HashMap<String, Subscription<SP, SR>> mSubs;
    protected Date mSubsUpdated;
    protected String[] mTags;
    protected Tinode mTinode;
    protected String orderId;
    protected Queue<Long> sendQueue;
    protected Queue<Long> sendQueueSuccess;
    protected String userId;
    protected int userType;
    protected String workOrderId;

    /* loaded from: classes3.dex */
    public static class JcTopicListener<DP, DR, SP, SR> {
        public void onAllMessagesReceived(Integer num) {
        }

        public void onContUpdate(Subscription<SP, SR> subscription) {
        }

        public void onData(MsgServerData msgServerData) {
        }

        public void onInfo(MsgServerInfo msgServerInfo) {
        }

        public void onLeave(boolean z, int i, String str) {
        }

        public void onMeta(MsgServerMeta<DP, DR, SP, SR> msgServerMeta) {
        }

        public void onMetaDesc(Description<DP, DR> description) {
        }

        public void onMetaSub(Subscription<SP, SR> subscription) {
        }

        public void onMetaTags(String[] strArr) {
        }

        public void onOnline(boolean z) {
        }

        public void onPres(MsgServerPres msgServerPres) {
        }

        public void onSubsUpdated() {
        }

        public void onSubscribe(int i, String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public enum NoteType {
        READ,
        RECV
    }

    public long getFriendId() {
        return 0L;
    }

    public boolean isArchived() {
        return false;
    }

    public void setCachedMessageRange(Storage.Range range) {
    }

    /* loaded from: classes2.dex */
    public enum TopicType {
        ME(1),
        FND(2),
        GRP(4),
        P2P(8),
        USER(12),
        SYSTEM(3),
        UNKNOWN(0),
        ANY(15);
        
        private int val;

        TopicType(int i) {
            this.val = i;
        }

        public int val() {
            return this.val;
        }

        public boolean compare(TopicType topicType) {
            return (topicType.val & this.val) != 0;
        }
    }

    public Queue<Long> getSendQueue() {
        return this.sendQueue;
    }

    public void setSendQueue(Queue<Long> queue) {
        this.sendQueue = queue;
    }

    public Queue<Long> getSendQueueSuccess() {
        return this.sendQueueSuccess;
    }

    public void setSendQueueSuccess(Queue<Long> queue) {
        this.sendQueueSuccess = queue;
    }

    public boolean comtainsSendingKey(long j) {
        Queue<Long> queue = this.sendQueue;
        if (queue == null) {
            return false;
        }
        return queue.contains(Long.valueOf(j));
    }

    public boolean removeSendingkey(long j) {
        Queue<Long> queue = this.sendQueue;
        if (queue == null) {
            return false;
        }
        try {
            return queue.remove(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addSendingkey(long j) {
        Queue<Long> queue = this.sendQueue;
        if (queue == null) {
            return false;
        }
        return queue.offer(Long.valueOf(j));
    }

    public void cleanSendingkey() {
        Queue<Long> queue = this.sendQueue;
        if (queue != null) {
            queue.clear();
            Queue<Long> queue2 = this.sendQueueSuccess;
            if (queue2 != null) {
                queue2.clear();
            }
        }
    }

    public boolean comtainsSendingSuccessKey(long j) {
        Queue<Long> queue = this.sendQueueSuccess;
        if (queue == null) {
            return false;
        }
        return queue.contains(Long.valueOf(j));
    }

    public boolean addSendingSuccesskey(long j) {
        Queue<Long> queue = this.sendQueueSuccess;
        if (queue == null) {
            return false;
        }
        return queue.offer(Long.valueOf(j));
    }

    public void print(String str) {
        Log.e("打印主题", str + ConstantUtils.PLACEHOLDER_STR_ONE + getName() + "/" + getOrderId() + "" + getWorkOrderId() + "/" + getUserType() + "/" + getUserId() + "/content=" + getContent() + " / seq=" + getSeq() + "/recv=" + getRecv() + "/read=" + getRead() + "/touched=" + getTouched() + "/update=" + getUpdated() + "/msgtime=" + getMsgTime() + "/" + getSubs().size());
    }

    public Drafty getNewlyMessage() {
        if (this.mDesc.content instanceof Drafty) {
            return (Drafty) this.mDesc.content;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, Subscription<SP, SR> subscription) {
        this.sendQueue = new LinkedList();
        this.sendQueueSuccess = new LinkedList();
        this.mStore = null;
        this.mSubs = null;
        this.mSubsUpdated = null;
        this.mAttached = false;
        this.mListener = null;
        this.mLastKeyPress = 0L;
        this.mLocal = null;
        this.mOnline = false;
        this.mLastSeen = null;
        this.mMaxDel = 0;
        this.mTinode = tinode;
        setName(subscription.topic);
        setOrderId(subscription.orderId);
        setWorkOrderId(subscription.workOrderId);
        setUserType(subscription.type);
        setUserId(subscription.userId);
        this.mDesc = new Description<>();
        this.mDesc.merge(subscription);
        if (subscription.online != null) {
            this.mOnline = subscription.online.booleanValue();
        }
        setContent(subscription.seq, subscription.content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, String str, Description<DP, DR> description) {
        this.sendQueue = new LinkedList();
        this.sendQueueSuccess = new LinkedList();
        this.mStore = null;
        this.mSubs = null;
        this.mSubsUpdated = null;
        this.mAttached = false;
        this.mListener = null;
        this.mLastKeyPress = 0L;
        this.mLocal = null;
        this.mOnline = false;
        this.mLastSeen = null;
        this.mMaxDel = 0;
        this.mTinode = tinode;
        setName(str);
        this.mDesc = new Description<>();
        this.mDesc.merge(description);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, String str, JcTopicListener<DP, DR, SP, SR> jcTopicListener) {
        this.sendQueue = new LinkedList();
        this.sendQueueSuccess = new LinkedList();
        this.mStore = null;
        this.mSubs = null;
        this.mSubsUpdated = null;
        this.mAttached = false;
        this.mListener = null;
        this.mLastKeyPress = 0L;
        this.mLocal = null;
        this.mOnline = false;
        this.mLastSeen = null;
        this.mMaxDel = 0;
        this.mTinode = tinode;
        setName(str);
        this.mDesc = new Description<>();
        setListener(jcTopicListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, String str, String str2, int i, String str3, JcTopicListener<DP, DR, SP, SR> jcTopicListener) {
        this.sendQueue = new LinkedList();
        this.sendQueueSuccess = new LinkedList();
        this.mStore = null;
        this.mSubs = null;
        this.mSubsUpdated = null;
        this.mAttached = false;
        this.mListener = null;
        this.mLastKeyPress = 0L;
        this.mLocal = null;
        this.mOnline = false;
        this.mLastSeen = null;
        this.mMaxDel = 0;
        this.mTinode = tinode;
        setName(str);
        setOrderId(str2);
        setUserType(i);
        setUserId(str3);
        this.mDesc = new Description<>();
        setListener(jcTopicListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, String str, String str2, JcTopicListener<DP, DR, SP, SR> jcTopicListener) {
        this.sendQueue = new LinkedList();
        this.sendQueueSuccess = new LinkedList();
        this.mStore = null;
        this.mSubs = null;
        this.mSubsUpdated = null;
        this.mAttached = false;
        this.mListener = null;
        this.mLastKeyPress = 0L;
        this.mLocal = null;
        this.mOnline = false;
        this.mLastSeen = null;
        this.mMaxDel = 0;
        this.mTinode = tinode;
        setName(str);
        setWorkOrderId(str2);
        this.mDesc = new Description<>();
        setListener(jcTopicListener);
    }

    public long getGroupId() {
        try {
            VCard vCard = (VCard) getPub();
            if (vCard != null && !JCCoreHttpInterface.isNull(vCard.appuid)) {
                return Long.parseLong(vCard.appuid);
            }
            GroupMeta groupMeta = this.groupMeta;
            if (groupMeta == null || groupMeta.getGroup() == null) {
                return 0L;
            }
            return this.groupMeta.getGroup().getId();
        } catch (Exception unused) {
            GroupMeta groupMeta2 = this.groupMeta;
            if (groupMeta2 == null || groupMeta2.getGroup() == null) {
                return 0L;
            }
            return this.groupMeta.getGroup().getId();
        }
    }

    public String getGroupName() {
        VCard vCard = (VCard) getPub();
        return vCard != null ? JCCoreHttpInterface.isNull(vCard.f3996fn) ? JCCoreHttpInterface.isNull(vCard.name) ? "" : vCard.name : vCard.f3996fn : "";
    }

    public String getGroupPhoto() {
        VCard vCard = (VCard) getPub();
        return (vCard == null || vCard.photo == null || vCard.photo.url == null) ? "" : vCard.photo.url;
    }

    public String getFriendName() {
        VCard vCard = (VCard) getPub();
        return vCard != null ? JCCoreHttpInterface.isNull(vCard.f3996fn) ? JCCoreHttpInterface.isNull(vCard.name) ? "" : vCard.name : vCard.f3996fn : "";
    }

    public String getFriendPhoto() {
        VCard vCard = (VCard) getPub();
        return (vCard == null || vCard.photo == null || vCard.photo.url == null) ? "" : vCard.photo.url;
    }

    public Description<DP, DR> getmDesc() {
        return this.mDesc;
    }

    public void setmDesc(Description<DP, DR> description) {
        this.mDesc = description;
    }

    public HashMap<String, Subscription<SP, SR>> getmSubs() {
        return this.mSubs;
    }

    public GroupMeta getGroupMeta() {
        return this.groupMeta;
    }

    public void setGroupMeta(GroupMeta groupMeta) {
        this.groupMeta = groupMeta;
    }

    public String getFastId() {
        return this.fastId;
    }

    public void setFastId(String str) {
        this.fastId = str;
    }

    public void loadCacheGroupMeta() {
        GroupMeta groupMeta;
        String str = "groupmeta_" + getName() + AbstractC17582d.f55805a + JCCoreInterface.getInstance().getJcCoreUserData().getId();
        String str2 = "" + SPUtils.getData(str, "");
        if (!JCCoreHttpInterface.isNull(str2) && (groupMeta = (GroupMeta) new Gson().fromJson(str2, new TypeToken<GroupMeta>() { // from class: co.tinode.tinodesdk.Topic.1
        }.getType())) != null) {
            this.groupMeta = groupMeta;
        }
    }

    public void saveCacheGroupMeta() {
        if (this.groupMeta != null) {
            SPUtils.putData("groupmeta_" + getName() + AbstractC17582d.f55805a + JCCoreInterface.getInstance().getJcCoreUserData().getId(), new Gson().toJson(this.groupMeta));
        }
    }

    public List<GroupMenberBean> getMenberList() {
        if (this.groupMeta == null) {
            this.groupMeta = new GroupMeta();
        }
        if (this.groupMeta.getGroupMenbers() == null) {
            this.groupMeta.setGroupMenbers(new ArrayList());
        }
        return this.groupMeta.getGroupMenbers();
    }

    public List<GroupMenberBean> getMenberMgr() {
        ArrayList arrayList = new ArrayList();
        GroupMeta groupMeta = this.groupMeta;
        if (!(groupMeta == null || groupMeta.getGroupMenbers() == null)) {
            for (GroupMenberBean groupMenberBean : this.groupMeta.getGroupMenbers()) {
                if (groupMenberBean.getMembership() == 2) {
                    arrayList.add(groupMenberBean);
                }
            }
        }
        return arrayList;
    }

    public int getMembership() {
        GroupMeta groupMeta = this.groupMeta;
        if (groupMeta == null || groupMeta.getGroup() == null) {
            return 0;
        }
        return this.groupMeta.getGroup().getMembership();
    }

    public List<GroupMenberBean> getMenberNormal() {
        ArrayList arrayList = new ArrayList();
        GroupMeta groupMeta = this.groupMeta;
        if (!(groupMeta == null || groupMeta.getGroupMenbers() == null)) {
            for (GroupMenberBean groupMenberBean : this.groupMeta.getGroupMenbers()) {
                if (groupMenberBean.getMembership() == 3) {
                    arrayList.add(groupMenberBean);
                }
            }
        }
        return arrayList;
    }

    public int getMenberCount() {
        GroupMeta groupMeta = this.groupMeta;
        if (groupMeta == null || groupMeta.getGroupMenbers() == null) {
            return 0;
        }
        return this.groupMeta.getGroupMenbers().size();
    }

    public boolean deleteMenberById(long j) {
        GroupMeta groupMeta = this.groupMeta;
        if (groupMeta != null && groupMeta.getGroupMenbers() != null) {
            Iterator<GroupMenberBean> it2 = this.groupMeta.getGroupMenbers().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                GroupMenberBean next = it2.next();
                if (next.getId() == j) {
                    this.groupMeta.getGroupMenbers().remove(next);
                    break;
                }
            }
        }
        return false;
    }

    public boolean setMenberMgr(long j, int i) {
        GroupMeta groupMeta = this.groupMeta;
        if (!(groupMeta == null || groupMeta.getGroupMenbers() == null)) {
            for (GroupMenberBean groupMenberBean : this.groupMeta.getGroupMenbers()) {
                if (groupMenberBean.getId() == j) {
                    groupMenberBean.setMembership(i);
                    return true;
                }
            }
        }
        return false;
    }

    public void setGroupDetail(GroupBean groupBean) {
        if (this.groupMeta == null) {
            this.groupMeta = new GroupMeta();
        }
        if (groupBean != null) {
            this.groupMeta.setGroup(groupBean);
            saveCacheGroupMeta();
        }
    }

    public void setMenberList(List<GroupMenberBean> list) {
        if (this.groupMeta == null) {
            this.groupMeta = new GroupMeta();
        }
        if (list != null) {
            this.groupMeta.setGroupMenbers(list);
        }
        for (GroupMenberBean groupMenberBean : this.groupMeta.getGroupMenbers()) {
            Subscription<SP, SR> subscription = getSubscription(Tinode.TOPIC_USR_PREFIX + groupMenberBean.getTinodeIdEncode());
            VCard vCard = (VCard) subscription.pub;
            if (vCard == null) {
                vCard = new VCard();
            }
            vCard.appuid = "" + groupMenberBean.getId();
            vCard.f3996fn = groupMenberBean.getNickname();
            vCard.name = groupMenberBean.getName();
            if (vCard.photo == null) {
                vCard.photo = new VCard.Photo();
            }
            vCard.photo.url = groupMenberBean.getLogo();
            this.mTinode.updateUser(subscription);
        }
        saveCacheGroupMeta();
    }

    public void updateUser(Subscription subscription) {
        Tinode tinode = this.mTinode;
        if (tinode != null) {
            tinode.updateUser(subscription);
        }
    }

    public List<Subscription> getSubs() {
        ArrayList arrayList = new ArrayList();
        if (getmSubs() == null) {
            return arrayList;
        }
        for (Map.Entry<String, Subscription<SP, SR>> entry : getmSubs().entrySet()) {
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }

    public void setmSubs(HashMap<String, Subscription<SP, SR>> hashMap) {
        this.mSubs = hashMap;
    }

    public void updateVCard(String str, String str2, String str3) {
        VCard vCard = (VCard) getPub();
        if (vCard == null) {
            vCard = new VCard();
        }
        if (str != null) {
            vCard.appuid = str;
        }
        if (str2 != null) {
            vCard.f3996fn = str2;
        }
        if (str3 != null) {
            if (vCard.photo == null) {
                vCard.photo = new VCard.Photo();
            }
            vCard.photo.url = str3;
        }
        setPub(vCard);
        Storage storage = this.mStore;
        if (storage != null) {
            storage.topicUpdate(this);
        }
    }

    public int getUserType() {
        return this.userType;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getWorkOrderId() {
        return this.workOrderId;
    }

    public void setWorkOrderId(String str) {
        this.workOrderId = str;
    }

    public Object getContent() {
        return this.mDesc.content;
    }

    public void setContent(long j, Object obj) {
        if (j >= this.mDesc.contentSeq || this.mDesc.contentSeq >= 2000000000) {
            Description<DP, DR> description = this.mDesc;
            description.contentSeq = j;
            description.content = obj;
        }
    }

    public void removeContent() {
        this.mDesc.content = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Topic(Tinode tinode, JcTopicListener<DP, DR, SP, SR> jcTopicListener) {
        this(tinode, "new" + tinode.nextUniqueString(), jcTopicListener);
    }

    public void setTypes(JavaType javaType, JavaType javaType2, JavaType javaType3, JavaType javaType4) {
        this.mTinode.setTypeOfMetaPacket(this.mName, javaType, javaType2, javaType3, javaType4);
    }

    public void setTypes(Class<?> cls, Class<?> cls2, Class<?> cls3, Class<?> cls4) {
        TypeFactory typeFactory = Tinode.getTypeFactory();
        setTypes(typeFactory.constructType(cls), typeFactory.constructType(cls2), typeFactory.constructType(cls3), typeFactory.constructType(cls4));
    }

    public void setTypes(String str, String str2, String str3, String str4) throws IllegalArgumentException {
        TypeFactory typeFactory = Tinode.getTypeFactory();
        setTypes(typeFactory.constructFromCanonical(str), typeFactory.constructFromCanonical(str2), typeFactory.constructFromCanonical(str3), typeFactory.constructFromCanonical(str4));
    }

    public void update(Subscription<SP, SR> subscription) {
        Storage storage;
        if (this.mDesc.merge(subscription) && (storage = this.mStore) != null) {
            storage.topicUpdate(this);
        }
        if (subscription.online != null) {
            this.mOnline = subscription.online.booleanValue();
        }
    }

    protected void update(Description<DP, DR> description) {
        Storage storage;
        if (this.mDesc.merge(description) && (storage = this.mStore) != null) {
            storage.topicUpdate(this);
        }
    }

    public void updateForce() {
        Storage storage = this.mStore;
        if (storage != null && storage.isReady()) {
            this.mStore.topicUpdate(this);
        }
    }

    protected void update(Map<String, Object> map, MetaSetSub metaSetSub) {
        Acs acs;
        boolean z;
        Storage storage;
        String str = metaSetSub.user;
        Map map2 = map != null ? (Map) map.get("acs") : null;
        if (map2 != null) {
            acs = new Acs(map2);
        } else {
            acs = new Acs();
            if (str == null) {
                acs.setWant(metaSetSub.mode);
            } else {
                acs.setGiven(metaSetSub.mode);
            }
        }
        if (str == null) {
            str = this.mTinode.getMyId();
            if (this.mDesc.acs == null) {
                this.mDesc.acs = acs;
                z = true;
            } else {
                z = this.mDesc.acs.merge(acs);
            }
            if (z && (storage = this.mStore) != null) {
                storage.topicUpdate(this);
            }
        }
        Subscription<SP, SR> subscription = this.mSubs.get(str);
        if (subscription == null) {
            Subscription<SP, SR> subscription2 = new Subscription<>();
            subscription2.user = str;
            subscription2.acs = acs;
            addSubToCache(subscription2);
            return;
        }
        subscription.acs.merge(acs);
    }

    protected void update(MetaSetDesc<DP, DR> metaSetDesc) {
        Storage storage;
        if (this.mDesc.merge(metaSetDesc) && (storage = this.mStore) != null) {
            storage.topicUpdate(this);
        }
    }

    protected void update(MsgServerCtrl msgServerCtrl, MsgSetMeta<DP, DR> msgSetMeta) {
        if (msgSetMeta.desc != null) {
            update(msgSetMeta.desc);
            JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
            if (jcTopicListener != null) {
                jcTopicListener.onMetaDesc(this.mDesc);
            }
        }
        if (msgSetMeta.sub != null) {
            update(msgServerCtrl.params, msgSetMeta.sub);
            if (this.mListener != null) {
                if (msgSetMeta.sub.user == null) {
                    this.mListener.onMetaDesc(this.mDesc);
                }
                this.mListener.onSubsUpdated();
            }
        }
        if (msgSetMeta.tags != null) {
            update(msgSetMeta.tags);
            JcTopicListener<DP, DR, SP, SR> jcTopicListener2 = this.mListener;
            if (jcTopicListener2 != null) {
                jcTopicListener2.onMetaTags(this.mTags);
            }
        }
    }

    protected void update(String[] strArr) {
        this.mTags = strArr;
        Storage storage = this.mStore;
        if (storage != null) {
            storage.topicUpdate(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setStorage(Storage storage) {
        this.mStore = storage;
    }

    private static Date maxDate(Date date, Date date2) {
        return date == null ? date2 : (date2 != null && date.compareTo(date2) <= 0) ? date2 : date;
    }

    public Date getCreated() {
        return this.mDesc.created;
    }

    public void setCreated(Date date) {
        Description<DP, DR> description = this.mDesc;
        description.created = maxDate(description.created, date);
    }

    public Date getUpdated() {
        return this.mDesc.updated;
    }

    public void setUpdated(Date date) {
        if (date != null) {
            Description<DP, DR> description = this.mDesc;
            description.updated = maxDate(description.updated, date);
        }
    }

    public Date getTouched() {
        return this.mDesc.touched;
    }

    public void setTouched(Date date) {
        if (date != null) {
            Description<DP, DR> description = this.mDesc;
            description.touched = maxDate(description.updated, date);
        }
    }

    public void setMsgTime(Date date) {
        if (date != null) {
            this.mDesc.msgTime = date;
        }
    }

    public Date getMsgTime() {
        return this.mDesc.msgTime;
    }

    public int compareTo(Topic topic) {
        if (topic == null || topic.mDesc.touched == null) {
            return this.mDesc.touched == null ? 0 : -1;
        }
        if (this.mDesc.touched == null) {
            return 1;
        }
        return -this.mDesc.touched.compareTo(topic.mDesc.touched);
    }

    public Date getSubsUpdated() {
        return this.mSubsUpdated;
    }

    public int getSeq() {
        return this.mDesc.seq;
    }

    public void setSeq(int i) {
        if (i > this.mDesc.seq) {
            this.mDesc.seq = i;
        }
    }

    public int getClear() {
        return this.mDesc.clear;
    }

    public void setClear(int i) {
        if (i > this.mDesc.clear) {
            this.mDesc.clear = i;
        }
    }

    public int getMaxDel() {
        return this.mMaxDel;
    }

    public void setMaxDel(int i) {
        if (i > this.mMaxDel) {
            this.mMaxDel = i;
        }
    }

    public int getRead() {
        return this.mDesc.read;
    }

    public void setRead(int i) {
        if (i > this.mDesc.read) {
            this.mDesc.read = i;
        }
    }

    public int getRecv() {
        return this.mDesc.recv;
    }

    public void setRecv(int i) {
        if (i > this.mDesc.recv) {
            this.mDesc.recv = i;
        }
    }

    public String[] getTags() {
        return this.mTags;
    }

    public void setTags(String[] strArr) {
        this.mTags = strArr;
    }

    public DP getPub() {
        return this.mDesc.pub;
    }

    public void setPub(DP dp) {
        this.mDesc.pub = dp;
    }

    public DR getPriv() {
        return this.mDesc.priv;
    }

    public void setPriv(DR dr) {
        this.mDesc.priv = dr;
    }

    public Storage.Range getCachedMessageRange() {
        Storage storage = this.mStore;
        if (storage == null) {
            return null;
        }
        return storage.getCachedMessagesRange(this);
    }

    public Acs getAccessMode() {
        return this.mDesc.acs;
    }

    public void setAccessMode(Acs acs) {
        this.mDesc.acs = acs;
    }

    public boolean updateAccessMode(AccessChange accessChange) {
        if (this.mDesc.acs == null) {
            this.mDesc.acs = new Acs();
        }
        return this.mDesc.acs.update(accessChange);
    }

    public boolean isAdmin() {
        return this.mDesc.acs != null && this.mDesc.acs.isAdmin();
    }

    public PromisedReply<ServerMessage> updateAdmin(boolean z) {
        return updateMode(null, z ? "+S" : "-S");
    }

    public boolean isMuted() {
        return this.mDesc.acs != null && this.mDesc.acs.isMuted();
    }

    public PromisedReply<ServerMessage> updateMuted(boolean z) {
        return updateMode(null, z ? "-P" : "+P");
    }

    public boolean isOwner() {
        return this.mDesc.acs != null && this.mDesc.acs.isOwner();
    }

    public Defacs getDefacs() {
        return this.mDesc.defacs;
    }

    public void setDefacs(Defacs defacs) {
        this.mDesc.defacs = defacs;
    }

    public void setDefacs(String str, String str2) {
        this.mDesc.defacs.setAuth(str);
        this.mDesc.defacs.setAnon(str2);
    }

    public AcsHelper getAuthAcs() {
        if (this.mDesc.defacs == null) {
            return null;
        }
        return this.mDesc.defacs.auth;
    }

    public String getAuthAcsStr() {
        return (this.mDesc.defacs == null || this.mDesc.defacs.auth == null) ? "" : this.mDesc.defacs.auth.toString();
    }

    public AcsHelper getAnonAcs() {
        if (this.mDesc.defacs == null) {
            return null;
        }
        return this.mDesc.defacs.anon;
    }

    public String getAnonAcsStr() {
        return (this.mDesc.defacs == null || this.mDesc.defacs.anon == null) ? "" : this.mDesc.defacs.anon.toString();
    }

    public int getUnreadCount() {
        int i = this.mDesc.seq - this.mDesc.read;
        if (i > 0) {
            return i;
        }
        return 0;
    }

    public boolean getOnline() {
        return this.mOnline;
    }

    public void setOnline(boolean z) {
        this.mOnline = z;
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onOnline(this.mOnline);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isPersisted() {
        return getLocal() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLastSeen(Date date, String str) {
        this.mLastSeen = new LastSeen(date, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLastSeen(Date date) {
        LastSeen lastSeen = this.mLastSeen;
        if (lastSeen != null) {
            lastSeen.when = date;
        } else {
            this.mLastSeen = new LastSeen(date);
        }
    }

    public PromisedReply<ServerMessage> subscribe() {
        MsgGetMeta msgGetMeta;
        MsgSetMeta<DP, DR> msgSetMeta = null;
        if (isNew()) {
            String[] strArr = this.mTags;
            MsgSetMeta<DP, DR> msgSetMeta2 = new MsgSetMeta<>(new MetaSetDesc(this.mDesc.pub, this.mDesc.priv), null, strArr != null ? Arrays.asList(strArr) : null);
            msgGetMeta = null;
            msgSetMeta = msgSetMeta2;
        } else {
            msgGetMeta = getMetaGetBuilder().withGetDesc().withGetData().withGetSub().withGetTags().build();
        }
        return subscribe(msgSetMeta, msgGetMeta);
    }

    public PromisedReply<ServerMessage> subscribeNoGetData() {
        MsgGetMeta msgGetMeta;
        MsgSetMeta<DP, DR> msgSetMeta = null;
        if (isNew()) {
            String[] strArr = this.mTags;
            MsgSetMeta<DP, DR> msgSetMeta2 = new MsgSetMeta<>(new MetaSetDesc(this.mDesc.pub, this.mDesc.priv), null, strArr != null ? Arrays.asList(strArr) : null);
            msgGetMeta = null;
            msgSetMeta = msgSetMeta2;
        } else {
            msgGetMeta = getMetaGetBuilder().withGetDesc().withGetSub().build();
        }
        return subscribe(msgSetMeta, msgGetMeta);
    }

    public boolean checkConnect() {
        Tinode tinode = this.mTinode;
        if (tinode == null || tinode.isConnected()) {
            return true;
        }
        try {
            if (this.mTinode.hasConnected()) {
                this.mTinode.reconnectNow();
            } else {
                JCCoreInterface.getInstance().jcReIMLogin(null);
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public PromisedReply<ServerMessage> subscribe(MsgSetMeta<DP, DR> msgSetMeta, MsgGetMeta msgGetMeta) {
        if (!this.mAttached) {
            final String name = getName();
            final boolean isNew = isNew();
            if (isNew) {
                this.mTinode.registerTopic(this);
            }
            checkConnect();
            return this.mTinode.subscribe(this, msgSetMeta, msgGetMeta).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.2
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    if (Topic.this.mAttached) {
                        return null;
                    }
                    Topic topic = Topic.this;
                    topic.mAttached = true;
                    topic.cleanSendingkey();
                    if (serverMessage.ctrl == null) {
                        return null;
                    }
                    if (serverMessage.ctrl.params != null) {
                        Topic.this.mDesc.acs = new Acs((Map) serverMessage.ctrl.params.get("acs"));
                        if (isNew) {
                            Topic.this.setUpdated(serverMessage.ctrl.f3985ts);
                            Topic.this.setName(serverMessage.ctrl.topic);
                            Topic.this.mTinode.changeTopicName(Topic.this, name);
                        }
                        if (Topic.this.mStore != null) {
                            Topic.this.mStore.topicUpdate(Topic.this);
                        }
                    }
                    if (Topic.this.mListener == null) {
                        return null;
                    }
                    Topic.this.mListener.onSubscribe(serverMessage.ctrl.code, serverMessage.ctrl.text);
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.3
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply<ServerMessage> onFailure(Exception exc) throws Exception {
                    if (isNew && (exc instanceof ServerResponseException)) {
                        ServerResponseException serverResponseException = (ServerResponseException) exc;
                        if (serverResponseException.getCode() >= 400 && serverResponseException.getCode() < 500) {
                            Topic.this.mTinode.unregisterTopic(name);
                        }
                    }
                    throw exc;
                }
            });
        } else if (msgSetMeta == null && msgGetMeta == null) {
            return new PromisedReply<>((ServerMessage) null);
        } else {
            throw new AlreadySubscribedException();
        }
    }

    public MetaGetBuilder getMetaGetBuilder() {
        return new MetaGetBuilder(this);
    }

    public PromisedReply<ServerMessage> leave(final boolean z) {
        if (this.mAttached) {
            return this.mTinode.leave(getName(), z, getOrderId(), getWorkOrderId()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.4
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Topic.this.topicLeft(z, serverMessage.ctrl.code, serverMessage.ctrl.text);
                    if (!z) {
                        return null;
                    }
                    Topic.this.mTinode.unregisterTopic(Topic.this.getName());
                    return null;
                }
            });
        }
        if (this.mTinode.isConnected()) {
            throw new NotSubscribedException();
        }
        throw new NotConnectedException();
    }

    public PromisedReply<ServerMessage> reSubscribe() {
        if (!this.mAttached) {
            return subscribe(null, getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build());
        }
        PromisedReply<ServerMessage> leave = leave(false);
        leave.thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.5
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                Log.e("重新订阅", "取消订阅成功");
                Topic topic = Topic.this;
                topic.subscribe(null, topic.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build());
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.6
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) throws Exception {
                Log.e("重新订阅", "取消订阅失败");
                return null;
            }
        });
        return leave;
    }

    public PromisedReply<ServerMessage> leave() {
        return leave(false);
    }

    public void processDelivery(MsgServerCtrl msgServerCtrl, long j, boolean z) {
        Storage storage;
        if (msgServerCtrl != null) {
            int intValue = msgServerCtrl.getIntParam(TopicDb.COLUMN_NAME_SEQ).intValue();
            setSeq(intValue);
            if (j <= 0 || (storage = this.mStore) == null) {
                setRecv(intValue);
            } else if (storage.msgDelivered(this, j, msgServerCtrl.f3985ts, intValue, z)) {
                setRecv(intValue);
            }
            if (intValue > getRead()) {
                noteRead();
            }
            setRead(intValue);
            Storage storage2 = this.mStore;
            if (storage2 != null) {
                storage2.setRead(this, intValue);
            }
        }
    }

    protected PromisedReply<ServerMessage> publish(Drafty drafty, final long j, final boolean z) {
        return this.mTinode.publish(getName(), drafty).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.7
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                Topic.this.processDelivery(serverMessage.ctrl, j, z);
                Topic.this.removeSendingkey(j);
                Topic.this.addSendingSuccesskey(j);
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.8
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public PromisedReply<ServerMessage> onFailure(Exception exc) {
                if (Topic.this.mStore != null) {
                    Topic.this.mStore.msgSyncFail(Topic.this, j);
                }
                Topic.this.removeSendingkey(j);
                return null;
            }
        });
    }

    public PromisedReply<ServerMessage> publish(final Drafty drafty, final boolean z) throws Exception {
        if (checkConnect()) {
            Storage storage = this.mStore;
            final long msgSend = storage != null ? storage.msgSend(this, drafty) : -1L;
            addSendingkey(msgSend);
            setTouched(new Date());
            setUpdated(new Date());
            draftySalt(drafty);
            if (this.mAttached) {
                return publish(drafty, msgSend, z);
            }
            return subscribe().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.9
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    return Topic.this.publish(drafty, msgSend, z);
                }
            });
        }
        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
        return null;
    }

    public long saveMessage(Drafty drafty) {
        Storage storage = this.mStore;
        if (storage != null) {
            return storage.msgSend(this, drafty);
        }
        return -1L;
    }

    public boolean saveMessageReady(long j) {
        Storage storage = this.mStore;
        if (storage != null) {
            return storage.msgReady(this, j, null);
        }
        return false;
    }

    public PromisedReply<ServerMessage> publishOrder(String str, int i, String str2, boolean z) throws Exception {
        return publish(Drafty.parseOrder(str, i, str2), z);
    }

    public PromisedReply<ServerMessage> publishWorkOrder(String str, int i, String str2, boolean z) throws Exception {
        return publish(Drafty.parseWorkOrder(this.orderId, i, str2), z);
    }

    public <ML extends Iterator<Storage.Message> & Closeable> PromisedReply<ServerMessage> syncAll() {
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>((ServerMessage) null);
        Storage storage = this.mStore;
        if (storage == null) {
            return promisedReply;
        }
        final List<Integer> queuedMessageDeletes = storage.getQueuedMessageDeletes(this, false);
        if (queuedMessageDeletes != null) {
            promisedReply = this.mTinode.delMessage(getName(), queuedMessageDeletes, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.10
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Topic.this.mStore.msgDelete(Topic.this, serverMessage.ctrl.getIntParam(MsgGetMeta.DEL).intValue(), queuedMessageDeletes);
                    return null;
                }
            });
        }
        final List<Integer> queuedMessageDeletes2 = this.mStore.getQueuedMessageDeletes(this, true);
        if (queuedMessageDeletes2 != null) {
            promisedReply = this.mTinode.delMessage(getName(), queuedMessageDeletes2, true).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.11
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Topic.this.mStore.msgDelete(Topic.this, serverMessage.ctrl.getIntParam(MsgGetMeta.DEL).intValue(), queuedMessageDeletes2);
                    return null;
                }
            });
        }
        Iterator queuedMessages = this.mStore.getQueuedMessages(this);
        if (queuedMessages == null) {
            return promisedReply;
        }
        while (queuedMessages.hasNext()) {
            try {
                StoredMessage storedMessage = (StoredMessage) queuedMessages.next();
                final long id = storedMessage.getId();
                this.mStore.msgSyncing(this, id, true);
                Drafty drafty = (Drafty) storedMessage.getContent();
                drafty.setOrderId(storedMessage.orderId);
                drafty.setWorkOrderId(this.workOrderId);
                promisedReply = this.mTinode.publish(getName(), drafty).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.12
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        Log.d(Topic.TAG, "Processing delivery msgId=" + id);
                        Topic.this.processDelivery(serverMessage.ctrl, id, true);
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.13
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) {
                        Log.d(Topic.TAG, "Delivery failed msgId=" + id);
                        Topic.this.mStore.msgSyncing(Topic.this, id, false);
                        return null;
                    }
                });
            } catch (Throwable th) {
                try {
                    ((Closeable) queuedMessages).close();
                } catch (IOException unused) {
                }
                throw th;
            }
        }
        try {
            ((Closeable) queuedMessages).close();
        } catch (IOException unused2) {
        }
        return promisedReply;
    }

    public void draftySalt(Drafty drafty) {
        if (drafty != null) {
            if (isMallType()) {
                drafty.setOrderId(this.orderId);
            } else if (isCustomerType()) {
                drafty.setWorkOrderId(this.workOrderId);
            } else if (!isChatType()) {
                if (isChatWorldType()) {
                    drafty.setSender(new Sender(JCCoreInterface.getInstance().getJcCoreUserData().getNickname(), JCCoreInterface.getInstance().getJcCoreUserData().getLogo()));
                } else {
                    isChatSystemType();
                }
            }
        }
    }

    public PromisedReply<ServerMessage> syncOne(long j, final boolean z) {
        final StoredMessage storedMessage;
        PromisedReply<ServerMessage> thenApply;
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>((ServerMessage) null);
        Storage storage = this.mStore;
        if (storage == null || (storedMessage = (StoredMessage) storage.getMessageById(this, j)) == null) {
            return promisedReply;
        }
        try {
            if (storedMessage.isDeleted()) {
                thenApply = this.mTinode.delMessage(getName(), storedMessage.getSeqId(), storedMessage.isDeleted(true)).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.14
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        Topic.this.mStore.msgDelete(Topic.this, serverMessage.ctrl.getIntParam(MsgGetMeta.DEL).intValue(), storedMessage.getSeqId(), storedMessage.getSeqId() + 1);
                        return null;
                    }
                });
            } else if (!storedMessage.isReady()) {
                return promisedReply;
            } else {
                this.mStore.msgSyncing(this, storedMessage.getId(), true);
                addSendingkey(storedMessage.getId());
                Drafty drafty = (Drafty) storedMessage.getContent();
                drafty.setOrderId(storedMessage.orderId);
                drafty.setWorkOrderId(storedMessage.workOrderId);
                if (this.fastId != null) {
                    drafty.setFastId(this.fastId);
                }
                thenApply = this.mTinode.publish(getName(), drafty).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.15
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        Log.d(Topic.TAG, "Processing delivery msgId=" + storedMessage.getId());
                        if (serverMessage == null || serverMessage.ctrl == null || serverMessage.ctrl.code < 200 || serverMessage.ctrl.code >= 300) {
                            Topic.this.mStore.msgSyncFail(Topic.this, storedMessage.getId());
                            Topic.this.removeSendingkey(storedMessage.getId());
                            return null;
                        }
                        Topic.this.processDelivery(serverMessage.ctrl, storedMessage.getId(), z);
                        Topic.this.removeSendingkey(storedMessage.getId());
                        Topic.this.addSendingSuccesskey(storedMessage.getId());
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.16
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) {
                        Log.d(Topic.TAG, "Delivery failed msgId=" + storedMessage.getId());
                        Topic.this.mStore.msgSyncFail(Topic.this, storedMessage.getId());
                        Topic.this.removeSendingkey(storedMessage.getId());
                        return null;
                    }
                });
            }
            return thenApply;
        } catch (Exception e) {
            e.printStackTrace();
            this.mStore.msgSyncFail(this, storedMessage.getId());
            removeSendingkey(storedMessage.getId());
            return promisedReply;
        }
    }

    public PromisedReply<ServerMessage> getMeta(MsgGetMeta msgGetMeta) {
        return this.mTinode.getMeta(getName(), msgGetMeta);
    }

    public PromisedReply<ServerMessage> getMetaMe(MsgGetMeta msgGetMeta) {
        return this.mTinode.getMeta(Tinode.TOPIC_ME, msgGetMeta);
    }

    public PromisedReply<ServerMessage> setMeta(final MsgSetMeta<DP, DR> msgSetMeta) {
        if (this.mAttached) {
            return this.mTinode.setMeta(getName(), msgSetMeta).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.17
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Topic.this.update(serverMessage.ctrl, msgSetMeta);
                    return null;
                }
            }, null);
        }
        if (this.mTinode.isConnected()) {
            throw new NotSubscribedException();
        }
        throw new NotConnectedException();
    }

    protected PromisedReply<ServerMessage> setDescription(MetaSetDesc<DP, DR> metaSetDesc) {
        return setMeta(new MsgSetMeta<>(metaSetDesc, null, null));
    }

    public PromisedReply<ServerMessage> setDescription(DP dp, DR dr) {
        return setDescription(new MetaSetDesc<>(dp, dr));
    }

    public PromisedReply<ServerMessage> updateDefAcs(String str, String str2) {
        return setDescription(new MetaSetDesc<>(new Defacs(str, str2)));
    }

    protected PromisedReply<ServerMessage> setSubscription(MetaSetSub metaSetSub) {
        return setMeta(new MsgSetMeta<>(null, metaSetSub, null));
    }

    public PromisedReply<ServerMessage> updateMode(String str, String str2) {
        final Subscription<SP, SR> subscription;
        if (str != null) {
            subscription = getSubscription(str);
            if (str.equals(this.mTinode.getMyId())) {
                str = null;
            }
        } else {
            subscription = getSubscription(this.mTinode.getMyId());
        }
        final boolean z = str == null;
        if (subscription != null) {
            if (this.mDesc.acs == null) {
                this.mDesc.acs = new Acs();
            }
            AcsHelper wantHelper = str == null ? this.mDesc.acs.getWantHelper() : subscription.acs.getGivenHelper();
            if (wantHelper.update(str2)) {
                return setSubscription(new MetaSetSub(str, wantHelper.toString())).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.18
                    /* JADX WARN: Multi-variable type inference failed */
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        if (serverMessage.ctrl == null) {
                            return null;
                        }
                        if (z) {
                            Topic.this.mDesc.acs.merge((Map<String, String>) serverMessage.ctrl.params);
                        }
                        subscription.acs.merge((Map<String, String>) serverMessage.ctrl.params);
                        return null;
                    }
                }, null);
            }
            return new PromisedReply<>((ServerMessage) null);
        }
        throw new NotSubscribedException();
    }

    public PromisedReply<ServerMessage> invite(String str, String str2) {
        final Subscription<SP, SR> subscription;
        if (getSubscription(str) != null) {
            subscription = getSubscription(str);
            subscription.acs.setGiven(str2);
        } else {
            subscription = new Subscription<>();
            subscription.topic = getName();
            subscription.user = str;
            subscription.acs = new Acs();
            subscription.acs.setGiven(str2);
            Storage storage = this.mStore;
            if (storage != null) {
                storage.subNew(this, subscription);
            }
            User user = this.mTinode.getUser(str);
            subscription.pub = user != null ? (SP) user.pub : null;
            addSubToCache(subscription);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onMetaSub(subscription);
            this.mListener.onSubsUpdated();
        }
        if (!isNew()) {
            return setSubscription(new MetaSetSub(str, str2)).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.19
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    if (Topic.this.mStore != null) {
                        Topic.this.mStore.subUpdate(Topic.this, subscription);
                    }
                    if (Topic.this.mListener == null) {
                        return null;
                    }
                    Topic.this.mListener.onMetaSub(subscription);
                    Topic.this.mListener.onSubsUpdated();
                    return null;
                }
            }, null);
        }
        throw new NotSynchronizedException();
    }

    public PromisedReply<ServerMessage> eject(String str, boolean z) {
        final Subscription<SP, SR> subscription = getSubscription(str);
        if (subscription == null) {
            throw new NotSubscribedException();
        } else if (z) {
            return invite(str, "N");
        } else {
            if (!isNew()) {
                return this.mTinode.delSubscription(getName(), str).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.20
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        if (Topic.this.mStore != null) {
                            Topic.this.mStore.subDelete(Topic.this, subscription);
                        }
                        Topic.this.removeSubFromCache(subscription);
                        if (Topic.this.mListener == null) {
                            return null;
                        }
                        Topic.this.mListener.onSubsUpdated();
                        return null;
                    }
                }, null);
            }
            Storage storage = this.mStore;
            if (storage != null) {
                storage.subDelete(this, subscription);
            }
            JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
            if (jcTopicListener != null) {
                jcTopicListener.onSubsUpdated();
            }
            throw new NotSynchronizedException();
        }
    }

    public PromisedReply<ServerMessage> delMessages(int i, int i2, boolean z) {
        Storage storage = this.mStore;
        if (storage != null) {
            storage.msgDelete(this);
        }
        if (this.mAttached) {
            return this.mTinode.delMessage(getName(), i, i2, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.21
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Integer intParam = serverMessage.ctrl.getIntParam(MsgGetMeta.DEL);
                    if (Topic.this.mStore == null || intParam == null) {
                        return null;
                    }
                    Topic.this.mStore.msgDelete(Topic.this);
                    return null;
                }
            }, null);
        }
        if (this.mTinode.isConnected()) {
            throw new NotSubscribedException();
        }
        throw new NotConnectedException();
    }

    public PromisedReply<ServerMessage> delMessages(final List<Integer> list, boolean z) {
        Storage storage = this.mStore;
        if (storage != null) {
            storage.msgMarkToDelete(this, list, z);
        }
        if (this.mAttached) {
            return this.mTinode.delMessage(getName(), list, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.22
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Integer intParam = serverMessage.ctrl.getIntParam(MsgGetMeta.DEL);
                    if (Topic.this.mStore == null || intParam == null) {
                        return null;
                    }
                    Topic.this.mStore.msgDelete(Topic.this, intParam.intValue(), list);
                    return null;
                }
            }, null);
        }
        if (this.mTinode.isConnected()) {
            throw new NotSubscribedException();
        }
        throw new NotConnectedException();
    }

    public void delnmessage(final PromisedReply<PromisedMessage> promisedReply) {
        delMessages(false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.23
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                Topic.this.removeContent();
                promisedReply.resolve(new PromisedMessage(200, "删除消息成功"));
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.24
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) throws Exception {
                promisedReply.reject(new ServerResponseException(400, "失败", "删除消息失败"));
                return null;
            }
        });
    }

    public void delLocalMessage(boolean z) {
        Storage storage = this.mStore;
        if (storage != null) {
            storage.msgDelete(this);
        }
    }

    public PromisedReply<PromisedMessage> del() {
        final PromisedReply<PromisedMessage> promisedReply = new PromisedReply<>();
        if (isAttached()) {
            delnmessage(promisedReply);
        } else {
            subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.25
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    Topic.this.delnmessage(promisedReply);
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.26
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) throws Exception {
                    promisedReply.reject(new ServerResponseException(400, "失败", "订阅失败"));
                    return null;
                }
            });
        }
        return promisedReply;
    }

    public void delnmsg(final PromisedReply<PromisedMessage> promisedReply) {
        delMessages(false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.27
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                Topic.this.removeContent();
                promisedReply.resolve(new PromisedMessage(200, "删除会话成功"));
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.28
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public PromisedReply<ServerMessage> onFailure(Exception exc) throws Exception {
                promisedReply.reject(exc);
                return null;
            }
        });
    }

    public PromisedReply<PromisedMessage> delConversation() {
        final PromisedReply<PromisedMessage> promisedReply = new PromisedReply<>();
        if (isAttached()) {
            delnmsg(promisedReply);
        } else {
            try {
                subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.29
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                        Topic.this.delnmsg(promisedReply);
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.30
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) throws Exception {
                        promisedReply.reject(exc);
                        return null;
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    promisedReply.reject(e);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return promisedReply;
    }

    public PromisedReply<ServerMessage> delMessages(boolean z) {
        return delMessages(0, getSeq(), z);
    }

    public PromisedReply<ServerMessage> delete() {
        if (this.mTinode.isConnected()) {
            return this.mTinode.delTopic(getName()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Topic.31
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Topic.this.topicLeft(true, serverMessage.ctrl.code, serverMessage.ctrl.text);
                    Topic.this.mTinode.unregisterTopic(Topic.this.getName());
                    return null;
                }
            }, null);
        }
        throw new NotConnectedException();
    }

    protected int noteReadRecv(NoteType noteType) {
        int i;
        try {
            int i2 = C195032.$SwitchMap$co$tinode$tinodesdk$Topic$NoteType[noteType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2 || getRead() >= getSeq()) {
                    return 0;
                }
                this.mTinode.noteRead(getName(), this.orderId, this.workOrderId, getSeq());
                setRead(getSeq());
                i = getRead();
            } else if (getRecv() >= getSeq()) {
                return 0;
            } else {
                this.mTinode.noteRecv(getName(), this.orderId, this.workOrderId, getSeq());
                setRecv(getSeq());
                i = getRecv();
            }
            return i;
        } catch (NotConnectedException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int noteRead() {
        int noteReadRecv = noteReadRecv(NoteType.READ);
        Storage storage = this.mStore;
        if (storage != null) {
            storage.setRead(this, noteReadRecv);
        }
        return noteReadRecv;
    }

    public int noteReadStore() {
        if (getRead() >= getSeq()) {
            return 0;
        }
        setRead(getSeq());
        int read = getRead();
        Log.e("本地标志已读", "" + read);
        Storage storage = this.mStore;
        if (storage == null) {
            return read;
        }
        storage.setRead(this, read);
        return read;
    }

    public int noteRecv() {
        int noteReadRecv = noteReadRecv(NoteType.RECV);
        Storage storage = this.mStore;
        if (storage != null) {
            storage.setRecv(this, noteReadRecv);
        }
        return noteReadRecv;
    }

    public void noteKeyPress() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastKeyPress > Tinode.getKeyPressDelay()) {
            try {
                this.mTinode.noteKeyPress(getOrderId(), getWorkOrderId(), getName());
                this.mLastKeyPress = currentTimeMillis;
            } catch (NotConnectedException unused) {
            }
        }
    }

    public String getName() {
        return this.mName;
    }

    public String getNameEnd() {
        if (JCCoreHttpInterface.isNull(this.mName)) {
            return "";
        }
        if (this.mName.startsWith(Tinode.TOPIC_USR_PREFIX)) {
            return this.mName.substring(3);
        }
        return this.mName;
    }

    protected void setName(String str) {
        this.mName = str;
    }

    protected int loadSubs() {
        Storage storage = this.mStore;
        Collection<Subscription> subscriptions = storage != null ? storage.getSubscriptions(this) : null;
        if (subscriptions == null) {
            return 0;
        }
        for (Subscription subscription : subscriptions) {
            Date date = this.mSubsUpdated;
            if (date == null || date.before(subscription.updated)) {
                this.mSubsUpdated = subscription.updated;
            }
            addSubToCache(subscription);
        }
        return this.mSubs.size();
    }

    protected void addSubToCache(Subscription<SP, SR> subscription) {
        if (this.mSubs == null) {
            this.mSubs = new HashMap<>();
        }
        this.mSubs.put(subscription.user, subscription);
    }

    protected void removeSubFromCache(Subscription<SP, SR> subscription) {
        HashMap<String, Subscription<SP, SR>> hashMap = this.mSubs;
        if (hashMap != null) {
            hashMap.remove(subscription.user);
        }
    }

    public Subscription<SP, SR> getSubscription(String str) {
        if (this.mSubs == null) {
            loadSubs();
        }
        HashMap<String, Subscription<SP, SR>> hashMap = this.mSubs;
        Subscription<SP, SR> subscription = hashMap != null ? hashMap.get(str) : null;
        if (subscription == null) {
            if (this.mStore != null) {
                subscription = new Subscription<>();
                subscription.topic = getName();
                subscription.user = str;
                this.mStore.subAdd(this, subscription);
            }
            addSubToCache(subscription);
            this.mTinode.updateUser(subscription);
        }
        return subscription;
    }

    public Subscription<SP, SR> getSubscriptionNoCreate(String str) {
        if (this.mSubs == null) {
            loadSubs();
        }
        HashMap<String, Subscription<SP, SR>> hashMap = this.mSubs;
        if (hashMap != null) {
            return hashMap.get(str);
        }
        return null;
    }

    public Collection<Subscription<SP, SR>> getSubscriptions() {
        if (this.mSubs == null) {
            loadSubs();
        }
        HashMap<String, Subscription<SP, SR>> hashMap = this.mSubs;
        if (hashMap != null) {
            return hashMap.values();
        }
        return null;
    }

    public boolean isAttached() {
        return this.mAttached;
    }

    public boolean isValid() {
        return this.mStore != null;
    }

    public int msgRecvCount(int i) {
        int i2 = 0;
        if (i > 0) {
            String myId = this.mTinode.getMyId();
            Collection<Subscription<SP, SR>> subscriptions = getSubscriptions();
            if (subscriptions != null) {
                for (Subscription<SP, SR> subscription : subscriptions) {
                    if (!subscription.user.equals(myId) && subscription.recv >= i) {
                        i2++;
                    }
                }
            }
        }
        return i2;
    }

    public int msgReadCount(int i) {
        int i2 = 0;
        if (i > 0) {
            String myId = this.mTinode.getMyId();
            Collection<Subscription<SP, SR>> subscriptions = getSubscriptions();
            if (subscriptions != null) {
                for (Subscription<SP, SR> subscription : subscriptions) {
                    if (!subscription.user.equals(myId) && subscription.read >= i) {
                        i2++;
                    }
                }
            }
        }
        return i2;
    }

    public static TopicType getTopicTypeByName(String str) {
        TopicType topicType = TopicType.UNKNOWN;
        if (str == null) {
            return topicType;
        }
        if (str.equals(Tinode.TOPIC_ME)) {
            return TopicType.ME;
        }
        if (str.equals(Tinode.TOPIC_FND)) {
            return TopicType.FND;
        }
        if (str.startsWith(Tinode.TOPIC_GRP_PREFIX) || str.startsWith("new")) {
            return TopicType.GRP;
        }
        return str.startsWith(Tinode.TOPIC_USR_PREFIX) ? TopicType.P2P : topicType;
    }

    public TopicType getTopicType() {
        return getTopicTypeByName(this.mName);
    }

    public boolean isMeType() {
        return getTopicType() == TopicType.ME;
    }

    public boolean isP2PType() {
        return getTopicType() == TopicType.P2P;
    }

    public boolean isFndType() {
        return getTopicType() == TopicType.FND;
    }

    public boolean isGrpType() {
        return getTopicType() == TopicType.GRP;
    }

    public boolean isMallType() {
        return !JCCoreHttpInterface.isNull(this.orderId);
    }

    public boolean isCustomerType() {
        return !JCCoreHttpInterface.isNull(this.workOrderId);
    }

    public boolean isAgenType() {
        return this.userType == 1 && !JCCoreHttpInterface.isNull(this.userId);
    }

    public boolean isChatType() {
        return this.userType == 3 && !JCCoreHttpInterface.isNull(this.userId);
    }

    public boolean isChatSystemType() {
        return this.userType == 5 && !JCCoreHttpInterface.isNull(this.userId);
    }

    public boolean isChatWorldType() {
        if (JCCoreHttpInterface.isNull(this.mName) || JCCoreHttpInterface.isNull(JCCoreInterface.getTopic())) {
            return false;
        }
        return this.mName.equals(JCCoreInterface.getTopic());
    }

    public static boolean getIsNewByName(String str) {
        return str.startsWith("new");
    }

    public boolean isNew() {
        return getIsNewByName(this.mName);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void topicLeft(boolean z, int i, String str) {
        if (this.mAttached) {
            this.mAttached = false;
            JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
            if (jcTopicListener != null) {
                jcTopicListener.onLeave(z, i, str);
            }
        }
    }

    public void setmAttached(boolean z) {
        this.mAttached = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void routeMeta(MsgServerMeta<DP, DR, SP, SR> msgServerMeta) {
        if (msgServerMeta.desc != null) {
            routeMetaDesc(msgServerMeta);
        }
        if (msgServerMeta.sub != null) {
            if (this.mSubsUpdated == null || msgServerMeta.f3989ts.after(this.mSubsUpdated)) {
                this.mSubsUpdated = msgServerMeta.f3989ts;
            }
            routeMetaSub(msgServerMeta);
        }
        if (msgServerMeta.del != null) {
            routeMetaDel(msgServerMeta.del.clear.intValue(), msgServerMeta.del.delseq);
        }
        if (msgServerMeta.tags != null) {
            routeMetaTags(msgServerMeta.tags);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onMeta(msgServerMeta);
        }
    }

    protected void routeMetaDesc(MsgServerMeta<DP, DR, SP, SR> msgServerMeta) {
        update(msgServerMeta.desc);
        if (getTopicType() == TopicType.P2P) {
            this.mTinode.updateUser(getName(), msgServerMeta.desc);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onMetaDesc(msgServerMeta.desc);
        }
    }

    protected void processSub(Subscription<SP, SR> subscription) {
        if (subscription.deleted != null) {
            Storage storage = this.mStore;
            if (storage != null) {
                storage.subDelete(this, subscription);
            }
            removeSubFromCache(subscription);
        } else {
            Subscription<SP, SR> subscription2 = getSubscription(subscription.user);
            if (subscription2 != null) {
                subscription2.merge(subscription);
                Storage storage2 = this.mStore;
                if (storage2 != null) {
                    storage2.subUpdate(this, subscription2);
                }
                subscription = subscription2;
            } else {
                addSubToCache(subscription);
                Storage storage3 = this.mStore;
                if (storage3 != null) {
                    storage3.subAdd(this, subscription);
                }
            }
            this.mTinode.updateUser(subscription);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onMetaSub(subscription);
        }
    }

    protected void routeMetaSub(MsgServerMeta<DP, DR, SP, SR> msgServerMeta) {
        for (Subscription<SP, SR> subscription : msgServerMeta.sub) {
            processSub(subscription);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onSubsUpdated();
        }
    }

    protected void routeMetaDel(int i, MsgDelRange[] msgDelRangeArr) {
        if (this.mStore != null) {
            for (MsgDelRange msgDelRange : msgDelRangeArr) {
                this.mStore.msgDelete(this, i, msgDelRange.low.intValue(), msgDelRange.f3983hi == null ? msgDelRange.low.intValue() + 1 : msgDelRange.f3983hi.intValue());
            }
        }
        setMaxDel(i);
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onData(null);
        }
    }

    protected void routeMetaTags(String[] strArr) {
        update(strArr);
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onMetaTags(strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void routeData(MsgServerData msgServerData) {
        long j;
        if (this.mStore == null) {
            noteRecv();
            j = -1;
        } else if (!JCCoreHttpInterface.isNull(msgServerData.from)) {
            j = this.mStore.msgReceived(this, getSubscription(msgServerData.from), msgServerData);
            if (j > 0) {
                noteRecv();
            }
        } else {
            return;
        }
        setSeq(msgServerData.seq);
        setTouched(msgServerData.f3987ts);
        setContent(msgServerData.seq, msgServerData.content);
        setMsgTime(msgServerData.f3987ts);
        if (this.mListener != null) {
            if (msgServerData != null) {
                msgServerData.msgId = j;
            }
            this.mListener.onData(msgServerData);
        }
    }

    protected void routeDataNoStore(MsgServerData msgServerData) {
        long j;
        if (this.mStore == null) {
            noteRecv();
            j = -1;
        } else if (!JCCoreHttpInterface.isNull(msgServerData.from)) {
            j = this.mStore.msgReceived(this, getSubscription(msgServerData.from), msgServerData);
            if (j > 0) {
                noteRecv();
            }
        } else {
            return;
        }
        setSeq(msgServerData.seq);
        setTouched(msgServerData.f3987ts);
        setContent(msgServerData.seq, msgServerData.content);
        setMsgTime(msgServerData.f3987ts);
        if (this.mListener != null) {
            if (msgServerData != null) {
                msgServerData.msgId = j;
            }
            this.mListener.onData(msgServerData);
        }
    }

    protected void allMessagesReceived(Integer num) {
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onAllMessagesReceived(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void routePres(MsgServerPres msgServerPres) {
        Storage storage;
        MsgServerPres.What parseWhat = MsgServerPres.parseWhat(msgServerPres.what);
        int i = C195032.$SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[parseWhat.ordinal()];
        boolean z = true;
        if (i == 1 || i == 2) {
            Subscription<SP, SR> subscription = getSubscription(msgServerPres.src);
            if (subscription != null) {
                subscription.online = Boolean.valueOf(parseWhat == MsgServerPres.What.ON);
            }
            if (parseWhat != MsgServerPres.What.ON) {
                z = false;
            }
            setOnline(z);
        } else if (i == 3) {
            routeMetaDel(msgServerPres.clear.intValue(), msgServerPres.delseq);
        } else if (i == 4) {
            Subscription<SP, SR> subscription2 = getSubscription(msgServerPres.src);
            if (subscription2 == null) {
                Acs acs = new Acs();
                acs.update(msgServerPres.dacs);
                if (acs.isModeDefined()) {
                    getMetaMe(getMetaGetBuilder().withGetSub(msgServerPres.src).build());
                }
            } else {
                subscription2.updateAccessMode(msgServerPres.dacs);
                if (subscription2.user.equals(this.mTinode.getMyId()) && updateAccessMode(msgServerPres.dacs) && (storage = this.mStore) != null) {
                    storage.topicUpdate(this);
                }
                if (!subscription2.acs.isModeDefined()) {
                    if (isP2PType()) {
                        try {
                            leave();
                        } catch (Exception unused) {
                        }
                    }
                    subscription2.deleted = new Date();
                    processSub(subscription2);
                }
            }
        } else if (i != 5) {
            Log.i(TAG, "Unknown presence update: " + msgServerPres.what);
        } else {
            setSeq(msgServerPres.seq.intValue());
            setTouched(new Date());
            if (msgServerPres.msgTime != null) {
                setMsgTime(msgServerPres.msgTime);
            }
            setContent(msgServerPres.seq.intValue(), msgServerPres.content);
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onPres(msgServerPres);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: co.tinode.tinodesdk.Topic$32 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C195032 {
        static final /* synthetic */ int[] $SwitchMap$co$tinode$tinodesdk$Topic$NoteType;
        static final /* synthetic */ int[] $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What = new int[MsgServerPres.What.values().length];

        static {
            try {
                $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[MsgServerPres.What.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[MsgServerPres.What.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[MsgServerPres.What.DEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[MsgServerPres.What.ACS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[MsgServerPres.What.MSG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $SwitchMap$co$tinode$tinodesdk$Topic$NoteType = new int[NoteType.values().length];
            try {
                $SwitchMap$co$tinode$tinodesdk$Topic$NoteType[NoteType.RECV.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$Topic$NoteType[NoteType.READ.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void routeInfo(MsgServerInfo msgServerInfo) {
        Subscription<SP, SR> subscription;
        if (!msgServerInfo.what.equals("kp") && (subscription = getSubscription(msgServerInfo.from)) != null) {
            String str = msgServerInfo.what;
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 3496342) {
                if (hashCode == 3496422 && str.equals("recv")) {
                    c = 0;
                }
            } else if (str.equals("read")) {
                c = 1;
            }
            if (c == 0) {
                subscription.recv = msgServerInfo.seq.intValue();
                Storage storage = this.mStore;
                if (storage != null) {
                    storage.msgRecvByRemote(subscription, msgServerInfo.seq.intValue());
                }
            } else if (c == 1) {
                subscription.read = msgServerInfo.seq.intValue();
                Storage storage2 = this.mStore;
                if (storage2 != null) {
                    storage2.msgReadByRemote(subscription, msgServerInfo.seq.intValue());
                }
            }
        }
        JcTopicListener<DP, DR, SP, SR> jcTopicListener = this.mListener;
        if (jcTopicListener != null) {
            jcTopicListener.onInfo(msgServerInfo);
        }
    }

    @Override // co.tinode.tinodesdk.LocalData
    public void setLocal(LocalData.Payload payload) {
        this.mLocal = payload;
    }

    @Override // co.tinode.tinodesdk.LocalData
    public LocalData.Payload getLocal() {
        return this.mLocal;
    }

    public synchronized void setListener(JcTopicListener<DP, DR, SP, SR> jcTopicListener) {
        this.mListener = jcTopicListener;
    }

    /* loaded from: classes3.dex */
    public static class MetaGetBuilder {
        protected MsgGetMeta meta = new MsgGetMeta();
        protected Topic topic;

        MetaGetBuilder(Topic topic) {
            this.topic = topic;
        }

        public MetaGetBuilder withGetData(Integer num, Integer num2, Integer num3) {
            this.meta.setData(num, num2, num3);
            return this;
        }

        public MetaGetBuilder withGetLaterData(Integer num) {
            Storage.Range cachedMessageRange = this.topic.getCachedMessageRange();
            if (cachedMessageRange == null) {
                return withGetData(null, null, num);
            }
            return withGetData(cachedMessageRange.max > 0 ? Integer.valueOf(cachedMessageRange.max + 1) : null, null, num);
        }

        public MetaGetBuilder withGetEarlierData(Integer num) {
            Storage.Range cachedMessageRange = this.topic.getCachedMessageRange();
            if (cachedMessageRange == null) {
                return withGetData(null, null, num);
            }
            return withGetData(null, cachedMessageRange.min > 0 ? Integer.valueOf(cachedMessageRange.min) : null, num);
        }

        public MetaGetBuilder withGetData() {
            return withGetLaterData(null);
        }

        public MetaGetBuilder withGetDesc(Date date) {
            this.meta.setDesc(date);
            return this;
        }

        public MetaGetBuilder withGetDesc() {
            return withGetDesc(this.topic.getUpdated());
        }

        public MetaGetBuilder withGetSub(String str, Date date, Integer num) {
            this.meta.setSub(str, date, num);
            return this;
        }

        public MetaGetBuilder withGetSub(Date date, Integer num) {
            return withGetSub(null, date, num);
        }

        public MetaGetBuilder withGetSub() {
            return withGetSub(null, this.topic.getSubsUpdated(), null);
        }

        public MetaGetBuilder withGetSub(String str) {
            return withGetSub(str, this.topic.getSubsUpdated(), null);
        }

        public MetaGetBuilder withGetDel(Integer num, Integer num2) {
            this.meta.setDel(num, num2);
            return this;
        }

        public MetaGetBuilder withGetLaterDel(Integer num) {
            return withGetDel(Integer.valueOf(this.topic.getMaxDel() + 1), num);
        }

        public MetaGetBuilder withGetDel() {
            return withGetLaterDel(null);
        }

        public MetaGetBuilder withGetTags() {
            this.meta.setTags();
            return this;
        }

        public MsgGetMeta build() {
            return this.meta;
        }
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }
}
