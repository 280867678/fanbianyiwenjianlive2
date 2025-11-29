package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.model.MyPurchaseModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.MyPurchaseModule */
/* loaded from: classes14.dex */
public abstract class MyPurchaseModule {
    @Binds
    abstract MyPurchaseContract.Model bindMyPurchaseModel(MyPurchaseModel myPurchaseModel);
}
