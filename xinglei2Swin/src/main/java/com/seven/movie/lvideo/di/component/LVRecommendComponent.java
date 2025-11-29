package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVRecommendModule;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVRecommendModule.class})
@FragmentScope
public interface LVRecommendComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVRecommendComponent build();

        @BindsInstance
        Builder view(LVRecommendContract$View lVRecommendContract$View);
    }

    void inject(LVRecommendFragment lVRecommendFragment);
}
