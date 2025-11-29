package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.model.RedemptionRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.RedemptionRecordModule */
/* loaded from: classes6.dex */
public abstract class RedemptionRecordModule {
    @Binds
    abstract RedemptionRecordContract.Model bindRedemptionRecordModel(RedemptionRecordModel redemptionRecordModel);
}
