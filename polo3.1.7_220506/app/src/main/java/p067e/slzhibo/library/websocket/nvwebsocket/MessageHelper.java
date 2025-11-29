package p067e.slzhibo.library.websocket.nvwebsocket;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.model.BaseSocketEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SendMessageEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.p017db.MsgDetailListEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;
import java.util.UUID;
import p067e.slzhibo.library.utils.CommonTransferUtils;
import p067e.slzhibo.library.utils.MD5Utils;
import p067e.slzhibo.library.utils.SignRequestUtils;

/* renamed from: e.t.a.j.b.e */
/* loaded from: classes2.dex */
public class MessageHelper {

    /* compiled from: MessageHelper.java */
    /* renamed from: e.t.a.j.b.e$a */
    /* loaded from: classes2.dex */
    public static class C6072a extends TypeToken<BaseSocketEntity<SocketMessageEvent>> {
    }

    /* renamed from: a */
    public static String m1076a(SendMessageEntity sendMessageEntity, String str) {
        Gson create = new GsonBuilder().disableHtmlEscaping().create();
        BaseSocketEntity baseSocketEntity = new BaseSocketEntity();
        baseSocketEntity.setMessageType(str);
        baseSocketEntity.setBusinessData(sendMessageEntity);
        baseSocketEntity.setRandomStr(SignRequestUtils.m1093a());
        baseSocketEntity.setTimestampStr(SignRequestUtils.m1091b());
        baseSocketEntity.setSign(m1079a(create, sendMessageEntity, baseSocketEntity));
        return create.toJson(baseSocketEntity);
    }

    /* renamed from: b */
    public static SocketMessageEvent m1064b(String str) {
        SocketMessageEvent socketMessageEvent;
        Exception e;
        OutOfMemoryError e2;
        try {
        } catch (Exception e3) {
            e = e3;
            socketMessageEvent = null;
        } catch (OutOfMemoryError e4) {
            e2 = e4;
            socketMessageEvent = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BaseSocketEntity baseSocketEntity = (BaseSocketEntity) new Gson().fromJson(str, new C6072a().getType());
        socketMessageEvent = (SocketMessageEvent) baseSocketEntity.getBusinessData();
        try {
            socketMessageEvent.messageType = baseSocketEntity.getMessageType();
        } catch (Exception e5) {
            e = e5;
            e.printStackTrace();
            return socketMessageEvent;
        } catch (OutOfMemoryError e6) {
            e2 = e6;
            e2.printStackTrace();
            return socketMessageEvent;
        }
        return socketMessageEvent;
    }

    /* renamed from: c */
    public static String m1061c(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "chatReceipt");
    }

