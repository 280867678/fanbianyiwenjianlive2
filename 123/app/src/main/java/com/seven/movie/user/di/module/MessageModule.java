package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.MessageContract;
import com.seven.movie.user.mvp.model.MessageModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class MessageModule {
    @Binds
    abstract MessageContract.Model bindMessageModel(MessageModel messageModel);
}
