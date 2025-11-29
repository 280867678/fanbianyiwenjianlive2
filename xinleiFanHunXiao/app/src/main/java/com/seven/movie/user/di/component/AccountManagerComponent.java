package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.AccountManagerModule;
import com.seven.movie.user.mvp.ui.activity.AccountManagerActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AccountManagerModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface AccountManagerComponent {
    void inject(AccountManagerActivity accountManagerActivity);
}
