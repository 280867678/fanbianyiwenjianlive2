package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.model.AvatarModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.AvatarModule */
/* loaded from: classes6.dex */
public abstract class AvatarModule {
    @Binds
    abstract AvatarContract.Model bindAvatarModel(AvatarModel avatarModel);
}
