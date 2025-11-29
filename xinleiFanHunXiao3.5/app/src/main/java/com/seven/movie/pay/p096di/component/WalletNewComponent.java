package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.p097ui.activity.WalletNewActivity;
import com.seven.movie.pay.p096di.module.WalletNewModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {WalletNewModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.WalletNewComponent */
/* loaded from: classes2.dex */
public interface WalletNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.WalletNewComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        WalletNewComponent build();

        @BindsInstance
        Builder view(WalletNewContract.View view);
    }

    void inject(WalletNewActivity walletNewActivity);
}
