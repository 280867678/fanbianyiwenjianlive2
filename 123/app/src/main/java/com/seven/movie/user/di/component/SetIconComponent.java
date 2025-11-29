package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.SetIconModule;
import com.seven.movie.user.mvp.contract.SetIconContract;
import com.seven.movie.user.mvp.ui.activity.SetIconActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SetIconModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface SetIconComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SetIconComponent build();

        @BindsInstance
        Builder view(SetIconContract.View view);
    }

    void inject(SetIconActivity setIconActivity);
}
