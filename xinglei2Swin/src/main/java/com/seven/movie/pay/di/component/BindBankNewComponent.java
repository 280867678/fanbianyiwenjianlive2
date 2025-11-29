package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.BindBankNewModule;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;
import com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {BindBankNewModule.class})
@FragmentScope
public interface BindBankNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindBankNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(BindBankNewFragment bindBankNewFragment);
}
