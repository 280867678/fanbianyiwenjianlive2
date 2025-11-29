package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.ModifyNickNameModule;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyNickNameModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface ModifyNickNameComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyNickNameComponent build();

        @BindsInstance
        Builder view(ModifyNickNameContract.View view);
    }

    void inject(ModifyNickNameActivity modifyNickNameActivity);
}
