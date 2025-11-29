package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoSingleVideoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoSingleVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVideoSingleVideoModule.class})
@FragmentScope
public interface LVideoSingleVideoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoSingleVideoComponent build();

        @BindsInstance
        Builder view(LVideoSingleVideoContract$View lVideoSingleVideoContract$View);
    }

    void inject(LVideoSingleVideoFragment lVideoSingleVideoFragment);
}
