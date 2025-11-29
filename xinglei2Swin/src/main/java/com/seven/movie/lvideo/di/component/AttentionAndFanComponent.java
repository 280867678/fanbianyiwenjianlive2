package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.AttentionAndFanModule;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.AttentionAndFanFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {AttentionAndFanModule.class})
public interface AttentionAndFanComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AttentionAndFanComponent build();

        @BindsInstance
        Builder view(AttentionAndFanContract$View attentionAndFanContract$View);
    }

    void inject(AttentionAndFanFragment attentionAndFanFragment);
}
