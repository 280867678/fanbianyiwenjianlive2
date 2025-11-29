package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.UserMessageContract;
import com.seven.movie.user.mvp.p113ui.fragment.UserMessageFrament;
import com.seven.movie.user.p112di.module.UserMessageModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {UserMessageModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.UserMessageComponent */
/* loaded from: classes6.dex */
public interface UserMessageComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.UserMessageComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        UserMessageComponent build();

        @BindsInstance
        Builder view(UserMessageContract.View view);
    }

    void inject(UserMessageFrament userMessageFrament);
}
