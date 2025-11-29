package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.p113ui.activity.InvitationCodeActivity;
import com.seven.movie.user.p112di.module.InvitationCodeModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {InvitationCodeModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.InvitationCodeComponent */
/* loaded from: classes5.dex */
public interface InvitationCodeComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.InvitationCodeComponent$Builder */
    /* loaded from: classes5.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        InvitationCodeComponent build();

        @BindsInstance
        Builder view(InvitationCodeContract.View view);
    }

    void inject(InvitationCodeActivity invitationCodeActivity);
}
