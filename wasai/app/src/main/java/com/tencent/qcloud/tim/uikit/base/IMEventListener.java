package com.tencent.qcloud.tim.uikit.base;

import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMGroupTipsElem;
import com.tencent.imsdk.TIMMessage;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import java.util.List;

/* loaded from: classes.dex */
public abstract class IMEventListener {
    private static final String TAG = "IMEventListener";

    public void onForceOffline() {
        TUIKitLog.m5414d(TAG, "recv onForceOffline");
    }

    public void onUserSigExpired() {
        TUIKitLog.m5414d(TAG, "recv onUserSigExpired");
    }

    public void onConnected() {
        TUIKitLog.m5414d(TAG, "recv onConnected");
    }

    public void onDisconnected(int i, String str) {
        String str2 = TAG;
        TUIKitLog.m5414d(str2, "recv onDisconnected, code " + i + "|desc " + str);
    }

    public void onWifiNeedAuth(String str) {
        String str2 = TAG;
        TUIKitLog.m5414d(str2, "recv onWifiNeedAuth, wifi name " + str);
    }

    public void onRefreshConversation(List<TIMConversation> list) {
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("recv onRefreshConversation, size ");
        sb.append(list != null ? list.size() : 0);
        TUIKitLog.m5414d(str, sb.toString());
    }

    public void onNewMessages(List<TIMMessage> list) {
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("recv onNewMessages, size ");
        sb.append(list != null ? list.size() : 0);
        TUIKitLog.m5414d(str, sb.toString());
    }

    public void onGroupTipsEvent(TIMGroupTipsElem tIMGroupTipsElem) {
        String str = TAG;
        TUIKitLog.m5414d(str, "recv onGroupTipsEvent, groupid: " + tIMGroupTipsElem.getGroupId() + "|type: " + tIMGroupTipsElem.getTipsType());
    }
}
