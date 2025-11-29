package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVAttentionModule;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVAttentionFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVAttentionModule.class})
/* loaded from: classes13.dex */
public interface LVAttentionComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVAttentionComponent build();

        @BindsInstance
        Builder view(LVAttentionContract.View view);
    }

    void inject(LVAttentionFragment lVAttentionFragment);
}
