package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.HomeModule;
import com.seven.movie.home.mvp.contract.HomeContract$View;
import com.seven.movie.home.mvp.ui.fragment.HomeFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {HomeModule.class})
@FragmentScope
public interface HomeComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HomeComponent build();

        @BindsInstance
        Builder view(HomeContract$View homeContract$View);
    }

    void inject(HomeFragment homeFragment);
}
