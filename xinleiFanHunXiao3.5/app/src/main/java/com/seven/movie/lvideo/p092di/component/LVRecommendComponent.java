package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVRecommendFragment;
import com.seven.movie.lvideo.p092di.module.LVRecommendModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVRecommendModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVRecommendComponent */
/* loaded from: classes14.dex */
public interface LVRecommendComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVRecommendComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVRecommendComponent build();

        @BindsInstance
        Builder view(LVRecommendContract.View view);
    }

    void inject(LVRecommendFragment lVRecommendFragment);
}
