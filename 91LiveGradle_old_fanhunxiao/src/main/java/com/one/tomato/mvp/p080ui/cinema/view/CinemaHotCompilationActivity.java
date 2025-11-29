package com.one.tomato.mvp.p080ui.cinema.view;

import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaHotAdapter;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationActivity */
/* compiled from: CinemaHotCompilationActivity.kt */
public final class CinemaHotCompilationActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, CinemaHotAdapter, CinemaBean> {
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_cinema_hot_compilation;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CinemaHotAdapter createAdapter() {
        CinemaHotAdapter cinemaHotAdapter = new CinemaHotAdapter(getMContext(), getRecyclerView());
        cinemaHotAdapter.setCurrentType("hot_compilation");
        cinemaHotAdapter.setType(2);
        return cinemaHotAdapter;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_12);
        builder.setVerticalSpan(R.dimen.dimen_12);
        builder.setShowLastLine(false);
        GridItemDecoration build = builder.build();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(build);
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getMContext(), 2));
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setPageNo(1);
        requestData();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
        requestData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(AppUtil.getString(R.string.cinema_heji_hot));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
        CinemaHotAdapter cinemaHotAdapter = (CinemaHotAdapter) getAdapter();
        if (cinemaHotAdapter != null) {
            cinemaHotAdapter.setOnItemClickListener(new CinemaHotCompilationActivity$initData$1(this));
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestMovieAlbum(1, 10).compose(RxUtils.schedulersTransformer()).subscribe(new CinemaHotCompilationActivity$requestData$1(this));
    }
}
