package com.slzhibo.library.websocket.nvwebsocket;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.model.BaseSocketEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SendMessageEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CommonTransferUtils;
import com.slzhibo.library.utils.MD5Utils;
import com.slzhibo.library.utils.SignRequestUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.emoji.EmojiParser;
import java.util.List;
import java.util.UUID;

public class MessageHelper {
    private MessageHelper() {
    }

    public static String makeSocketSendMessage(SendMessageEntity sendMessageEntity, String str) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, str);
    }

    public static String makeGiftMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_GIFT_TYPE);
    }

    private static String createMsg(SendMessageEntity sendMessageEntity, String str) {
        Gson create = new GsonBuilder().disableHtmlEscaping().create();
        BaseSocketEntity baseSocketEntity = new BaseSocketEntity();
        baseSocketEntity.setMessageType(str);
        baseSocketEntity.setBusinessData(sendMessageEntity);
        baseSocketEntity.setRandomStr(SignRequestUtils.getRandomString());
        baseSocketEntity.setTimestampStr(SignRequestUtils.getTimestampString());
        baseSocketEntity.setSign(formatSign(create, sendMessageEntity, baseSocketEntity));
        return create.toJson(baseSocketEntity);
    }

    private static String formatSign(@NonNull Gson gson, SendMessageEntity sendMessageEntity, BaseSocketEntity baseSocketEntity) {
        gson = gson.toJson(sendMessageEntity);
        sendMessageEntity = new StringBuilder();
        sendMessageEntity.append(gson);
        sendMessageEntity.append(baseSocketEntity.getTimestampStr());
        sendMessageEntity.append(baseSocketEntity.getRandomStr());
        sendMessageEntity.append(CommonTransferUtils.getSingleton().SIGN_SOCKET_KEY);
        return MD5Utils.hash(sendMessageEntity.toString());
    }

    public static String makeEnterMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_ENTER_TYPE);
    }

    public static SocketMessageEvent parseSocketData(String str) {
        SocketMessageEvent socketMessageEvent;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            BaseSocketEntity baseSocketEntity = (BaseSocketEntity) new Gson().fromJson(str, new TypeToken<BaseSocketEntity<SocketMessageEvent>>() {
            }.getType());
            socketMessageEvent = (SocketMessageEvent) baseSocketEntity.getBusinessData();
            try {
                socketMessageEvent.messageType = baseSocketEntity.getMessageType();
            } catch (Exception e) {
                str = e;
                str.printStackTrace();
                return socketMessageEvent;
            } catch (OutOfMemoryError e2) {
                str = e2;
                str.printStackTrace();
                return socketMessageEvent;
            }
            return socketMessageEvent;
        } catch (Exception e3) {
            str = e3;
            socketMessageEvent = null;
            str.printStackTrace();
            return socketMessageEvent;
        } catch (OutOfMemoryError e4) {
            str = e4;
            socketMessageEvent = null;
            str.printStackTrace();
            return socketMessageEvent;
        }
    }

    public static String makeChatMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, "chat");
    }

    public static String makeLeaveMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, "leave");
    }

    public static String makeBannedMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_BAN_POST_TYPE);
    }

    public static String makeSuperBannedMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_LIVEADMIN_BANPOST_TYPE);
    }

    public static String makeSuperGoOutMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_LIVEADMIN_GOOUT_TYPE);
    }

    public static String makeGrabGiftBoxMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_GRAB_GIFT_BOX_TYPE);
    }

    public static String makeGoOutMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_GOOUT_TYPE);
    }

    public static String makeCtrlMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_LIVECONTROL_TYPE);
    }

    public static String makePostIntervalMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_POSTINTERVAL_TYPE);
    }

    public static String makeSpeakLevelMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_LIVE_SETTING_TYPE);
    }

    public static String makeBannedAllMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_BANPOSTALL_TYPE);
    }

    public static String makeShieldMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_SHIELD_TYPE);
    }

    public static String makeNotifyMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_NOTIFY_TYPE);
    }

    public static String makePropSendMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_PROP_SEND_TYPE);
    }

    public static String makeChatReceiptMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_CHAT_RECEIPT_TYPE);
    }

    public static String makeUserPrivateMsgMessage(SendMessageEntity sendMessageEntity) {
        return sendMessageEntity == null ? null : createMsg(sendMessageEntity, ConnectSocketParams.MESSAGE_USER_PRIVATE_MESSAGE_RECEIPT);
    }

    public static SendMessageEntity convertToGiftMsg(GiftItemEntity giftItemEntity) {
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
        sendMessageEntity.followStatus = AppUtils.isAttentionAnchor(giftItemEntity.anchorId) != null ? "1" : "0";
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToBanMsg(String str, String str2, String str3, String str4) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.targetId = str;
        sendMessageEntity.targetName = str2;
        sendMessageEntity.duration = str3;
        sendMessageEntity.banPostStatus = str4;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToSuperBanMsg(String str, String str2, String str3) {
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

    public static SendMessageEntity convertToSuperGoOutMsg(String str, String str2, String str3, String str4, String str5) {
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

    public static SendMessageEntity convertToGrabGiftBoxMsg(String str) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.giftBoxUniqueCode = str;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToKickOutMsg(String str, String str2, String str3, String str4, String str5) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.liveId = str;
        sendMessageEntity.liveCount = str2;
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.targetId = str3;
        sendMessageEntity.targetName = str4;
        sendMessageEntity.liveType = str5;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToCtrlMsg(String str, String str2, String str3, boolean z) {
        str = new SendMessageEntity();
        str.targetId = str2;
        str.targetName = str3;
        str.action = z ? "1" : "2";
        return str;
    }

    public static SendMessageEntity convertToShieldMsg(String str, String str2, boolean z) {
        str = new SendMessageEntity();
        str.targetId = str2;
        str.shieldStatus = z ? "1" : "2";
        return str;
    }

    public static SendMessageEntity convertToChatMsg(String str, int i) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = str;
        str = "1";
        String str2 = "0";
        sendMessageEntity.openDanmu = i == 1 ? str : str2;
        if (i != 2) {
            str = str2;
        }
        sendMessageEntity.openNobilityDanmu = str;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToPrivateChatMsg(MsgDetailListEntity msgDetailListEntity) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.content = msgDetailListEntity.msg;
        String str = "0";
        sendMessageEntity.openDanmu = str;
        sendMessageEntity.openNobilityDanmu = str;
        sendMessageEntity.messageId = msgDetailListEntity.messageId;
        sendMessageEntity.privateMsg = "1";
        sendMessageEntity.recipientId = msgDetailListEntity.targetId;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToEnterMsg(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.userId = UserInfoManager.getInstance().getUserId();
        sendMessageEntity.liveId = str2;
        sendMessageEntity.enterType = str;
        sendMessageEntity.appId = UserInfoManager.getInstance().getAppId();
        sendMessageEntity.isReconnect = z ? "1" : "0";
        sendMessageEntity.expGrade = str3;
        sendMessageEntity.userName = UserInfoManager.getInstance().getUserNickname();
        sendMessageEntity.avatar = UserInfoManager.getInstance().getAvatar();
        sendMessageEntity.sex = UserInfoManager.getInstance().getUserSex();
        sendMessageEntity.role = str4;
        sendMessageEntity.guardType = str5;
        sendMessageEntity.carId = str6;
        sendMessageEntity.carName = str7;
        sendMessageEntity.carIcon = str8;
        sendMessageEntity.carOnlineUrl = str9;
        sendMessageEntity.carResUrl = str10;
        sendMessageEntity.isPlayCarAnim = str11;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToNotifyMsg(String str, String str2) {
        str = new SendMessageEntity();
        str.type = "2";
        str.typeMsg = EmojiParser.removeAllEmojis(str2);
        return str;
    }

    public static SendMessageEntity convertToSpeakLevelMsg(String str, String str2) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.liveId = str;
        sendMessageEntity.changeType = ConnectSocketParams.MESSAGE_SPEAKLEVEL_TYPE;
        sendMessageEntity.changeValue = str2;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToAllBanMsg(String str, boolean z) {
        str = new SendMessageEntity();
        str.banPostAllStatus = z ? "1" : "2";
        return str;
    }

    public static SendMessageEntity convertToPostInterval(String str, String str2) {
        str = new SendMessageEntity();
        str.postIntervalTimes = str2;
        return str;
    }

    public static SendMessageEntity convertToPropSend(String str, String str2, String str3) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.count = str;
        sendMessageEntity.propId = str2;
        sendMessageEntity.liveCount = str3;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToChatReceiptMsg(String str, String str2) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.senderId = str;
        sendMessageEntity.messageId = str2;
        sendMessageEntity.status = "1";
        return sendMessageEntity;
    }

    public static SendMessageEntity convertUserPrivateMsgReceiptMsg(String str, List<String> list) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.offlineFlag = str;
        sendMessageEntity.messageIdList = list;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToGiftMsgByVideoCall(GiftItemEntity giftItemEntity) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.videoCallNo = giftItemEntity.liveId;
        sendMessageEntity.userId = giftItemEntity.userId;
        sendMessageEntity.anchorId = giftItemEntity.anchorId;
        sendMessageEntity.markId = giftItemEntity.markId;
        sendMessageEntity.giftNum = String.valueOf(giftItemEntity.giftNum);
        sendMessageEntity.createTime = String.valueOf(System.currentTimeMillis());
        sendMessageEntity.price = giftItemEntity.price;
        sendMessageEntity.clientIp = giftItemEntity.clientIp;
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToPropSendByVideoCall(String str, String str2, String str3, String str4, String str5) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.videoCallNo = str;
        sendMessageEntity.userId = str2;
        sendMessageEntity.anchorId = str3;
        sendMessageEntity.propId = str4;
        sendMessageEntity.clientIp = str5;
        sendMessageEntity.propNum = String.valueOf(1);
        sendMessageEntity.createTime = String.valueOf(System.currentTimeMillis());
        return sendMessageEntity;
    }

    public static SendMessageEntity convertToBlueToothGearByVideoCall(String str, String str2, String str3, String str4) {
        SendMessageEntity sendMessageEntity = new SendMessageEntity();
        sendMessageEntity.videoCallNo = str;
        sendMessageEntity.userId = str2;
        sendMessageEntity.anchorId = str3;
        sendMessageEntity.gear = str4;
        return sendMessageEntity;
    }
}
