package com.niming.weipa.ui.vip;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.monter.alipay.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.ui.vip.PayWaitingActivity;
import com.niming.weipa.ui.vip.widget.PayTypeView;
import com.niming.weipa.ui.vip.widget.PrePayRecommendView;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.k;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipDetailActivity4.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0016\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\u0012\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0002J(\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0019H\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/vip/VipDetailActivity4;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "admodelList", "", "Lcom/niming/weipa/model/Ad2;", "getAdmodelList", "()Ljava/util/List;", "setAdmodelList", "(Ljava/util/List;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "vipModel", "Lcom/niming/weipa/model/VipListsModel;", "getVipModel", "()Lcom/niming/weipa/model/VipListsModel;", "setVipModel", "(Lcom/niming/weipa/model/VipListsModel;)V", "getData", "", "getViewRes", "", "initListener", "initPrePayRecommend", "vipListsModel", "initPrice", "initRefreshLayout", "initTitle", "initUserUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "showErrorPay", NotificationCompat.n0, "", "submit", "vip_id", "payment_id", FirebaseAnalytics.b.z, "order_type", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VipDetailActivity4 extends BaseActivity {
    public static final int s0 = 111;
    public static final a t0 = new a(null);
    @Nullable
    private List<? extends Ad2> o0;
    @Nullable
    private VipListsModel p0;
    @Nullable
    private BuyVipModel q0;
    private HashMap r0;

    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, VipDetailActivity4.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getDataStr("package"), VipListsModel.class);
                VipDetailActivity4.this.c(com.niming.framework.b.g.a(result.getDataStr("ad"), Ad2.class));
                if (a2 != null && (!a2.isEmpty())) {
                    VipDetailActivity4.this.d(a2);
                }
                VipDetailActivity4.this.setStatusComplete();
            } else {
                VipDetailActivity4.this.setStatusNetworkError();
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            ((XRefreshLayout) VipDetailActivity4.this.a(R.id.refreshLayout)).g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            ExchangeCentreActivity.a(((com.niming.framework.base.BaseActivity) VipDetailActivity4.this).activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<Button, Unit> {
        d() {
            super(1);
        }

        public final void a(Button button) {
            PayTypeView pay_type_view = (PayTypeView) VipDetailActivity4.this.a(R.id.pay_type_view);
            Intrinsics.checkExpressionValueIsNotNull(pay_type_view, "pay_type_view");
            VipListsModel.PaymentBean selectedPayType = pay_type_view.getSelectedPayType();
            if (selectedPayType != null) {
                VipListsModel g = VipDetailActivity4.this.g();
                if (g != null) {
                    int id = g.getId();
                    VipDetailActivity4 vipDetailActivity4 = VipDetailActivity4.this;
                    String id2 = selectedPayType.getId();
                    Intrinsics.checkExpressionValueIsNotNull(id2, "paymentBean.id");
                    VipListsModel g2 = VipDetailActivity4.this.g();
                    if (g2 == null) {
                        Intrinsics.throwNpe();
                    }
                    String price = g2.getPrice();
                    Intrinsics.checkExpressionValueIsNotNull(price, "vipModel!!.price");
                    vipDetailActivity4.a(id, id2, price, 1);
                    return;
                }
                return;
            }
            ToastUtils.b("请选择支付方式呢", new Object[0]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Button button) {
            a(button);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class e implements PrePayRecommendView.b {
        e() {
        }

        @Override // com.niming.weipa.ui.vip.widget.PrePayRecommendView.b
        public final void a(VipListsModel vipListsModel) {
            VipDetailActivity4.this.a(vipListsModel);
            VipPrivilegeView vipPrivilegeView = (VipPrivilegeView) VipDetailActivity4.this.a(R.id.vip_privilege_view);
            List<VipListsModel.PaymentBean> list = null;
            if (vipPrivilegeView != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(vipListsModel != null ? vipListsModel.getTitle() : null);
                sb.append("会员特权");
                vipPrivilegeView.setTitle(sb.toString());
            }
            Object[] objArr = new Object[1];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("it?.title = ");
            sb2.append(vipListsModel != null ? vipListsModel.getTitle() : null);
            sb2.append("会员特权");
            objArr[0] = sb2.toString();
            LogUtils.b(objArr);
            VipPrivilegeView vipPrivilegeView2 = (VipPrivilegeView) VipDetailActivity4.this.a(R.id.vip_privilege_view);
            if (vipPrivilegeView2 != null) {
                vipPrivilegeView2.setData(vipListsModel != null ? vipListsModel.getVip_card_authority() : null);
            }
            PayTypeView payTypeView = (PayTypeView) VipDetailActivity4.this.a(R.id.pay_type_view);
            if (payTypeView != null) {
                if (vipListsModel != null) {
                    list = vipListsModel.getPayment();
                }
                payTypeView.setData(list);
            }
            if (vipListsModel != null) {
                VipDetailActivity4.this.b(vipListsModel);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        public static final f o0 = new f();

        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            VipBuyRecordActivity.a(((com.niming.framework.base.BaseActivity) VipDetailActivity4.this).activity, VipBuyRecordActivity.r0);
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    /* loaded from: classes2.dex */
    public static final class h implements NoticeAppDialogFragment.a {
        h() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$submit$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9208b;

        /* compiled from: VipDetailActivity4.kt */
        /* loaded from: classes2.dex */
        public static final class a implements a.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef f9209a;

            a(Ref.ObjectRef objectRef) {
                this.f9209a = objectRef;
            }

            @Override // com.monter.alipay.a.b
            public void a(@Nullable String str) {
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.link = ");
                BuyVipModel model = (BuyVipModel) this.f9209a.element;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                sb.append(model.getLink());
                LogUtils.b(sb.toString());
                if (k.a().a(str, "resultStatus=\\{(.+?)\\}").equals("9000")) {
                    ToastUtils.b("支付成功，尽情玩耍吧！", new Object[0]);
                } else {
                    ToastUtils.b("支付未完成", new Object[0]);
                }
            }
        }

        i(String str) {
            this.f9208b = str;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            VipDetailActivity4.this.dismissDialog();
            Button tv_submit = (Button) VipDetailActivity4.this.a(R.id.tv_submit);
            Intrinsics.checkExpressionValueIsNotNull(tv_submit, "tv_submit");
            tv_submit.setEnabled(true);
        }

        /* JADX WARN: Type inference failed for: r6v4, types: [T, com.niming.weipa.model.BuyVipModel] */
        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = (BuyVipModel) com.niming.framework.b.g.b(result.getData(), BuyVipModel.class);
                VipDetailActivity4.this.a((BuyVipModel) objectRef.element);
                BuyVipModel d2 = VipDetailActivity4.this.d();
                if (d2 != null) {
                    d2.setPrice(this.f9208b);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.type = ");
                BuyVipModel model = (BuyVipModel) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                sb.append(model.getType());
                LogUtils.b(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("buyVipModel.link = ");
                BuyVipModel model2 = (BuyVipModel) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(model2, "model");
                sb2.append(model2.getLink());
                LogUtils.b(sb2.toString());
                BuyVipModel model3 = (BuyVipModel) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(model3, "model");
                String type = model3.getType();
                if (type != null) {
                    int hashCode = type.hashCode();
                    if (hashCode != -1414960566) {
                        if (hashCode != -791770330) {
                            if (hashCode == 116079 && type.equals("url")) {
                                BuyVipModel model4 = (BuyVipModel) objectRef.element;
                                Intrinsics.checkExpressionValueIsNotNull(model4, "model");
                                if (Intrinsics.areEqual("y", model4.getJump())) {
                                    try {
                                        VipDetailActivity4 vipDetailActivity4 = VipDetailActivity4.this;
                                        BuyVipModel model5 = (BuyVipModel) objectRef.element;
                                        Intrinsics.checkExpressionValueIsNotNull(model5, "model");
                                        vipDetailActivity4.b(model5);
                                        BuyVipModel model6 = (BuyVipModel) objectRef.element;
                                        Intrinsics.checkExpressionValueIsNotNull(model6, "model");
                                        VipDetailActivity4.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(model6.getLink())));
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    ToastUtils.c("購買成功 - -", new Object[0]);
                                }
                            }
                        } else if (type.equals("wechat")) {
                            ToastUtils.c("尚未开通", new Object[0]);
                        }
                    } else if (type.equals("alipay")) {
                        com.monter.alipay.a a2 = com.monter.alipay.a.a();
                        BuyVipModel model7 = (BuyVipModel) objectRef.element;
                        Intrinsics.checkExpressionValueIsNotNull(model7, "model");
                        a2.a(model7.getLink(), ((com.niming.framework.base.BaseActivity) VipDetailActivity4.this).activity, new a(objectRef));
                    }
                }
            } else {
                VipDetailActivity4 vipDetailActivity42 = VipDetailActivity4.this;
                String message = result.getMessage();
                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                vipDetailActivity42.b(message);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        t0.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(VipListsModel vipListsModel) {
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        tvAddress.setText("实付:¥" + vipListsModel.getPrice());
        TextView tvTitle2 = (TextView) a(R.id.tvTitle2);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle2");
        tvTitle2.setText(vipListsModel.getTitle());
        LogUtils.b("vipListsModel.title = " + vipListsModel.getTitle());
        TextView tvTitle22 = (TextView) a(R.id.tvTitle2);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle22, "tvTitle2");
        tvTitle22.setVisibility(0);
    }

    private final void h() {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        b2.w(userInfo2.getIs_vip(), new b());
    }

    private final void i() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.llCenterOfChange), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((Button) a(R.id.tv_submit), 0L, new d(), 1, null);
    }

    private final void j() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) f.o0);
    }

    private final void k() {
        initTitle((TitleView) a(R.id.titleView), "VIP会员");
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        XTextView rightText = titleView.getRightText();
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        rightText.setTextColor(activity.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white));
        ((TitleView) a(R.id.titleView)).b("充值记录", new g());
    }

    private final void l() {
        List split$default;
        Activity activity = this.activity;
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        com.niming.weipa.c.a.a(activity, userInfo2.getAvatar(), (ImageView) a(R.id.iv_user_avatar));
        TextView tv_user_name = (TextView) a(R.id.tv_user_name);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_name, "tv_user_name");
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        tv_user_name.setText(userInfo22.getNick());
        UserInfo2 userInfo23 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        if (userInfo23.getRank_type() == 0) {
            ImageView ivVipLevel = (ImageView) a(R.id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel, "ivVipLevel");
            ivVipLevel.setVisibility(4);
        } else {
            UserInfo2 userInfo24 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
            ((ImageView) a(R.id.ivVipLevel)).setImageResource(k.a(userInfo24.getRank_type()));
        }
        UserInfo2 userInfo25 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo25, "userInfo2");
        if (Intrinsics.areEqual(userInfo25.getIs_vip(), "y")) {
            UserInfo2 userInfo26 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo26, "userInfo2");
            String vip_expired = userInfo26.getVip_expired();
            Intrinsics.checkExpressionValueIsNotNull(vip_expired, "userInfo2.vip_expired");
            split$default = StringsKt__StringsKt.split$default((CharSequence) vip_expired, new String[]{" "}, false, 0, 6, (Object) null);
            TextView tv_user_sub_title = (TextView) a(R.id.tv_user_sub_title);
            Intrinsics.checkExpressionValueIsNotNull(tv_user_sub_title, "tv_user_sub_title");
            StringBuilder sb = new StringBuilder();
            sb.append("已开通");
            UserInfo2 userInfo27 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo27, "userInfo2");
            sb.append(userInfo27.getRank_type_str());
            sb.append(' ');
            sb.append((String) split$default.get(0));
            sb.append("到期");
            tv_user_sub_title.setText(sb.toString());
            return;
        }
        TextView tv_user_sub_title2 = (TextView) a(R.id.tv_user_sub_title);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_sub_title2, "tv_user_sub_title");
        tv_user_sub_title2.setText("您当前未开通抖阴VIP");
    }

    public View a(int i2) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.r0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final List<Ad2> c() {
        return this.o0;
    }

    @Nullable
    public final BuyVipModel d() {
        return this.q0;
    }

    @Nullable
    public final VipListsModel g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_vip_detail4;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        k();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        l();
        j();
        i();
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(List<? extends VipListsModel> list) {
        if (!list.isEmpty()) {
            ((VipListsModel) list.get(0)).setSelected(true);
        }
        ((PrePayRecommendView) a(R.id.pre_pay_recommend_view)).setListener(new e());
        ((PrePayRecommendView) a(R.id.pre_pay_recommend_view)).setDatas(list);
    }

    public final void c(@Nullable List<? extends Ad2> list) {
        this.o0 = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a(str, "好的");
        a2.a(new h());
        a2.c(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(BuyVipModel buyVipModel) {
        PayWaitingActivity.a aVar = PayWaitingActivity.q0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity, buyVipModel);
    }

    public final void a(@Nullable VipListsModel vipListsModel) {
        this.p0 = vipListsModel;
    }

    public final void a(@Nullable BuyVipModel buyVipModel) {
        this.q0 = buyVipModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str, String str2, int i3) {
        Button tv_submit = (Button) a(R.id.tv_submit);
        Intrinsics.checkExpressionValueIsNotNull(tv_submit, "tv_submit");
        tv_submit.setEnabled(false);
        showDialog("加载中..");
        com.niming.weipa.e.c.b().a(i2, str, i3, new i(str2));
    }
}
