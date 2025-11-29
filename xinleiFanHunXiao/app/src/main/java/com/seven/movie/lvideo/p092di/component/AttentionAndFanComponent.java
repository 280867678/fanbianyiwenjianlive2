package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.AttentionAndFanFragment;
import com.seven.movie.lvideo.p092di.module.AttentionAndFanModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AttentionAndFanModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.AttentionAndFanComponent */
/* loaded from: classes13.dex */
public interface AttentionAndFanComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.AttentionAndFanComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AttentionAndFanComponent build();

        @BindsInstance
        Builder view(AttentionAndFanContract.View view);
    }

    void inject(AttentionAndFanFragment attentionAndFanFragment);
}
