package com.seven.movie.search.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class SearchApplySMoivePresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ SearchApplySMoivePresenter this$0;

    SearchApplySMoivePresenter$providerAdapter$1(SearchApplySMoivePresenter searchApplySMoivePresenter) {
        this.this$0 = searchApplySMoivePresenter;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        LVideoPage lVideoPage;
        baseQuickAdapter = SearchApplySMoivePresenter.access$getSearchApplyShortMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter = baseQuickAdapter.getData();
            if (baseQuickAdapter != null) {
                lVideoPage = (LVideoPage) baseQuickAdapter.get(i);
                view = lVideoPage == null ? lVideoPage.isSelect() : null;
                if (view == null || this.this$0.refreshCommit() < 4 || SearchApplySMoivePresenter.access$isSearchType$p(this.this$0)) {
                    if (SearchApplySMoivePresenter.access$isSearchType$p(this.this$0)) {
                        if (lVideoPage != null) {
                            if (view == null) {
                                if (System.currentTimeMillis() - SearchApplySMoivePresenter.access$getRemoveTime$p(this.this$0) > ((long) 2000)) {
                                    SearchApplySMoivePresenter.access$setRemoveTime$p(this.this$0, System.currentTimeMillis());
                                    SearchApplySMoivePresenter.access$getMRootView$p(this.this$0).showMessage("移除提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.removeLVideoPageData(lVideoPage);
                            } else {
                                if (System.currentTimeMillis() - SearchApplySMoivePresenter.access$getAddTime$p(this.this$0) > ((long) 2000)) {
                                    SearchApplySMoivePresenter.access$setAddTime$p(this.this$0, System.currentTimeMillis());
                                    SearchApplySMoivePresenter.access$getMRootView$p(this.this$0).showMessage("加入提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.saveLVideoPageData(lVideoPage);
                            }
                        }
                        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_APPLY_MOVIE_NUM);
                    }
                    baseQuickAdapter = SearchApplySMoivePresenter.access$getSearchApplyShortMovieAdapter$p(this.this$0);
                    if (baseQuickAdapter != null) {
                        baseQuickAdapter = baseQuickAdapter.getData();
                        if (baseQuickAdapter != null) {
                            lVideoPage = (LVideoPage) baseQuickAdapter.get(i);
                            if (lVideoPage != null) {
                                lVideoPage.setSelect(view ^ 1);
                            }
                        }
                    }
                    baseQuickAdapter = SearchApplySMoivePresenter.access$getSearchApplyShortMovieAdapter$p(this.this$0);
                    if (baseQuickAdapter != null) {
                        baseQuickAdapter.notifyItemChanged(i);
                    }
                }
                SearchApplySMoivePresenter.access$getMRootView$p(this.this$0).showMessage("最多选择4部推片");
                return;
            }
        }
        lVideoPage = null;
        if (lVideoPage == null) {
        }
        if (view == null) {
        }
        if (SearchApplySMoivePresenter.access$isSearchType$p(this.this$0)) {
            if (lVideoPage != null) {
                if (view == null) {
                    if (System.currentTimeMillis() - SearchApplySMoivePresenter.access$getAddTime$p(this.this$0) > ((long) 2000)) {
                        SearchApplySMoivePresenter.access$setAddTime$p(this.this$0, System.currentTimeMillis());
                        SearchApplySMoivePresenter.access$getMRootView$p(this.this$0).showMessage("加入提交列表");
                    }
                    ApplyMovieCommitData.INSTANCE.saveLVideoPageData(lVideoPage);
                } else {
                    if (System.currentTimeMillis() - SearchApplySMoivePresenter.access$getRemoveTime$p(this.this$0) > ((long) 2000)) {
                        SearchApplySMoivePresenter.access$setRemoveTime$p(this.this$0, System.currentTimeMillis());
                        SearchApplySMoivePresenter.access$getMRootView$p(this.this$0).showMessage("移除提交列表");
                    }
                    ApplyMovieCommitData.INSTANCE.removeLVideoPageData(lVideoPage);
                }
            }
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_APPLY_MOVIE_NUM);
        }
        baseQuickAdapter = SearchApplySMoivePresenter.access$getSearchApplyShortMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter = baseQuickAdapter.getData();
            if (baseQuickAdapter != null) {
                lVideoPage = (LVideoPage) baseQuickAdapter.get(i);
                if (lVideoPage != null) {
                    lVideoPage.setSelect(view ^ 1);
                }
            }
        }
        baseQuickAdapter = SearchApplySMoivePresenter.access$getSearchApplyShortMovieAdapter$p(this.this$0);
        if (baseQuickAdapter != null) {
            baseQuickAdapter.notifyItemChanged(i);
        }
    }
}
