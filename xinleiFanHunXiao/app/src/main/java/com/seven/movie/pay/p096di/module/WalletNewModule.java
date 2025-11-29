package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.model.WalletNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.WalletNewModule */
/* loaded from: classes2.dex */
public abstract class WalletNewModule {
    @Binds
    abstract WalletNewContract.Model bindWalletNewModel(WalletNewModel walletNewModel);
}
