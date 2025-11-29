package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SvPlayerModule;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract$View;
import com.seven.movie.svideo.mvp.ui.fragment.SvPlayerFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SvPlayerModule.class})
@FragmentScope
public interface SvPlayerComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SvPlayerComponent build();

        @BindsInstance
        Builder view(SvPlayerContract$View svPlayerContract$View);
    }

    void inject(SvPlayerFragment svPlayerFragment);
}
