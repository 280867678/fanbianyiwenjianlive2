package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.model.PromoteFriendNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.PromoteFriendNewModule */
/* loaded from: classes9.dex */
public abstract class PromoteFriendNewModule {
    @Binds
    abstract PromoteFriendNewContract.Model bindPromoteFriendNewModel(PromoteFriendNewModel promoteFriendNewModel);
}
