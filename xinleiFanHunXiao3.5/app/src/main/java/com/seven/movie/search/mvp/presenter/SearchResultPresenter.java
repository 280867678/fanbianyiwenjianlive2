package com.seven.movie.search.mvp.presenter;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchResultPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/jess/arms/mvp/IModel;", "Lcom/jess/arms/mvp/IView;", "model", "rootView", "(Lcom/jess/arms/mvp/IModel;Lcom/jess/arms/mvp/IView;)V", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class SearchResultPresenter extends HLWBasePresenter<IModel, IView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultPresenter(@Nullable IModel iModel, @NotNull IView rootView) {
        super(iModel, rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }
}
