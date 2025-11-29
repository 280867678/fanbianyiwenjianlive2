package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.content.Intent;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaHotDetailAdapter;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity */
/* compiled from: CinemaHotCompilationDetailActivity.kt */
public final class CinemaHotCompilationDetailActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, CinemaHotDetailAdapter, PostList> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: id */
    private int f1766id;

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_cinema_recomment;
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

    /* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity$Companion */
    /* compiled from: CinemaHotCompilationDetailActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context, int i, String str) {
            Intrinsics.checkParameterIsNotNull(str, ConstantUtils.WEB_VIEW_TITLE);
            Intent intent = new Intent(context, CinemaHotCompilationDetailActivity.class);
            intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
            intent.putExtra(ConstantUtils.WEB_VIEW_TITLE, str);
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CinemaHotDetailAdapter createAdapter() {
        return new CinemaHotDetailAdapter(getMContext(), getRecyclerView());
    }

    /* access modifiers changed from: protected */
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        String str;
        Intent intent = getIntent();
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, 0);
        }
        this.f1766id = i;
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
        linkedHashMap.put("albumId", Integer.valueOf(this.f1766id));
        ApiImplService.Companion.getApiImplService().requestCinemaDetail(linkedHashMap).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new CinemaHotCompilationDetailActivity$requestData$1(this));
    }
}
