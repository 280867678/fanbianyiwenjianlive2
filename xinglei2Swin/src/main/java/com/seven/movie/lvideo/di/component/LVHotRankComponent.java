package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.LVHotRankModule;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVHotRankFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {LVHotRankModule.class})
public interface LVHotRankComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotRankComponent build();

        @BindsInstance
        Builder view(LVHotRankContract$View lVHotRankContract$View);
    }

    void inject(LVHotRankFragment lVHotRankFragment);
}
