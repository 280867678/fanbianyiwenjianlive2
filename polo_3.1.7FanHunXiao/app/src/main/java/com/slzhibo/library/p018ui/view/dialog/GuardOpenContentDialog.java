package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.view.custom.GuardChangeTitleView;
import com.slzhibo.library.p018ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.QuickPopupBuilder;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p331b.View$OnClickListenerC5728w3;
import p067e.p304t.p305a.p316h.p328f.p331b.View$OnClickListenerC5733x3;
import p067e.p304t.p305a.p316h.p328f.p331b.View$OnClickListenerC5738y3;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.QuickPopupConfig;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.BiFunction;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog */
/* loaded from: classes2.dex */
public class GuardOpenContentDialog extends BaseBottomDialogFragment {

    /* renamed from: A */
    public String f6795A;

    /* renamed from: B */
    public boolean f6796B;

    /* renamed from: C */
    public GuardItemEntity f6797C;

    /* renamed from: D */
    public AbstractC2480h f6798D;

    /* renamed from: E */
    public QuickPopupBuilder f6799E;

    /* renamed from: F */
    public String f6800F;

    /* renamed from: f */
    public ImageView f6801f;

    /* renamed from: g */
    public GuardChangeTitleView f6802g;

    /* renamed from: h */
    public GuardChangeTitleView f6803h;

    /* renamed from: i */
    public GuardChangeTitleView f6804i;

    /* renamed from: j */
    public StateView f6805j;

    /* renamed from: k */
    public TextView f6806k;

    /* renamed from: l */
    public TextView f6807l;

    /* renamed from: m */
    public TextView f6808m;

    /* renamed from: n */
    public TextView f6809n;

    /* renamed from: o */
    public TextView f6810o;

    /* renamed from: p */
    public TextView f6811p;

    /* renamed from: q */
    public TextView f6812q;

    /* renamed from: r */
    public FrameLayout f6813r;

    /* renamed from: s */
    public ImageView f6814s;

    /* renamed from: t */
    public QuickPopupBuilder f6815t;

    /* renamed from: u */
    public QuickPopupBuilder f6816u;

    /* renamed from: v */
    public QuickPopupBuilder f6817v;

    /* renamed from: w */
    public QuickPopupBuilder f6818w;

    /* renamed from: y */
    public GuardItemEntity f6820y;

    /* renamed from: x */
    public String f6819x = "";

