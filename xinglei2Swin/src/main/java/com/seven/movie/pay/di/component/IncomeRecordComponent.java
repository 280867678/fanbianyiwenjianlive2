package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.IncomeRecordModule;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract.View;
import com.seven.movie.pay.mvp.ui.fragment.IncomeRecordFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {IncomeRecordModule.class})
@FragmentScope
public interface IncomeRecordComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        IncomeRecordComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(IncomeRecordFragment incomeRecordFragment);
}
