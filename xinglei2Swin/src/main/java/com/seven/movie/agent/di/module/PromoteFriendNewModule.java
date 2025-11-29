package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract$Model;
import com.seven.movie.agent.mvp.model.PromoteFriendNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class PromoteFriendNewModule {
    @Binds
    abstract PromoteFriendNewContract$Model bindPromoteFriendNewModel(PromoteFriendNewModel promoteFriendNewModel);
}
