package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.p063ui.activity.QuotaConversionActivity;
import com.seven.movie.agent.p062di.module.QuotaConversionModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {QuotaConversionModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.QuotaConversionComponent */
/* loaded from: classes9.dex */
public interface QuotaConversionComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.QuotaConversionComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        QuotaConversionComponent build();

        @BindsInstance
        Builder view(QuotaConversionContract.View view);
    }

    void inject(QuotaConversionActivity quotaConversionActivity);
}
