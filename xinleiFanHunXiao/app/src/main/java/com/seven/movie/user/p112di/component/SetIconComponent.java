package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.SetIconContract;
import com.seven.movie.user.mvp.p113ui.activity.SetIconActivity;
import com.seven.movie.user.p112di.module.SetIconModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SetIconModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.SetIconComponent */
/* loaded from: classes5.dex */
public interface SetIconComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.SetIconComponent$Builder */
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SetIconComponent build();

        @BindsInstance
        Builder view(SetIconContract.View view);
    }

    void inject(SetIconActivity setIconActivity);
}
