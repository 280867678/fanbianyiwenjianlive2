package com.seven.movie.smallweb.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.smallweb.di.module.SmallWebModule;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract.View;
import com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {SmallWebModule.class})
public interface SmallWebComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SmallWebComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SmallWebActivity smallWebActivity);
}
