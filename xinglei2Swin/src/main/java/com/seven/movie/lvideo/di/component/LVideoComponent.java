package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVideoModule.class})
@FragmentScope
public interface LVideoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoComponent build();

        @BindsInstance
        Builder view(LVideoContract$View lVideoContract$View);
    }

    void inject(LVideoFragment lVideoFragment);
}
