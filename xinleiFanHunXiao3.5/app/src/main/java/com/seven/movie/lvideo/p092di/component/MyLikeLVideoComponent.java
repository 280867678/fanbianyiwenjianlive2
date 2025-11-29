package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLikeLVideoFragment;
import com.seven.movie.lvideo.p092di.module.MyLikeLVideoModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyLikeLVideoModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.MyLikeLVideoComponent */
/* loaded from: classes14.dex */
public interface MyLikeLVideoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.MyLikeLVideoComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLikeLVideoComponent build();

        @BindsInstance
        Builder view(MyLikeLVideoContract.View view);
    }

    void inject(MyLikeLVideoFragment myLikeLVideoFragment);
}
