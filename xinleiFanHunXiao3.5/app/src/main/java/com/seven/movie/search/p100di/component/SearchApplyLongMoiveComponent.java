package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.p101ui.fragment.SearchApplyLongMoiveFragment;
import com.seven.movie.search.p100di.module.SearchApplyLongMoiveModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchApplyLongMoiveModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/search/di/component/SearchApplyLongMoiveComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.di.component.SearchApplyLongMoiveComponent */
/* loaded from: classes3.dex */
public interface SearchApplyLongMoiveComponent {
    void inject(@NotNull SearchApplyLongMoiveFragment searchApplyLongMoiveFragment);
}
