package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.AccountManagerListModule;
import com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AccountManagerListModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface AccountManagerListComponent {
    void inject(AccountManagerListActivity accountManagerListActivity);
}
