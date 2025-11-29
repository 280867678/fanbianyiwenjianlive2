package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.PromoteFriendNewModule;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract$View;
import com.seven.movie.agent.mvp.ui.activity.PromoteFriendNewActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {PromoteFriendNewModule.class})
public interface PromoteFriendNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PromoteFriendNewComponent build();

        @BindsInstance
        Builder view(PromoteFriendNewContract$View promoteFriendNewContract$View);
    }

    void inject(PromoteFriendNewActivity promoteFriendNewActivity);
}
