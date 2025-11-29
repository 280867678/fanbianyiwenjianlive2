package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.Model;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchResultApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$Model;Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;)V", "searchContent", "", "getSearchContent", "()Ljava/lang/String;", "setSearchContent", "(Ljava/lang/String;)V", "upId", "", "getUpId", "()I", "setUpId", "(I)V", "init", "", "dataBundle", "Landroid/os/Bundle;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchResultApplyMoviePresenter extends HLWBasePresenter<Model, View> {
    @NotNull
    private String searchContent = "";
    private int upId;

    @Inject
    public SearchResultApplyMoviePresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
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

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.upId = bundle != null ? bundle.getInt(ApiConstant.UP_ID) : 0;
        if (bundle != null) {
            String str = "keyWord";
            bundle.containsKey(str);
            bundle = bundle.getString(str);
            if (bundle == null) {
                bundle = "";
            }
            this.searchContent = bundle;
        }
        ((View) this.mRootView).initViewPager(this.searchContent, this.upId);
    }
}
