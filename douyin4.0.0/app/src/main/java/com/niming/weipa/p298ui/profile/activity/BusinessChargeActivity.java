package com.niming.weipa.p298ui.profile.activity;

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
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.monter.alipay.AlipayManager;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.PayWaitingActivity;
import com.niming.weipa.p298ui.vip.VipBuyRecordActivity;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import com.wechat.gogogo_0423.R;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BusinessChargeActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u001c\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u000eJ\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/BusinessChargeActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "showErrorPay", NotificationCompat.f4170an, "showPayDialog", "payment", "", "Lcom/niming/weipa/model/VipListsModel$PaymentBean;", FirebaseAnalytics.C4375b.f24963z, "vipRecharge", "amount", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity */
/* loaded from: classes2.dex */
public final class BusinessChargeActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5960a f31184a = new C5960a(null);
    @Nullable

    /* renamed from: b */
    private BuyVipModel f31185b;

    /* renamed from: c */
    private HashMap f31186c;

    @JvmStatic
    /* renamed from: a */
    public static final void m8585a(@NotNull Context context) {
        f31184a.m8573a(context);
    }

    /* renamed from: b */
    public View m8575b(int i) {
        if (this.f31186c == null) {
            this.f31186c = new HashMap();
        }
        View view = (View) this.f31186c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31186c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m8576b() {
        HashMap hashMap = this.f31186c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_business_charge;
    }

    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$c */
    /* loaded from: classes2.dex */
    static final class C5962c extends Lambda implements Function1<TextView, Unit> {
        C5962c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8572a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8572a(TextView textView) {
            EditText etInputNum = (EditText) BusinessChargeActivity.this.m8575b(C5205R.C5207id.etInputNum);
            Intrinsics.checkExpressionValueIsNotNull(etInputNum, "etInputNum");
            if (TextUtils.isEmpty(etInputNum.getText().toString())) {
                ToastUtils.m30052a("金额须大于50呢", new Object[0]);
                return;
            }
            EditText etInputNum2 = (EditText) BusinessChargeActivity.this.m8575b(C5205R.C5207id.etInputNum);
            Intrinsics.checkExpressionValueIsNotNull(etInputNum2, "etInputNum");
            int parseInt = Integer.parseInt(etInputNum2.getText().toString());
            if (parseInt < 50) {
                ToastUtils.m30052a("金额须大于50呢", new Object[0]);
            } else {
                BusinessChargeActivity.this.m8586a(parseInt);
            }
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/BusinessChargeActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5960a {
        private C5960a() {
        }

        public /* synthetic */ C5960a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8573a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, BusinessChargeActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8575b(C5205R.C5207id.titleView), "业务充值");
        TitleView titleView = (TitleView) m8575b(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        XTextView rightText = titleView.getRightText();
        Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
        rightText.setText("充值记录");
        ((TitleView) m8575b(C5205R.C5207id.titleView)).m11733a("充值记录", new View$OnClickListenerC5961b());
        C6545i.m6557a((TextView) m8575b(C5205R.C5207id.tvMakeSure), 0L, new C5962c(), 1, null);
    }

    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5961b implements View.OnClickListener {
        View$OnClickListenerC5961b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VipBuyRecordActivity.m6974a(BusinessChargeActivity.this.activity, VipBuyRecordActivity.f32246a);
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/BusinessChargeActivity$vipRecharge$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5967f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ int f31194b;

        C5967f(int i) {
            this.f31194b = i;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel.PaymentBean> parseArray = JSONUtil.m12168b(result.getData(), VipListsModel.PaymentBean.class);
                BusinessChargeActivity businessChargeActivity = BusinessChargeActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                businessChargeActivity.m8577a(parseArray, this.f31194b);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            BusinessChargeActivity.this.dismissDialog();
        }
    }

    /* renamed from: a */
    public final void m8586a(int i) {
        showDialog();
        HttpHelper2.m11293a().m11241c(i, new C5967f(i));
    }

    @Nullable
    /* renamed from: a */
    public final BuyVipModel m8587a() {
        return this.f31185b;
    }

    /* renamed from: a */
    public final void m8584a(@Nullable BuyVipModel buyVipModel) {
        this.f31185b = buyVipModel;
    }

    /* renamed from: a */
    public final void m8577a(@NotNull List<? extends VipListsModel.PaymentBean> payment, int i) {
        Intrinsics.checkParameterIsNotNull(payment, "payment");
        VipListsModel vipListsModel = new VipListsModel();
        vipListsModel.setId(0);
        vipListsModel.setTitle("业务充值");
        vipListsModel.setPayment(payment);
        vipListsModel.setPrice(String.valueOf(i));
        String a = JSONUtil.m12170a(vipListsModel);
        showDialog("加载中..");
        new VipPayTypeDialogFragment2.C6609a().m6167b(vipListsModel.getPrice()).m6170a(a).m6174a().m6181a(new C5964e(i)).m6185a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5964e implements VipPayTypeDialogFragment2.AbstractC6610b {

        /* renamed from: b */
        final /* synthetic */ int f31189b;

        C5964e(int i) {
            this.f31189b = i;
        }

        @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.AbstractC6610b
        /* renamed from: a */
        public final void mo6160a(final VipPayTypeDialogFragment2 dialog, int i, String str) {
            Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
            View e = dialog.m6176e();
            Intrinsics.checkExpressionValueIsNotNull(e, "dialog.tvPay");
            e.setEnabled(false);
            FireBaseUtil.m6459a().m6456a("VIP充值-点击立即支付");
            HttpHelper2.m11293a().m11290a(this.f31189b, i, str, 3, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.activity.BusinessChargeActivity.e.1
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(@NotNull Result result) {
                    Intrinsics.checkParameterIsNotNull(result, "result");
                    dialog.dismissAllowingStateLoss();
                    if (result.isOk()) {
                        BusinessChargeActivity.this.m8584a((BuyVipModel) JSONUtil.m12169a(result.getData(), BuyVipModel.class));
                        BuyVipModel a = BusinessChargeActivity.this.m8587a();
                        if (a != null) {
                            a.setPrice(String.valueOf(C5964e.this.f31189b));
                        }
                        Object[] objArr = new Object[1];
                        StringBuilder sb = new StringBuilder();
                        sb.append("buyVipModel.type = ");
                        BuyVipModel a2 = BusinessChargeActivity.this.m8587a();
                        String str2 = null;
                        sb.append(a2 != null ? a2.getType() : null);
                        objArr[0] = sb.toString();
                        LogUtils.m31413b(objArr);
                        Object[] objArr2 = new Object[1];
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("buyVipModel.link = ");
                        BuyVipModel a3 = BusinessChargeActivity.this.m8587a();
                        sb2.append(a3 != null ? a3.getLink() : null);
                        objArr2[0] = sb2.toString();
                        LogUtils.m31413b(objArr2);
                        BuyVipModel a4 = BusinessChargeActivity.this.m8587a();
                        String type = a4 != null ? a4.getType() : null;
                        if (type != null) {
                            int hashCode = type.hashCode();
                            if (hashCode != -1414960566) {
                                if (hashCode != -791770330) {
                                    if (hashCode == 116079 && type.equals("url")) {
                                        BuyVipModel a5 = BusinessChargeActivity.this.m8587a();
                                        if (Intrinsics.areEqual(a5 != null ? a5.getJump() : null, "y")) {
                                            try {
                                                if (BusinessChargeActivity.this.m8587a() != null) {
                                                    BusinessChargeActivity businessChargeActivity = BusinessChargeActivity.this;
                                                    BuyVipModel a6 = BusinessChargeActivity.this.m8587a();
                                                    if (a6 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    businessChargeActivity.m8574b(a6);
                                                }
                                                BuyVipModel a7 = BusinessChargeActivity.this.m8587a();
                                                if (a7 != null) {
                                                    str2 = a7.getLink();
                                                }
                                                BusinessChargeActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            ToastUtils.m30052a("購買成功 - -", new Object[0]);
                                            BusinessChargeActivity.this.finish();
                                        }
                                    }
                                } else if (type.equals("wechat")) {
                                    ToastUtils.m30052a("尚未开通", new Object[0]);
                                }
                            } else if (type.equals("alipay")) {
                                AlipayManager a8 = AlipayManager.m12496a();
                                BuyVipModel a9 = BusinessChargeActivity.this.m8587a();
                                if (a9 != null) {
                                    str2 = a9.getLink();
                                }
                                a8.m12495a(str2, BusinessChargeActivity.this.activity, new C5966a());
                            }
                        }
                    } else {
                        BusinessChargeActivity businessChargeActivity2 = BusinessChargeActivity.this;
                        String message = result.getMessage();
                        Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                        businessChargeActivity2.m8579a(message);
                    }
                }

                /* compiled from: BusinessChargeActivity.kt */
                @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/BusinessChargeActivity$showPayDialog$1$1$onSuccess$2", "Lcom/monter/alipay/AlipayManager$Result;", C1708j.f11548c, "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
                /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$e$1$a */
                /* loaded from: classes2.dex */
                public static final class C5966a implements AlipayManager.AbstractC5034a {
                    C5966a() {
                    }

                    @Override // com.monter.alipay.AlipayManager.AbstractC5034a
                    /* renamed from: a */
                    public void mo6838a(@Nullable String str) {
                        Object[] objArr = new Object[1];
                        StringBuilder sb = new StringBuilder();
                        sb.append("buyVipModel.link = ");
                        BuyVipModel a = BusinessChargeActivity.this.m8587a();
                        sb.append(a != null ? a.getLink() : null);
                        objArr[0] = sb.toString();
                        LogUtils.m31413b(objArr);
                        if (StringsKt.equals$default(BusinessChargeActivity.this.m8578a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null)) {
                            ToastUtils.m30045b("支付成功，尽情玩耍吧！", new Object[0]);
                        } else {
                            ToastUtils.m30045b("支付未完成", new Object[0]);
                        }
                    }
                }

                @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onFinish() {
                    super.onFinish();
                    VipPayTypeDialogFragment2 dialog2 = dialog;
                    Intrinsics.checkExpressionValueIsNotNull(dialog2, "dialog");
                    View e2 = dialog2.m6176e();
                    Intrinsics.checkExpressionValueIsNotNull(e2, "dialog.tvPay");
                    e2.setEnabled(true);
                    BusinessChargeActivity.this.dismissDialog();
                }
            });
        }
    }

    /* compiled from: BusinessChargeActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/BusinessChargeActivity$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.BusinessChargeActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5963d implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C5963d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8579a(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6764a(str, "好的");
        a.m6767a(new C5963d());
        a.m6769a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8574b(BuyVipModel buyVipModel) {
        PayWaitingActivity.C6435a aVar = PayWaitingActivity.f32242a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m6977a(activity, buyVipModel);
    }

    @Nullable
    /* renamed from: a */
    public final String m8578a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }
}
