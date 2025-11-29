package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.RelationLastLiveEntity;
import com.slzhibo.library.model.StartLiveVerifyEntity;
import com.slzhibo.library.p018ui.view.dialog.SpinnerDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.math.BigDecimal;
import java.util.Arrays;
import p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog */
/* loaded from: classes2.dex */
public class ChargeTypeDialog extends BaseDialogFragment {

    /* renamed from: b */
    public LinearLayout f6613b;

    /* renamed from: c */
    public LinearLayout f6614c;

    /* renamed from: d */
    public LinearLayout f6615d;

    /* renamed from: e */
    public TextView f6616e;

    /* renamed from: f */
    public TextView f6617f;

    /* renamed from: g */
    public TextView f6618g;

    /* renamed from: h */
    public TextView f6619h;

    /* renamed from: i */
    public TextView f6620i;

    /* renamed from: j */
    public TextView f6621j;

    /* renamed from: k */
    public TextView f6622k;

    /* renamed from: l */
    public EditText f6623l;

    /* renamed from: n */
    public String f6625n;

    /* renamed from: q */
    public StartLiveVerifyEntity f6628q;

    /* renamed from: r */
    public SpinnerDialog f6629r;

    /* renamed from: s */
    public SpinnerDialog f6630s;

    /* renamed from: t */
    public SpinnerDialog f6631t;

    /* renamed from: u */
    public RelationLastLiveEntity f6632u;

    /* renamed from: v */
    public OnPayLiveCallback f6633v;

    /* renamed from: m */
    public String f6624m = "0";

    /* renamed from: o */
    public String f6626o = "0";

