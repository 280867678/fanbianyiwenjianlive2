package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.WalletNewModule;
import com.seven.movie.pay.mvp.contract.WalletNewContract.View;
import com.seven.movie.pay.mvp.ui.activity.WalletNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {WalletNewModule.class})
public interface WalletNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WalletNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(WalletNewActivity walletNewActivity);
}
