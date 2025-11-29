package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.AvatarModule;
import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.ui.activity.AvatarActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AvatarModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface AvatarComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AvatarComponent build();

        @BindsInstance
        Builder view(AvatarContract.View view);
    }

    void inject(AvatarActivity avatarActivity);
}
