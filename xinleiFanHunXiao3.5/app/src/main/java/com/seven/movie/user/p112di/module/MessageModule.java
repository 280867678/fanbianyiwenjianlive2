package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MessageContract;
import com.seven.movie.user.mvp.model.MessageModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.MessageModule */
/* loaded from: classes6.dex */
public abstract class MessageModule {
    @Binds
    abstract MessageContract.Model bindMessageModel(MessageModel messageModel);
}
