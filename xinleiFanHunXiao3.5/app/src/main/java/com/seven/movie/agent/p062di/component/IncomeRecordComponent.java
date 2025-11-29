package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.IncomeRecordContract;
import com.seven.movie.agent.mvp.p063ui.fragment.IncomeRecordFragment;
import com.seven.movie.agent.p062di.module.IncomeRecordModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {IncomeRecordModule.class})
/* renamed from: com.seven.movie.agent.di.component.IncomeRecordComponent */
/* loaded from: classes9.dex */
public interface IncomeRecordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.IncomeRecordComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        IncomeRecordComponent build();

        @BindsInstance
        Builder view(IncomeRecordContract.View view);
    }

    void inject(IncomeRecordFragment incomeRecordFragment);
}
