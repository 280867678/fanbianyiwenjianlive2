package com.tencent.imsdk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.imsdk.conversation.ConversationManager;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.manager.BaseManager;
import java.util.List;

/* loaded from: classes.dex */
public class TIMManager {
    private static final String TAG = "TIMManager";
    public static final int TIM_STATUS_LOGINED = 1;
    public static final int TIM_STATUS_LOGINING = 2;
    public static final int TIM_STATUS_LOGOUT = 3;
    private static BaseManager mBase;
    private static TIMManager mInstance = new TIMManager();
    private ConversationManager mConversationManager = ConversationManager.getInstance();

    private TIMManager() {
        mBase = BaseManager.getInstance();
    }

    public static TIMManager getInstance() {
        return mInstance;
    }

    public boolean init(Context context, TIMSdkConfig tIMSdkConfig) {
        return mBase.init(context, tIMSdkConfig);
    }

    public boolean unInit() {
        return mBase.unInit();
    }

    public TIMSdkConfig getSdkConfig() {
        return mBase.getmSdkConfig();
    }

    public void setUserConfig(TIMUserConfig tIMUserConfig) {
        QLog.m5692i(TAG, "setUserConfig: userConfig=" + tIMUserConfig);
        mBase.setUserConfig(tIMUserConfig);
    }

    public TIMUserConfig getUserConfig() {
        return mBase.getUserConfig();
    }

    public void addMessageListener(TIMMessageListener tIMMessageListener) {
        this.mConversationManager.addMessageListener(tIMMessageListener);
    }

    public void removeMessageListener(TIMMessageListener tIMMessageListener) {
        this.mConversationManager.removeMessageListener(tIMMessageListener);
    }

    public boolean isInited() {
        return mBase.isInited();
    }

    public void login(String str, String str2, TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "login : userID = " + str);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            QLog.m5693e(TAG, "userSig is empty");
            tIMCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "userID or userSig is empty");
            return;
        }
        mBase.login(str, str2, tIMCallBack);
    }

    public void autoLogin(String str, TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "autoLogin : userID = " + str);
        if (TextUtils.isEmpty(str)) {
            QLog.m5693e(TAG, "userID is empty");
            tIMCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "userID is empty");
            return;
        }
        mBase.login(str, "", tIMCallBack);
    }

    public void logout(TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "logout: userID=" + getLoginUser());
        mBase.logout(tIMCallBack);
    }

    public int getLoginStatus() {
        return mBase.getLoginStatus();
    }

    public String getLoginUser() {
        return mBase.getLoginUser();
    }

    public List<TIMConversation> getConversationList() {
        return this.mConversationManager.getConversationList();
    }

    public TIMConversation getConversation(TIMConversationType tIMConversationType, String str) {
        QLog.m5692i(TAG, "getConversation: type = " + tIMConversationType.ordinal() + ", conversationId = " + str);
        return this.mConversationManager.getConversation(tIMConversationType, str);
    }

    public boolean deleteConversation(TIMConversationType tIMConversationType, String str) {
        this.mConversationManager.deleteConversation(tIMConversationType, str);
        return true;
    }

    public boolean deleteConversationAndLocalMsgs(TIMConversationType tIMConversationType, String str) {
        QLog.m5692i(TAG, "deleteConversationAndLocalMsgs: type = " + tIMConversationType.ordinal() + ", conversationId = " + str);
        this.mConversationManager.deleteConversationAndLocalMsgs(tIMConversationType, str);
        return true;
    }

    public void setOfflinePushToken(TIMOfflinePushToken tIMOfflinePushToken, TIMCallBack tIMCallBack) {
        mBase.setToken(tIMOfflinePushToken, tIMCallBack);
    }

    public void setOfflinePushSettings(TIMOfflinePushSettings tIMOfflinePushSettings) {
        QLog.m5692i(TAG, "setOfflinePushSettings: settings enable = " + tIMOfflinePushSettings.isEnabled() + ", c2c remind sound = " + tIMOfflinePushSettings.getC2cMsgRemindSound() + "group msg remind sound = " + tIMOfflinePushSettings.getGroupMsgRemindSound() + ", video sound = " + tIMOfflinePushSettings.getVideoSound());
        mBase.setOfflinePushConfig(tIMOfflinePushSettings);
    }

    public void getOfflinePushSettings(TIMValueCallBack<TIMOfflinePushSettings> tIMValueCallBack) {
        mBase.getOfflinePushConfig(tIMValueCallBack);
    }

    @Deprecated
    public void setOfflinePushListener(TIMOfflinePushListener tIMOfflinePushListener) {
        QLog.m5692i(TAG, "setOfflinePushListener: " + tIMOfflinePushListener);
        this.mConversationManager.setOfflinePushListener(tIMOfflinePushListener);
    }

    public void doBackground(TIMBackgroundParam tIMBackgroundParam, TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "doBackground called, c2cUnread = " + tIMBackgroundParam.getC2cUnread() + ", groupUnread = " + tIMBackgroundParam.getGroupUnread());
        mBase.doBackground(tIMBackgroundParam, tIMCallBack);
    }

    public void doForeground(TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "doForeground called");
        mBase.doForeground(tIMCallBack);
    }

    public int initStorage(String str, TIMCallBack tIMCallBack) {
        return mBase.initStorage(str, tIMCallBack);
    }

    public String getVersion() {
        return BaseManager.getInstance().getVersion();
    }

    public void addMessageUpdateListener(TIMMessageUpdateListener tIMMessageUpdateListener) {
        this.mConversationManager.addMessageUpdateListener(tIMMessageUpdateListener);
    }

    public void removeMessageUpdateListener(TIMMessageUpdateListener tIMMessageUpdateListener) {
        this.mConversationManager.removeMessageUpdateListener(tIMMessageUpdateListener);
    }

    public TIMNetworkStatus getNetworkStatus() {
        return mBase.getNetworkStatus();
    }

    public long getServerTimeDiff() {
        return mBase.getServerTimeDiff();
    }
}