    /* renamed from: z */
    public String f6821z = "0";

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$a */
    /* loaded from: classes2.dex */
    public class C2473a extends SimpleRxObserver<MyAccountEntity> {
        public C2473a(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            String str = "0";
            String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
            GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
            if (myAccountEntity != null) {
                str = myAccountEntity.getAccountBalance();
            }
            guardOpenContentDialog.f6821z = str;
            GuardOpenContentDialog.this.f6806k.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R$string.fq_my_money_str, AppUtils.formatDisplayPrice(accountBalance, true))));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            GuardOpenContentDialog.this.f6806k.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R$string.fq_my_money_str, GuardOpenContentDialog.this.getString(R$string.fq_userover_loading_fail))));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$b */
    /* loaded from: classes2.dex */
    public class C2474b extends ServerResultFunction<MyAccountEntity> {
        public C2474b(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$c */
    /* loaded from: classes2.dex */
    public class C2475c extends ServerResultFunction<List<GuardItemEntity>> {
        public C2475c(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$d */
    /* loaded from: classes2.dex */
    public class C2476d extends ServerResultFunction<GuardItemEntity> {
        public C2476d(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$e */
    /* loaded from: classes2.dex */
    public class C2477e implements ResultCallBack<List<GuardItemEntity>> {
        public C2477e() {
        }

        /* renamed from: a */
        public void onSuccess(List<GuardItemEntity> list) {
            if (list != null) {
                GuardOpenContentDialog.this.m15647b(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$f */
    /* loaded from: classes2.dex */
    public class C2478f implements ResultCallBack<GuardItemEntity> {
        public C2478f() {
        }

        /* renamed from: a */
        public void onSuccess(GuardItemEntity guardItemEntity) {
            if (GuardOpenContentDialog.this.f6798D != null) {
                GuardOpenContentDialog.this.dismiss();
                if (guardItemEntity == null || TextUtils.isEmpty(guardItemEntity.getAccountBalance())) {
                    GuardOpenContentDialog.this.f6798D.mo15625j();
                } else {
                    GuardOpenContentDialog.this.f6798D.mo15626b(guardItemEntity);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (GuardOpenContentDialog.this.f6798D != null) {
                GuardOpenContentDialog.this.dismiss();
                GuardOpenContentDialog.this.showToast(str);
                GuardOpenContentDialog.this.f6798D.mo15625j();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$g */
    /* loaded from: classes2.dex */
    public class C2479g extends ServerResultFunction<GuardItemEntity> {
        public C2479g(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog$h */
    /* loaded from: classes2.dex */
    public interface AbstractC2480h {
        /* renamed from: b */
        void mo15626b(GuardItemEntity guardItemEntity);

        /* renamed from: j */
        void mo15625j();
    }

    private void setOpenGuardCallbackListener(AbstractC2480h hVar) {
        this.f6798D = hVar;
    }

    /* renamed from: g */
    public /* synthetic */ boolean m15635g(View view) {
        QuickPopupBuilder quickPopupBuilder = this.f6799E;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.m13519a(TextUtils.equals("3", this.f6800F) ? R$layout.fq_dialog_pop_guard_year_chat_bg : R$layout.fq_dialog_pop_guard_week_chat_bg);
        this.f6799E.m13517a(this.f6808m);
        return false;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return -2.0d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_open_guard;
    }

    /* renamed from: h */
    public /* synthetic */ boolean m15634h(View view) {
        QuickPopupBuilder quickPopupBuilder = this.f6818w;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.m13517a(this.f6809n);
        return false;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6802g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.m15660a(view2);
            }
        });
        this.f6803h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.m15651b(view2);
            }
        });
        this.f6804i.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.m15646c(view2);
            }
        });
        this.f6807l.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.o0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.m15642d(view2);
            }
        });
        this.f6811p.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.s0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.m15639e(view2);
            }
        });
        this.f6808m.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.u0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.m15637f(view2);
            }
        });
        this.f6812q.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.x0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.m15635g(view2);
            }
        });
        this.f6809n.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.w0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.m15634h(view2);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6810o, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.m0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GuardOpenContentDialog.this.m15649b(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(view.findViewById(R$id.tv_guard_rule), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.r0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GuardOpenContentDialog.this.m15643c(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6806k, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.n0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GuardOpenContentDialog.this.m15653a(obj);
            }
        });
        this.f6805j.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.f.b.v0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                GuardOpenContentDialog.this.m15631v();
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6820y = (GuardItemEntity) getArguments().getParcelable("serItem");
        GuardItemEntity guardItemEntity = this.f6820y;
        if (guardItemEntity != null) {
            this.f6819x = guardItemEntity.anchorId;
            this.f6795A = guardItemEntity.liveCount;
        }
        this.f6801f = (ImageView) view.findViewById(R$id.iv_cover);
        this.f6802g = (GuardChangeTitleView) view.findViewById(R$id.tv_week);
        this.f6803h = (GuardChangeTitleView) view.findViewById(R$id.tv_month);
        this.f6804i = (GuardChangeTitleView) view.findViewById(R$id.tv_year);
        this.f6806k = (TextView) view.findViewById(R$id.tv_money);
        this.f6807l = (TextView) view.findViewById(R$id.tv_identity);
        this.f6811p = (TextView) view.findViewById(R$id.tv_join);
        this.f6808m = (TextView) view.findViewById(R$id.tv_privilege);
        this.f6809n = (TextView) view.findViewById(R$id.tv_gift);
        this.f6812q = (TextView) view.findViewById(R$id.tv_guard_chat_bg);
        this.f6810o = (TextView) view.findViewById(R$id.tv_open);
        this.f6814s = (ImageView) view.findViewById(R$id.iv_guard_type);
        this.f6813r = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
        this.f6805j = StateView.m14295a((ViewGroup) view.findViewById(R$id.fl_content_view));
        m15661a(R$drawable.fq_ic_guard_top_bg_1);
        m15632t();
        m15633r();
        m15631v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f6798D != null) {
            this.f6798D = null;
        }
    }

    /* renamed from: r */
    public final void m15633r() {
        this.f6806k.setText(getString(R$string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m484c(new C2474b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2473a(this.mContext));
    }

    /* renamed from: t */
    public final void m15632t() {
        QuickPopupBuilder a = QuickPopupBuilder.m13518a(this).m13519a(R$layout.fq_dialog_pop_guard_identity);
        QuickPopupConfig kVar = new QuickPopupConfig();
        kVar.m1764b(48);
        this.f6815t = a.m13516a(kVar);
        QuickPopupBuilder a2 = QuickPopupBuilder.m13518a(this).m13519a(R$layout.fq_dialog_pop_guard_join);
        QuickPopupConfig kVar2 = new QuickPopupConfig();
        kVar2.m1764b(49);
        this.f6816u = a2.m13516a(kVar2);
        QuickPopupBuilder a3 = QuickPopupBuilder.m13518a(this);
        QuickPopupConfig kVar3 = new QuickPopupConfig();
        kVar3.m1764b(51);
        this.f6799E = a3.m13516a(kVar3);
        QuickPopupBuilder a4 = QuickPopupBuilder.m13518a(this).m13519a(R$layout.fq_dialog_pop_guard_privilege);
        QuickPopupConfig kVar4 = new QuickPopupConfig();
        kVar4.m1764b(49);
        this.f6817v = a4.m13516a(kVar4);
        QuickPopupBuilder a5 = QuickPopupBuilder.m13518a(this).m13519a(R$layout.fq_dialog_pop_guard_gift);
        QuickPopupConfig kVar5 = new QuickPopupConfig();
        kVar5.m1764b(48);
        this.f6818w = a5.m13516a(kVar5);
    }

    /* renamed from: w */
    public final void m15631v() {
        Observable.m490b(ApiRetrofit.getInstance().getApiService().getIsOpenWeekGuardService(new RequestParams().getDefaultParams()).m484c(new C2476d(this)).m479d(new HttpResultFunction()), ApiRetrofit.getInstance().getApiService().getGuardListService(new RequestParams().getAppIdParams()).m484c(new C2475c(this)).m479d(new HttpResultFunction()), new BiFunction() { // from class: e.t.a.h.f.b.y0
            @Override // p481f.p482a.p483a0.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return GuardOpenContentDialog.this.m15658a((GuardItemEntity) obj, (List) obj2);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new HttpRxObserver(this.mContext, (ResultCallBack) new C2477e(), this.f6805j, true));
    }

    /* renamed from: b */
    public /* synthetic */ void m15651b(View view) {
        m15648b("2");
    }

    /* renamed from: c */
    public /* synthetic */ void m15646c(View view) {
        m15648b("3");
    }

    /* renamed from: d */
    public /* synthetic */ boolean m15642d(View view) {
        QuickPopupBuilder quickPopupBuilder = this.f6815t;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.m13517a(this.f6807l);
        return false;
    }

    /* renamed from: e */
    public /* synthetic */ boolean m15639e(View view) {
        QuickPopupBuilder quickPopupBuilder = this.f6816u;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.m13517a(this.f6811p);
        return false;
    }

    /* renamed from: f */
    public /* synthetic */ boolean m15637f(View view) {
        QuickPopupBuilder quickPopupBuilder = this.f6817v;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.m13517a(this.f6808m);
        return false;
    }

    /* renamed from: b */
    public /* synthetic */ void m15649b(Object obj) {
        GuardItemEntity guardItemEntity;
        if (this.f6802g.isSelected()) {
            this.f6797C = this.f6802g.getGuardItemEntity();
        } else if (this.f6803h.isSelected()) {
            this.f6797C = this.f6803h.getGuardItemEntity();
        } else if (this.f6804i.isSelected()) {
            this.f6797C = this.f6804i.getGuardItemEntity();
        }
        if (this.f6820y == null || (guardItemEntity = this.f6797C) == null) {
            showToast(getString(R$string.fq_guard_select_type));
        } else if (NumberUtils.string2Double(guardItemEntity.price) > NumberUtils.string2Double(this.f6821z)) {
            RechargeDialog.m15004a(this.mContext.getString(R$string.fq_guard_money_not_enough), new p067e.p304t.p305a.p316h.p328f.p331b.GuardOpenContentDialog(this)).show(getFragmentManager());
        } else {
            GuardItemEntity guardItemEntity2 = this.f6820y;
            GuardItemEntity guardItemEntity3 = this.f6797C;
            guardItemEntity2.price = guardItemEntity3.price;
            guardItemEntity2.name = m15652a(guardItemEntity3.name);
            GuardItemEntity guardItemEntity4 = this.f6797C;
            GuardItemEntity guardItemEntity5 = this.f6820y;
            guardItemEntity4.expGrade = guardItemEntity5.expGrade;
            int string2int = NumberUtils.string2int(guardItemEntity5.userGuardType);
            int string2int2 = NumberUtils.string2int(this.f6797C.type);
            if (string2int == 0) {
                GuardOpenTipsDialog.m15623a(12, this.f6820y, new View$OnClickListenerC5728w3(this)).show(getFragmentManager());
            } else if (string2int == string2int2) {
                GuardOpenTipsDialog.m15623a(13, this.f6820y, new View$OnClickListenerC5733x3(this)).show(getFragmentManager());
            } else if (string2int < string2int2) {
                GuardOpenTipsDialog.m15623a(15, this.f6820y, new View$OnClickListenerC5738y3(this)).show(getFragmentManager());
            } else if (string2int > string2int2) {
                GuardOpenTipsDialog.m15624a(14).show(getFragmentManager());
            }
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m15643c(Object obj) {
        Intent intent = new Intent(this.mContext, WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_GUARD_RULE);
        intent.putExtra("title", getString(R$string.fq_guard_rule));
        this.mContext.startActivity(intent);
    }

    /* renamed from: d */
    public final void m15641d(GuardItemEntity guardItemEntity) {
        ApiRetrofit.getInstance().getApiService().getOpenGuardService(new RequestParams().getOpenGuardParams(guardItemEntity, this.f6795A)).m484c(new C2479g(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new HttpRxObserver(this.mContext, new C2478f(), true));
    }

    /* renamed from: a */
    public static GuardOpenContentDialog m15659a(GuardItemEntity guardItemEntity, AbstractC2480h hVar) {
        Bundle bundle = new Bundle();
        GuardOpenContentDialog guardOpenContentDialog = new GuardOpenContentDialog();
        bundle.putParcelable("serItem", guardItemEntity);
        guardOpenContentDialog.setArguments(bundle);
        guardOpenContentDialog.setOpenGuardCallbackListener(hVar);
        return guardOpenContentDialog;
    }

    /* renamed from: c */
    public final void m15645c(GuardItemEntity guardItemEntity) {
        if (guardItemEntity != null) {
            this.f6810o.setText(NumberUtils.string2int(this.f6820y.userGuardType) == NumberUtils.string2int(guardItemEntity.type) ? R$string.fq_guard_renewal_fee : R$string.fq_guard_open);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15660a(View view) {
        m15648b("1");
    }

    /* renamed from: a */
    public /* synthetic */ void m15653a(Object obj) {
        m15633r();
    }

    /* renamed from: a */
    public final void m15661a(@DrawableRes int i) {
        GlideUtils.loadRoundCornersImage(this.mContext, this.f6801f, i, 10, RoundedCornersTransformation.CornerType.TOP);
    }

    /* renamed from: a */
    public /* synthetic */ List m15658a(GuardItemEntity guardItemEntity, List list) throws Exception {
        this.f6796B = guardItemEntity.isOpenWeekGuardBoolean();
        return list;
    }

    /* renamed from: a */
    public final String m15652a(String str) {
        GuardItemEntity guardItemEntity = this.f6797C;
        if (guardItemEntity == null) {
            return str;
        }
        String str2 = guardItemEntity.type;
        char c = 65535;
        switch (str2.hashCode()) {
            case 49:
                if (str2.equals("1")) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str2.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str2.equals("3")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            return this.mContext.getString(R$string.fq_guard_week_money);
        }
        if (c != 1) {
            return c != 2 ? str : this.mContext.getString(R$string.fq_guard_year_money);
        }
        return this.mContext.getString(R$string.fq_guard_month_money);
    }

    /* renamed from: b */
    public final void m15647b(List<GuardItemEntity> list) {
        for (GuardItemEntity guardItemEntity : list) {
            String str = guardItemEntity.type;
            char c = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c == 1) {
                    this.f6803h.setVisibility(0);
                    this.f6803h.m16522a(guardItemEntity, this.f6819x);
                    m15648b(this.f6820y.userGuardType);
                } else if (c == 2) {
                    this.f6804i.setVisibility(0);
                    this.f6804i.m16522a(guardItemEntity, this.f6819x);
                    if (this.f6802g.getVisibility() == 0 || this.f6803h.getVisibility() == 0) {
                        m15648b(this.f6820y.userGuardType);
                    } else {
                        m15648b("3");
                    }
                }
            } else if (!this.f6796B) {
                this.f6802g.setVisibility(0);
                this.f6802g.m16522a(guardItemEntity, this.f6819x);
                m15648b(this.f6820y.userGuardType);
            }
        }
    }

    /* renamed from: b */
    public final void m15648b(String str) {
        this.f6800F = str;
        m15661a(TextUtils.equals(str, "3") ? R$drawable.fq_ic_guard_top_bg_2 : R$drawable.fq_ic_guard_top_bg_1);
        this.f6813r.setBackgroundResource(TextUtils.equals(str, "3") ? R$drawable.fq_shape_guard_avatar_bg_circle_2 : R$drawable.fq_shape_guard_avatar_bg_circle_1);
        this.f6814s.setImageResource(TextUtils.equals(str, "3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
        this.f6802g.m16521a(TextUtils.equals(str, "0") || TextUtils.equals(str, "1"));
        this.f6803h.m16521a(TextUtils.equals(str, "2"));
        this.f6804i.m16521a(TextUtils.equals(str, "3"));
        this.f6808m.setSelected(TextUtils.equals(str, "3"));
        char c = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            m15645c(this.f6802g.getGuardItemEntity());
        } else if (c == 1) {
            m15645c(this.f6803h.getGuardItemEntity());
        } else if (c == 2) {
            m15645c(this.f6804i.getGuardItemEntity());
        }
    }
}
