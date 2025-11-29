package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.monter.alipay.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.PayWaitingActivity;
import com.niming.weipa.ui.vip.VipBuyRecordActivity;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BusinessChargeActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u001c\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u000eJ\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/BusinessChargeActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "showErrorPay", NotificationCompat.n0, "showPayDialog", "payment", "", "Lcom/niming/weipa/model/VipListsModel$PaymentBean;", FirebaseAnalytics.b.z, "vipRecharge", "amount", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class BusinessChargeActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @Nullable
    private BuyVipModel o0;
    private HashMap p0;

    /* compiled from: BusinessChargeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, BusinessChargeActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    /* loaded from: classes2.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VipBuyRecordActivity.a(((com.niming.framework.base.BaseActivity) BusinessChargeActivity.this).activity, VipBuyRecordActivity.r0);
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            EditText etInputNum = (EditText) BusinessChargeActivity.this.a(R.id.etInputNum);
            Intrinsics.checkExpressionValueIsNotNull(etInputNum, "etInputNum");
            if (TextUtils.isEmpty(etInputNum.getText().toString())) {
                ToastUtils.c("金额须大于50呢", new Object[0]);
                return;
            }
            EditText etInputNum2 = (EditText) BusinessChargeActivity.this.a(R.id.etInputNum);
            Intrinsics.checkExpressionValueIsNotNull(etInputNum2, "etInputNum");
            int parseInt = Integer.parseInt(etInputNum2.getText().toString());
            if (parseInt < 50) {
                ToastUtils.c("金额须大于50呢", new Object[0]);
            } else {
                BusinessChargeActivity.this.b(parseInt);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements NoticeAppDialogFragment.a {
        d() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class e implements VipPayTypeDialogFragment2.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8923b;

        /* compiled from: BusinessChargeActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/profile/activity/BusinessChargeActivity$showPayDialog$1$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ VipPayTypeDialogFragment2 f8925b;

            /* compiled from: BusinessChargeActivity.kt */
            /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static final class C0326a implements a.b {
                C0326a() {
                }

                @Override // com.monter.alipay.a.b
                public void a(@Nullable String str) {
                    boolean equals$default;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.link = ");
                    BuyVipModel c2 = BusinessChargeActivity.this.c();
                    sb.append(c2 != null ? c2.getLink() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    equals$default = StringsKt__StringsJVMKt.equals$default(BusinessChargeActivity.this.a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null);
                    if (equals$default) {
                        ToastUtils.b("支付成功，尽情玩耍吧！", new Object[0]);
                    } else {
                        ToastUtils.b("支付未完成", new Object[0]);
                    }
                }
            }

            a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2) {
                this.f8925b = vipPayTypeDialogFragment2;
            }

            @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
            public void onFinish() {
                super.onFinish();
                VipPayTypeDialogFragment2 dialog = this.f8925b;
                Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
                View o = dialog.o();
                Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
                o.setEnabled(true);
                BusinessChargeActivity.this.dismissDialog();
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.f8925b.dismissAllowingStateLoss();
                if (result.isOk()) {
                    BusinessChargeActivity.this.a((BuyVipModel) g.b(result.getData(), BuyVipModel.class));
                    BuyVipModel c2 = BusinessChargeActivity.this.c();
                    if (c2 != null) {
                        c2.setPrice(String.valueOf(e.this.f8923b));
                    }
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.type = ");
                    BuyVipModel c3 = BusinessChargeActivity.this.c();
                    String str = null;
                    sb.append(c3 != null ? c3.getType() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("buyVipModel.link = ");
                    BuyVipModel c4 = BusinessChargeActivity.this.c();
                    sb2.append(c4 != null ? c4.getLink() : null);
                    objArr2[0] = sb2.toString();
                    LogUtils.b(objArr2);
                    BuyVipModel c5 = BusinessChargeActivity.this.c();
                    String type = c5 != null ? c5.getType() : null;
                    if (type != null) {
                        int hashCode = type.hashCode();
                        if (hashCode != -1414960566) {
                            if (hashCode != -791770330) {
                                if (hashCode == 116079 && type.equals("url")) {
                                    BuyVipModel c6 = BusinessChargeActivity.this.c();
                                    if (Intrinsics.areEqual(c6 != null ? c6.getJump() : null, "y")) {
                                        try {
                                            if (BusinessChargeActivity.this.c() != null) {
                                                BusinessChargeActivity businessChargeActivity = BusinessChargeActivity.this;
                                                BuyVipModel c7 = BusinessChargeActivity.this.c();
                                                if (c7 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                businessChargeActivity.b(c7);
                                            }
                                            BuyVipModel c8 = BusinessChargeActivity.this.c();
                                            if (c8 != null) {
                                                str = c8.getLink();
                                            }
                                            BusinessChargeActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                        } catch (Exception unused) {
                                        }
                                    } else {
                                        ToastUtils.c("購買成功 - -", new Object[0]);
                                        BusinessChargeActivity.this.finish();
                                    }
                                }
                            } else if (type.equals("wechat")) {
                                ToastUtils.c("尚未开通", new Object[0]);
                            }
                        } else if (type.equals("alipay")) {
                            com.monter.alipay.a a2 = com.monter.alipay.a.a();
                            BuyVipModel c9 = BusinessChargeActivity.this.c();
                            if (c9 != null) {
                                str = c9.getLink();
                            }
                            a2.a(str, ((com.niming.framework.base.BaseActivity) BusinessChargeActivity.this).activity, new C0326a());
                        }
                    }
                } else {
                    BusinessChargeActivity businessChargeActivity2 = BusinessChargeActivity.this;
                    String message = result.getMessage();
                    Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                    businessChargeActivity2.b(message);
                }
            }
        }

        e(int i) {
            this.f8923b = i;
        }

        @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.b
        public final void a(VipPayTypeDialogFragment2 dialog, int i, String str) {
            Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
            View o = dialog.o();
            Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
            o.setEnabled(false);
            q.b().c("VIP充值-点击立即支付");
            com.niming.weipa.e.c.b().a(this.f8923b, i, str, 3, new a(dialog));
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8928b;

        f(int i) {
            this.f8928b = i;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            BusinessChargeActivity.this.dismissDialog();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel.PaymentBean> parseArray = g.a(result.getData(), VipListsModel.PaymentBean.class);
                BusinessChargeActivity businessChargeActivity = BusinessChargeActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                businessChargeActivity.b(parseArray, this.f8928b);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        q0.a(context);
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void b(int i) {
        showDialog();
        com.niming.weipa.e.c.b().N(i, new f(i));
    }

    @Nullable
    public final BuyVipModel c() {
        return this.o0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_business_charge;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "业务充值");
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        XTextView rightText = titleView.getRightText();
        Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
        rightText.setText("充值记录");
        ((TitleView) a(R.id.titleView)).b("充值记录", new b());
        i.a((TextView) a(R.id.tvMakeSure), 0L, new c(), 1, null);
    }

    public final void b(@NotNull List<? extends VipListsModel.PaymentBean> payment, int i) {
        Intrinsics.checkParameterIsNotNull(payment, "payment");
        VipListsModel vipListsModel = new VipListsModel();
        vipListsModel.setId(0);
        vipListsModel.setTitle("业务充值");
        vipListsModel.setPayment(payment);
        vipListsModel.setPrice(String.valueOf(i));
        String a2 = g.a(vipListsModel);
        showDialog("加载中..");
        new VipPayTypeDialogFragment2.a().b(vipListsModel.getPrice()).a(a2).a().a(new e(i)).c(this.activity);
    }

    public final void a(@Nullable BuyVipModel buyVipModel) {
        this.o0 = buyVipModel;
    }

    @Nullable
    public final String a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a(str, "好的");
        a2.a(new d());
        a2.c(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(BuyVipModel buyVipModel) {
        PayWaitingActivity.a aVar = PayWaitingActivity.q0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity, buyVipModel);
    }
}
