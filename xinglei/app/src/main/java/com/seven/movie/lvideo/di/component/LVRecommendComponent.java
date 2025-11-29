package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVRecommendModule;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVRecommendModule.class})
/* loaded from: classes13.dex */
public interface LVRecommendComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVRecommendComponent build();

        @BindsInstance
        Builder view(LVRecommendContract.View view);
    }

    void inject(LVRecommendFragment lVRecommendFragment);
}
