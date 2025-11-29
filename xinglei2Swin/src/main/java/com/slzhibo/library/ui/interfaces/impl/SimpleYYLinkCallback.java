package com.slzhibo.library.ui.interfaces.impl;

import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYLinkBackgroundEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;

public class SimpleYYLinkCallback implements YYLinkCallback {
    public void onAnchorAcceptRefuseLinkListener(boolean z, boolean z2, YYLinkApplyEntity yYLinkApplyEntity) {
    }

    public void onAnchorInviteUserLinkListener(boolean z, YYLinkApplyEntity yYLinkApplyEntity) {
    }

    public void onChangeLiveBgListener(YYLinkBackgroundEntity yYLinkBackgroundEntity) {
    }

    public void onClickLinkRTCUserListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
    }

    public void onDisconnectLinkListener() {
    }

    public void onLinkActionMenuListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
    }

    public void onLinkSetupListener(int i) {
    }

    public void onNoticeContentListener(String str) {
    }

    public void onSetMuteStatusListener(boolean z) {
    }

    public void onUserAcceptRefuseLinkListener(boolean z, boolean z2, YYRTCEntity yYRTCEntity) {
    }
}
