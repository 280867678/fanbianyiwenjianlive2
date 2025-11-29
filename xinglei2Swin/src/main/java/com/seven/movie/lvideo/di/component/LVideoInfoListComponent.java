package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoInfoListModule;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoListModule.class})
@FragmentScope
public interface LVideoInfoListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoListComponent build();

        @BindsInstance
        Builder view(LVideoInfoListContract$View lVideoInfoListContract$View);
    }

    void inject(LVideoInfoListFragment lVideoInfoListFragment);
}
