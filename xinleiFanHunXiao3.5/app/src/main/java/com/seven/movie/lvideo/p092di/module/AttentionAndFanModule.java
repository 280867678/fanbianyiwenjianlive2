package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.model.AttentionAndFanModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.AttentionAndFanModule */
/* loaded from: classes14.dex */
public abstract class AttentionAndFanModule {
    @Binds
    abstract AttentionAndFanContract.Model bindAttentionAndFanModel(AttentionAndFanModel attentionAndFanModel);
}
