package com.one.tomato.mvp.p080ui.peripheral.view;

import android.os.Bundle;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.one.tomato.entity.PeripheralBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.peripheral.adapter.PeripheralHomeAdapter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.http.RequestParams;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment */
/* compiled from: PeripheralHomeFragment.kt */
public final class PeripheralHomeFragment extends MvpBaseRecyclerViewFragment<IBaseView, MvpBasePresenter<IBaseView>, PeripheralHomeAdapter, PeripheralBean> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private String city = "";
    private String currentType = "peri_new";

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.peripheral_fragment;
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

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$Companion */
    /* compiled from: PeripheralHomeFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PeripheralHomeFragment getInstance(String str) {
            Intrinsics.checkParameterIsNotNull(str, "type");
            PeripheralHomeFragment peripheralHomeFragment = new PeripheralHomeFragment();
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            peripheralHomeFragment.setArguments(bundle);
            return peripheralHomeFragment;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
        requestData();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
        requestData();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public PeripheralHomeAdapter createAdapter() {
        return new PeripheralHomeAdapter(getMContext(), getRecyclerView());
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        String str;
        super.initView();
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("type")) == null) {
            str = "peri_new";
        }
        this.currentType = str;
        Bundle arguments2 = getArguments();
        this.city = arguments2 != null ? arguments2.getString("city") : null;
        if (Intrinsics.areEqual(this.currentType, "peri_new") || Intrinsics.areEqual(this.currentType, "peri_collect")) {
            setUserVisibleHint(true);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getContext());
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_16);
        builder.setVerticalSpan(R.dimen.dimen_16);
        builder.setShowLastLine(false);
        GridItemDecoration build = builder.build();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(build);
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        PeripheralHomeAdapter peripheralHomeAdapter = (PeripheralHomeAdapter) getAdapter();
        if (peripheralHomeAdapter != null) {
            peripheralHomeAdapter.setOnItemClickListener(new PeripheralHomeFragment$inintData$1(this));
        }
    }

    public final void updateCity(String str) {
        Intrinsics.checkParameterIsNotNull(str, "city");
        this.city = str;
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
    private final void requestData() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = this.currentType;
        int hashCode = str2.hashCode();
        if (hashCode != 433447034) {
            if (hashCode != 433452493) {
                if (hashCode == 2044710615 && str2.equals("peri_collect")) {
                    linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                    str = "/app/lf/favorList";
                    if (!TextUtils.isEmpty(this.city)) {
                        linkedHashMap.put("city", this.city);
                    }
                    linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
                    linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
                    ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
                    StringBuilder sb = new StringBuilder();
                    DomainServer instance = DomainServer.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                    sb.append(instance.getServerUrl());
                    sb.append(str);
                    apiImplService.requestPeriHomeData(sb.toString(), linkedHashMap).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new PeripheralHomeFragment$requestData$1(this));
                }
            } else if (str2.equals("peri_new")) {
                linkedHashMap.put("sort", 0);
            }
        } else if (str2.equals("peri_hot")) {
            linkedHashMap.put("sort", 1);
        }
        str = "/app/lf/info";
        if (!TextUtils.isEmpty(this.city)) {
        }
        linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
        linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
        ApiImplService apiImplService2 = ApiImplService.Companion.getApiImplService();
        StringBuilder sb2 = new StringBuilder();
        DomainServer instance2 = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance2, "DomainServer.getInstance()");
        sb2.append(instance2.getServerUrl());
        sb2.append(str);
        apiImplService2.requestPeriHomeData(sb2.toString(), linkedHashMap).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new PeripheralHomeFragment$requestData$1(this));
    }
}
