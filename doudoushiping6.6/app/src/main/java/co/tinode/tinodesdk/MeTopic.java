package co.tinode.tinodesdk;

import android.util.Log;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.Acs;
import co.tinode.tinodesdk.model.Description;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;
import co.tinode.tinodesdk.model.TopicData;
import com.fasterxml.jackson.databind.JavaType;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public class MeTopic<DP> extends Topic<DP, PrivateType, DP, PrivateType> {
    private static final String TAG = "MeTopic";

    /* loaded from: classes3.dex */
    public static class MeListener<DP> extends Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> {
        @Override // co.tinode.tinodesdk.Topic.JcTopicListener
        public void onContUpdate(Subscription<DP, PrivateType> subscription) {
        }

        @Override // co.tinode.tinodesdk.Topic.JcTopicListener
        public void onMeta(MsgServerMeta<DP, PrivateType, DP, PrivateType> msgServerMeta) {
        }

        @Override // co.tinode.tinodesdk.Topic.JcTopicListener
        public void onMetaDesc(Description<DP, PrivateType> description) {
        }

        @Override // co.tinode.tinodesdk.Topic.JcTopicListener
        public void onMetaSub(Subscription<DP, PrivateType> subscription) {
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // co.tinode.tinodesdk.Topic
    public PrivateType getPriv() {
        return null;
    }

    public void setPriv(PrivateType privateType) {
    }

    public MeTopic(Tinode tinode, Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> jcTopicListener) {
        super(tinode, Tinode.TOPIC_ME, jcTopicListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MeTopic(Tinode tinode, Description<DP, PrivateType> description) {
        super(tinode, Tinode.TOPIC_ME, description);
    }

    public void setTypes(JavaType javaType) {
        this.mTinode.setMeTypeOfMetaPacket(javaType);
    }

    @Override // co.tinode.tinodesdk.Topic
    protected void addSubToCache(Subscription<DP, PrivateType> subscription) {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    protected void removeSubFromCache(Subscription subscription) {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    public PromisedReply<ServerMessage> publish(Drafty drafty, boolean z) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    public PromisedReply<ServerMessage> publishOrder(String str, int i, String str2, boolean z) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    public Subscription getSubscription(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    public Collection<Subscription<DP, PrivateType>> getSubscriptions() {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    protected void routeMetaSub(MsgServerMeta<DP, PrivateType, DP, PrivateType> msgServerMeta) {
        Subscription<DP, PrivateType>[] subscriptionArr;
        Subscription<DP, PrivateType>[] subscriptionArr2;
        Topic topic;
        TopicData topicData;
        String str;
        Subscription<DP, PrivateType>[] subscriptionArr3;
        Topic topic2;
        String str2;
        for (Subscription<DP, PrivateType> subscription : msgServerMeta.sub) {
            if (!(subscription.pub == null || subscription.topic == null || !subscription.topic.startsWith(Tinode.TOPIC_USR_PREFIX))) {
                if (subscription.user == null) {
                    subscription.user = subscription.topic;
                }
                this.mTinode.updateUser(subscription);
            }
            Topic topic3 = this.mTinode.getTopic(TopicData.sub2Object(subscription));
            if (topic3 != null) {
                if (subscription.deleted != null) {
                    this.mTinode.unregisterTopic(subscription.topic);
                } else {
                    topic3.update(subscription);
                    if (topic3.mListener != null) {
                        topic3.mListener.onContUpdate(subscription);
                    }
                }
                for (Topic topic4 : this.mTinode.getTopicListByName(subscription.topic)) {
                    topic4.setOnline(subscription.online == null ? false : subscription.online.booleanValue());
                }
                Tinode tinode = this.mTinode;
                String name = topic3.getName();
                String str3 = "off";
                if (subscription.online != null && subscription.online.booleanValue()) {
                    str3 = "on";
                }
                tinode.updateTopicOnline(name, str3);
            } else if (subscription.deleted == null) {
                this.mTinode.registerTopic(this.mTinode.newTopic(subscription));
            }
            if (this.mListener != null) {
                this.mListener.onMetaSub(subscription);
            }
        }
        if (msgServerMeta.ordersubs != null) {
            for (Subscription<DP, PrivateType> subscription2 : msgServerMeta.ordersubs) {
                if (!(subscription2.pub == null || subscription2.topic == null || !subscription2.topic.startsWith(Tinode.TOPIC_USR_PREFIX))) {
                    if (subscription2.user == null) {
                        subscription2.user = subscription2.topic;
                    }
                    this.mTinode.updateUser(subscription2);
                }
                if (!JCCoreHttpInterface.isNull(subscription2.orderId)) {
                    if (subscription2.topic.contains(C16737c.f52602r)) {
                        String[] split = subscription2.topic.split(C16737c.f52602r);
                        String str4 = split[0];
                        str2 = split[1];
                        String myId = Cache.getTinode().getMyId();
                        if (!str4.equals(myId)) {
                            str2 = str4;
                        } else if (str2.equals(myId)) {
                            str2 = "";
                        }
                    } else {
                        str2 = subscription2.topic;
                    }
                    topic2 = this.mTinode.getTopicOrder(str2, subscription2.orderId);
                } else {
                    topic2 = null;
                }
                if (topic2 != null) {
                    if (subscription2.deleted != null) {
                        this.mTinode.unregisterTopic(subscription2.topic);
                    } else {
                        topic2.update(subscription2);
                        if (topic2.mListener != null) {
                            topic2.mListener.onContUpdate(subscription2);
                        }
                    }
                } else if (subscription2.deleted == null) {
                    this.mTinode.registerTopic(this.mTinode.newTopic(subscription2));
                }
                if (this.mListener != null) {
                    this.mListener.onMetaSub(subscription2);
                }
            }
        }
        if (msgServerMeta.workordersubs != null) {
            for (Subscription<DP, PrivateType> subscription3 : msgServerMeta.workordersubs) {
                if (!(subscription3.pub == null || subscription3.topic == null || !subscription3.topic.startsWith(Tinode.TOPIC_USR_PREFIX))) {
                    if (subscription3.user == null) {
                        subscription3.user = subscription3.topic;
                    }
                    this.mTinode.updateUser(subscription3);
                }
                if (!JCCoreHttpInterface.isNull(subscription3.workOrderId)) {
                    if (subscription3.topic.contains(C16737c.f52602r)) {
                        String[] split2 = subscription3.topic.split(C16737c.f52602r);
                        String str5 = split2[0];
                        str = split2[1];
                        String myId2 = Cache.getTinode().getMyId();
                        if (!str5.equals(myId2)) {
                            str = str5;
                        } else if (str.equals(myId2)) {
                            str = "";
                        }
                    } else {
                        str = subscription3.topic;
                    }
                    subscription3.topic = str;
                    topicData = TopicData.sub2Object(subscription3);
                    topic = this.mTinode.getTopic(topicData);
                } else {
                    topicData = null;
                    topic = null;
                }
                if (topic != null) {
                    if (subscription3.deleted != null) {
                        this.mTinode.unregisterTopic(Tinode.getUnionKkeyWork(subscription3.topic, subscription3.workOrderId));
                    } else {
                        topic.update(subscription3);
                        if (topic.mListener != null) {
                            topic.mListener.onContUpdate(subscription3);
                        }
                    }
                } else if (subscription3.deleted == null && topicData != null) {
                    this.mTinode.registerTopic(Tinode.newTopicTmp(topicData, null));
                }
                if (this.mListener != null) {
                    this.mListener.onMetaSub(subscription3);
                }
            }
        }
        if (this.mListener != null) {
            this.mListener.onSubsUpdated();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.Topic
    public void routePres(MsgServerPres msgServerPres) {
        Topic topic = this.mTinode.getTopic(TopicData.pres2Object(msgServerPres));
        MsgServerPres.What parseWhat = MsgServerPres.parseWhat(msgServerPres.what);
        if (topic != null) {
            switch (parseWhat) {
                case ON:
                    topic.setOnline(true);
                    break;
                case OFF:
                    topic.setOnline(false);
                    topic.setLastSeen(new Date());
                    break;
                case MSG:
                    topic.setSeq(msgServerPres.seq.intValue());
                    topic.setTouched(new Date());
                    if (msgServerPres.msgTime != null) {
                        topic.setMsgTime(msgServerPres.msgTime);
                    }
                    topic.setContent(msgServerPres.seq.intValue(), msgServerPres.content);
                    break;
                case UPD:
                    getMeta(getMetaGetBuilder().withGetSub(msgServerPres.src).build());
                    break;
                case ACS:
                    if (topic.updateAccessMode(msgServerPres.dacs) && this.mStore != null) {
                        this.mStore.topicUpdate(topic);
                        break;
                    }
                    break;
                case UA:
                    topic.setLastSeen(new Date(), msgServerPres.f3990ua);
                    break;
                case RECV:
                    topic.setRecv(msgServerPres.seq.intValue());
                    break;
                case READ:
                    topic.setRead(msgServerPres.seq.intValue());
                    break;
                case GONE:
                    this.mTinode.unregisterTopic(msgServerPres.src);
                    break;
            }
        } else {
            int i = C19061.$SwitchMap$co$tinode$tinodesdk$model$MsgServerPres$What[parseWhat.ordinal()];
            if (i == 5) {
                Acs acs = new Acs();
                acs.update(msgServerPres.dacs);
                if (acs.isModeDefined()) {
                    getMeta(getMetaGetBuilder().withGetSub(msgServerPres.src).build());
                } else {
                    Log.d(TAG, "Unexpected access mode in presence: '" + msgServerPres.dacs.want + "'/'" + msgServerPres.dacs.given + "'");
                }
            } else if (i != 11) {
                Log.d(TAG, "Topic not found in me.routePres: " + msgServerPres.what + " in " + msgServerPres.src);
            }
        }
        if (this.mListener != null) {
            if (parseWhat == MsgServerPres.What.GONE) {
                this.mListener.onSubsUpdated();
            }
            this.mListener.onPres(msgServerPres);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.Topic
    public void topicLeft(boolean z, int i, String str) {
        super.topicLeft(z, i, str);
        List<Topic> topics = this.mTinode.getTopics();
        if (topics != null) {
            for (Topic topic : topics) {
                topic.setOnline(false);
            }
        }
    }
}
