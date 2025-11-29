package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.di.module.MyNewModule;
import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.ui.fragment.MyNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyNewModule.class})
/* loaded from: classes5.dex */
public interface MyNewComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyNewComponent build();

        @BindsInstance
        Builder view(MyNewContract.View view);
    }

    void inject(MyNewFragment myNewFragment);
}
