package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.model.HistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.HistoryFragmentModule */
/* loaded from: classes6.dex */
public abstract class HistoryFragmentModule {
    @Binds
    abstract HistoryContract.Model bindHistoryFragmentModel(HistoryModel historyModel);
}
