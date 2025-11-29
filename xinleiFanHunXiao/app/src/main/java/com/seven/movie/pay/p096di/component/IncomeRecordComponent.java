package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.p097ui.fragment.IncomeRecordFragment;
import com.seven.movie.pay.p096di.module.IncomeRecordModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {IncomeRecordModule.class})
/* renamed from: com.seven.movie.pay.di.component.IncomeRecordComponent */
/* loaded from: classes2.dex */
public interface IncomeRecordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.IncomeRecordComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        IncomeRecordComponent build();

        @BindsInstance
        Builder view(IncomeRecordContract.View view);
    }

    void inject(IncomeRecordFragment incomeRecordFragment);
}
