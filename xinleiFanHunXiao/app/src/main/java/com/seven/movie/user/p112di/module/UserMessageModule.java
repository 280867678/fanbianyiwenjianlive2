package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.UserMessageContract;
import com.seven.movie.user.mvp.model.UserMessageModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.UserMessageModule */
/* loaded from: classes5.dex */
public abstract class UserMessageModule {
    @Binds
    abstract UserMessageContract.Model bindUserMessageModel(UserMessageModel userMessageModel);
}
