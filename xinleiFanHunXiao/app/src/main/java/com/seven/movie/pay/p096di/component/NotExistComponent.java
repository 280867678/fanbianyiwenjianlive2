package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.NotExistContract;
import com.seven.movie.pay.mvp.p097ui.activity.NotExistActivity;
import com.seven.movie.pay.p096di.module.NotExistModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {NotExistModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.NotExistComponent */
/* loaded from: classes2.dex */
public interface NotExistComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.NotExistComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        NotExistComponent build();

        @BindsInstance
        Builder view(NotExistContract.View view);
    }

    void inject(NotExistActivity notExistActivity);
}
