package com.one.tomato.mvp.ui.peripheral.view;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PeripheralBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.peripheral.adapter.PeripheralHomeAdapter;
import com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.http.RequestParams;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeripheralHomeFragment.kt */
/* loaded from: classes3.dex */
public final class PeripheralHomeFragment extends MvpBaseRecyclerViewFragment<IBaseView, MvpBasePresenter<IBaseView>, PeripheralHomeAdapter, PeripheralBean> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private String currentType = "peri_new";
    private String city = "";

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

    /* compiled from: PeripheralHomeFragment.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PeripheralHomeFragment getInstance(String type) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            PeripheralHomeFragment peripheralHomeFragment = new PeripheralHomeFragment();
            Bundle bundle = new Bundle();
            bundle.putString("type", type);
            peripheralHomeFragment.setArguments(bundle);
            return peripheralHomeFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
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
        this.city = arguments2 != null ? arguments2.getString(AopConstants.CITY) : null;
        if (Intrinsics.areEqual(this.currentType, "peri_new") || Intrinsics.areEqual(this.currentType, "peri_collect")) {
            setUserVisibleHint(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    /* JADX INFO: Access modifiers changed from: protected */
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
        PeripheralHomeAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$inintData$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> adapter2, View view, int i) {
                    Context mContext;
                    Intrinsics.checkExpressionValueIsNotNull(adapter2, "adapter");
                    Object obj = adapter2.getData().get(i);
                    if (obj != null) {
                        PeripheralDetailActivity.Companion companion = PeripheralDetailActivity.Companion;
                        mContext = PeripheralHomeFragment.this.getMContext();
                        companion.startAct(mContext, ((PeripheralBean) obj).getUid());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.PeripheralBean");
                }
            });
        }
    }

    public final void updateCity(String city) {
        Intrinsics.checkParameterIsNotNull(city, "city");
        this.city = city;
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
                        linkedHashMap.put(AopConstants.CITY, this.city);
                    }
                    linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
                    linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
                    ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
                    StringBuilder sb = new StringBuilder();
                    DomainServer domainServer = DomainServer.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
                    sb.append(domainServer.getServerUrl());
                    sb.append(str);
                    apiImplService.requestPeriHomeData(sb.toString(), linkedHashMap).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new ApiDisposableObserver<ArrayList<PeripheralBean>>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$requestData$1
                        @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                        public void onResultError(ResponseThrowable responseThrowable) {
                        }

                        public void onResult(ArrayList<PeripheralBean> arrayList) {
                            PeripheralHomeFragment.this.updateData(arrayList);
                        }
                    });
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
        DomainServer domainServer2 = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(domainServer2, "DomainServer.getInstance()");
        sb2.append(domainServer2.getServerUrl());
        sb2.append(str);
        apiImplService2.requestPeriHomeData(sb2.toString(), linkedHashMap).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new ApiDisposableObserver<ArrayList<PeripheralBean>>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$requestData$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<PeripheralBean> arrayList) {
                PeripheralHomeFragment.this.updateData(arrayList);
            }
        });
    }
}
