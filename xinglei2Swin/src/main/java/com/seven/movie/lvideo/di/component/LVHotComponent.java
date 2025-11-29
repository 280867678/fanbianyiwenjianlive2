package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVHotModule;
import com.seven.movie.lvideo.mvp.contract.LVHotContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVHotModule.class})
@FragmentScope
public interface LVHotComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotComponent build();

        @BindsInstance
        Builder view(LVHotContract$View lVHotContract$View);
    }

    void inject(LVHotFragment lVHotFragment);
}
