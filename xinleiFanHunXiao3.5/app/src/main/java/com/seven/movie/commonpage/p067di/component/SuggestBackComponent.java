package com.seven.movie.commonpage.p067di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonpage.mvp.p068ui.activity.SuggestBackActivity;
import com.seven.movie.commonpage.p067di.module.SuggestBackModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SuggestBackModule.class})
@ActivityScope
/* renamed from: com.seven.movie.commonpage.di.component.SuggestBackComponent */
/* loaded from: classes10.dex */
public interface SuggestBackComponent {
    void inject(SuggestBackActivity suggestBackActivity);
}
