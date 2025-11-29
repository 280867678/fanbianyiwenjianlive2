package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaHomeAdapter;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeFragment */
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

    @Override // android.support.p002v4.app.Fragment, com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
        setPageNo(1);
        requestData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
        requestData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public CinemaHomeAdapter createAdapter() {
        return new CinemaHomeAdapter(getContext(), getRecyclerView());
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        super.initView();
        this.headView = new CinemaHomeHeadView(getMContext());
        CinemaHomeAdapter cinemaHomeAdapter = (CinemaHomeAdapter) getAdapter();
        if (cinemaHomeAdapter != null) {
            cinemaHomeAdapter.addHeaderView(this.headView);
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
        ApiImplService.Companion.getApiImplService().requestHomeMovieAlbum(getPageNo(), getPageSize()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new CinemaHomeFragment$requestData$1(this));
    }
}
