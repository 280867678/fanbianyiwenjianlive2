package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.Model;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.View;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import com.seven.movie.search.mvp.ui.adapter.SearchApplyShortMovieAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ \u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0014J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0004J\u0018\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rH\u0002J \u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0016J\u0012\u0010)\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010*H\u0014J\u0006\u0010+\u001a\u00020!J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u000fH\u0007J\u0006\u0010.\u001a\u00020\u001aR\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006/"}, d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchApplySMoivePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$Model;Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;)V", "addTime", "", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isSearchType", "", "removeTime", "searchApplyShortMovieAdapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter;", "searchService", "Lcom/seven/movie/commonservice/search/service/SearchService;", "getSearchService", "()Lcom/seven/movie/commonservice/search/service/SearchService;", "searchService$delegate", "Lkotlin/Lazy;", "clearSelectData", "", "commitBtn", "convertPageData", "l", "exePageRequest", "Lio/reactivex/Observable;", "getSVideoIds", "", "getSelectData", "isFistSave", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageEnd", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshCommit", "refreshErrorId", "refresh", "saveBtn", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchApplySMoivePresenter extends HLWBasePagePresenter<Model, View, List<? extends LVideoPage>> {
    private long addTime;
    private ArrayList<LVideoPage> datas = new ArrayList();
    private boolean isSearchType = true;
    private long removeTime;
    private SearchApplyShortMovieAdapter searchApplyShortMovieAdapter;
    @NotNull
    private final Lazy searchService$delegate = LazyKt.lazy(SearchApplySMoivePresenter$searchService$2.INSTANCE);

    @NotNull
    public final SearchService getSearchService() {
        return (SearchService) this.searchService$delegate.getValue();
    }

    @Inject
    public SearchApplySMoivePresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public void init(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "dataBundle");
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        int i = bundle.getInt(ApiConstant.UP_ID);
        String str = "keyWord";
        if (bundle.containsKey(str)) {
            str = bundle.getString(str);
            if (TextUtils.isEmpty(str)) {
                this.isSearchType = false;
                this.datas = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
            } else {
                this.isSearchType = true;
                SearchLongParamsq searchLongParamsq = new SearchLongParamsq();
                if (Intrinsics.areEqual(str, ApiConstant.SEARCH_EMPTY_DATA) && i != 0) {
                    str = "";
                }
                searchLongParamsq.setTitle(str);
                searchLongParamsq.setUpId(Integer.valueOf(i));
                this.mPageEngine.setParam(searchLongParamsq);
            }
        } else {
            this.isSearchType = false;
            this.datas = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        }
        super.init(bundle);
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.searchApplyShortMovieAdapter = new SearchApplyShortMovieAdapter();
        BaseQuickAdapter baseQuickAdapter = this.searchApplyShortMovieAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemClickListener(new SearchApplySMoivePresenter$providerAdapter$1(this));
        }
        return this.searchApplyShortMovieAdapter;
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        if (this.isSearchType) {
            return getSearchService().askShortVodSearchByParams(this.mPageEngine.getmPage());
        }
        return null;
    }

    @Nullable
    protected List<LVideoPage> convertPageData(@Nullable List<? extends LVideoPage> list) {
        if (this.isSearchType) {
            return ApplyMovieCommitData.INSTANCE.handleLVideoPageData(list);
        }
        list = ((View) this.mRootView).getRefreshTotalNumListener();
        if (list != null) {
            list.getTotalNum(1, this.datas.size());
        }
        return this.datas;
    }

    public void onRefresh() {
        super.onRefresh();
    }

    public final int refreshCommit() {
        return getSelectData().size();
    }

    private final ArrayList<LVideoPage> getSelectData() {
        BaseQuickAdapter baseQuickAdapter = this.searchApplyShortMovieAdapter;
        List data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        ArrayList<LVideoPage> arrayList = new ArrayList();
        if (data == null) {
            data = new ArrayList();
        }
        for (LVideoPage lVideoPage : r0) {
            Intrinsics.checkNotNullExpressionValue(lVideoPage, "data");
            if (lVideoPage.isSelect()) {
                arrayList.add(lVideoPage);
            }
        }
        return arrayList;
    }

    private final ArrayList<LVideoPage> getSelectData(boolean z) {
        ArrayList<LVideoPage> lVideoPageData = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        if (lVideoPageData != null) {
            int i = 0;
            int size = lVideoPageData.size();
            while (i < size) {
                if (z && i < 4) {
                    Object obj = lVideoPageData.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "lists.get(i)");
                    ((LVideoPage) obj).setSelect(true);
                }
                i++;
            }
        }
        return lVideoPageData;
    }

    public final void clearSelectData() {
        BaseQuickAdapter baseQuickAdapter = this.searchApplyShortMovieAdapter;
        Iterable<LVideoPage> data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        if (data != null) {
            for (LVideoPage lVideoPage : data) {
                Intrinsics.checkNotNullExpressionValue(lVideoPage, "it");
                if (lVideoPage.isSelect()) {
                    lVideoPage.setSelect(false);
                }
            }
        }
        Adapter adapter = this.searchApplyShortMovieAdapter;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void commitBtn() {
        ArrayList lVideoPageData = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        if (ApplyMovieCommitData.INSTANCE.getShortFirst() && lVideoPageData.size() > 0) {
            ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
            applyMovieCommitData.saveLVideoPageData(getSelectData(applyMovieCommitData.getShortFirst()));
            ApplyMovieCommitData.INSTANCE.setShortFirst(false);
        }
    }

    public final void saveBtn() {
        BaseQuickAdapter baseQuickAdapter = this.searchApplyShortMovieAdapter;
        if (baseQuickAdapter != null) {
            List data = baseQuickAdapter.getData();
            if (data != null) {
                ApplyMovieCommitData.INSTANCE.clearLVideoData();
                ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(data, "it");
                applyMovieCommitData.saveLVideoPageData(data);
            }
        }
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        if (!this.isSearchType) {
            this.mStatusViewUse.showNoNextPage(4);
        }
    }

    @NotNull
    public final List<Integer> getSVideoIds() {
        BaseQuickAdapter baseQuickAdapter = this.searchApplyShortMovieAdapter;
        Iterable<LVideoPage> data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        List arrayList = new ArrayList();
        if (data != null) {
            for (LVideoPage lVideoPage : data) {
                Intrinsics.checkNotNullExpressionValue(lVideoPage, "it");
                if (lVideoPage.isSelect()) {
                    arrayList.add(Integer.valueOf(lVideoPage.getId()));
                }
            }
        }
        return arrayList;
    }

    @org.simple.eventbus.Subscriber(tag = "refresh_error_id_data")
    public final void refreshErrorId(boolean r4) {
        /* JADX: method processing error */
/*
Error: java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(LoopRegionVisitor.java:308)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(LoopRegionVisitor.java:249)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:68)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:52)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:56)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:18)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:46)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r4 = r3.isSearchType;
        if (r4 != 0) goto L_0x0047;
    L_0x0004:
        r4 = r3.searchApplyShortMovieAdapter;
        if (r4 == 0) goto L_0x0040;
    L_0x0008:
        r4 = r4.getData();
        if (r4 == 0) goto L_0x0040;
    L_0x000e:
        r4 = r4.iterator();
    L_0x0012:
        r0 = r4.hasNext();
        if (r0 == 0) goto L_0x0040;
    L_0x0018:
        r0 = r4.next();
        r0 = (com.seven.movie.commonservice.content.bean.LVideoPage) r0;
        r1 = com.seven.movie.search.mvp.model.ApplyMovieCommitData.INSTANCE;
        r1 = r1.getErrorId();
        r2 = "it";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2);
        r2 = r0.getId();
        r2 = java.lang.Integer.valueOf(r2);
        r1 = r1.contains(r2);
        if (r1 == 0) goto L_0x0012;
    L_0x0037:
        r1 = 1;
        r0.setErrorId(r1);
        r1 = 0;
        r0.setSelect(r1);
        goto L_0x0012;
    L_0x0040:
        r4 = r3.searchApplyShortMovieAdapter;
        if (r4 == 0) goto L_0x0047;
    L_0x0044:
        r4.notifyDataSetChanged();
    L_0x0047:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter.refreshErrorId(boolean):void");
    }
}
