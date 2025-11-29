package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.MessageNewModule;
import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.ui.activity.MessageNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MessageNewModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface MessageNewComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MessageNewComponent build();

        @BindsInstance
        Builder view(MessageNewContract.View view);
    }

    void inject(MessageNewActivity messageNewActivity);
}
