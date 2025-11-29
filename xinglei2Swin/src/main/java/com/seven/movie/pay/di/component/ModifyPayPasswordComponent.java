package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ModifyPayPasswordModule;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;
import com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ModifyPayPasswordModule.class})
public interface ModifyPayPasswordComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPayPasswordComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ModifyPayPasswordActivity modifyPayPasswordActivity);
}
