package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.MessageContract;
import com.seven.movie.user.mvp.p113ui.activity.MessageActivity;
import com.seven.movie.user.p112di.module.MessageModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MessageModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.MessageComponent */
/* loaded from: classes6.dex */
public interface MessageComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.MessageComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MessageComponent build();

        @BindsInstance
        Builder view(MessageContract.View view);
    }

    void inject(MessageActivity messageActivity);
}
