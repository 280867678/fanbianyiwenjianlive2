package co.tinode.tinodesdk;

import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;
import com.fasterxml.jackson.databind.JavaType;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class FndTopic<SP> extends Topic<String, String, SP, String[]> {
    private static final String TAG = "FndTopic";

    public FndTopic(Tinode tinode, Topic.JcTopicListener jcTopicListener) {
        super(tinode, Tinode.TOPIC_FND, jcTopicListener);
    }

    public void setTypes(JavaType javaType) {
        this.mTinode.setFndTypeOfMetaPacket(javaType);
    }

    @Override // co.tinode.tinodesdk.Topic
    public PromisedReply<ServerMessage> publish(Drafty drafty, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    public PromisedReply<ServerMessage> publishOrder(String str, int i, String str2, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // co.tinode.tinodesdk.Topic
    protected void addSubToCache(Subscription subscription) {
        if (this.mSubs == null) {
            this.mSubs = new HashMap<>();
        }
        this.mSubs.put(subscription.user != null ? subscription.user : subscription.topic, subscription);
    }

    @Override // co.tinode.tinodesdk.Topic
    protected void routeMetaSub(MsgServerMeta msgServerMeta) {
        Subscription[] subscriptionArr = msgServerMeta.sub;
        int length = subscriptionArr.length;
        for (int i = 0; i < length; i++) {
            Subscription subscription = subscriptionArr[i];
            Subscription subscription2 = getSubscription(subscription.user != null ? subscription.user : subscription.topic);
            if (subscription2 != null) {
                subscription2.merge(subscription);
                subscription = subscription2;
            } else {
                addSubToCache(subscription);
            }
            if (this.mListener != null) {
                this.mListener.onMetaSub(subscription);
            }
        }
        if (this.mListener != null) {
            this.mListener.onSubsUpdated();
        }
    }

    @Override // co.tinode.tinodesdk.Topic
    public Subscription getSubscription(String str) {
        if (this.mSubs != null) {
            return (Subscription) this.mSubs.get(str);
        }
        return null;
    }

    @Override // co.tinode.tinodesdk.Topic
    public Collection getSubscriptions() {
        if (this.mSubs != null) {
            return this.mSubs.values();
        }
        return null;
    }
}
