package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.actress.mvp.model.ActressDetailModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.actress.di.module.ActressDetailModule */
/* loaded from: classes7.dex */
public abstract class ActressDetailModule {
    @Binds
    abstract ActressDetailContract.Model bindActressDetailModel(ActressDetailModel actressDetailModel);
}
