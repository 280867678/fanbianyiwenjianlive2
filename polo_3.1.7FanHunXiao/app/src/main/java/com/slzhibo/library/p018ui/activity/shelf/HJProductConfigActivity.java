package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.event.HJProductUpdateEvent;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.p018ui.adapter.HJProductConfigAdapter;
import com.slzhibo.library.p018ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.p018ui.view.dialog.HJProductActionMenuDialog;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.emptyview.HJProductListEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback;
import p067e.p304t.p305a.p316h.p327e.HJProductConfigPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity */
/* loaded from: classes2.dex */
public class HJProductConfigActivity extends BaseActivity<HJProductConfigPresenter> implements IHJProductConfigView {

    /* renamed from: n */
    public BGATitleBar f5566n;

    /* renamed from: o */
    public TextView f5567o;

    /* renamed from: p */
    public TextView f5568p;

    /* renamed from: q */
    public TextView f5569q;

    /* renamed from: r */
    public View f5570r;

    /* renamed from: s */
    public View f5571s;

    /* renamed from: t */
    public SmartRefreshLayout f5572t;

    /* renamed from: u */
    public RecyclerView f5573u;

    /* renamed from: v */
    public HJProductListEmptyView f5574v;

    /* renamed from: w */
    public HJProductConfigAdapter f5575w;

    /* renamed from: x */
    public HJProductActionMenuDialog f5576x;

