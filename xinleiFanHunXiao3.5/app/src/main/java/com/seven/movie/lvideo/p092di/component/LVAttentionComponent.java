package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVAttentionFragment;
import com.seven.movie.lvideo.p092di.module.LVAttentionModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVAttentionModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVAttentionComponent */
/* loaded from: classes14.dex */
public interface LVAttentionComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVAttentionComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVAttentionComponent build();

        @BindsInstance
        Builder view(LVAttentionContract.View view);
    }

    void inject(LVAttentionFragment lVAttentionFragment);
}
