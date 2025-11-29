package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.model.HistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class HistoryFragmentModule {
    @Binds
    abstract HistoryContract.Model bindHistoryFragmentModel(HistoryModel historyModel);
}
