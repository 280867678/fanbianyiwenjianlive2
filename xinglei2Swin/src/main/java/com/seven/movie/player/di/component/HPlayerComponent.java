package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.player.di.module.HPlayerModule;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {HPlayerModule.class})
@FragmentScope
public interface HPlayerComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HPlayerComponent build();

        @BindsInstance
        Builder view(HPlayerContract$View hPlayerContract$View);
    }

    void inject(HPlayerFragment hPlayerFragment);
}
