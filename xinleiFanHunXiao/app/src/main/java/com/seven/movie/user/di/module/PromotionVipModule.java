package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.PromotionVipContract;
import com.seven.movie.user.mvp.model.PromotionVipModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class PromotionVipModule {
    @Binds
    abstract PromotionVipContract.Model bindPromotionVipModel(PromotionVipModel promotionVipModel);
}
