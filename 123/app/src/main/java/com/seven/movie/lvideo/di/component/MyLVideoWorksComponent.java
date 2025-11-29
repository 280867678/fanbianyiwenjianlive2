package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyLVideoWorksModule;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyLVideoWorksModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface MyLVideoWorksComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLVideoWorksComponent build();

        @BindsInstance
        Builder view(MyLVideoWorksContract.View view);
    }

    void inject(MyLVideoWorksFragment myLVideoWorksFragment);
}
