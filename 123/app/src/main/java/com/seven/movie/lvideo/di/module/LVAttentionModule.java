package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.model.LVAttentionModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVAttentionModule {
    @Binds
    abstract LVAttentionContract.Model bindLVAttentionModel(LVAttentionModel lVAttentionModel);
}
