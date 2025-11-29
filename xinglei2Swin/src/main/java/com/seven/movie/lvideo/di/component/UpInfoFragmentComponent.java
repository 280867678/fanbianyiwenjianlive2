package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.UpInfoFragmentModule;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UpInfoFragmentModule.class})
@FragmentScope
public interface UpInfoFragmentComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UpInfoFragmentComponent build();

        @BindsInstance
        Builder view(UpInfoFragmentContract$View upInfoFragmentContract$View);
    }

    void inject(UpInfoActivity upInfoActivity);
}
