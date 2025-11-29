package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoSearchFilterModule;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract$View;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoSearchFilterModule.class})
@FragmentScope
public interface SVideoSearchFilterComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SVideoSearchFilterComponent build();

        @BindsInstance
        Builder view(SVideoSearchFilterContract$View sVideoSearchFilterContract$View);
    }

    void inject(SVideoSearchFilterFragment sVideoSearchFilterFragment);
}
