package com.slzhibo.library.p018ui.activity.noble;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.p018ui.activity.noble.NobilityOpenOrderActivity;
import com.slzhibo.library.p018ui.adapter.NobilityOpenOrderAdapter;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerNobilityOpenOrderGrid;
import com.slzhibo.library.p018ui.view.headview.NobilityOrderHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.NobilityOpenOrderPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenOrderActivity */
/* loaded from: classes2.dex */
public class NobilityOpenOrderActivity extends BaseActivity<NobilityOpenOrderPresenter> implements INobilityOpenOrderView {

    /* renamed from: n */
    public TextView f5453n;

    /* renamed from: o */
    public TextView f5454o;

    /* renamed from: p */
    public RecyclerView f5455p;

    /* renamed from: q */
    public NobilityOpenOrderAdapter f5456q;

    /* renamed from: r */
    public NobilityOrderHeadView f5457r;

    /* renamed from: s */
    public String f5458s = "0";

    /* renamed from: t */
    public String f5459t = "";

    /* renamed from: u */
    public String f5460u;

    /* renamed from: v */
    public String f5461v;

    /* renamed from: w */
    public NobilityEntity f5462w;

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenOrderActivity$a */
    /* loaded from: classes2.dex */
    public class C2172a implements RxViewUtils.AbstractC6055c {
        public C2172a() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            if (TextUtils.isEmpty(NobilityOpenOrderActivity.this.f5459t)) {
                NobilityOpenOrderActivity.this.m18393j(R$string.fq_nobility_open_selected_item);
                return;
            }
            NobilityOpenOrderActivity.this.f5462w.isRenew();
            if (NumberUtils.string2long(NobilityOpenOrderActivity.this.f5458s) == 0 || NumberUtils.string2long(NobilityOpenOrderActivity.this.f5458s) < NumberUtils.string2long(NobilityOpenOrderActivity.this.f5459t)) {
                NobilityOpenOrderActivity.this.m17308h0();
                return;
            }
            NobilityOpenOrderActivity.this.f5454o.setEnabled(false);
            ((NobilityOpenOrderPresenter) NobilityOpenOrderActivity.this.f4602d).m3720a(NobilityOpenOrderActivity.this.f5462w.type, NobilityOpenOrderActivity.this.f5460u, NobilityOpenOrderActivity.this.f5462w.isRenew() ? "2" : "1", NobilityOpenOrderActivity.this.f5461v);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_open_order;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.d.e
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                NobilityOpenOrderActivity.this.m17305j0();
            }
        });
        this.f5456q.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.d.d
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NobilityOpenOrderActivity.this.m17317a(baseQuickAdapter, view, i);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f5454o, 1000, new C2172a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17308h0() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.m14655a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.a.d.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NobilityOpenOrderActivity.this.m17320a(view);
                }
            }).show(getSupportFragmentManager());
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: i */
    public void mo3100i() {
    }

    /* renamed from: i0 */
    public final void m17307i0() {
        this.f5457r = new NobilityOrderHeadView(this.f4601c);
        this.f5456q = new NobilityOpenOrderAdapter(R$layout.fq_item_grid_nobility_open_order);
        this.f5455p.setLayoutManager(new GridLayoutManager(this.f4601c, 3));
        this.f5455p.addItemDecoration(new RVDividerNobilityOpenOrderGrid(this.f4601c, R$color.fq_colorWhite));
        this.f5455p.setAdapter(this.f5456q);
        this.f5456q.bindToRecyclerView(this.f5455p);
        this.f5456q.addHeaderView(this.f5457r);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5462w = (NobilityEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.f5453n = (TextView) findViewById(R$id.tv_open_tips);
        this.f5454o = (TextView) findViewById(R$id.tv_now_pay);
        this.f5455p = (RecyclerView) findViewById(R$id.recycler_view);
        m18401d(getString(R$string.fq_nobility_open_order));
        m17307i0();
        this.f5454o.setText(getString(R$string.fq_nobility_open_now_pay, new Object[]{"", ""}));
        ((NobilityOpenOrderPresenter) this.f4602d).m3722a(this.f4604f, true);
        ((NobilityOpenOrderPresenter) this.f4602d).m3713i();
    }

    /* renamed from: j */
    public final String m17306j(String str) {
        String formatStarNum = NumberUtils.formatStarNum(new Double(AppUtils.formatPriceExchangeProportion(str)).longValue(), true, true);
        return formatStarNum.endsWith(".00") ? formatStarNum.substring(0, formatStarNum.length() - 3) : formatStarNum;
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17305j0() {
        ((NobilityOpenOrderPresenter) this.f4602d).m3722a(this.f4604f, true);
        ((NobilityOpenOrderPresenter) this.f4602d).m3713i();
    }

    /* renamed from: k */
    public final int m17304k(int i) {
        List<NobilityEntity> data = this.f5456q.getData();
        for (int i2 = 0; i2 < data.size(); i2++) {
            if (NumberUtils.string2int(data.get(i2).type) == i) {
                return i2;
            }
        }
        return 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: n */
    public void mo3099n(List<NobilityEntity> list) {
        this.f5456q.setNewData(m17314c(list));
        NobilityEntity nobilityEntity = this.f5462w;
        if (nobilityEntity != null) {
            AnchorEntity anchorEntity = nobilityEntity.anchorInfoItem;
            if (anchorEntity != null) {
                this.f5460u = anchorEntity.userId;
                this.f5461v = anchorEntity.liveCount;
                this.f5457r.m14503a(anchorEntity.nickname, anchorEntity.liveId, nobilityEntity.isOpen());
            }
            NobilityEntity nobilityEntity2 = this.f5462w;
            m17319a(nobilityEntity2, m17304k(NumberUtils.string2int(nobilityEntity2.type)));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            ((NobilityOpenOrderPresenter) this.f4602d).m3713i();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17317a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NobilityEntity nobilityEntity = (NobilityEntity) baseQuickAdapter.getItem(i);
        if (nobilityEntity != null) {
            if (nobilityEntity.isBanBuy()) {
                m18393j(R$string.fq_nobility_open_no_tips);
                return;
            }
            this.f5462w = nobilityEntity;
            m17319a(nobilityEntity, i);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: b */
    public void mo3102b() {
        this.f5457r.m14507a();
    }

    /* renamed from: c */
    public final List<NobilityEntity> m17314c(List<NobilityEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (NobilityEntity nobilityEntity : list) {
            if (!nobilityEntity.isBanBuy()) {
                arrayList.add(nobilityEntity);
            }
        }
        return arrayList;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: g */
    public void mo3101g(int i) {
        this.f5454o.setEnabled(true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobilityOpenOrderPresenter mo17085z() {
        return new NobilityOpenOrderPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17320a(View view) {
        AppUtils.onRechargeListener(this.f4601c);
        LogEventUtils.m1158d(getString(R$string.fq_open_nobility_recharge_entrance));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: a */
    public void mo3104a(MyAccountEntity myAccountEntity) {
        this.f5458s = myAccountEntity.price;
        this.f5457r.m14504a(this.f5458s);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenOrderView
    /* renamed from: a */
    public void mo3103a(String str) {
        String string = getString(this.f5462w.isRenew() ? R$string.fq_nobility_renewal_success_tips : R$string.fq_nobility_open_success_tips);
        UserInfoManager.getInstance().setNobilityType(NumberUtils.string2int(this.f5462w.type));
        EventBus.m309d().m320a(new NobilityOpenEvent(true, string, str));
        finish();
    }

    /* renamed from: a */
    public final void m17319a(NobilityEntity nobilityEntity, int i) {
        this.f5459t = nobilityEntity.isRenew() ? nobilityEntity.getRenewPrice() : nobilityEntity.getOpenPrice();
        String str = this.f5459t;
        this.f5456q.m16956a(i);
        this.f5454o.setText(getString(R$string.fq_nobility_open_now_pay, new Object[]{AppUtils.getLiveMoneyUnitStr(this.f4601c), m17306j(str)}));
        this.f5453n.setText(getString(R$string.fq_nobility_open_reward_tips, new Object[]{m17306j(nobilityEntity.getRebatePrice()), C5991i.m1480c("MM月dd日")}));
        this.f5457r.m14506a(NumberUtils.string2int(nobilityEntity.type));
        this.f5457r.m14502a(nobilityEntity.isOpen());
    }
}
