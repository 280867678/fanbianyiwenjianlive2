package com.seven.movie.search.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class SearchApplyLongMoivePresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ SearchApplyLongMoivePresenter this$0;

    SearchApplyLongMoivePresenter$providerAdapter$1(SearchApplyLongMoivePresenter searchApplyLongMoivePresenter) {
        this.this$0 = searchApplyLongMoivePresenter;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        SearchLongResultRep searchLongResultRep;
        baseQuickAdapter = SearchApplyLongMoivePresenter.access$getSearchApplyLongMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter = baseQuickAdapter.getData();
            if (baseQuickAdapter != null) {
                searchLongResultRep = (SearchLongResultRep) baseQuickAdapter.get(i);
                view = searchLongResultRep == null ? searchLongResultRep.getSelect() : null;
                if (view == null || this.this$0.refreshCommit() < 4 || SearchApplyLongMoivePresenter.access$isSearchType$p(this.this$0)) {
                    if (SearchApplyLongMoivePresenter.access$isSearchType$p(this.this$0)) {
                        if (searchLongResultRep != null) {
                            if (view == null) {
                                if (System.currentTimeMillis() - SearchApplyLongMoivePresenter.access$getRemoveTime$p(this.this$0) > ((long) 2000)) {
                                    SearchApplyLongMoivePresenter.access$setRemoveTime$p(this.this$0, System.currentTimeMillis());
                                    SearchApplyLongMoivePresenter.access$getMRootView$p(this.this$0).showMessage("移除提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.removePVideoPageData(searchLongResultRep);
                            } else {
                                if (System.currentTimeMillis() - SearchApplyLongMoivePresenter.access$getAddTime$p(this.this$0) > ((long) 2000)) {
                                    SearchApplyLongMoivePresenter.access$setAddTime$p(this.this$0, System.currentTimeMillis());
                                    SearchApplyLongMoivePresenter.access$getMRootView$p(this.this$0).showMessage("加入提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.savePVideoPageData(searchLongResultRep);
                            }
                        }
                        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_APPLY_MOVIE_NUM);
                    }
                    baseQuickAdapter = SearchApplyLongMoivePresenter.access$getSearchApplyLongMovieAdapter$p(this.this$0);
                    if (baseQuickAdapter != null) {
                        baseQuickAdapter = baseQuickAdapter.getData();
                        if (baseQuickAdapter != null) {
                            searchLongResultRep = (SearchLongResultRep) baseQuickAdapter.get(i);
                            if (searchLongResultRep != null) {
                                searchLongResultRep.setSelect(view ^ 1);
                            }
                        }
                    }
                    baseQuickAdapter = SearchApplyLongMoivePresenter.access$getSearchApplyLongMovieAdapter$p(this.this$0);
                    if (baseQuickAdapter != null) {
                        baseQuickAdapter.notifyItemChanged(i);
                    }
                }
                SearchApplyLongMoivePresenter.access$getMRootView$p(this.this$0).showMessage("最多选择4部推片");
                return;
            }
        }
        searchLongResultRep = null;
        if (searchLongResultRep == null) {
        }
        if (view == null) {
        }
        if (SearchApplyLongMoivePresenter.access$isSearchType$p(this.this$0)) {
            if (searchLongResultRep != null) {
                if (view == null) {
                    if (System.currentTimeMillis() - SearchApplyLongMoivePresenter.access$getAddTime$p(this.this$0) > ((long) 2000)) {
                        SearchApplyLongMoivePresenter.access$setAddTime$p(this.this$0, System.currentTimeMillis());
                        SearchApplyLongMoivePresenter.access$getMRootView$p(this.this$0).showMessage("加入提交列表");
                    }
                    ApplyMovieCommitData.INSTANCE.savePVideoPageData(searchLongResultRep);
                } else {
                    if (System.currentTimeMillis() - SearchApplyLongMoivePresenter.access$getRemoveTime$p(this.this$0) > ((long) 2000)) {
                        SearchApplyLongMoivePresenter.access$setRemoveTime$p(this.this$0, System.currentTimeMillis());
                        SearchApplyLongMoivePresenter.access$getMRootView$p(this.this$0).showMessage("移除提交列表");
                    }
                    ApplyMovieCommitData.INSTANCE.removePVideoPageData(searchLongResultRep);
                }
            }
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_APPLY_MOVIE_NUM);
        }
        baseQuickAdapter = SearchApplyLongMoivePresenter.access$getSearchApplyLongMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter = baseQuickAdapter.getData();
            if (baseQuickAdapter != null) {
                searchLongResultRep = (SearchLongResultRep) baseQuickAdapter.get(i);
                if (searchLongResultRep != null) {
                    searchLongResultRep.setSelect(view ^ 1);
                }
            }
        }
        baseQuickAdapter = SearchApplyLongMoivePresenter.access$getSearchApplyLongMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter.notifyItemChanged(i);
        }
    }
}
