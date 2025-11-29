package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.TicketRoomInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.PayAudienceAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Collection;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.ui.p325d.p326q.SimpleUserCardCallback;
import p067e.slzhibo.library.utils.RxViewUtils;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog */
/* loaded from: classes2.dex */
public class PayAudienceListDialog extends BaseDialogFragment {

    /* renamed from: b */
    public TextView f7107b;

    /* renamed from: c */
    public TextView f7108c;

    /* renamed from: d */
    public TextView f7109d;

    /* renamed from: e */
    public TextView f7110e;

    /* renamed from: f */
    public TextView f7111f;

    /* renamed from: g */
    public TextView f7112g;

    /* renamed from: h */
    public TextView f7113h;

    /* renamed from: i */
    public TextView f7114i;

    /* renamed from: j */
    public TextView f7115j;

    /* renamed from: k */
    public TextView f7116k;

    /* renamed from: l */
    public ImageView f7117l;

    /* renamed from: m */
    public LinearLayout f7118m;

    /* renamed from: n */
    public LinearLayout f7119n;

    /* renamed from: o */
    public SmartRefreshLayout f7120o;

    /* renamed from: p */
    public RecyclerView f7121p;

    /* renamed from: q */
    public PayAudienceAdapter f7122q;

    /* renamed from: r */
    public boolean f7123r = false;

    /* renamed from: s */
    public String f7124s = "";

    /* renamed from: t */
    public String f7125t = "";

    /* renamed from: u */
    public long f7126u = 0;

    /* renamed from: v */
    public String f7127v;

    /* renamed from: w */
    public TicketRoomInfoEntity f7128w;

    /* renamed from: x */
    public SimpleUserCardCallback f7129x;

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$a */
    /* loaded from: classes2.dex */
    public class C2589a extends SimpleRxObserver<HttpResultPageModel<UserEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7130b;

