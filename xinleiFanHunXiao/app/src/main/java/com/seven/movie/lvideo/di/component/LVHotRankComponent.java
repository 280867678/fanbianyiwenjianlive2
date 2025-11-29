package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.LVHotRankModule;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVHotRankFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVHotRankModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface LVHotRankComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotRankComponent build();

        @BindsInstance
        Builder view(LVHotRankContract.View view);
    }

    void inject(LVHotRankFragment lVHotRankFragment);
}
