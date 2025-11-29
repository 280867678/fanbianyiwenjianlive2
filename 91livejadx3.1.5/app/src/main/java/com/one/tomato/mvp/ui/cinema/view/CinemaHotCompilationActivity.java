package com.one.tomato.mvp.ui.cinema.view;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.adapter.CinemaHotAdapter;
import com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaHotCompilationActivity.kt */
/* loaded from: classes3.dex */
public final class CinemaHotCompilationActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, CinemaHotAdapter, CinemaBean> {
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_cinema_hot_compilation;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CinemaHotAdapter createAdapter() {
        CinemaHotAdapter cinemaHotAdapter = new CinemaHotAdapter(getMContext(), getRecyclerView());
        cinemaHotAdapter.setCurrentType("hot_compilation");
        cinemaHotAdapter.setType(2);
        return cinemaHotAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setPageNo(1);
        requestData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
        CinemaHotAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationActivity$initData$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    Object item = baseQuickAdapter.getItem(i);
                    if (item != null) {
                        CinemaBean cinemaBean = (CinemaBean) item;
                        CinemaHotCompilationDetailActivity.Companion companion = CinemaHotCompilationDetailActivity.Companion;
                        CinemaHotCompilationActivity cinemaHotCompilationActivity = CinemaHotCompilationActivity.this;
                        int id = cinemaBean.getId();
                        String albumName = cinemaBean.getAlbumName();
                        if (albumName == null) {
                            albumName = "";
                        }
                        companion.startAct(cinemaHotCompilationActivity, id, albumName);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.CinemaBean");
                }
            });
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestMovieAlbum(1, 10).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<CinemaBean>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationActivity$requestData$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<CinemaBean> arrayList) {
                int state;
                CinemaHotCompilationActivity cinemaHotCompilationActivity = CinemaHotCompilationActivity.this;
                state = cinemaHotCompilationActivity.getState();
                cinemaHotCompilationActivity.updateData(state, arrayList);
            }
        });
    }
}