    /* renamed from: d */
    public static String m1060d(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "liveControl");
    }

    /* renamed from: e */
    public static String m1059e(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "gift");
    }

    /* renamed from: f */
    public static String m1058f(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "goOut");
    }

    /* renamed from: g */
    public static String m1057g(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "grabGiftBox");
    }

    /* renamed from: h */
    public static String m1056h(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "propSend");
    }

    /* renamed from: i */
    public static String m1055i(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "shield");
    }

    /* renamed from: j */
    public static String m1054j(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "liveAdminBanPost");
    }

    /* renamed from: k */
    public static String m1053k(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "liveAdminGoOut");
    }

    /* renamed from: l */
    public static String m1052l(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "userPrivateMessageReceipt");
    }

    /* renamed from: b */
    public static String m1065b(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "chat");
    }

    /* renamed from: a */
    public static String m1079a(@NonNull Gson gson, SendMessageEntity sendMessageEntity, BaseSocketEntity baseSocketEntity) {
        String json = gson.toJson(sendMessageEntity);
        return MD5Utils.m1143b(json + baseSocketEntity.getTimestampStr() + baseSocketEntity.getRandomStr() + CommonTransferUtils.m1583a().f20071b);
    }

    /* renamed from: b */
    public static SendMessageEntity m1063b(String str, String str2, String str3) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.userId = UserInfoManager.getInstance().getUserId();
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.liveId = str;
        sendMessageEntity.targetId = str2;
        sendMessageEntity.targetName = str3;
        sendMessageEntity.banPostStatus = "1";
        sendMessageEntity.role = "5";
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static String m1077a(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return m1076a(sendMessageEntity, "banPost");
    }

    /* renamed from: a */
    public static SendMessageEntity m1078a(GiftItemEntity giftItemEntity) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.effectType = String.valueOf(giftItemEntity.effect_type);
        sendMessageEntity.markId = giftItemEntity.markId;
        sendMessageEntity.sex = UserInfoManager.getInstance().getUserSex();
        sendMessageEntity.giftNum = String.valueOf(giftItemEntity.giftNum);
        sendMessageEntity.giftName = giftItemEntity.name;
        sendMessageEntity.anchorId = giftItemEntity.anchorId;
        sendMessageEntity.anchorName = giftItemEntity.anchorName;
        sendMessageEntity.avatar = UserInfoManager.getInstance().getAvatar();
        sendMessageEntity.createTime = String.valueOf(System.currentTimeMillis());
        sendMessageEntity.price = giftItemEntity.price;
        sendMessageEntity.liveCount = giftItemEntity.liveCount;
        sendMessageEntity.clientIp = giftItemEntity.clientIp;
        sendMessageEntity.appId = UserInfoManager.getInstance().getAppId();
        sendMessageEntity.uuid = UUID.randomUUID().toString();
        sendMessageEntity.guardType = String.valueOf(giftItemEntity.guardType);
        sendMessageEntity.boxType = giftItemEntity.boxType;
        sendMessageEntity.giftCostType = giftItemEntity.giftCostType;
        sendMessageEntity.isStarGift = giftItemEntity.isStarGift;
        sendMessageEntity.followStatus = AppUtils.isAttentionAnchor(giftItemEntity.anchorId) ? "1" : "0";
        return sendMessageEntity;
    }

    /* renamed from: b */
    public static SendMessageEntity m1062b(String str, String str2, String str3, String str4, String str5) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.userId = UserInfoManager.getInstance().getUserId();
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.liveId = str;
        sendMessageEntity.liveCount = str2;
        sendMessageEntity.targetId = str3;
        sendMessageEntity.targetName = str4;
        sendMessageEntity.role = "5";
        sendMessageEntity.liveType = str5;
        sendMessageEntity.goOutStatus = "1";
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1070a(String str, String str2, String str3, String str4) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str;
        sendMessageEntity.targetName = str2;
        sendMessageEntity.duration = str3;
        sendMessageEntity.banPostStatus = str4;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1074a(String str) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.giftBoxUniqueCode = str;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1069a(String str, String str2, String str3, String str4, String str5) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.liveId = str;
        sendMessageEntity.liveCount = str2;
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.targetId = str3;
        sendMessageEntity.targetName = str4;
        sendMessageEntity.liveType = str5;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1068a(String str, String str2, String str3, boolean z) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str2;
        sendMessageEntity.targetName = str3;
        sendMessageEntity.action = z ? "1" : "2";
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1067a(String str, String str2, boolean z) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str2;
        sendMessageEntity.shieldStatus = z ? "1" : "2";
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1073a(String str, int i) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = str;
        String str2 = "1";
        sendMessageEntity.openDanmu = i == 1 ? str2 : "0";
        if (i != 2) {
            str2 = "0";
        }
        sendMessageEntity.openNobilityDanmu = str2;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1075a(MsgDetailListEntity msgDetailListEntity) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = msgDetailListEntity.msg;
        sendMessageEntity.openDanmu = "0";
        sendMessageEntity.openNobilityDanmu = "0";
        sendMessageEntity.messageId = msgDetailListEntity.messageId;
        sendMessageEntity.privateMsg = "1";
        sendMessageEntity.recipientId = msgDetailListEntity.targetId;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1071a(String str, String str2, String str3) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.count = str;
        sendMessageEntity.propId = str2;
        sendMessageEntity.liveCount = str3;
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1072a(String str, String str2) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.senderId = str;
        sendMessageEntity.messageId = str2;
        sendMessageEntity.status = "1";
        return sendMessageEntity;
    }

    /* renamed from: a */
    public static SendMessageEntity m1066a(String str, List<String> list) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.offlineFlag = str;
        sendMessageEntity.messageIdList = list;
        return sendMessageEntity;
    }
}
