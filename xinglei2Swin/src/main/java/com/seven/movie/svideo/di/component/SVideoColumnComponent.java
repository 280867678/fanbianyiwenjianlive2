package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoColumnModule;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract$View;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoColumnFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SVideoColumnModule.class})
@FragmentScope
public interface SVideoColumnComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SVideoColumnComponent build();

        @BindsInstance
        Builder view(SVideoColumnContract$View sVideoColumnContract$View);
    }

    void inject(SVideoColumnFragment sVideoColumnFragment);
}
