package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyLikeLVideoModule;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLikeLVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyLikeLVideoModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface MyLikeLVideoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLikeLVideoComponent build();

        @BindsInstance
        Builder view(MyLikeLVideoContract.View view);
    }

    void inject(MyLikeLVideoFragment myLikeLVideoFragment);
}
