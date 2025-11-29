package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LongVideoModule;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LongVideoModule.class})
@FragmentScope
public interface LongVideoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoComponent build();

        @BindsInstance
        Builder view(LongVideoContract$View longVideoContract$View);
    }

    void inject(LongVideoFragment longVideoFragment);
}
