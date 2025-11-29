package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.AttentionAndFanModule;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.ui.fragment.AttentionAndFanFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AttentionAndFanModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface AttentionAndFanComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AttentionAndFanComponent build();

        @BindsInstance
        Builder view(AttentionAndFanContract.View view);
    }

    void inject(AttentionAndFanFragment attentionAndFanFragment);
}
