package com.one.tomato.mvp.ui.cinema.view;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.adapter.CinemaHotDetailAdapter;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaHotCompilationDetailActivity.kt */
/* loaded from: classes3.dex */
public final class CinemaHotCompilationDetailActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, CinemaHotDetailAdapter, PostList> {
    public static final Companion Companion = new Companion(null);
    private int id;

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_cinema_recomment;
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

    /* compiled from: CinemaHotCompilationDetailActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context, int i, String title) {
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intent intent = new Intent(context, CinemaHotCompilationDetailActivity.class);
            intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
            intent.putExtra(ConstantUtils.WEB_VIEW_TITLE, title);
            if (context != null) {
                context.startActivity(intent);
            }
        }

        public final void startAct(Context context, int i) {
            Intent intent = new Intent(context, CinemaHotCompilationDetailActivity.class);
            intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CinemaHotDetailAdapter createAdapter() {
        return new CinemaHotDetailAdapter(getMContext(), getRecyclerView());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getMContext(), 2));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        String str;
        Intent intent = getIntent();
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, 0);
        }
        this.id = i;
        Intent intent2 = getIntent();
        if (intent2 == null || (str = intent2.getStringExtra(ConstantUtils.WEB_VIEW_TITLE)) == null) {
            str = "合辑详情";
        }
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(str);
        }
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    private final void requestData() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
        linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
        linkedHashMap.put("albumId", Integer.valueOf(this.id));
        ApiImplService.Companion.getApiImplService().requestCinemaDetail(linkedHashMap).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<PostList>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity$requestData$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<PostList> arrayList) {
                int state;
                CinemaHotCompilationDetailActivity cinemaHotCompilationDetailActivity = CinemaHotCompilationDetailActivity.this;
                state = cinemaHotCompilationDetailActivity.getState();
                cinemaHotCompilationDetailActivity.updateData(state, arrayList);
            }
        });
    }
}
