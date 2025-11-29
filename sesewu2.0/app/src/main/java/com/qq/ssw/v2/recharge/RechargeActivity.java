package com.qq.ssw.v2.recharge;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.qq.ssw.v2.analytics.AnalyticsHandler;
import com.qq.ssw.v2.api.model.AccountV2Response;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.api.model.MakeOrderResponse;
import com.qq.ssw.v2.api.model.OrderStatus;
import com.qq.ssw.v2.api.model.PayConfigKt;
import com.qq.ssw.v2.api.model.VipType;
import com.qq.ssw.v2.model.account.Account;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import tencent.p048as.CompletableFromCallable;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p128dd.RefreshVIPEvent;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p362ks.Schedulers;
import tencent.p578rr.SingleSource;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p614t1.AwesomeEditTextTwoBtnDialog;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.AwesomeProgressDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p640tr.CompositeDisposable;
import tencent.p640tr.Disposable;
import tencent.p645u1.Closure;
import tencent.p676v1.C5708a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.Ref;
import tencent.p731wp.C6286h;
import tencent.p731wp.C6294q;
import tencent.p731wp.C6295r;
import tencent.p731wp.C6296s;
import tencent.p731wp.C6297t;
import tencent.p731wp.C6300x;
import tencent.p731wp.ChoosePayChannelFragment;
import tencent.p731wp.RechargeLoginFailedException;
import tencent.p731wp.VipTypeListAdapter;
import tencent.p735wt.C6308c;
import tencent.p762xp.AccountRepo;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RechargeActivity.kt */
/* renamed from: com.qq.ssw.v2.recharge.RechargeActivity */
/* loaded from: classes.dex */
public final class RechargeActivity extends SingleFragmentActivity<C6300x> implements VipTypeListAdapter.AbstractC6301a, ChoosePayChannelFragment.AbstractC6293a {

    /* renamed from: C */
    public static final /* synthetic */ int f3101C = 0;

    /* renamed from: B */
    public VipType f3103B;

    /* renamed from: o */
    public String f3104o;

    /* renamed from: p */
    public AwesomeProgressDialog f3105p;

    /* renamed from: q */
    public AwesomeProgressDialog f3106q;

    /* renamed from: r */
    public AwesomeOneBtnDialog f3107r;

    /* renamed from: s */
    public AwesomeOneBtnDialog f3108s;

    /* renamed from: t */
    public AwesomeTwoBtnDialog f3109t;

    /* renamed from: u */
    public AwesomeOneBtnDialog f3110u;

    /* renamed from: z */
    public int f3115z;

    /* renamed from: v */
    public CompositeDisposable f3111v = new CompositeDisposable();

    /* renamed from: w */
    public String f3112w = "";

    /* renamed from: x */
    public String f3113x = "";

    /* renamed from: y */
    public final HandlerC0534b f3114y = new HandlerC0534b(this);

    /* renamed from: A */
    public String f3102A = "";

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.qq.ssw.v2.recharge.RechargeActivity$a */
    /* loaded from: classes.dex */
    public static final class C0533a {
        /* renamed from: a */
        public static final Intent m11362a(Context context) {
            C5964j.m2153e(context, UContent.f3484Q);
            AnalyticsHandler analyticsHandler = AnalyticsHandler.INSTANCE;
            String name = C0533a.class.getName();
            C5964j.m2154d(name, "this.javaClass.name");
            analyticsHandler.logPayFromEvent(name);
            return new Intent(context, RechargeActivity.class);
        }
    }

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.qq.ssw.v2.recharge.RechargeActivity$b */
    /* loaded from: classes.dex */
    public static final class HandlerC0534b extends Handler {

        /* renamed from: a */
        public final WeakReference<RechargeActivity> f3116a;

        public HandlerC0534b(RechargeActivity rechargeActivity) {
            C5964j.m2153e(rechargeActivity, "activity");
            this.f3116a = new WeakReference<>(rechargeActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C5964j.m2153e(message, "msg");
            RechargeActivity rechargeActivity = this.f3116a.get();
            if (rechargeActivity != null && message.what == 1000) {
                RechargeActivity.m11371C(rechargeActivity);
            }
        }
    }

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.qq.ssw.v2.recharge.RechargeActivity$c */
    /* loaded from: classes.dex */
    public static final class C0535c implements Closure {
        public C0535c() {
        }

