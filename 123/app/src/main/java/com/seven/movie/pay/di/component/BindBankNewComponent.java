package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.BindBankNewModule;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {BindBankNewModule.class})
/* loaded from: classes2.dex */
public interface BindBankNewComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindBankNewComponent build();

        @BindsInstance
        Builder view(BindBankNewContract.View view);
    }

    void inject(BindBankNewFragment bindBankNewFragment);
}
