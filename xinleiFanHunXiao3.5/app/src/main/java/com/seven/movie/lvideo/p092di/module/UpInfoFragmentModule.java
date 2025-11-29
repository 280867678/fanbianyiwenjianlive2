package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.model.UpInfoFragmentModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.UpInfoFragmentModule */
/* loaded from: classes14.dex */
public abstract class UpInfoFragmentModule {
    @Binds
    abstract UpInfoFragmentContract.Model bindUpInfoFragmentModel(UpInfoFragmentModel upInfoFragmentModel);
}
