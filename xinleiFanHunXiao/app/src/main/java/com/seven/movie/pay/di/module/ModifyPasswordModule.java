package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.model.ModifyPasswordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class ModifyPasswordModule {
    @Binds
    abstract ModifyPasswordContract.Model bindModifyPasswordModel(ModifyPasswordModel modifyPasswordModel);
}
