package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.MostPlayModule;
import com.seven.movie.actress.mvp.contract.MostPlayContract$View;
import com.seven.movie.actress.mvp.ui.fragment.MostPlayFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MostPlayModule.class})
@FragmentScope
public interface MostPlayComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MostPlayComponent build();

        @BindsInstance
        Builder view(MostPlayContract$View mostPlayContract$View);
    }

    void inject(MostPlayFragment mostPlayFragment);
}
