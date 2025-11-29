package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.model.ModifyNickNameModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.ModifyNickNameModule */
/* loaded from: classes6.dex */
public abstract class ModifyNickNameModule {
    @Binds
    abstract ModifyNickNameContract.Model bindModifyNickNameModel(ModifyNickNameModel modifyNickNameModel);
}
