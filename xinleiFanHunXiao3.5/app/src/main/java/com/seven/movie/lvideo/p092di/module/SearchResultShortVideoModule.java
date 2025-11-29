package com.seven.movie.lvideo.p092di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/lvideo/di/module/SearchResultShortVideoModule;", "", "view", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;", "(Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;)V", "provideSearchResultShortVideoModel", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$Model;", "model", "Lcom/seven/movie/lvideo/mvp/model/SearchResultShortVideoModel;", "provideSearchResultShortVideoView", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.lvideo.di.module.SearchResultShortVideoModule */
/* loaded from: classes14.dex */
public final class SearchResultShortVideoModule {
    private final SearchResultShortVideoContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final SearchResultShortVideoContract.Model provideSearchResultShortVideoModel(@NotNull SearchResultShortVideoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public SearchResultShortVideoModule(@NotNull SearchResultShortVideoContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final SearchResultShortVideoContract.View provideSearchResultShortVideoView() {
        return this.view;
    }
}
