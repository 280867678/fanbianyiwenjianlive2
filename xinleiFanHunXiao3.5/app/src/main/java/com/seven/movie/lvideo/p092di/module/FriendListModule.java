package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import com.seven.movie.lvideo.mvp.model.FriendListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.FriendListModule */
/* loaded from: classes14.dex */
public abstract class FriendListModule {
    @Binds
    abstract FriendListContract.Model bindFriendListModel(FriendListModel friendListModel);
}
