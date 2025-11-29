package co.tinode.tinodesdk;

import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.Description;
import co.tinode.tinodesdk.model.MetaSetDesc;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgSetMeta;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;

/* loaded from: classes3.dex */
public class ComTopic<DP> extends Topic<DP, PrivateType, DP, PrivateType> {

    /* loaded from: classes2.dex */
    public static class ComListener<DP> extends Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> {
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

    public ComTopic(Tinode tinode, Subscription<DP, PrivateType> subscription) {
        super(tinode, subscription);
    }

    public ComTopic(Tinode tinode, String str, Description<DP, PrivateType> description) {
        super(tinode, str, description);
    }

    public ComTopic(Tinode tinode, String str, Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> jcTopicListener) {
        super(tinode, str, jcTopicListener);
    }

    public ComTopic(Tinode tinode, String str, String str2, int i, String str3, Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> jcTopicListener) {
        super(tinode, str, str2, i, str3, jcTopicListener);
    }

    public ComTopic(Tinode tinode, String str, String str2, Topic.JcTopicListener<DP, PrivateType, DP, PrivateType> jcTopicListener) {
        super(tinode, str, str2, jcTopicListener);
    }

    public ComTopic(Tinode tinode, Topic.JcTopicListener jcTopicListener) {
        super(tinode, jcTopicListener);
    }

    public void setPriv(String str) {
        PrivateType privateType = (PrivateType) super.getPriv();
        if (privateType == null) {
            privateType = new PrivateType();
        }
        privateType.setComment(str);
        super.setPriv((ComTopic<DP>) privateType);
    }

    public String getComment() {
        PrivateType privateType = (PrivateType) super.getPriv();
        if (privateType != null) {
            return privateType.getComment();
        }
        return null;
    }

    @Override // co.tinode.tinodesdk.Topic
    public boolean isArchived() {
        PrivateType privateType = (PrivateType) super.getPriv();
        Boolean isArchived = privateType != null ? privateType.isArchived() : Boolean.FALSE;
        if (isArchived != null) {
            return isArchived.booleanValue();
        }
        return false;
    }

    public PromisedReply<ServerMessage> updateArchived(boolean z) {
        PrivateType privateType = new PrivateType();
        privateType.setArchived(z);
        return setMeta(new MsgSetMeta<>(new MetaSetDesc(null, privateType)));
    }
}
