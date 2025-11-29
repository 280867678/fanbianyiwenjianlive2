package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.AccountManagerActivity;
import com.seven.movie.user.p112di.module.AccountManagerModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AccountManagerModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.AccountManagerComponent */
/* loaded from: classes5.dex */
public interface AccountManagerComponent {
    void inject(AccountManagerActivity accountManagerActivity);
}
