package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.p113ui.activity.AvatarActivity;
import com.seven.movie.user.p112di.module.AvatarModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AvatarModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.AvatarComponent */
/* loaded from: classes6.dex */
public interface AvatarComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.AvatarComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AvatarComponent build();

        @BindsInstance
        Builder view(AvatarContract.View view);
    }

    void inject(AvatarActivity avatarActivity);
}
