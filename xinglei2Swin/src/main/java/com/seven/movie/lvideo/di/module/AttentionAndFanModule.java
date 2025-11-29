package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$Model;
import com.seven.movie.lvideo.mvp.model.AttentionAndFanModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class AttentionAndFanModule {
    @Binds
    abstract AttentionAndFanContract$Model bindAttentionAndFanModel(AttentionAndFanModel attentionAndFanModel);
}
