package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MyHistoryContract;
import com.seven.movie.user.mvp.model.MyHistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.MyHistoryModule */
/* loaded from: classes5.dex */
public abstract class MyHistoryModule {
    @Binds
    abstract MyHistoryContract.Model bindHistoryRecordNewModel(MyHistoryModel myHistoryModel);
}
