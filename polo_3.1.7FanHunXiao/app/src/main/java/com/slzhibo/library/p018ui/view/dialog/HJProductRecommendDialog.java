package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.p018ui.activity.home.VodPlayerActivity;
import com.slzhibo.library.p018ui.adapter.HJProductDetailAdapter;
import com.slzhibo.library.p018ui.adapter.HJProductRecommendAdapter;
import com.slzhibo.library.p018ui.view.dialog.HJProductRecommendDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerProductDetail;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.HJProductDetailHeadView;
import com.slzhibo.library.p018ui.view.headview.HJProductListHeadView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p067e.p099b.p100a.p102b.LogUtils;
import p067e.p304t.p305a.p316h.p325d.OnHJProductCallback;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog */
/* loaded from: classes2.dex */
public class HJProductRecommendDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f6837f;

    /* renamed from: g */
    public TextView f6838g;

    /* renamed from: h */
    public ImageView f6839h;

    /* renamed from: i */
    public SmartRefreshLayout f6840i;

    /* renamed from: j */
    public RecyclerView f6841j;

    /* renamed from: k */
    public SmartRefreshLayout f6842k;

    /* renamed from: l */
    public RecyclerView f6843l;

    /* renamed from: m */
    public HJProductListHeadView f6844m;

    /* renamed from: n */
    public HJProductDetailHeadView f6845n;

    /* renamed from: o */
    public HJProductRecommendAdapter f6846o;

    /* renamed from: p */
    public HJProductDetailAdapter f6847p;

    /* renamed from: q */
    public HJProductBuyDialog f6848q;

    /* renamed from: r */
    public String f6849r;

    /* renamed from: s */
    public String f6850s;

    /* renamed from: t */
    public String f6851t;

    /* renamed from: u */
    public String f6852u;

    /* renamed from: v */
    public boolean f6853v = false;

    /* renamed from: w */
    public boolean f6854w = true;

    /* renamed from: x */
    public int f6855x = 1;

    /* renamed from: y */
    public int f6856y = 100;

    /* renamed from: z */
    public OnHJProductCallback f6857z;

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$a */
    /* loaded from: classes2.dex */
    public class C2485a extends SimpleOnHJProductCallback {
        public C2485a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback, p067e.p304t.p305a.p316h.p325d.OnHJProductCallback
        /* renamed from: a */
        public void mo4253a() {
            super.mo4253a();
            HJProductRecommendDialog.this.m15571v();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$b */
    /* loaded from: classes2.dex */
    public class C2486b extends SimpleRxObserver<List<HJProductEntity>> {
        public C2486b(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }

        public void accept(List<HJProductEntity> list) {
            HJProductRecommendDialog.this.f6846o.setNewData(list);
            HJProductRecommendDialog.this.f6844m.m14549a(list.size());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$c */
    /* loaded from: classes2.dex */
    public class C2487c implements Function<List<HJProductEntity>, ObservableSource<List<HJProductEntity>>> {
        public C2487c() {
        }

        /* renamed from: a */
        public ObservableSource<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
            return Observable.m503a(HJProductRecommendDialog.this.m15594b(list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$d */
    /* loaded from: classes2.dex */
    public class C2488d extends ServerResultFunction<List<HJProductEntity>> {
        public C2488d(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$e */
    /* loaded from: classes2.dex */
    public class C2489e extends SimpleRxObserver<HttpResultPageModel<HJProductDetailEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f6861b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2489e(Context context, boolean z) {
            super(context);
            this.f6861b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                List<HJProductDetailEntity> list = httpResultPageModel.dataList;
                if (this.f6861b) {
                    HJProductRecommendDialog.this.f6847p.setNewData(list);
                    HJProductRecommendDialog.this.f6845n.m14553a(httpResultPageModel.totalRowsCount);
                } else {
                    HJProductRecommendDialog.this.f6847p.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(HJProductRecommendDialog.this.f6842k, httpResultPageModel.isMorePage(), this.f6861b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (!this.f6861b) {
                HJProductRecommendDialog.this.f6842k.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$f */
    /* loaded from: classes2.dex */
    public class C2490f extends ServerResultFunction<HttpResultPageModel<HJProductDetailEntity>> {
        public C2490f(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$g */
    /* loaded from: classes2.dex */
    public class C2491g extends SimpleRxObserver<MyAccountEntity> {
        public C2491g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            HJProductRecommendDialog.this.dismissLoadingDialog();
            HJProductRecommendDialog.this.showToast(R$string.fq_hj_buy_success_tips);
            HJProductRecommendDialog.this.f6853v = true;
            HJProductRecommendDialog.this.m15582g(true);
            HJProductRecommendDialog.this.f6845n.m14550a(true);
            if (HJProductRecommendDialog.this.f6857z != null) {
                HJProductRecommendDialog.this.f6857z.mo4251a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            HJProductRecommendDialog.this.dismissLoadingDialog();
            if (AppUtils.isBalanceNotEnoughToRecharge(HJProductRecommendDialog.this.mContext, i)) {
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            HJProductRecommendDialog.this.showLoadingDialog(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$h */
    /* loaded from: classes2.dex */
    public class C2492h extends ServerResultFunction<MyAccountEntity> {
        public C2492h(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$i */
    /* loaded from: classes2.dex */
    public class C2493i extends SimpleRxObserver<HJProductEntity> {
        public C2493i(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(HJProductEntity hJProductEntity) {
            HJProductRecommendDialog.this.f6852u = hJProductEntity.getPurchasedPrice();
            if (TextUtils.equals(HJProductRecommendDialog.this.f6849r, UserInfoManager.getInstance().getUserId())) {
                HJProductRecommendDialog.this.f6853v = true;
            } else {
                HJProductRecommendDialog.this.f6853v = hJProductEntity.isProductPurchasedFlag();
            }
            HJProductRecommendDialog.this.f6845n.m14551a(hJProductEntity, HJProductRecommendDialog.this.f6853v);
            HJProductRecommendDialog.this.m15589d(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$j */
    /* loaded from: classes2.dex */
    public class C2494j extends ServerResultFunction<HJProductEntity> {
        public C2494j(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2495k implements View.OnClickListener {
        public View$OnClickListenerC2495k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$l */
    /* loaded from: classes2.dex */
    public class C2496l extends SimpleRxObserver<Boolean> {
        public C2496l() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            HJProductRecommendDialog.this.f6846o.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$m */
    /* loaded from: classes2.dex */
    public class C2497m implements Consumer<List<HJProductEntity>> {
        public C2497m() {
        }

        /* renamed from: a */
        public void accept(List<HJProductEntity> list) throws Exception {
            HJProductRecommendDialog.this.f6846o.replaceData(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$n */
    /* loaded from: classes2.dex */
    public class C2498n implements Function<List<HJProductEntity>, ObservableSource<List<HJProductEntity>>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f6868b;

        /* renamed from: c */
        public final /* synthetic */ String f6869c;

        /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$n$a */
        /* loaded from: classes2.dex */
        public class C2499a implements Comparator<HJProductEntity> {
            public C2499a(C2498n nVar) {
            }

            /* renamed from: a */
            public int compare(HJProductEntity hJProductEntity, HJProductEntity hJProductEntity2) {
                int string2int = NumberUtils.string2int(hJProductEntity.sequence) - NumberUtils.string2int(hJProductEntity2.sequence);
                if (string2int > 0) {
                    return 1;
                }
                return string2int < 0 ? -1 : 0;
            }
        }

        public C2498n(boolean z, String str) {
            this.f6868b = z;
            this.f6869c = str;
        }

        /* renamed from: a */
        public ObservableSource<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
            for (HJProductEntity hJProductEntity : list) {
                if (!this.f6868b) {
                    hJProductEntity.setHotFlag(false);
                } else if (TextUtils.equals(this.f6869c, hJProductEntity.productId)) {
                    hJProductEntity.setHotFlag(true);
                } else {
                    hJProductEntity.setHotFlag(false);
                }
            }
            if (this.f6868b) {
                list = HJProductRecommendDialog.this.m15594b(list);
            }
            if (!this.f6868b) {
                Collections.sort(list, new C2499a(this));
            }
            return Observable.m503a(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$o */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2500o implements View.OnClickListener {
        public View$OnClickListenerC2500o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.m15608a(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$p */
    /* loaded from: classes2.dex */
    public class C2501p implements BaseQuickAdapter.OnItemChildClickListener {
        public C2501p() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null && view.getId() == R$id.tv_action) {
                HJProductRecommendDialog.this.m15607a(hJProductEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$q */
    /* loaded from: classes2.dex */
    public class C2502q implements BaseQuickAdapter.OnItemClickListener {
        public C2502q() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null) {
                HJProductRecommendDialog.this.m15607a(hJProductEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$r */
    /* loaded from: classes2.dex */
    public class C2503r implements BaseQuickAdapter.OnItemClickListener {
        public C2503r() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) baseQuickAdapter.getItem(i);
            if (hJProductDetailEntity != null) {
                if (!HJProductRecommendDialog.this.f6853v) {
                    HJProductRecommendDialog.this.m15569x();
                    return;
                }
                Intent intent = new Intent(HJProductRecommendDialog.this.mContext, VodPlayerActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductDetailEntity);
                HJProductRecommendDialog.this.startActivity(intent);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$s */
    /* loaded from: classes2.dex */
    public class C2504s implements OnRefreshLoadMoreListener {
        public C2504s() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
            hJProductRecommendDialog.pageNum++;
            hJProductRecommendDialog.m15586e(false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductRecommendDialog.this.m15586e(true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$t */
    /* loaded from: classes2.dex */
    public class C2505t implements OnRefreshLoadMoreListener {
        public C2505t() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductRecommendDialog.m15576m(HJProductRecommendDialog.this);
            HJProductRecommendDialog.this.m15589d(false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductRecommendDialog.this.m15570w();
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$u */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2506u implements View.OnClickListener {
        public View$OnClickListenerC2506u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.m15571v();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog$v */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2507v implements View.OnClickListener {
        public View$OnClickListenerC2507v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
            hJProductRecommendDialog.f6854w = !hJProductRecommendDialog.f6854w;
            HJProductRecommendDialog.this.f6845n.setSortTypeText(HJProductRecommendDialog.this.f6854w);
            HJProductRecommendDialog.this.m15589d(true);
        }
    }

    /* renamed from: m */
    public static /* synthetic */ int m15576m(HJProductRecommendDialog hJProductRecommendDialog) {
        int i = hJProductRecommendDialog.f6855x;
        hJProductRecommendDialog.f6855x = i + 1;
        return i;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment
    public void dismiss() {
        dismissDialogFragment(this.f6848q);
        super.dismiss();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6850s = bundle.getString(ConstantUtils.RESULT_ID);
        this.f6849r = bundle.getString(ConstantUtils.RESULT_FLAG);
        HJProductEntity hJProductEntity = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.7d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hj_product_recommend;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6839h.setOnClickListener(new View$OnClickListenerC2495k());
        this.f6838g.setOnClickListener(new View$OnClickListenerC2500o());
        this.f6846o.setOnItemChildClickListener(new C2501p());
        this.f6846o.setOnItemClickListener(new C2502q());
        this.f6847p.setOnItemClickListener(new C2503r());
        this.f6840i.setOnRefreshLoadMoreListener(new C2504s());
        this.f6842k.setOnRefreshLoadMoreListener(new C2505t());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6837f = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.f6838g = (TextView) view.findViewById(R$id.tv_product_detail);
        this.f6839h = (ImageView) view.findViewById(R$id.iv_close);
        this.f6840i = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout_list);
        this.f6841j = (RecyclerView) view.findViewById(R$id.rv_product_list);
        this.f6842k = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout_detail);
        this.f6843l = (RecyclerView) view.findViewById(R$id.rv_product_detail);
        m15573r();
        m15572t();
        m15608a(1);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m15608a(1);
        m15586e(true);
    }

    /* renamed from: r */
    public final void m15573r() {
        this.f6845n = new HJProductDetailHeadView(this.mContext);
        this.f6847p = new HJProductDetailAdapter(R$layout.fq_item_list_hj_live_product_content);
        this.f6843l.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f6843l.setHasFixedSize(true);
        this.f6843l.addItemDecoration(new RVDividerProductDetail(this.mContext, R$color.fq_colorBgPrimary_2));
        this.f6843l.setAdapter(this.f6847p);
        this.f6847p.bindToRecyclerView(this.f6843l);
        this.f6847p.addHeaderView(this.f6845n);
        this.f6847p.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.f6847p.setHeaderAndEmpty(true);
        this.f6845n.setSubscribeClickListener(new View$OnClickListenerC2506u());
        this.f6845n.setSortTypeClickListener(new View$OnClickListenerC2507v());
    }

    /* renamed from: t */
    public final void m15572t() {
        this.f6844m = new HJProductListHeadView(this.mContext);
        this.f6841j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6846o = new HJProductRecommendAdapter(R$layout.fq_item_list_hj_live_product);
        this.f6841j.setAdapter(this.f6846o);
        this.f6846o.bindToRecyclerView(this.f6841j);
        this.f6846o.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.f6846o.addHeaderView(this.f6844m);
    }

    /* renamed from: v */
    public final void m15571v() {
        if (isRestrictionUser()) {
            ApiRetrofit.getInstance().getApiService().userProductBuyService(new RequestParams().getBuyProductParams(this.f6851t, this.f6852u)).m484c(new C2492h(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2491g(this.mContext));
        }
    }

    /* renamed from: w */
    public final void m15570w() {
        ApiRetrofit.getInstance().getApiService().productInfoService(new RequestParams().getProductIdParams(this.f6851t)).m484c(new C2494j(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2493i(this.mContext));
    }

    /* renamed from: x */
    public final void m15569x() {
        C2485a aVar = new C2485a();
        if (this.f6848q == null) {
            this.f6848q = HJProductBuyDialog.m15609b(aVar);
            this.f6848q.show(getChildFragmentManager());
            return;
        }
        this.f6848q.setArguments(new Bundle());
        this.f6848q.m15611a((OnHJProductCallback) aVar);
        showDialogFragment(this.f6848q);
    }

    /* renamed from: f */
    public final HJProductEntity m15584f(List<HJProductEntity> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HJProductEntity hJProductEntity : list) {
            if (hJProductEntity.isHotFlag()) {
                return hJProductEntity;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final void m15582g(final boolean z) {
        Observable.m503a(this.f6846o.getData()).m484c(new Function() { // from class: e.t.a.h.f.b.e1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return HJProductRecommendDialog.this.m15597a(z, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2496l());
    }

    /* renamed from: b */
    public final List<HJProductEntity> m15594b(List<HJProductEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int i = 0;
            while (i < list.size()) {
                i++;
                list.get(i).sequence = String.valueOf(i);
            }
            HJProductEntity f = m15584f(list);
            if (f == null) {
                return list;
            }
            arrayList.add(f);
            for (HJProductEntity hJProductEntity : list) {
                if (!hJProductEntity.isHotFlag()) {
                    arrayList.add(hJProductEntity);
                }
            }
            LogUtils.m10297d(arrayList);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final void m15589d(boolean z) {
        if (z) {
            this.f6855x = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductDetailListService(new RequestParams().getProductDetailListParams(this.f6851t, this.f6854w ? "1" : "2", this.f6855x)).m484c(new C2490f(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2489e(this.mContext, z));
    }

    /* renamed from: e */
    public final void m15586e(boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductListService(new RequestParams().getPageListByShelfIdParams(this.f6850s, this.pageNum, this.f6856y)).m484c(new C2488d(this)).m522a(new C2487c()).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2486b(this.mContext));
    }

    /* renamed from: a */
    public static HJProductRecommendDialog m15599a(String str, String str2, HJProductEntity hJProductEntity, OnHJProductCallback dVar) {
        Bundle bundle = new Bundle();
        HJProductRecommendDialog hJProductRecommendDialog = new HJProductRecommendDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_FLAG, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductRecommendDialog.setArguments(bundle);
        hJProductRecommendDialog.m15600a(dVar);
        return hJProductRecommendDialog;
    }

    /* renamed from: a */
    public void m15600a(OnHJProductCallback dVar) {
        this.f6857z = dVar;
    }

    /* renamed from: a */
    public final void m15608a(int i) {
        int i2 = 0;
        this.f6840i.setVisibility(i == 1 ? 0 : 4);
        this.f6842k.setVisibility(i == 2 ? 0 : 4);
        this.f6837f.setVisibility(i == 1 ? 0 : 4);
        this.f6839h.setVisibility(i == 1 ? 0 : 4);
        TextView textView = this.f6838g;
        if (i != 2) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    /* renamed from: a */
    public final void m15607a(HJProductEntity hJProductEntity) {
        this.f6851t = hJProductEntity.productId;
        this.f6854w = true;
        this.f6845n.setSortTypeText(true);
        this.f6838g.setText(hJProductEntity.productName);
        m15608a(2);
        m15570w();
    }

    /* renamed from: a */
    public /* synthetic */ Boolean m15597a(boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HJProductEntity hJProductEntity = (HJProductEntity) it.next();
            if (TextUtils.equals(this.f6851t, hJProductEntity.productId)) {
                hJProductEntity.setProductPurchasedStatus(z);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m15598a(String str, boolean z) {
        Observable.m503a(this.f6846o.getData()).m522a((Function) new C2498n(z, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2497m());
    }
}
