package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$Model;
import com.seven.movie.lvideo.mvp.model.MyPurchaseModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MyPurchaseModule {
    @Binds
    abstract MyPurchaseContract$Model bindMyPurchaseModel(MyPurchaseModel myPurchaseModel);
}
