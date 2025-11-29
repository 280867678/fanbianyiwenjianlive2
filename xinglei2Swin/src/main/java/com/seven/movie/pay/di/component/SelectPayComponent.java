package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.SelectPayModule;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;
import com.seven.movie.pay.mvp.ui.activity.SelectPayActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {SelectPayModule.class})
public interface SelectPayComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SelectPayComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SelectPayActivity selectPayActivity);
}
