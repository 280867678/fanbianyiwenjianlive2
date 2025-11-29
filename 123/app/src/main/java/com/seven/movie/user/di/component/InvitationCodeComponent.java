package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.InvitationCodeModule;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.ui.activity.InvitationCodeActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {InvitationCodeModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface InvitationCodeComponent {

    @Component.Builder
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        InvitationCodeComponent build();

        @BindsInstance
        Builder view(InvitationCodeContract.View view);
    }

    void inject(InvitationCodeActivity invitationCodeActivity);
}
