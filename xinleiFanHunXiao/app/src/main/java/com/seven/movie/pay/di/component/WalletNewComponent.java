package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.WalletNewModule;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.ui.activity.WalletNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WalletNewModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface WalletNewComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WalletNewComponent build();

        @BindsInstance
        Builder view(WalletNewContract.View view);
    }

    void inject(WalletNewActivity walletNewActivity);
}
