package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.p113ui.activity.MessageNewActivity;
import com.seven.movie.user.p112di.module.MessageNewModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MessageNewModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.MessageNewComponent */
/* loaded from: classes6.dex */
public interface MessageNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.MessageNewComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MessageNewComponent build();

        @BindsInstance
        Builder view(MessageNewContract.View view);
    }

    void inject(MessageNewActivity messageNewActivity);
}
