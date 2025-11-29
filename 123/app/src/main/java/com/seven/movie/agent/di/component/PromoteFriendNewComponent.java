package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.PromoteFriendNewModule;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.ui.activity.PromoteFriendNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PromoteFriendNewModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface PromoteFriendNewComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PromoteFriendNewComponent build();

        @BindsInstance
        Builder view(PromoteFriendNewContract.View view);
    }

    void inject(PromoteFriendNewActivity promoteFriendNewActivity);
}
