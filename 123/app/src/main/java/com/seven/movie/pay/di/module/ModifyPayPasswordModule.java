package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.model.ModifyPayPasswordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class ModifyPayPasswordModule {
    @Binds
    abstract ModifyPayPasswordContract.Model bindModifyPayPasswordModel(ModifyPayPasswordModel modifyPayPasswordModel);
}
