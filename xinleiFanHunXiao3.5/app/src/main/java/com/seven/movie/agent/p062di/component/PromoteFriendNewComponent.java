package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.p063ui.activity.PromoteFriendNewActivity;
import com.seven.movie.agent.p062di.module.PromoteFriendNewModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromoteFriendNewModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.PromoteFriendNewComponent */
/* loaded from: classes9.dex */
public interface PromoteFriendNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.PromoteFriendNewComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PromoteFriendNewComponent build();

        @BindsInstance
        Builder view(PromoteFriendNewContract.View view);
    }

    void inject(PromoteFriendNewActivity promoteFriendNewActivity);
}
