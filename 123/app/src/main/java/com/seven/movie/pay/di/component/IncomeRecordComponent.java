package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.IncomeRecordModule;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.ui.fragment.IncomeRecordFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {IncomeRecordModule.class})
/* loaded from: classes2.dex */
public interface IncomeRecordComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        IncomeRecordComponent build();

        @BindsInstance
        Builder view(IncomeRecordContract.View view);
    }

    void inject(IncomeRecordFragment incomeRecordFragment);
}
