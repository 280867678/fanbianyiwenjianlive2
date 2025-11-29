package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WalletNewContract.Model;
import com.seven.movie.pay.mvp.model.WalletNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class WalletNewModule {
    @Binds
    abstract Model bindWalletNewModel(WalletNewModel walletNewModel);
}
