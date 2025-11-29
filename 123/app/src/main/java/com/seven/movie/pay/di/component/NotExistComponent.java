package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.NotExistModule;
import com.seven.movie.pay.mvp.contract.NotExistContract;
import com.seven.movie.pay.mvp.ui.activity.NotExistActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {NotExistModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface NotExistComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        NotExistComponent build();

        @BindsInstance
        Builder view(NotExistContract.View view);
    }

    void inject(NotExistActivity notExistActivity);
}
