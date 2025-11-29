package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoDetaiModule;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoDetaiFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVideoDetaiModule.class})
@FragmentScope
public interface LVideoDetaiComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoDetaiComponent build();

        @BindsInstance
        Builder view(LVideoDetaiContract$View lVideoDetaiContract$View);
    }

    void inject(LVideoDetaiFragment lVideoDetaiFragment);
}
