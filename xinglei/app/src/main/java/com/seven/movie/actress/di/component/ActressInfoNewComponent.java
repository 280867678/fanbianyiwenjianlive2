package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressInfoNewModule;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.ui.fragment.ActressInfoNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressInfoNewModule.class})
/* loaded from: classes7.dex */
public interface ActressInfoNewComponent {

    @Component.Builder
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoNewComponent build();

        @BindsInstance
        Builder view(ActressInfoNewContract.View view);
    }

    void inject(ActressInfoNewFragment actressInfoNewFragment);
}