    /* renamed from: y */
    public boolean f5577y = false;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$a */
    /* loaded from: classes2.dex */
    public class C2207a implements BaseQuickAdapter.OnItemChildClickListener {
        public C2207a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null) {
                int id = view.getId();
                if (id == R$id.iv_more) {
                    HJProductConfigActivity.this.m17187a(i, hJProductEntity);
                } else if (id == R$id.iv_sort_choose) {
                    HJProductConfigActivity.this.m17177b(hJProductEntity);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2208b implements View.OnClickListener {
        public View$OnClickListenerC2208b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity.this.m17174c((HJProductEntity) null);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2209c implements View.OnClickListener {
        public View$OnClickListenerC2209c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3564a(1, HJProductConfigActivity.this.f5575w.m17032b());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2210d implements View.OnClickListener {
        public View$OnClickListenerC2210d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3564a(2, HJProductConfigActivity.this.f5575w.m17032b());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2211e implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ boolean f5582b;

        /* renamed from: c */
        public final /* synthetic */ List f5583c;

        /* renamed from: d */
        public final /* synthetic */ int f5584d;

        /* renamed from: e */
        public final /* synthetic */ HJProductEntity f5585e;

        public View$OnClickListenerC2211e(boolean z, List list, int i, HJProductEntity hJProductEntity) {
            this.f5582b = z;
            this.f5583c = list;
            this.f5584d = i;
            this.f5585e = hJProductEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f5582b) {
                ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3564a(3, this.f5583c);
            } else {
                ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3565a(3, this.f5584d, this.f5585e, this.f5583c);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$f */
    /* loaded from: classes2.dex */
    public class C2212f extends SimpleOnHJProductCallback {

        /* renamed from: a */
        public final /* synthetic */ HJProductEntity f5587a;

        /* renamed from: b */
        public final /* synthetic */ int f5588b;

        public C2212f(HJProductEntity hJProductEntity, int i) {
            this.f5587a = hJProductEntity;
            this.f5588b = i;
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback, p067e.p304t.p305a.p316h.p325d.OnHJProductCallback
        /* renamed from: a */
        public void mo4252a(int i) {
            super.mo4252a(i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f5587a.f4637id);
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        HJProductConfigActivity.this.m17179a(false, this.f5588b, this.f5587a, (List<String>) arrayList);
                    } else if (i == 8) {
                        Intent intent = new Intent(HJProductConfigActivity.this.f4601c, WebViewActivity.class);
                        intent.putExtra("url", AppUtils.getImgDownloadURl() + "build/sales-data.html?productId=" + this.f5587a.f4637id);
                        intent.putExtra("title", HJProductConfigActivity.this.getString(R$string.fq_hj_sales_data));
                        HJProductConfigActivity.this.startActivity(intent);
                    }
                } else if (this.f5587a.isForbiddenFlag()) {
                    HJProductConfigActivity.this.m18393j(R$string.fq_hj_product_down_fail_tips);
                } else {
                    ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3565a(2, this.f5588b, this.f5587a, arrayList);
                }
            } else if (this.f5587a.isForbiddenFlag()) {
                HJProductConfigActivity.this.m18393j(R$string.fq_hj_product_up_fail_tips);
            } else {
                ((HJProductConfigPresenter) HJProductConfigActivity.this.f4602d).m3565a(1, this.f5588b, this.f5587a, arrayList);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$g */
    /* loaded from: classes2.dex */
    public class C2213g extends SimpleRxObserver<Boolean> {
        public C2213g() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            HJProductConfigActivity.this.f5575w.m17036a();
            HJProductConfigActivity.this.f5575w.notifyDataSetChanged();
            HJProductConfigActivity.this.f5570r.setVisibility(HJProductConfigActivity.this.f5575w.getData().isEmpty() ? 8 : 0);
            HJProductConfigActivity.this.m17148q0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$h */
    /* loaded from: classes2.dex */
    public class C2214h implements BGATitleBar.AbstractC3071e {
        public C2214h() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: a */
        public void mo13194a() {
            HJProductConfigActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: b */
        public void mo13193b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: c */
        public void mo13192c() {
            HJProductConfigActivity.this.m17148q0();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: d */
        public void mo13191d() {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2215i implements View.OnClickListener {
        public View$OnClickListenerC2215i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity.this.m17174c((HJProductEntity) null);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2216j implements View.OnClickListener {
        public View$OnClickListenerC2216j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.m17157l0()) {
                HJProductConfigActivity.this.m18393j(R$string.fq_hj_select_product_tips);
            } else {
                HJProductConfigActivity.this.m17151o0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2217k implements View.OnClickListener {
        public View$OnClickListenerC2217k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.m17157l0()) {
                HJProductConfigActivity.this.m18393j(R$string.fq_hj_select_product_tips);
            } else {
                HJProductConfigActivity.this.m17153n0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$l */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2218l implements View.OnClickListener {
        public View$OnClickListenerC2218l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.m17157l0()) {
                HJProductConfigActivity.this.m18393j(R$string.fq_hj_select_product_tips);
                return;
            }
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.m17179a(true, -1, (HJProductEntity) null, hJProductConfigActivity.f5575w.m17032b());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$m */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2219m implements View.OnClickListener {
        public View$OnClickListenerC2219m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.f5577y = !hJProductConfigActivity.f5577y;
            HJProductConfigActivity.this.f5575w.m17030b(HJProductConfigActivity.this.f5577y);
            HJProductConfigActivity.this.f5569q.setText(HJProductConfigActivity.this.f5577y ? R$string.fq_hj_product_status_all_uncheck : R$string.fq_hj_product_status_all_check);
            HJProductConfigActivity hJProductConfigActivity2 = HJProductConfigActivity.this;
            hJProductConfigActivity2.m17161k(hJProductConfigActivity2.m17164i0());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$n */
    /* loaded from: classes2.dex */
    public class C2220n implements OnRefreshLoadMoreListener {
        public C2220n() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.f4606h++;
            hJProductConfigActivity.m17178a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductConfigActivity.this.m17178a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$o */
    /* loaded from: classes2.dex */
    public class C2221o implements StateView.AbstractC2856e {
        public C2221o() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            HJProductConfigActivity.this.m17178a(true, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity$p */
    /* loaded from: classes2.dex */
    public class C2222p implements BaseQuickAdapter.OnItemClickListener {
        public C2222p() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null) {
                if (HJProductConfigActivity.this.f5575w.m17025e()) {
                    HJProductConfigActivity.this.m17177b(hJProductEntity);
                } else if (hJProductEntity.isForbiddenFlag()) {
                    HJProductConfigActivity.this.m18393j(R$string.fq_hj_product_is_forbidden_tips);
                } else {
                    HJProductConfigActivity.this.m17174c(hJProductEntity);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_product_config;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5566n.m13219a(new C2214h());
        this.f5568p.setOnClickListener(new View$OnClickListenerC2215i());
        findViewById(R$id.tv_status_all_up).setOnClickListener(new View$OnClickListenerC2216j());
        findViewById(R$id.tv_status_all_down).setOnClickListener(new View$OnClickListenerC2217k());
        this.f5567o.setOnClickListener(new View$OnClickListenerC2218l());
        this.f5569q.setOnClickListener(new View$OnClickListenerC2219m());
        this.f5572t.setOnRefreshLoadMoreListener(new C2220n());
        this.f4604f.setOnRetryClickListener(new C2221o());
        this.f5575w.setOnItemClickListener(new C2222p());
        this.f5575w.setOnItemChildClickListener(new C2207a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: b */
    public void mo3045b(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: c */
    public void mo3044c(int i) {
    }

    /* renamed from: h0 */
    public final void m17166h0() {
        Observable.m503a(this.f5575w.getData()).m484c(new Function() { // from class: e.t.a.h.a.e.a
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return HJProductConfigActivity.this.m17172c((List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2213g());
    }

    /* renamed from: i0 */
    public final int m17164i0() {
        return this.f5575w.m17029c();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5566n = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        this.f5570r = findViewById(R$id.rl_bottom_bg);
        this.f5568p = (TextView) findViewById(R$id.tv_add_product);
        this.f5569q = (TextView) findViewById(R$id.tv_status_all_uncheck);
        this.f5571s = findViewById(R$id.ll_status_bg);
        this.f5567o = (TextView) findViewById(R$id.tv_status_del);
        this.f5572t = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5573u = (RecyclerView) findViewById(R$id.recycler_view);
        m17159k0();
        m17162j0();
        m17178a(true, true);
        if (SysConfigInfoManager.getInstance().isShowHjGuide()) {
            SysConfigInfoManager.getInstance().setShowHjGuide(false);
            m17149p0();
        }
    }

    /* renamed from: j0 */
    public final void m17162j0() {
        this.f5574v = new HJProductListEmptyView(this.f4601c);
        this.f5573u.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5575w = new HJProductConfigAdapter(R$layout.fq_hj_item_list_product_config, false);
        this.f5573u.setAdapter(this.f5575w);
        this.f5575w.bindToRecyclerView(this.f5573u);
        this.f5575w.setEmptyView(this.f5574v);
        this.f5574v.setAddProductClickListener(new View$OnClickListenerC2208b());
        m17161k(0);
    }

    /* renamed from: k0 */
    public final void m17159k0() {
        this.f5566n.m13209c(R$drawable.fq_ic_title_back);
        this.f5566n.m13203d(getString(R$string.fq_hj_product_config));
        this.f5566n.m13207c(getString(R$string.fq_hj_product_status_batch_eidt));
    }

    /* renamed from: l0 */
    public final boolean m17157l0() {
        return m17164i0() > 0;
    }

    /* renamed from: m0 */
    public final void m17155m0() {
        EventBus.m309d().m320a(new HJProductUpdateEvent());
    }

    /* renamed from: n0 */
    public final void m17153n0() {
        SureCancelDialog.m14652a(this.f4601c.getString(R$string.fq_hj_shelf_all_down_title_tips), this.f4601c.getString(R$string.fq_hj_shelf_all_down_content_tips), this.f4601c.getString(R$string.fq_btn_cancel), this.f4601c.getString(R$string.fq_hj_sure_shelf_all_down), R$color.fq_text_black, new View$OnClickListenerC2210d()).show(getSupportFragmentManager());
    }

    /* renamed from: o0 */
    public final void m17151o0() {
        SureCancelDialog.m14652a(this.f4601c.getString(R$string.fq_hj_shelf_all_up_title_tips), this.f4601c.getString(R$string.fq_hj_shelf_all_up_content_tips), this.f4601c.getString(R$string.fq_btn_cancel), this.f4601c.getString(R$string.fq_hj_sure_shelf_all_up), R$color.fq_text_black, new View$OnClickListenerC2209c()).show(getSupportFragmentManager());
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 11000) {
            m17178a(false, true);
        }
    }

    /* renamed from: p0 */
    public final void m17149p0() {
        ActivityListEntity activityListEntity = new ActivityListEntity();
        activityListEntity.urlLink = AppUtils.getImgDownloadURl() + "build/goods-setting-desc.html";
        GiftBagWebViewDialog.m15748a(activityListEntity).show(getSupportFragmentManager());
    }

    /* renamed from: q0 */
    public final void m17148q0() {
        HJProductConfigAdapter hJProductConfigAdapter = this.f5575w;
        hJProductConfigAdapter.m17033a(!hJProductConfigAdapter.m17025e());
        this.f5566n.m13207c(getString(this.f5575w.m17025e() ? R$string.fq_btn_cancel : R$string.fq_hj_product_status_batch_eidt));
        int i = 0;
        this.f5571s.setVisibility(this.f5575w.m17025e() ? 0 : 4);
        TextView textView = this.f5568p;
        if (this.f5575w.m17025e()) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* renamed from: c */
    public /* synthetic */ Boolean m17172c(List list) throws Exception {
        list.removeAll(this.f5575w.m17027d());
        return true;
    }

    /* renamed from: k */
    public final void m17161k(int i) {
        TextView textView = this.f5567o;
        textView.setText(getString(R$string.fq_hj_product_status_del) + "(" + i + ")");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJProductConfigPresenter mo17085z() {
        return new HJProductConfigPresenter(this.f4601c, this);
    }

    /* renamed from: b */
    public final void m17177b(HJProductEntity hJProductEntity) {
        this.f5575w.m17035a(hJProductEntity);
        this.f5577y = this.f5575w.m17029c() == this.f5575w.getData().size();
        this.f5569q.setText(this.f5577y ? R$string.fq_hj_product_status_all_uncheck : R$string.fq_hj_product_status_all_check);
        m17161k(m17164i0());
    }

    /* renamed from: c */
    public final void m17174c(HJProductEntity hJProductEntity) {
        Intent intent = new Intent(this.f4601c, HJProductAddActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductEntity);
        startActivityForResult(intent, 11000);
    }

    /* renamed from: a */
    public final void m17178a(boolean z, boolean z2) {
        if (z2) {
            this.f4606h = 1;
        }
        ((HJProductConfigPresenter) this.f4602d).m3563a(this.f4604f, z, this.f4606h, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: a */
    public void mo3047a(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            int i = 0;
            this.f5577y = false;
            this.f5569q.setText(R$string.fq_hj_product_status_all_check);
            m17161k(0);
            this.f5575w.m17036a();
            this.f5575w.setNewData(list);
            View view = this.f5570r;
            if (list.isEmpty()) {
                i = 8;
            }
            view.setVisibility(i);
        } else {
            this.f5575w.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5572t, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: a */
    public void mo3046a(boolean z) {
        if (!z) {
            this.f5572t.finishLoadMore();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: a */
    public void mo3048a(int i, int i2, HJProductEntity hJProductEntity) {
        if (i != 1) {
            int i3 = 0;
            if (i == 2) {
                m17155m0();
                m18393j(R$string.fq_hj_shelf_all_down_success_tips);
                hJProductEntity.setPutAwayFlag(false);
                this.f5575w.setData(i2, hJProductEntity);
            } else if (i == 3) {
                m17155m0();
                this.f5575w.remove(i2);
                View view = this.f5570r;
                if (this.f5575w.getData().isEmpty()) {
                    i3 = 8;
                }
                view.setVisibility(i3);
            }
        } else {
            m18393j(R$string.fq_hj_shelf_all_up_success_tips);
            hJProductEntity.setPutAwayFlag(true);
            this.f5575w.setData(i2, hJProductEntity);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductConfigView
    /* renamed from: a */
    public void mo3049a(int i) {
        if (i == 1) {
            m18393j(R$string.fq_hj_shelf_all_up_success_tips);
            m17178a(false, true);
            m17148q0();
        } else if (i == 2) {
            m17155m0();
            m18393j(R$string.fq_hj_shelf_all_down_success_tips);
            m17178a(false, true);
            m17148q0();
        } else if (i == 3) {
            m17155m0();
            m17166h0();
        }
    }

    /* renamed from: a */
    public final void m17179a(boolean z, int i, HJProductEntity hJProductEntity, List<String> list) {
        SureCancelDialog.m14652a(null, this.f4601c.getString(R$string.fq_hj_product_delete_tips), this.f4601c.getString(R$string.fq_btn_cancel), this.f4601c.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new View$OnClickListenerC2211e(z, list, i, hJProductEntity)).show(getSupportFragmentManager());
    }

    /* renamed from: a */
    public final void m17187a(int i, HJProductEntity hJProductEntity) {
        C2212f fVar = new C2212f(hJProductEntity, i);
        if (this.f5576x == null) {
            this.f5576x = HJProductActionMenuDialog.m15617a(hJProductEntity, fVar);
            this.f5576x.show(getSupportFragmentManager());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.f5576x.setArguments(bundle);
        this.f5576x.m15615a(fVar);
        this.f5576x.show(getSupportFragmentManager());
    }
}
