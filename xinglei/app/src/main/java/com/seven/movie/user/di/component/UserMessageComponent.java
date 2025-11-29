package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.UserMessageModule;
import com.seven.movie.user.mvp.contract.UserMessageContract;
import com.seven.movie.user.mvp.ui.fragment.UserMessageFrament;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UserMessageModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface UserMessageComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UserMessageComponent build();

        @BindsInstance
        Builder view(UserMessageContract.View view);
    }

    void inject(UserMessageFrament userMessageFrament);
}
