package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.model.MyPurchaseModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class MyPurchaseModule {
    @Binds
    abstract MyPurchaseContract.Model bindMyPurchaseModel(MyPurchaseModel myPurchaseModel);
}
