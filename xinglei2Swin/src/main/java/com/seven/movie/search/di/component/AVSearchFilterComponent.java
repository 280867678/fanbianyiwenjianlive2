package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.AVSearchFilterModule;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import com.seven.movie.search.mvp.ui.fragment.AVSearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AVSearchFilterModule.class})
@FragmentScope
public interface AVSearchFilterComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AVSearchFilterComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(AVSearchFilterFragment aVSearchFilterFragment);
}