        /* renamed from: c */
        public final /* synthetic */ boolean f7131c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2589a(Context context, boolean z, boolean z2) {
            super(context);
            this.f7130b = z;
            this.f7131c = z2;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<UserEntity> httpResultPageModel) {
            List<UserEntity> list;
            if (httpResultPageModel != null && (list = httpResultPageModel.dataList) != null) {
                int i = httpResultPageModel.totalRowsCount;
                if (i < 0) {
                    i = 0;
                }
                PayAudienceListDialog.this.f7116k.setText(PayAudienceListDialog.this.mContext.getString(R$string.fq_pay_current_personal, String.valueOf(i)));
                PayAudienceListDialog.this.f7117l.setImageResource(PayAudienceListDialog.this.f7123r ? R$drawable.fq_ic_pay_audience_rank_up : R$drawable.fq_ic_pay_audience_rank_down);
                if (this.f7131c) {
                    PayAudienceListDialog.this.f7122q.setNewData(list);
                } else {
                    PayAudienceListDialog.this.f7122q.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(PayAudienceListDialog.this.f7120o, httpResultPageModel.isMorePage(), this.f7131c);
                PayAudienceListDialog.this.m15280a(2);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            PayAudienceListDialog.this.m15254v();
            if (!this.f7131c) {
                PayAudienceListDialog.this.f7120o.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            if (this.f7130b) {
                PayAudienceListDialog.this.m15253w();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$b */
    /* loaded from: classes2.dex */
    public class C2590b extends ServerResultFunction<HttpResultPageModel<UserEntity>> {
        public C2590b(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$c */
    /* loaded from: classes2.dex */
    public class C2591c extends SimpleRxObserver<Object> {
        public C2591c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                if (TextUtils.equals(PayAudienceListDialog.this.f7127v, "1")) {
                    PayAudienceListDialog.this.f7128w.setTicketRoomSwitch("1");
                    PayAudienceListDialog.this.f7113h.setText(R$string.fq_pay_stop_buying_tickets);
                    return;
                }
                PayAudienceListDialog.this.f7128w.setTicketRoomSwitch("0");
                PayAudienceListDialog.this.f7113h.setText(R$string.fq_pay_open_tickets);
                PayAudienceListDialog.this.showToast(R$string.fq_pay_stopped_buying_tickets_tips);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            if (TextUtils.equals(PayAudienceListDialog.this.f7127v, "1")) {
                PayAudienceListDialog.this.f7113h.setText(R$string.fq_pay_open_buying_tickets);
            } else {
                PayAudienceListDialog.this.f7113h.setText(R$string.fq_pay_stopping_buying_tickets);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$d */
    /* loaded from: classes2.dex */
    public class C2592d extends ServerResultFunction<Object> {
        public C2592d(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$e */
    /* loaded from: classes2.dex */
    public class C2593e implements RxViewUtils.AbstractC6055c {
        public C2593e() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            if (!PayAudienceListDialog.this.f7107b.isSelected()) {
                PayAudienceListDialog.this.m15256r();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$f */
    /* loaded from: classes2.dex */
    public class C2594f implements RxViewUtils.AbstractC6055c {
        public C2594f() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            if (!PayAudienceListDialog.this.f7108c.isSelected()) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.pageNum = 1;
                payAudienceListDialog.m15273a(payAudienceListDialog.f7123r, PayAudienceListDialog.this.pageNum, false, true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$g */
    /* loaded from: classes2.dex */
    public class C2595g implements RxViewUtils.AbstractC6055c {
        public C2595g() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            PayAudienceListDialog.this.m15255t();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$h */
    /* loaded from: classes2.dex */
    public class C2596h implements OnLoadMoreListener {
        public C2596h() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
            payAudienceListDialog.pageNum++;
            payAudienceListDialog.m15273a(payAudienceListDialog.f7123r, PayAudienceListDialog.this.pageNum, false, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$i */
    /* loaded from: classes2.dex */
    public class C2597i implements BaseQuickAdapter.OnItemClickListener {
        public C2597i() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i);
            if (userEntity != null && PayAudienceListDialog.this.f7129x != null) {
                PayAudienceListDialog.this.f7129x.mo4232a(userEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2598j implements View.OnClickListener {
        public View$OnClickListenerC2598j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayAudienceListDialog.this.f7107b.isSelected()) {
                PayAudienceListDialog.this.m15256r();
            } else if (PayAudienceListDialog.this.f7108c.isSelected()) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.pageNum = 1;
                payAudienceListDialog.m15273a(payAudienceListDialog.f7123r, PayAudienceListDialog.this.pageNum, true, true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2599k implements View.OnClickListener {
        public View$OnClickListenerC2599k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
            payAudienceListDialog.f7123r = !payAudienceListDialog.f7123r;
            PayAudienceListDialog payAudienceListDialog2 = PayAudienceListDialog.this;
            payAudienceListDialog2.pageNum = 1;
            payAudienceListDialog2.m15273a(payAudienceListDialog2.f7123r, PayAudienceListDialog.this.pageNum, false, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$l */
    /* loaded from: classes2.dex */
    public class C2600l extends SimpleRxObserver<TicketRoomInfoEntity> {
        public C2600l(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(TicketRoomInfoEntity ticketRoomInfoEntity) {
            if (ticketRoomInfoEntity != null) {
                PayAudienceListDialog.this.m15280a(1);
                PayAudienceListDialog.this.m15279a(ticketRoomInfoEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            PayAudienceListDialog.this.m15254v();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            PayAudienceListDialog.this.m15253w();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayAudienceListDialog$m */
    /* loaded from: classes2.dex */
    public class C2601m extends ServerResultFunction<TicketRoomInfoEntity> {
        public C2601m(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7124s = bundle.getString(ConstantUtils.RESULT_ID);
        this.f7125t = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.f7126u = bundle.getLong(ConstantUtils.RESULT_ITEM, 0L);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pay_audience_list;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.m1121a().m1120a(this.f7107b, 600, new C2593e());
        RxViewUtils.m1121a().m1120a(this.f7108c, 600, new C2594f());
        RxViewUtils.m1121a().m1120a(this.f7113h, 600, new C2595g());
        this.f7120o.setOnLoadMoreListener(new C2596h());
        this.f7122q.setOnItemClickListener(new C2597i());
        this.f7114i.setOnClickListener(new View$OnClickListenerC2598j());
        this.f7117l.setOnClickListener(new View$OnClickListenerC2599k());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7107b = (TextView) view.findViewById(R$id.tv_basic_information);
        this.f7108c = (TextView) view.findViewById(R$id.tv_audience_list);
        this.f7109d = (TextView) view.findViewById(R$id.tv_total_personal);
        this.f7110e = (TextView) view.findViewById(R$id.tv_current_personal);
        this.f7111f = (TextView) view.findViewById(R$id.tv_live_time);
        this.f7112g = (TextView) view.findViewById(R$id.tv_live_income);
        this.f7113h = (TextView) view.findViewById(R$id.tv_stop_buy);
        this.f7114i = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f7115j = (TextView) view.findViewById(R$id.tv_loading);
        this.f7116k = (TextView) view.findViewById(R$id.tv_personal);
        this.f7117l = (ImageView) view.findViewById(R$id.iv_rank_down);
        this.f7118m = (LinearLayout) view.findViewById(R$id.ll_basic_content_view);
        this.f7119n = (LinearLayout) view.findViewById(R$id.ll_list_content_view);
        this.f7120o = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.f7121p = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        m15257q();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.pageNum = 1;
        m15256r();
    }

    /* renamed from: q */
    public final void m15257q() {
        this.f7121p.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7121p.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_color_transparent, ConvertUtils.m10356a(6.0f)));
        this.f7122q = new PayAudienceAdapter(R$layout.fq_item_list_pay_audience);
        this.f7121p.setAdapter(this.f7122q);
        this.f7122q.bindToRecyclerView(this.f7121p);
        this.f7122q.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 50));
    }

    /* renamed from: r */
    public final void m15256r() {
        this.f7107b.setSelected(true);
        this.f7108c.setSelected(false);
        ApiRetrofit.getInstance().getApiService().getTicketRoomBaseInfoService(new RequestParams().getTicketRoomBaseInfoParams(this.f7124s, this.f7125t)).m484c(new C2601m(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2600l(this.mContext));
    }

    /* renamed from: t */
    public final void m15255t() {
        TicketRoomInfoEntity ticketRoomInfoEntity = this.f7128w;
        this.f7127v = ticketRoomInfoEntity != null ? ticketRoomInfoEntity.isOpenTicketEnterEnable() ? "0" : "1" : "";
        ApiRetrofit.getInstance().getApiService().getSwitchTicketRoomService(new RequestParams().getSwitchTicketRoomParams(this.f7124s, this.f7125t, this.f7127v)).m484c(new C2592d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2591c(this.mContext));
    }

    /* renamed from: v */
    public final void m15254v() {
        this.f7118m.setVisibility(4);
        this.f7119n.setVisibility(4);
        this.f7114i.setVisibility(0);
        this.f7115j.setVisibility(4);
    }

    /* renamed from: w */
    public final void m15253w() {
        this.f7118m.setVisibility(4);
        this.f7119n.setVisibility(4);
        this.f7114i.setVisibility(4);
        this.f7115j.setVisibility(0);
    }

    /* renamed from: a */
    public final void m15280a(int i) {
        int i2 = 0;
        this.f7118m.setVisibility(i == 1 ? 0 : 4);
        LinearLayout linearLayout = this.f7119n;
        if (i != 2) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        this.f7114i.setVisibility(4);
        this.f7115j.setVisibility(4);
    }

    /* renamed from: a */
    public final void m15273a(boolean z, int i, boolean z2, boolean z3) {
        this.f7107b.setSelected(false);
        this.f7108c.setSelected(true);
        ApiRetrofit.getInstance().getApiService().getTicketRoomUserListService(new RequestParams().getTicketRoomBaseInfoParams(this.f7124s, this.f7125t, z, i)).m484c(new C2590b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2589a(this.mContext, z2, z3));
    }

    /* renamed from: a */
    public final void m15279a(TicketRoomInfoEntity ticketRoomInfoEntity) {
        long currentTimeMillis = ((System.currentTimeMillis() - this.f7126u) % 3600000) / 60000;
        if (currentTimeMillis < 1) {
            currentTimeMillis = 0;
        }
        this.f7128w = ticketRoomInfoEntity;
        this.f7109d.setText(ticketRoomInfoEntity.totalUserNum);
        this.f7110e.setText(ticketRoomInfoEntity.currentUserNum);
        this.f7111f.setText(this.mContext.getString(R$string.fq_live_time_minute, String.valueOf(currentTimeMillis)));
        this.f7112g.setText(AppUtils.formatMoneyUnitStr(this.mContext, ticketRoomInfoEntity.income, true));
        this.f7113h.setText(ticketRoomInfoEntity.isOpenTicketEnterEnable() ? R$string.fq_pay_stop_buying_tickets : R$string.fq_pay_open_tickets);
    }
}
