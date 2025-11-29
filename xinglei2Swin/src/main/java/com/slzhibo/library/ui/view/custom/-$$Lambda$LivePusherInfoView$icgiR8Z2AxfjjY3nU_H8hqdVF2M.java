package com.slzhibo.library.ui.view.custom;

import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAvatarListAdapter.UserListClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LivePusherInfoView$icgiR8Z2AxfjjY3nU_H8hqdVF2M implements UserListClickListener {
    private final /* synthetic */ LivePusherInfoView f$0;

    public /* synthetic */ -$$Lambda$LivePusherInfoView$icgiR8Z2AxfjjY3nU_H8hqdVF2M(LivePusherInfoView livePusherInfoView) {
        this.f$0 = livePusherInfoView;
    }

    public final void onUserClick(UserEntity userEntity) {
        this.f$0.lambda$initUserAvatarListAdapter$12$LivePusherInfoView(userEntity);
    }
}
