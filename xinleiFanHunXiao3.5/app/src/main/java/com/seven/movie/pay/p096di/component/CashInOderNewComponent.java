package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.p097ui.activity.CashInOderNewActivity;
import com.seven.movie.pay.p096di.module.CashInOderNewModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {CashInOderNewModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.CashInOderNewComponent */
/* loaded from: classes2.dex */
public interface CashInOderNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.CashInOderNewComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        CashInOderNewComponent build();

        @BindsInstance
        Builder view(CashInOderNewContract.View view);
    }

    void inject(CashInOderNewActivity cashInOderNewActivity);
}
