package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.model.AvatarModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class AvatarModule {
    @Binds
    abstract AvatarContract.Model bindAvatarModel(AvatarModel avatarModel);
}
