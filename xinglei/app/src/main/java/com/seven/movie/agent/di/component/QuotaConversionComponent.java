package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.QuotaConversionModule;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.ui.activity.QuotaConversionActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {QuotaConversionModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface QuotaConversionComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        QuotaConversionComponent build();

        @BindsInstance
        Builder view(QuotaConversionContract.View view);
    }

    void inject(QuotaConversionActivity quotaConversionActivity);
}
