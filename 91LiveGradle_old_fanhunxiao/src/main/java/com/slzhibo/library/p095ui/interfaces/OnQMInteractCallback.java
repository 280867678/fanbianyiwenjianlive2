package com.slzhibo.library.p095ui.interfaces;

import com.slzhibo.library.model.GiftDownloadItemEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnQMInteractCallback */
public interface OnQMInteractCallback {
    void onBackQMInteractConfigListener();

    void onNoticeAnimViewDismissListener();

    void onSendGiftListener(GiftDownloadItemEntity giftDownloadItemEntity);

    void onSendInvitationListener(String str, String str2, String str3, String str4);

    void onTaskStatusUpdateListener(String str, String str2);

    void onUserCardListener(String str);
}
