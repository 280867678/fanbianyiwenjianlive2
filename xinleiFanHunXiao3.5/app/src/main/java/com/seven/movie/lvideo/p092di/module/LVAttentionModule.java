package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.model.LVAttentionModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVAttentionModule */
/* loaded from: classes14.dex */
public abstract class LVAttentionModule {
    @Binds
    abstract LVAttentionContract.Model bindLVAttentionModel(LVAttentionModel lVAttentionModel);
}
