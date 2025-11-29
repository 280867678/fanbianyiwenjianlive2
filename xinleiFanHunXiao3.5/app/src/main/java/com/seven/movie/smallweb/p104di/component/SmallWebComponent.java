package com.seven.movie.smallweb.p104di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import com.seven.movie.smallweb.mvp.p105ui.activity.SmallWebActivity;
import com.seven.movie.smallweb.p104di.module.SmallWebModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SmallWebModule.class})
@ActivityScope
/* renamed from: com.seven.movie.smallweb.di.component.SmallWebComponent */
/* loaded from: classes4.dex */
public interface SmallWebComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.smallweb.di.component.SmallWebComponent$Builder */
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SmallWebComponent build();

        @BindsInstance
        Builder view(SmallWebContract.View view);
    }

    void inject(SmallWebActivity smallWebActivity);
}
