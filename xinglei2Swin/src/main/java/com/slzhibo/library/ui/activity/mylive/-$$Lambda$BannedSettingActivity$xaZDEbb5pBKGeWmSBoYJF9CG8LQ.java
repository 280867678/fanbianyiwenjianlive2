package com.slzhibo.library.ui.activity.mylive;

import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils.LiveBottomBannedMenuListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BannedSettingActivity$xaZDEbb5pBKGeWmSBoYJF9CG8LQ implements LiveBottomBannedMenuListener {
    private final /* synthetic */ BannedSettingActivity f$0;
    private final /* synthetic */ BannedEntity f$1;
    private final /* synthetic */ BaseQuickAdapter f$2;
    private final /* synthetic */ int f$3;

    public /* synthetic */ -$$Lambda$BannedSettingActivity$xaZDEbb5pBKGeWmSBoYJF9CG8LQ(BannedSettingActivity bannedSettingActivity, BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i) {
        this.f$0 = bannedSettingActivity;
        this.f$1 = bannedEntity;
        this.f$2 = baseQuickAdapter;
        this.f$3 = i;
    }

    public final void onLiveBottomBannedMenuListener(long j) {
        this.f$0.lambda$null$4$BannedSettingActivity(this.f$1, this.f$2, this.f$3, j);
    }
}
