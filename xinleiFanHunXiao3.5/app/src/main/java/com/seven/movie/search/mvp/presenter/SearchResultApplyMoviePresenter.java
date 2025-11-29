package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchResultApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$Model;Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;)V", "searchContent", "", "getSearchContent", "()Ljava/lang/String;", "setSearchContent", "(Ljava/lang/String;)V", "upId", "", "getUpId", "()I", "setUpId", "(I)V", "init", "", "dataBundle", "Landroid/os/Bundle;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class SearchResultApplyMoviePresenter extends HLWBasePresenter<SearchResultApplyMovieContract.Model, SearchResultApplyMovieContract.View> {
    @NotNull
    private String searchContent = "";
    private int upId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchResultApplyMoviePresenter(@NotNull SearchResultApplyMovieContract.Model model, @NotNull SearchResultApplyMovieContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final String getSearchContent() {
        return this.searchContent;
    }

    public final void setSearchContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchContent = str;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.upId = bundle != null ? bundle.getInt(ApiConstant.UP_ID) : 0;
        if (bundle != null) {
            bundle.containsKey("keyWord");
            String string = bundle.getString("keyWord");
            if (string == null) {
                string = "";
            }
            this.searchContent = string;
        }
        ((SearchResultApplyMovieContract.View) this.mRootView).initViewPager(this.searchContent, this.upId);
    }
}
