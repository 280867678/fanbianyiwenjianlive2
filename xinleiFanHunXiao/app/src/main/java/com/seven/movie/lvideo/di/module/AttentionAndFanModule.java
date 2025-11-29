package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.model.AttentionAndFanModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class AttentionAndFanModule {
    @Binds
    abstract AttentionAndFanContract.Model bindAttentionAndFanModel(AttentionAndFanModel attentionAndFanModel);
}
