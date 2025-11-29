package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.MyCashModule;
import com.seven.movie.agent.mvp.contract.MyCashContract$View;
import com.seven.movie.agent.mvp.ui.fragment.MyCashFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {MyCashModule.class})
public interface MyCashComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCashComponent build();

        @BindsInstance
        Builder view(MyCashContract$View myCashContract$View);
    }

    void inject(MyCashFragment myCashFragment);
}
