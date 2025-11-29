package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class TopicData implements Serializable {

    /* renamed from: id */
    public long f3994id;
    public String logo;
    public String name;
    public String nickName;
    public String orderId;
    public String topicName;
    public EnumC2011TT topicType = EnumC2011TT.UNKNOW;
    public String userId;
    public int userType;
    public String workOrderId;

    /* renamed from: co.tinode.tinodesdk.model.TopicData$TT */
    /* loaded from: classes3.dex */
    public enum EnumC2011TT {
        ME,
        MALL,
        CUSTOMER,
        CHAT,
        CHATWORLD,
        CHATSYSTEM,
        CHATGROUP,
        AGENTCHAT,
        UNKNOW
    }

    public static TopicData getAgentChatData(String str, String str2) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.AGENTCHAT;
        topicData.topicName = str;
        topicData.userType = 1;
        topicData.userId = str2;
        return topicData;
    }

    public static TopicData getOrderData(String str, String str2) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.MALL;
        topicData.topicName = str;
        topicData.orderId = str2;
        return topicData;
    }

    public static TopicData getWorkOrderData(String str, String str2) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.CUSTOMER;
        topicData.topicName = str;
        topicData.workOrderId = str2;
        return topicData;
    }

    public static TopicData getChatData(String str) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.UNKNOW;
        topicData.topicName = str;
        return topicData;
    }

    public static TopicData getChatData(String str, int i, String str2) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.CHAT;
        topicData.topicName = str;
        topicData.userType = i;
        topicData.userId = str2;
        return topicData;
    }

    public static TopicData getChatWorldData(String str) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.CHATWORLD;
        topicData.topicName = str;
        return topicData;
    }

    public static TopicData getChatSystemData(String str) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.CHATSYSTEM;
        topicData.topicName = str;
        return topicData;
    }

    public static TopicData getChatGroupData(String str) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.CHATGROUP;
        topicData.topicName = str;
        return topicData;
    }

    public static TopicData getUnknowData(String str) {
        TopicData topicData = new TopicData();
        topicData.topicType = EnumC2011TT.UNKNOW;
        topicData.topicName = str;
        return topicData;
    }

    public static TopicData meta2Object(MsgServerMeta msgServerMeta) {
        if (Tinode.TOPIC_ME.equals(msgServerMeta.topic)) {
            TopicData topicData = new TopicData();
            topicData.topicType = EnumC2011TT.ME;
            topicData.topicName = msgServerMeta.topic;
            return topicData;
        } else if (!JCCoreHttpInterface.isNull(msgServerMeta.orderId)) {
            return getOrderData(msgServerMeta.topic, msgServerMeta.orderId);
        } else {
            if (!JCCoreHttpInterface.isNull(msgServerMeta.workOrderId)) {
                return getWorkOrderData(msgServerMeta.topic, msgServerMeta.workOrderId);
            }
            if (Topic.TopicType.GRP == Topic.getTopicTypeByName(msgServerMeta.topic)) {
                if (JCCoreInterface.getTopic() == null || !msgServerMeta.topic.equals(JCCoreInterface.getTopic())) {
                    return getChatGroupData(msgServerMeta.topic);
                }
                return getChatWorldData(msgServerMeta.topic);
            } else if (msgServerMeta.desc != null) {
                return getUnknowData(msgServerMeta.topic);
            } else {
                Subscription[] subscriptionArr = msgServerMeta.sub;
                if (subscriptionArr != null) {
                    for (Subscription subscription : subscriptionArr) {
                        if (subscription.type == 3 && !JCCoreHttpInterface.isNull(subscription.userId)) {
                            return getChatData(msgServerMeta.topic, subscription.type, subscription.userId);
                        }
                        if (subscription.type == 5 && !JCCoreHttpInterface.isNull(subscription.userId)) {
                            return getChatSystemData(msgServerMeta.topic);
                        }
                        if (subscription.type == 1 && !JCCoreHttpInterface.isNull(subscription.userId)) {
                            return getAgentChatData(msgServerMeta.topic, subscription.userId);
                        }
                    }
                }
                return getUnknowData(msgServerMeta.topic);
            }
        }
    }

    public static TopicData data2Object(MsgServerData msgServerData) {
        if (Tinode.TOPIC_ME.equals(msgServerData.topic)) {
            TopicData topicData = new TopicData();
            topicData.topicType = EnumC2011TT.ME;
            topicData.topicName = msgServerData.topic;
            return topicData;
        } else if (!JCCoreHttpInterface.isNull(msgServerData.orderId)) {
            return getOrderData(msgServerData.topic, msgServerData.orderId);
        } else {
            if (!JCCoreHttpInterface.isNull(msgServerData.workOrderId)) {
                return getWorkOrderData(msgServerData.topic, msgServerData.workOrderId);
            }
            if (msgServerData.type == 3 && !JCCoreHttpInterface.isNull(msgServerData.userId)) {
                return getChatData(msgServerData.topic, msgServerData.type, msgServerData.userId);
            }
            if (msgServerData.type == 5 && !JCCoreHttpInterface.isNull(msgServerData.userId)) {
                return getChatSystemData(msgServerData.topic);
            }
            if (JCCoreInterface.getTopic() == null || !msgServerData.topic.equals(JCCoreInterface.getTopic())) {
                return getUnknowData(msgServerData.topic);
            }
            return getChatWorldData(msgServerData.topic);
        }
    }

    public static TopicData presTopic2Object(MsgServerPres msgServerPres) {
        if (Tinode.TOPIC_ME.equals(msgServerPres.topic)) {
            TopicData topicData = new TopicData();
            topicData.topicType = EnumC2011TT.ME;
            topicData.topicName = msgServerPres.topic;
            return topicData;
        } else if (!JCCoreHttpInterface.isNull(msgServerPres.orderId)) {
            return getOrderData(msgServerPres.topic, msgServerPres.orderId);
        } else {
            if (!JCCoreHttpInterface.isNull(msgServerPres.workOrderId)) {
                return getWorkOrderData(msgServerPres.topic, msgServerPres.workOrderId);
            }
            if (msgServerPres.type == 3 && !JCCoreHttpInterface.isNull(msgServerPres.userId)) {
                return getChatData(msgServerPres.topic, msgServerPres.type, msgServerPres.userId);
            }
            if (msgServerPres.type == 5 && !JCCoreHttpInterface.isNull(msgServerPres.userId)) {
                return getChatSystemData(msgServerPres.topic);
            }
            if (JCCoreInterface.getTopic() == null || !msgServerPres.topic.equals(JCCoreInterface.getTopic())) {
                return getUnknowData(msgServerPres.topic);
            }
            return getChatWorldData(msgServerPres.topic);
        }
    }

    public static TopicData pres2Object(MsgServerPres msgServerPres) {
        if (Tinode.TOPIC_ME.equals(msgServerPres.src)) {
            TopicData topicData = new TopicData();
            topicData.topicType = EnumC2011TT.ME;
            topicData.topicName = msgServerPres.src;
            return topicData;
        } else if (!JCCoreHttpInterface.isNull(msgServerPres.orderId)) {
            return getOrderData(msgServerPres.src, msgServerPres.orderId);
        } else {
            if (!JCCoreHttpInterface.isNull(msgServerPres.workOrderId)) {
                return getWorkOrderData(msgServerPres.src, msgServerPres.workOrderId);
            }
            if (msgServerPres.type == 3 && !JCCoreHttpInterface.isNull(msgServerPres.userId)) {
                return getChatData(msgServerPres.src, msgServerPres.type, msgServerPres.userId);
            }
            if (msgServerPres.type == 5 && !JCCoreHttpInterface.isNull(msgServerPres.userId)) {
                return getChatSystemData(msgServerPres.src);
            }
            if (JCCoreInterface.getTopic() == null || !msgServerPres.src.equals(JCCoreInterface.getTopic())) {
                return getUnknowData(msgServerPres.src);
            }
            return getChatWorldData(msgServerPres.src);
        }
    }

    public static TopicData sub2Object(Subscription subscription) {
        if (Tinode.TOPIC_ME.equals(subscription.topic)) {
            TopicData topicData = new TopicData();
            topicData.topicType = EnumC2011TT.ME;
            topicData.topicName = subscription.topic;
            return topicData;
        } else if (!JCCoreHttpInterface.isNull(subscription.orderId)) {
            return getOrderData(subscription.topic, subscription.orderId);
        } else {
            if (!JCCoreHttpInterface.isNull(subscription.workOrderId)) {
                return getWorkOrderData(subscription.topic, subscription.workOrderId);
            }
            if (subscription.type == 3 && !JCCoreHttpInterface.isNull(subscription.userId)) {
                return getChatData(subscription.topic, subscription.type, subscription.userId);
            }
            if (subscription.type == 5 && !JCCoreHttpInterface.isNull(subscription.userId)) {
                return getChatSystemData(subscription.topic);
            }
            if (JCCoreInterface.getTopic() == null || !subscription.topic.equals(JCCoreInterface.getTopic())) {
                return getUnknowData(subscription.topic);
            }
            return getChatWorldData(subscription.topic);
        }
    }

    public static TopicData user2Object(JCCoreUserData jCCoreUserData) {
        TopicData topicData = new TopicData();
        topicData.userId = "" + jCCoreUserData.getId();
        topicData.topicName = Tinode.TOPIC_USR_PREFIX + jCCoreUserData.getTinodeIdEncode();
        topicData.nickName = jCCoreUserData.getNickname();
        topicData.userType = 3;
        topicData.topicType = EnumC2011TT.CHAT;
        return topicData;
    }

    public static TopicData group2Object(long j, String str, String str2, String str3) {
        TopicData topicData = new TopicData();
        topicData.f3994id = j;
        topicData.topicName = str3;
        topicData.nickName = str2;
        topicData.logo = str;
        topicData.topicType = EnumC2011TT.CHATGROUP;
        return topicData;
    }
}
