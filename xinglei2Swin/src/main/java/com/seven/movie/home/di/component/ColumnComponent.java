package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.ColumnModule;
import com.seven.movie.home.mvp.contract.ColumnContract$View;
import com.seven.movie.home.mvp.ui.fragment.ColumnFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ColumnModule.class})
@FragmentScope
public interface ColumnComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnComponent build();

        @BindsInstance
        Builder view(ColumnContract$View columnContract$View);
    }

    void inject(ColumnFragment columnFragment);
}