        @Override // tencent.p645u1.Closure
        /* renamed from: a */
        public void mo1747a() {
            AwesomeOneBtnDialog hVar = RechargeActivity.this.f3108s;
            if (hVar != null) {
                hVar.m3423c();
            } else {
                C5964j.m2147k("makeOrderFailedDialog");
                throw null;
            }
        }
    }

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.qq.ssw.v2.recharge.RechargeActivity$d */
    /* loaded from: classes.dex */
    public static final class C0536d implements Closure {
        public C0536d() {
        }

        @Override // tencent.p645u1.Closure
        /* renamed from: a */
        public void mo1747a() {
            AwesomeOneBtnDialog hVar = RechargeActivity.this.f3110u;
            if (hVar != null) {
                hVar.m3423c();
                RechargeActivity.this.finish();
                return;
            }
            C5964j.m2147k("payResultCheckFailedDialog");
            throw null;
        }
    }

    public RechargeActivity() {
        new LinkedHashMap();
        String simpleName = RechargeActivity.class.getSimpleName();
        C5964j.m2154d(simpleName, "RechargeActivity::class.java.simpleName");
        this.f3104o = simpleName;
    }

    /* renamed from: C */
    public static final void m11371C(final RechargeActivity rechargeActivity) {
        CompositeDisposable aVar = rechargeActivity.f3111v;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
        String str = rechargeActivity.f3113x;
        C5964j.m2153e(str, "orderNum");
        JSONObject d = cVar.m9698d();
        d.put("chargeNo", str);
        aVar.mo1729c(aVar2.m9673a(dVar.m9689g(cVar.m9697e(d))).m3709f(new AbstractC5960c() { // from class: tencent.wp.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RechargeActivity rechargeActivity2 = RechargeActivity.this;
                AppApiResponse appApiResponse = (AppApiResponse) obj;
                int i = RechargeActivity.f3101C;
                C5964j.m2153e(rechargeActivity2, "this$0");
                if (appApiResponse.getCode() != 200) {
                    rechargeActivity2.m11364J();
                } else if (((OrderStatus) appApiResponse.getData()).getState() == 1) {
                    if (rechargeActivity2.f3115z == 15) {
                        rechargeActivity2.m11364J();
                        return;
                    }
                    rechargeActivity2.f3114y.sendEmptyMessageDelayed(IjkMediaCodecInfo.RANK_MAX, 2000L);
                    rechargeActivity2.f3115z++;
                } else if (((OrderStatus) appApiResponse.getData()).getState() == 8) {
                    rechargeActivity2.m11363K();
                } else {
                    rechargeActivity2.m11364J();
                }
            }
        }, new AbstractC5960c() { // from class: tencent.wp.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RechargeActivity rechargeActivity2 = RechargeActivity.this;
                Throwable th = (Throwable) obj;
                int i = RechargeActivity.f3101C;
                C5964j.m2153e(rechargeActivity2, "this$0");
                rechargeActivity2.m11364J();
            }
        }));
    }

    /* renamed from: E */
    public static final void m11369E(RechargeActivity rechargeActivity) {
        AwesomeOneBtnDialog hVar = rechargeActivity.f3108s;
        if (hVar != null) {
            hVar.m3419g();
            AwesomeProgressDialog iVar = rechargeActivity.f3105p;
            if (iVar != null) {
                iVar.m3423c();
            } else {
                C5964j.m2147k("makeOrderLoadingDialog");
                throw null;
            }
        } else {
            C5964j.m2147k("makeOrderFailedDialog");
            throw null;
        }
    }

    /* renamed from: I */
    public static final Intent m11365I(Context context) {
        C5964j.m2153e(context, UContent.f3484Q);
        AnalyticsHandler analyticsHandler = AnalyticsHandler.INSTANCE;
        String name = C0533a.class.getName();
        C5964j.m2154d(name, "this.javaClass.name");
        analyticsHandler.logPayFromEvent(name);
        return new Intent(context, RechargeActivity.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        if (stringExtra != null) {
            this.f3102A = stringExtra;
        }
        Log.d(this.f3104o, this.f3102A);
    }

    /* renamed from: F */
    public final boolean m11368F(String str, String str2, String str3) {
        Log.d(this.f3104o, C5964j.m2149i("do auto login with ", str3));
        Objects.requireNonNull(AppApiService.f6004a);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        AppApiResponse<AccountV2Response> b = dVar.m9695a(AppApiRequestBuilder.f6002a.m9700b(str, str2, true)).m3713b();
        if (b.getCode() == 200) {
            AccountRepo.m1210d().m1211c(new Account(str, str2, str));
            AccountRepo.m1210d().m1199o(b.getData());
            return true;
        }
        throw new RechargeLoginFailedException();
    }

    /* renamed from: G */
    public final void m11367G(BillingWayConfig billingWayConfig, String str) {
        if (!AccountRepo.m1206h()) {
            Account j = AccountRepo.m1210d().m1204j();
            boolean z = false;
            if (j != null) {
                String str2 = j.userName;
                String str3 = j.password;
                if (!str2.equals("") && !str3.equals("")) {
                    z = true;
                }
            }
            if (!z) {
                Log.d(this.f3104o, "pay with register account");
                final Ref mVar = new Ref();
                new CompletableFromCallable(new Callable() { // from class: tencent.wp.d
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0079 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x002f A[SYNTHETIC] */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instructions count: 253
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: tencent.p731wp.CallableC6282d.call():java.lang.Object");
                    }
                }).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new C6294q(mVar, this, billingWayConfig, str));
                return;
            }
            Log.d(this.f3104o, "pay with old account");
            final Ref mVar2 = new Ref();
            new CompletableFromCallable(new Callable() { // from class: tencent.wp.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Ref mVar3 = Ref.this;
                    RechargeActivity rechargeActivity = this;
                    int i = RechargeActivity.f3101C;
                    C5964j.m2153e(mVar3, "$loginWithOldAccountDisposeable");
                    C5964j.m2153e(rechargeActivity, "this$0");
                    Account j2 = AccountRepo.m1210d().m1204j();
                    Disposable bVar = (Disposable) mVar3.element;
                    if (bVar == null) {
                        return null;
                    }
                    if (bVar.mo20i()) {
                        return bVar;
                    }
                    String str4 = j2.userName;
                    C5964j.m2154d(str4, "savedAccount.userName");
                    String str5 = j2.password;
                    C5964j.m2154d(str5, "savedAccount.password");
                    String str6 = j2.accountName;
                    C5964j.m2154d(str6, "savedAccount.accountName");
                    rechargeActivity.m11368F(str4, str5, str6);
                    return bVar;
                }
            }).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new tencent.p731wp.RechargeActivity(mVar2, this, billingWayConfig, str));
            return;
        }
        CompositeDisposable aVar = this.f3111v;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
        VipType vipType = this.f3103B;
        C5964j.m2155c(vipType);
        C5964j.m2153e(vipType, "currentSelectedVipType");
        C5964j.m2153e(billingWayConfig, "billingWayConfig");
        JSONObject d = cVar.m9698d();
        d.put("payId", vipType.getPayId());
        d.put("payWay", billingWayConfig.getPayPlatformType());
        if (billingWayConfig.getPayPlatformType() == PayConfigKt.getPAY_WAY_CODE()) {
            d.put("buyCode", str);
        } else {
            d.put("thirdPayId", billingWayConfig.getThirdPayId());
        }
        SingleSource c = dVar.m9694b(cVar.m9697e(d)).m3712c(C6286h.f23900a);
        C5964j.m2154d(c, "AppApiService.api!!.make…    it.data\n            }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.wp.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RechargeActivity rechargeActivity = RechargeActivity.this;
                MakeOrderResponse makeOrderResponse = (MakeOrderResponse) obj;
                int i = RechargeActivity.f3101C;
                C5964j.m2153e(rechargeActivity, "this$0");
                if (makeOrderResponse.getPayWay() == PayConfigKt.getPAY_WAY_CODE()) {
                    rechargeActivity.m11363K();
                    rechargeActivity.m11366H();
                    return;
                }
                rechargeActivity.f3113x = makeOrderResponse.getChargeNo();
                rechargeActivity.f3112w = makeOrderResponse.getPayUrl();
                rechargeActivity.f3115z = 0;
                String i2 = C5964j.m2149i("感谢您的支持,\n请在订单有效期内付款.\n充值一般在 1-3 分钟内生效,\n如充值不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", rechargeActivity.f3113x);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(i2);
                int h = C0969e.m9844h(i2, rechargeActivity.f3113x, 0, false, 6);
                outline.m3620j0(rechargeActivity.f3113x, h, spannableStringBuilder, new ForegroundColorSpan((int) TBinaryProtocol.f4197a), h, 33);
                AwesomeTwoBtnDialog jVar = rechargeActivity.f3109t;
                if (jVar != null) {
                    jVar.m3415i("已完成支付");
                    jVar.m3416h("取消");
                    jVar.m3422d(false);
                    C6298u uVar = new C6298u(rechargeActivity);
                    TextView textView = jVar.f20449f;
                    C5964j.m2155c(textView);
                    textView.setOnClickListener(new View$OnClickListenerC5389d(uVar, jVar));
                    C6299v vVar = new C6299v(rechargeActivity);
                    TextView textView2 = jVar.f20450g;
                    C5964j.m2155c(textView2);
                    textView2.setOnClickListener(new View$OnClickListenerC5390e(vVar, jVar));
                    jVar.m3420f("请截屏保存订单号");
                    jVar.m3421e(spannableStringBuilder);
                    AwesomeTwoBtnDialog jVar2 = rechargeActivity.f3109t;
                    if (jVar2 != null) {
                        jVar2.m3419g();
                        rechargeActivity.m11366H();
                        C5708a.m2935B0(rechargeActivity, rechargeActivity.f3112w);
                        return;
                    }
                    C5964j.m2147k("waitingPayResultDialog");
                    throw null;
                }
                C5964j.m2147k("waitingPayResultDialog");
                throw null;
            }
        }, new AbstractC5960c() { // from class: tencent.wp.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RechargeActivity rechargeActivity = RechargeActivity.this;
                int i = RechargeActivity.f3101C;
                C5964j.m2153e(rechargeActivity, "this$0");
                AnimatorSetCompat.m2317s0(((Throwable) obj).getMessage());
                rechargeActivity.m11366H();
            }
        }));
    }

    /* renamed from: H */
    public final void m11366H() {
        AwesomeProgressDialog iVar = this.f3105p;
        if (iVar != null) {
            iVar.m3423c();
        } else {
            C5964j.m2147k("makeOrderLoadingDialog");
            throw null;
        }
    }

    /* renamed from: J */
    public final void m11364J() {
        String i = C5964j.m2149i("感谢您的支持,\n未查询到您的付款信息.\n充值一般在 1-3 分钟内生效,\n如充值扔不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", this.f3113x);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(i);
        int h = C0969e.m9844h(i, this.f3113x, 0, false, 6);
        outline.m3620j0(this.f3113x, h, spannableStringBuilder, new ForegroundColorSpan((int) TBinaryProtocol.f4197a), h, 33);
        AwesomeOneBtnDialog hVar = this.f3110u;
        if (hVar != null) {
            hVar.m3422d(false);
            AwesomeOneBtnDialog hVar2 = hVar;
            hVar2.m3420f("订单支付状态查询失败");
            AwesomeOneBtnDialog hVar3 = hVar2;
            hVar3.m3418h("好的");
            hVar3.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C0536d(), hVar3));
            hVar3.m3421e(spannableStringBuilder);
            AwesomeOneBtnDialog hVar4 = this.f3110u;
            if (hVar4 != null) {
                hVar4.m3419g();
                AwesomeTwoBtnDialog jVar = this.f3109t;
                if (jVar != null) {
                    jVar.m3423c();
                    AwesomeProgressDialog iVar = this.f3106q;
                    if (iVar != null) {
                        iVar.m3423c();
                    } else {
                        C5964j.m2147k("checkOrderPayStatusDialog");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("waitingPayResultDialog");
                    throw null;
                }
            } else {
                C5964j.m2147k("payResultCheckFailedDialog");
                throw null;
            }
        } else {
            C5964j.m2147k("payResultCheckFailedDialog");
            throw null;
        }
    }

    /* renamed from: K */
    public final void m11363K() {
        AwesomeOneBtnDialog hVar = this.f3107r;
        if (hVar != null) {
            hVar.m3421e("感谢您的支持");
            AwesomeOneBtnDialog hVar2 = this.f3107r;
            if (hVar2 != null) {
                hVar2.m3422d(false);
                hVar2.m3420f("订单支付完成");
                hVar2.m3418h("好的");
                hVar2.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C6297t(this), hVar2));
                AwesomeOneBtnDialog hVar3 = this.f3107r;
                if (hVar3 != null) {
                    hVar3.m3419g();
                    AwesomeTwoBtnDialog jVar = this.f3109t;
                    if (jVar != null) {
                        jVar.m3423c();
                    } else {
                        C5964j.m2147k("waitingPayResultDialog");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("paySuccessDialog");
                    throw null;
                }
            } else {
                C5964j.m2147k("paySuccessDialog");
                throw null;
            }
        } else {
            C5964j.m2147k("paySuccessDialog");
            throw null;
        }
    }

    @Override // tencent.p731wp.VipTypeListAdapter.AbstractC6301a
    /* renamed from: b */
    public void mo1742b(VipType vipType) {
        this.f3103B = vipType;
    }

    @Override // tencent.p731wp.ChoosePayChannelFragment.AbstractC6293a
    /* renamed from: j */
    public void mo1749j(BillingWayConfig billingWayConfig) {
        C5964j.m2153e(billingWayConfig, "billingWayConfig");
        if (billingWayConfig.getPayPlatformType() != PayConfigKt.getPAY_WAY_CODE()) {
            AwesomeProgressDialog iVar = this.f3105p;
            if (iVar != null) {
                iVar.m3419g();
                m11367G(billingWayConfig, "");
                return;
            }
            C5964j.m2147k("makeOrderLoadingDialog");
            throw null;
        }
        final AwesomeEditTextTwoBtnDialog gVar = new AwesomeEditTextTwoBtnDialog(this);
        C5964j.m2153e("确认", "text");
        TextView textView = gVar.f20445g;
        if (textView != null) {
            C5964j.m2155c(textView);
            textView.setText("确认");
            TextView textView2 = gVar.f20445g;
            C5964j.m2155c(textView2);
            textView2.setVisibility(0);
        }
        final C6295r rVar = new C6295r(this);
        C5964j.m2153e(rVar, "onEditTextDialogClickOk");
        TextView textView3 = gVar.f20445g;
        C5964j.m2155c(textView3);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: tencent.t1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeEditTextTwoBtnDialog.AbstractC5391a aVar = AwesomeEditTextTwoBtnDialog.AbstractC5391a.this;
                AwesomeEditTextTwoBtnDialog gVar2 = gVar;
                C5964j.m2153e(aVar, "$onEditTextDialogClickOk");
                C5964j.m2153e(gVar2, "this$0");
                aVar.mo1748a(gVar2.f20444f.getText().toString());
                gVar2.m3423c();
            }
        });
        C5964j.m2153e("取消", "text");
        TextView textView4 = gVar.f20446h;
        if (textView4 != null) {
            C5964j.m2155c(textView4);
            textView4.setText("取消");
            TextView textView5 = gVar.f20446h;
            C5964j.m2155c(textView5);
            textView5.setVisibility(0);
        }
        final C6296s sVar = new C6296s();
        TextView textView6 = gVar.f20446h;
        C5964j.m2155c(textView6);
        textView6.setOnClickListener(new View.OnClickListener() { // from class: tencent.t1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Closure aVar = Closure.this;
                AwesomeEditTextTwoBtnDialog gVar2 = gVar;
                C5964j.m2153e(gVar2, "this$0");
                if (aVar != null) {
                    aVar.mo1747a();
                }
                gVar2.m3423c();
            }
        });
        gVar.m3420f("兑换码兑换");
        gVar.m3419g();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AnalyticsHandler.INSTANCE.logScreen("charge_view");
        AwesomeProgressDialog iVar = new AwesomeProgressDialog(this);
        this.f3105p = iVar;
        if (iVar != null) {
            iVar.m3420f("订单创建中请稍后");
            AwesomeProgressDialog iVar2 = iVar;
            iVar2.m3421e("感谢您的支持");
            iVar2.m3422d(false);
            this.f3106q = new AwesomeProgressDialog(this);
            this.f3107r = new AwesomeOneBtnDialog(this);
            AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(this);
            this.f3108s = hVar;
            if (hVar != null) {
                hVar.m3420f("订单创建失败");
                AwesomeOneBtnDialog hVar2 = hVar;
                hVar2.m3421e("订单创建失败,请重试");
                AwesomeOneBtnDialog hVar3 = hVar2;
                hVar3.m3422d(false);
                AwesomeOneBtnDialog hVar4 = hVar3;
                hVar4.m3418h("好的");
                hVar4.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C0535c(), hVar4));
                this.f3109t = new AwesomeTwoBtnDialog(this);
                this.f3110u = new AwesomeOneBtnDialog(this);
                return;
            }
            C5964j.m2147k("makeOrderFailedDialog");
            throw null;
        }
        C5964j.m2147k("makeOrderLoadingDialog");
        throw null;
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        Account j = AccountRepo.m1210d().m1204j();
        if (j != null && !C5964j.m2157a(j.userName, "") && !C5964j.m2157a(j.password, "")) {
            C6308c.m1725b().m1721f(new RefreshVIPEvent());
        }
        this.f3111v.mo21f();
        super.onDestroy();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C6300x mo8580z() {
        String str = this.f3102A;
        C5964j.m2153e(str, "payInfo");
        C6300x xVar = new C6300x();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        xVar.m936R0(bundle);
        return xVar;
    }
}
