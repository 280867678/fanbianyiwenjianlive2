package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyLVideoWorksModule;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {MyLVideoWorksModule.class})
public interface MyLVideoWorksComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyLVideoWorksComponent build();

        @BindsInstance
        Builder view(MyLVideoWorksContract$View myLVideoWorksContract$View);
    }

    void inject(MyLVideoWorksFragment myLVideoWorksFragment);
}