    /* renamed from: p */
    public String f6627p = "0";

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2421a implements View.OnClickListener {
        public View$OnClickListenerC2421a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2422b implements View.OnClickListener {
        public View$OnClickListenerC2422b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            double d;
            if (!TextUtils.equals(ChargeTypeDialog.this.f6624m, "0")) {
                ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
                chargeTypeDialog.f6625n = chargeTypeDialog.f6623l.getText().toString().trim();
                if (TextUtils.isEmpty(ChargeTypeDialog.this.f6625n)) {
                    ChargeTypeDialog.this.showToast(R$string.fq_pay_tickets_price_empty_tips);
                } else if (ChargeTypeDialog.this.f6625n.startsWith("0") || ChargeTypeDialog.this.f6625n.startsWith(InstructionFileId.DOT)) {
                    ChargeTypeDialog.this.showToast(R$string.fq_pay_live_price_error);
                } else {
                    double string2Double = NumberUtils.string2Double(ChargeTypeDialog.this.f6625n);
                    if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
                        d = NumberUtils.mul(string2Double, 100.0d);
                    } else {
                        d = BigDecimal.valueOf(NumberUtils.mul(string2Double, 100.0d)).divide(new BigDecimal(10)).doubleValue();
                    }
                    if (ChargeTypeDialog.this.f6633v != null) {
                        if (ChargeTypeDialog.this.f6632u == null) {
                            ChargeTypeDialog.this.f6627p = "0";
                        }
                        ChargeTypeDialog.this.f6633v.mo4244a(ChargeTypeDialog.this.f6624m, String.valueOf(new Double(d).longValue()), ChargeTypeDialog.this.f6626o, ChargeTypeDialog.this.f6627p, ChargeTypeDialog.this.f6632u);
                        ChargeTypeDialog.this.m15860r();
                        ChargeTypeDialog.this.dismiss();
                    }
                }
            } else if (ChargeTypeDialog.this.f6633v != null) {
                ChargeTypeDialog.this.dismiss();
                ChargeTypeDialog.this.f6633v.mo4244a("0", "", ChargeTypeDialog.this.f6626o, ChargeTypeDialog.this.f6627p, null);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$c */
    /* loaded from: classes2.dex */
    public class C2423c extends SimpleRxObserver<RelationLastLiveEntity> {
        public C2423c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(RelationLastLiveEntity relationLastLiveEntity) {
            if (relationLastLiveEntity == null || TextUtils.isEmpty(relationLastLiveEntity.relationStartLiveId)) {
                ChargeTypeDialog.this.m15857v();
                return;
            }
            ChargeTypeDialog.this.f6632u = relationLastLiveEntity;
            ChargeTypeDialog.this.f6620i.setText(ChargeTypeDialog.this.mContext.getString(R$string.fq_pay_relation_live_times, relationLastLiveEntity.getCreateTime() + ConstantUtils.PLACEHOLDER_STR_ONE + relationLastLiveEntity.relationStartLiveTopic));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ChargeTypeDialog.this.m15857v();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            ChargeTypeDialog.this.f6620i.setVisibility(0);
            ChargeTypeDialog.this.f6620i.setText(R$string.fq_pay_relation_live_times_loading);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$d */
    /* loaded from: classes2.dex */
    public class C2424d extends ServerResultFunction<RelationLastLiveEntity> {
        public C2424d(ChargeTypeDialog chargeTypeDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$e */
    /* loaded from: classes2.dex */
    public class RunnableC2425e implements Runnable {
        public RunnableC2425e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.f6620i.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$f */
    /* loaded from: classes2.dex */
    public class RunnableC2426f implements Runnable {
        public RunnableC2426f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.f6629r.m13527r(ChargeTypeDialog.this.f6616e.getMeasuredWidth());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$g */
    /* loaded from: classes2.dex */
    public class RunnableC2427g implements Runnable {
        public RunnableC2427g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.f6630s.m13527r(ChargeTypeDialog.this.f6617f.getMeasuredWidth());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$h */
    /* loaded from: classes2.dex */
    public class RunnableC2428h implements Runnable {
        public RunnableC2428h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.f6631t.m13527r(ChargeTypeDialog.this.f6618g.getMeasuredWidth());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2429i implements View.OnClickListener {
        public View$OnClickListenerC2429i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.f6629r.m13558d(view);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2430j implements View.OnClickListener {
        public View$OnClickListenerC2430j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.f6630s.m13558d(view);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2431k implements View.OnClickListener {
        public View$OnClickListenerC2431k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.f6631t.m13558d(view);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$l */
    /* loaded from: classes2.dex */
    public class C2432l implements SpinnerDialog.AbstractC2716b {
        public C2432l() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.SpinnerDialog.AbstractC2716b
        /* renamed from: a */
        public void mo14984a(String str, int i) {
            ChargeTypeDialog.this.f6616e.setText(str);
            ChargeTypeDialog.this.f6624m = i == 0 ? "0" : "1";
            ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            chargeTypeDialog.m15877c(z);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$m */
    /* loaded from: classes2.dex */
    public class C2433m implements SpinnerDialog.AbstractC2716b {
        public C2433m() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.SpinnerDialog.AbstractC2716b
        /* renamed from: a */
        public void mo14984a(String str, int i) {
            ChargeTypeDialog.this.f6617f.setText(str);
            ChargeTypeDialog.this.f6626o = i == 1 ? "1" : "0";
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ChargeTypeDialog$n */
    /* loaded from: classes2.dex */
    public class C2434n implements SpinnerDialog.AbstractC2716b {
        public C2434n() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.SpinnerDialog.AbstractC2716b
        /* renamed from: a */
        public void mo14984a(String str, int i) {
            ChargeTypeDialog.this.f6618g.setText(str);
            if (i == 1) {
                ChargeTypeDialog.this.f6627p = "1";
                ChargeTypeDialog.this.m15858t();
                return;
            }
            ChargeTypeDialog.this.f6627p = "0";
            ChargeTypeDialog.this.f6620i.setVisibility(4);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6628q = (StartLiveVerifyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pay_charge_type;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.72d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6616e.post(new RunnableC2426f());
        this.f6617f.post(new RunnableC2427g());
        this.f6618g.post(new RunnableC2428h());
        this.f6616e.setOnClickListener(new View$OnClickListenerC2429i());
        this.f6617f.setOnClickListener(new View$OnClickListenerC2430j());
        this.f6618g.setOnClickListener(new View$OnClickListenerC2431k());
        this.f6629r.setOnSpinnerItemClickListener(new C2432l());
        this.f6630s.setOnSpinnerItemClickListener(new C2433m());
        this.f6631t.setOnSpinnerItemClickListener(new C2434n());
        this.f6621j.setOnClickListener(new View$OnClickListenerC2421a());
        this.f6622k.setOnClickListener(new View$OnClickListenerC2422b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f6613b = (LinearLayout) view.findViewById(R$id.ll_tickets_price_bg);
        this.f6614c = (LinearLayout) view.findViewById(R$id.ll_use_props_bg);
        this.f6615d = (LinearLayout) view.findViewById(R$id.ll_last_live_bg);
        this.f6616e = (TextView) view.findViewById(R$id.tv_charge_type);
        this.f6617f = (TextView) view.findViewById(R$id.tv_use_props);
        this.f6618g = (TextView) view.findViewById(R$id.tv_relation_live);
        this.f6620i = (TextView) view.findViewById(R$id.tv_query_tips);
        this.f6621j = (TextView) view.findViewById(R$id.tv_cancel);
        this.f6622k = (TextView) view.findViewById(R$id.tv_submit);
        this.f6619h = (TextView) view.findViewById(R$id.tv_price_times);
        this.f6623l = (EditText) view.findViewById(R$id.et_tickets_price);
        StartLiveVerifyEntity startLiveVerifyEntity = this.f6628q;
        if (startLiveVerifyEntity != null && !TextUtils.isEmpty(startLiveVerifyEntity.getTicketPriceIntervalTips())) {
            this.f6623l.setHint(this.mContext.getString(R$string.fq_pay_tickets_price_interval_tips, this.f6628q.getTicketPriceIntervalTips()));
        }
        TextView textView = this.f6619h;
        Context context = this.mContext;
        textView.setText(context.getString(R$string.fq_pay_ticket_price, context.getString(R$string.fq_sl_money_str)));
        m15862q();
    }

    /* renamed from: t */
    public final void m15858t() {
        ApiRetrofit.getInstance().getApiService().getRecentlyTicketRoomService(new RequestParams().getStartPayLiveVerifyParams()).m484c(new C2424d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2423c(this.mContext));
    }

    /* renamed from: v */
    public final void m15857v() {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_relation_type_menu);
        this.f6627p = "0";
        this.f6631t.m14985s(0);
        this.f6618g.setText(stringArray[0]);
        this.f6620i.setText(R$string.fq_pay_relation_live_times_empty);
        this.f6620i.postDelayed(new RunnableC2425e(), 1000L);
    }

    /* renamed from: q */
    public final void m15862q() {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_charge_type_menu);
        String[] stringArray2 = this.mContext.getResources().getStringArray(R$array.fq_allow_type_menu);
        String[] stringArray3 = this.mContext.getResources().getStringArray(R$array.fq_relation_type_menu);
        this.f6629r = new SpinnerDialog(this, Arrays.asList(stringArray));
        this.f6629r.m13560d(0);
        this.f6630s = new SpinnerDialog(this, Arrays.asList(stringArray2));
        this.f6630s.m13560d(0);
        this.f6631t = new SpinnerDialog(this, Arrays.asList(stringArray3));
        this.f6631t.m13560d(0);
        this.f6616e.setText(stringArray[0]);
        this.f6617f.setText(stringArray2[0]);
        this.f6618g.setText(stringArray3[0]);
    }

    /* renamed from: r */
    public final void m15860r() {
        this.f6624m = "0";
        this.f6616e.setText(this.f6629r.m14986r());
        this.f6629r.m14985s(0);
        this.f6626o = "0";
        this.f6617f.setText(this.f6630s.m14986r());
        this.f6630s.m14985s(0);
        this.f6627p = "0";
        this.f6618g.setText(this.f6631t.m14986r());
        this.f6631t.m14985s(0);
        this.f6620i.setText("");
        this.f6620i.setVisibility(4);
        this.f6625n = "";
        this.f6623l.setText("");
        m15877c(false);
        this.f6632u = null;
    }

    /* renamed from: c */
    public final void m15877c(boolean z) {
        int i = 0;
        this.f6613b.setVisibility(z ? 0 : 4);
        this.f6614c.setVisibility(z ? 0 : 4);
        this.f6615d.setVisibility(z ? 0 : 4);
        TextView textView = this.f6620i;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }
}
