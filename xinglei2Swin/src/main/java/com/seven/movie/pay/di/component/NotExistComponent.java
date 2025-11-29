package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.NotExistModule;
import com.seven.movie.pay.mvp.contract.NotExistContract.View;
import com.seven.movie.pay.mvp.ui.activity.NotExistActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {NotExistModule.class})
public interface NotExistComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        NotExistComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(NotExistActivity notExistActivity);
}
