package e.t.a.j.b;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.model.BaseSocketEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SendMessageEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.i.g;
import e.t.a.i.q;
import e.t.a.i.y;
import java.util.List;
import java.util.UUID;

/* compiled from: MessageHelper.java */
/* loaded from: classes2.dex */
public class e {

    /* compiled from: MessageHelper.java */
    /* loaded from: classes2.dex */
    public static class a extends TypeToken<BaseSocketEntity<SocketMessageEvent>> {
    }

    public static String a(SendMessageEntity sendMessageEntity, String str) {
        Gson create = new GsonBuilder().disableHtmlEscaping().create();
        BaseSocketEntity baseSocketEntity = new BaseSocketEntity();
        baseSocketEntity.setMessageType(str);
        baseSocketEntity.setBusinessData(sendMessageEntity);
        baseSocketEntity.setRandomStr(y.a());
        baseSocketEntity.setTimestampStr(y.b());
        baseSocketEntity.setSign(a(create, sendMessageEntity, baseSocketEntity));
        return create.toJson(baseSocketEntity);
    }

    public static SocketMessageEvent b(String str) {
        SocketMessageEvent socketMessageEvent;
        Exception e2;
        OutOfMemoryError e3;
        try {
        } catch (Exception e4) {
            e2 = e4;
            socketMessageEvent = null;
        } catch (OutOfMemoryError e5) {
            e3 = e5;
            socketMessageEvent = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BaseSocketEntity baseSocketEntity = (BaseSocketEntity) new Gson().fromJson(str, new a().getType());
        socketMessageEvent = (SocketMessageEvent) baseSocketEntity.getBusinessData();
        try {
            socketMessageEvent.messageType = baseSocketEntity.getMessageType();
        } catch (Exception e6) {
            e2 = e6;
            e2.printStackTrace();
            return socketMessageEvent;
        } catch (OutOfMemoryError e7) {
            e3 = e7;
            e3.printStackTrace();
            return socketMessageEvent;
        }
        return socketMessageEvent;
    }

    public static String c(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "chatReceipt");
    }

    public static String d(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "liveControl");
    }

    public static String e(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "gift");
    }

    public static String f(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "goOut");
    }

    public static String g(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "grabGiftBox");
    }

    public static String h(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "propSend");
    }

    public static String i(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "shield");
    }

    public static String j(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "liveAdminBanPost");
    }

    public static String k(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "liveAdminGoOut");
    }

    public static String l(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "userPrivateMessageReceipt");
    }

    public static String b(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "chat");
    }

    public static String a(@NonNull Gson gson, SendMessageEntity sendMessageEntity, BaseSocketEntity baseSocketEntity) {
        String json = gson.toJson(sendMessageEntity);
        return q.b(json + baseSocketEntity.getTimestampStr() + baseSocketEntity.getRandomStr() + g.a().f13869b);
    }

    public static SendMessageEntity b(String str, String str2, String str3) {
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

    public static String a(SendMessageEntity sendMessageEntity) {
        if (sendMessageEntity == null) {
            return null;
        }
        return a(sendMessageEntity, "banPost");
    }

    public static SendMessageEntity a(GiftItemEntity giftItemEntity) {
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

    public static SendMessageEntity b(String str, String str2, String str3, String str4, String str5) {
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

    public static SendMessageEntity a(String str, String str2, String str3, String str4) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str;
        sendMessageEntity.targetName = str2;
        sendMessageEntity.duration = str3;
        sendMessageEntity.banPostStatus = str4;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.giftBoxUniqueCode = str;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, String str2, String str3, String str4, String str5) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.liveId = str;
        sendMessageEntity.liveCount = str2;
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.targetId = str3;
        sendMessageEntity.targetName = str4;
        sendMessageEntity.liveType = str5;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, String str2, String str3, boolean z) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str2;
        sendMessageEntity.targetName = str3;
        sendMessageEntity.action = z ? "1" : "2";
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, String str2, boolean z) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str2;
        sendMessageEntity.shieldStatus = z ? "1" : "2";
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, int i2) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = str;
        String str2 = "1";
        sendMessageEntity.openDanmu = i2 == 1 ? str2 : "0";
        if (i2 != 2) {
            str2 = "0";
        }
        sendMessageEntity.openNobilityDanmu = str2;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(MsgDetailListEntity msgDetailListEntity) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = msgDetailListEntity.msg;
        sendMessageEntity.openDanmu = "0";
        sendMessageEntity.openNobilityDanmu = "0";
        sendMessageEntity.messageId = msgDetailListEntity.messageId;
        sendMessageEntity.privateMsg = "1";
        sendMessageEntity.recipientId = msgDetailListEntity.targetId;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, String str2, String str3) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.count = str;
        sendMessageEntity.propId = str2;
        sendMessageEntity.liveCount = str3;
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, String str2) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.senderId = str;
        sendMessageEntity.messageId = str2;
        sendMessageEntity.status = "1";
        return sendMessageEntity;
    }

    public static SendMessageEntity a(String str, List<String> list) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.offlineFlag = str;
        sendMessageEntity.messageIdList = list;
        return sendMessageEntity;
    }
}
