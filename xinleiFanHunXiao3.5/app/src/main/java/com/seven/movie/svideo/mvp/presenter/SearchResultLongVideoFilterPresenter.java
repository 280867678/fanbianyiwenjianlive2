package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/presenter/SearchResultLongVideoFilterPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoFilterContract$Model;", "Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoFilterContract$View;", "model", "rootView", "(Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoFilterContract$Model;Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoFilterContract$View;)V", "getFilterConfig", "", "", "init", "", "dataBundle", "Landroid/os/Bundle;", "initParameter", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class SearchResultLongVideoFilterPresenter extends HLWBasePresenter<SearchResultLongVideoFilterContract.Model, SearchResultLongVideoFilterContract.View> {
    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchResultLongVideoFilterPresenter(@NotNull SearchResultLongVideoFilterContract.Model model, @NotNull SearchResultLongVideoFilterContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        ((SearchResultLongVideoFilterContract.View) this.mRootView).initBundle();
    }

    @NotNull
    public final List<List<String>> getFilterConfig() {
        List listOf;
        List listOf2;
        List listOf3;
        List listOf4;
        List listOf5;
        List<List<String>> listOf6;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"全部", "0"});
        listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"AV", "1"});
        listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"短片", "2"});
        listOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"三级", "3"});
        listOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"动漫", "4"});
        listOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{listOf, listOf2, listOf3, listOf4, listOf5});
        return listOf6;
    }
}
