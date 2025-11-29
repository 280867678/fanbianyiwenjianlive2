package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.FriendListContract$Model;
import com.seven.movie.lvideo.mvp.model.FriendListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class FriendListModule {
    @Binds
    abstract FriendListContract$Model bindFriendListModel(FriendListModel friendListModel);
}
