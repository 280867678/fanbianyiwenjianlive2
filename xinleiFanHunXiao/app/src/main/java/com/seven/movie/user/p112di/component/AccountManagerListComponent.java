package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.AccountManagerListActivity;
import com.seven.movie.user.p112di.module.AccountManagerListModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AccountManagerListModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.AccountManagerListComponent */
/* loaded from: classes5.dex */
public interface AccountManagerListComponent {
    void inject(AccountManagerListActivity accountManagerListActivity);
}
