package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVHotRankFragment;
import com.seven.movie.lvideo.p092di.module.LVHotRankModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVHotRankModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.LVHotRankComponent */
/* loaded from: classes14.dex */
public interface LVHotRankComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVHotRankComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotRankComponent build();

        @BindsInstance
        Builder view(LVHotRankContract.View view);
    }

    void inject(LVHotRankFragment lVHotRankFragment);
}
