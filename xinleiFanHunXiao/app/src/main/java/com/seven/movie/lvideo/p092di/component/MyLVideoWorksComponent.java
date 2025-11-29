package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLVideoWorksFragment;
import com.seven.movie.lvideo.p092di.module.MyLVideoWorksModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyLVideoWorksModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.MyLVideoWorksComponent */
/* loaded from: classes13.dex */
public interface MyLVideoWorksComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.MyLVideoWorksComponent$Builder */
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLVideoWorksComponent build();

        @BindsInstance
        Builder view(MyLVideoWorksContract.View view);
    }

    void inject(MyLVideoWorksFragment myLVideoWorksFragment);
}
