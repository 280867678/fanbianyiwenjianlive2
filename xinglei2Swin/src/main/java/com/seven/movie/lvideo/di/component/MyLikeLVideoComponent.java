package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyLikeLVideoModule;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLikeLVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {MyLikeLVideoModule.class})
public interface MyLikeLVideoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLikeLVideoComponent build();

        @BindsInstance
        Builder view(MyLikeLVideoContract$View myLikeLVideoContract$View);
    }

    void inject(MyLikeLVideoFragment myLikeLVideoFragment);
}
