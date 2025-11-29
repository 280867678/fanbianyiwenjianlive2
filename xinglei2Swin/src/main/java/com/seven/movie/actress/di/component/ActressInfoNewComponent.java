package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressInfoNewModule;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract$View;
import com.seven.movie.actress.mvp.ui.fragment.ActressInfoNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ActressInfoNewModule.class})
@FragmentScope
public interface ActressInfoNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoNewComponent build();

        @BindsInstance
        Builder view(ActressInfoNewContract$View actressInfoNewContract$View);
    }

    void inject(ActressInfoNewFragment actressInfoNewFragment);
}
