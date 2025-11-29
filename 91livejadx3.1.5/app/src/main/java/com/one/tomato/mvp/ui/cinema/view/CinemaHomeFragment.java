package com.one.tomato.mvp.ui.cinema.view;

import android.view.View;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.adapter.CinemaHomeAdapter;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaHomeFragment.kt */
/* loaded from: classes3.dex */
public final class CinemaHomeFragment extends MvpBaseRecyclerViewFragment<IBaseView, MvpBasePresenter<IBaseView>, CinemaHomeAdapter, CinemaBean> {
    private HashMap _$_findViewCache;
    private CinemaHomeHeadView headView;

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.cinnema_home_fragment;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
        setPageNo(1);
        requestData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
        requestData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public CinemaHomeAdapter createAdapter() {
        return new CinemaHomeAdapter(getContext(), getRecyclerView());
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        super.initView();
        this.headView = new CinemaHomeHeadView(getMContext());
        CinemaHomeAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.addHeaderView(this.headView);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        CinemaHomeHeadView cinemaHomeHeadView = this.headView;
        if (cinemaHomeHeadView != null) {
            cinemaHomeHeadView.setCallNoData(new CinemaHomeFragment$inintData$1(this));
        }
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestHomeMovieAlbum(getPageNo(), getPageSize()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new ApiDisposableObserver<ArrayList<CinemaBean>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHomeFragment$requestData$1
            public void onResult(ArrayList<CinemaBean> arrayList) {
                int state;
                int get_list_refresh;
                CinemaHomeHeadView cinemaHomeHeadView;
                SmartRefreshLayout refreshLayout;
                CinemaHomeHeadView cinemaHomeHeadView2;
                state = CinemaHomeFragment.this.getState();
                get_list_refresh = CinemaHomeFragment.this.getGET_LIST_REFRESH();
                if (state == get_list_refresh) {
                    if (arrayList == null || arrayList.isEmpty()) {
                        refreshLayout = CinemaHomeFragment.this.getRefreshLayout();
                        if (refreshLayout != null) {
                            refreshLayout.finishRefresh();
                        }
                        cinemaHomeHeadView2 = CinemaHomeFragment.this.headView;
                        if (cinemaHomeHeadView2 != null) {
                            cinemaHomeHeadView2.showNoData(true);
                            return;
                        }
                        return;
                    }
                }
                cinemaHomeHeadView = CinemaHomeFragment.this.headView;
                if (cinemaHomeHeadView != null) {
                    cinemaHomeHeadView.showNoData(false);
                }
                CinemaHomeFragment.this.updateData(arrayList);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                int state;
                int get_list_refresh;
                SmartRefreshLayout refreshLayout;
                CinemaHomeHeadView cinemaHomeHeadView;
                state = CinemaHomeFragment.this.getState();
                get_list_refresh = CinemaHomeFragment.this.getGET_LIST_REFRESH();
                if (state == get_list_refresh) {
                    refreshLayout = CinemaHomeFragment.this.getRefreshLayout();
                    if (refreshLayout != null) {
                        refreshLayout.finishRefresh();
                    }
                    cinemaHomeHeadView = CinemaHomeFragment.this.headView;
                    if (cinemaHomeHeadView != null) {
                        cinemaHomeHeadView.showNoData(true);
                    }
                }
            }
        });
    }
}
