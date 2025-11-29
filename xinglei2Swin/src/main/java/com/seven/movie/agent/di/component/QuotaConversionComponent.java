package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.QuotaConversionModule;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract$View;
import com.seven.movie.agent.mvp.ui.activity.QuotaConversionActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {QuotaConversionModule.class})
public interface QuotaConversionComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        QuotaConversionComponent build();

        @BindsInstance
        Builder view(QuotaConversionContract$View quotaConversionContract$View);
    }

    void inject(QuotaConversionActivity quotaConversionActivity);
}
