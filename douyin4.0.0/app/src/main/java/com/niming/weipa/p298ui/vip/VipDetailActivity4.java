package com.niming.weipa.p298ui.vip;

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
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.monter.alipay.AlipayManager;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.p298ui.vip.PayWaitingActivity;
import com.niming.weipa.p298ui.vip.widget.PayTypeView;
import com.niming.weipa.p298ui.vip.widget.PrePayRecommendView;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonUtils;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipDetailActivity4.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0016\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\u0012\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0002J(\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0019H\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006."}, m3940d2 = {"Lcom/niming/weipa/ui/vip/VipDetailActivity4;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "admodelList", "", "Lcom/niming/weipa/model/Ad2;", "getAdmodelList", "()Ljava/util/List;", "setAdmodelList", "(Ljava/util/List;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "vipModel", "Lcom/niming/weipa/model/VipListsModel;", "getVipModel", "()Lcom/niming/weipa/model/VipListsModel;", "setVipModel", "(Lcom/niming/weipa/model/VipListsModel;)V", "getData", "", "getViewRes", "", "initListener", "initPrePayRecommend", "vipListsModel", "initPrice", "initRefreshLayout", "initTitle", "initUserUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "showErrorPay", NotificationCompat.f4170an, "", "submit", "vip_id", "payment_id", FirebaseAnalytics.C4375b.f24963z, "order_type", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4 */
/* loaded from: classes2.dex */
public final class VipDetailActivity4 extends BaseActivity {

    /* renamed from: a */
    public static final int f32255a = 111;

    /* renamed from: b */
    public static final C6440a f32256b = new C6440a(null);
    @Nullable

    /* renamed from: c */
    private List<? extends Ad2> f32257c;
    @Nullable

    /* renamed from: d */
    private VipListsModel f32258d;
    @Nullable

    /* renamed from: e */
    private BuyVipModel f32259e;

    /* renamed from: f */
    private HashMap f32260f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$f */
    /* loaded from: classes2.dex */
    public static final class C6445f implements OnRefreshListener {

        /* renamed from: a */
        public static final C6445f f32263a = new C6445f();

        C6445f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m6962a(@NotNull Context context) {
        f32256b.m6939a(context);
    }

    /* renamed from: a */
    public View m6964a(int i) {
        if (this.f32260f == null) {
            this.f32260f = new HashMap();
        }
        View view = (View) this.f32260f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32260f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m6945d() {
        HashMap hashMap = this.f32260f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_vip_detail4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$c */
    /* loaded from: classes2.dex */
    public static final class C6442c extends Lambda implements Function1<TextView, Unit> {
        C6442c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m6938a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m6938a(TextView textView) {
            ExchangeCentreActivity.m10789a(VipDetailActivity4.this.activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$d */
    /* loaded from: classes2.dex */
    public static final class C6443d extends Lambda implements Function1<Button, Unit> {
        C6443d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Button button) {
            m6937a(button);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m6937a(Button button) {
            PayTypeView pay_type_view = (PayTypeView) VipDetailActivity4.this.m6964a(C5205R.C5207id.pay_type_view);
            Intrinsics.checkExpressionValueIsNotNull(pay_type_view, "pay_type_view");
            VipListsModel.PaymentBean selectedPayType = pay_type_view.getSelectedPayType();
            if (selectedPayType != null) {
                VipListsModel b = VipDetailActivity4.this.m6950b();
                if (b != null) {
                    int id = b.getId();
                    VipDetailActivity4 vipDetailActivity4 = VipDetailActivity4.this;
                    String id2 = selectedPayType.getId();
                    Intrinsics.checkExpressionValueIsNotNull(id2, "paymentBean.id");
                    VipListsModel b2 = VipDetailActivity4.this.m6950b();
                    if (b2 == null) {
                        Intrinsics.throwNpe();
                    }
                    String price = b2.getPrice();
                    Intrinsics.checkExpressionValueIsNotNull(price, "vipModel!!.price");
                    vipDetailActivity4.m6963a(id, id2, price, 1);
                    return;
                }
                return;
            }
            ToastUtils.m30045b("请选择支付方式呢", new Object[0]);
        }
    }

    @Nullable
    /* renamed from: a */
    public final List<Ad2> m6965a() {
        return this.f32257c;
    }

    /* renamed from: a */
    public final void m6951a(@Nullable List<? extends Ad2> list) {
        this.f32257c = list;
    }

    /* renamed from: a */
    public final void m6960a(@Nullable VipListsModel vipListsModel) {
        this.f32258d = vipListsModel;
    }

    @Nullable
    /* renamed from: b */
    public final VipListsModel m6950b() {
        return this.f32258d;
    }

    /* renamed from: a */
    public final void m6961a(@Nullable BuyVipModel buyVipModel) {
        this.f32259e = buyVipModel;
    }

    @Nullable
    /* renamed from: c */
    public final BuyVipModel m6946c() {
        return this.f32259e;
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/VipDetailActivity4$Companion;", "", "()V", "PAY_REQUEST_CODE", "", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$a */
    /* loaded from: classes2.dex */
    public static final class C6440a {
        private C6440a() {
        }

        public /* synthetic */ C6440a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m6939a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, VipDetailActivity4.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m6941h();
        setStatusLoading((XRefreshLayout) m6964a(C5205R.C5207id.refreshLayout));
        m6942g();
        m6944e();
        m6943f();
        m6940i();
    }

    /* renamed from: e */
    private final void m6944e() {
        ((XRefreshLayout) m6964a(C5205R.C5207id.refreshLayout)).mo5849b(C6445f.f32263a);
    }

    /* renamed from: f */
    private final void m6943f() {
        C6545i.m6557a((TextView) m6964a(C5205R.C5207id.llCenterOfChange), 0L, new C6442c(), 1, null);
        C6545i.m6557a((Button) m6964a(C5205R.C5207id.tv_submit), 0L, new C6443d(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m6947b(List<? extends VipListsModel> list) {
        if (!list.isEmpty()) {
            ((VipListsModel) list.get(0)).setSelected(true);
        }
        ((PrePayRecommendView) m6964a(C5205R.C5207id.pre_pay_recommend_view)).setListener(new C6444e());
        ((PrePayRecommendView) m6964a(C5205R.C5207id.pre_pay_recommend_view)).setDatas(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/niming/weipa/model/VipListsModel;", "kotlin.jvm.PlatformType", "chooseItem"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$e */
    /* loaded from: classes2.dex */
    public static final class C6444e implements PrePayRecommendView.AbstractC6477a {
        C6444e() {
        }

        @Override // com.niming.weipa.p298ui.vip.widget.PrePayRecommendView.AbstractC6477a
        /* renamed from: a */
        public final void mo6853a(VipListsModel vipListsModel) {
            VipDetailActivity4.this.m6960a(vipListsModel);
            VipPrivilegeView vipPrivilegeView = (VipPrivilegeView) VipDetailActivity4.this.m6964a(C5205R.C5207id.vip_privilege_view);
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
            LogUtils.m31413b(objArr);
            VipPrivilegeView vipPrivilegeView2 = (VipPrivilegeView) VipDetailActivity4.this.m6964a(C5205R.C5207id.vip_privilege_view);
            if (vipPrivilegeView2 != null) {
                vipPrivilegeView2.setData(vipListsModel != null ? vipListsModel.getVip_card_authority() : null);
            }
            PayTypeView payTypeView = (PayTypeView) VipDetailActivity4.this.m6964a(C5205R.C5207id.pay_type_view);
            if (payTypeView != null) {
                if (vipListsModel != null) {
                    list = vipListsModel.getPayment();
                }
                payTypeView.setData(list);
            }
            if (vipListsModel != null) {
                VipDetailActivity4.this.m6948b(vipListsModel);
            }
        }
    }

    /* renamed from: g */
    private final void m6942g() {
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        ImageLoaderUtils.m11498f(this.activity, userInfo2.getAvatar(), (ImageView) m6964a(C5205R.C5207id.iv_user_avatar));
        TextView tv_user_name = (TextView) m6964a(C5205R.C5207id.tv_user_name);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_name, "tv_user_name");
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        tv_user_name.setText(userInfo22.getNick());
        UserInfo2 userInfo23 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        if (userInfo23.getRank_type() == 0) {
            ImageView ivVipLevel = (ImageView) m6964a(C5205R.C5207id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel, "ivVipLevel");
            ivVipLevel.setVisibility(4);
        } else {
            UserInfo2 userInfo24 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
            ((ImageView) m6964a(C5205R.C5207id.ivVipLevel)).setImageResource(CommonUtils.m6532a(userInfo24.getRank_type()));
        }
        UserInfo2 userInfo25 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo25, "userInfo2");
        if (Intrinsics.areEqual(userInfo25.getIs_vip(), "y")) {
            UserInfo2 userInfo26 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo26, "userInfo2");
            String vip_expired = userInfo26.getVip_expired();
            Intrinsics.checkExpressionValueIsNotNull(vip_expired, "userInfo2.vip_expired");
            TextView tv_user_sub_title = (TextView) m6964a(C5205R.C5207id.tv_user_sub_title);
            Intrinsics.checkExpressionValueIsNotNull(tv_user_sub_title, "tv_user_sub_title");
            StringBuilder sb = new StringBuilder();
            sb.append("已开通");
            UserInfo2 userInfo27 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo27, "userInfo2");
            sb.append(userInfo27.getRank_type_str());
            sb.append(' ');
            sb.append((String) StringsKt.split$default((CharSequence) vip_expired, new String[]{" "}, false, 0, 6, (Object) null).get(0));
            sb.append("到期");
            tv_user_sub_title.setText(sb.toString());
            return;
        }
        TextView tv_user_sub_title2 = (TextView) m6964a(C5205R.C5207id.tv_user_sub_title);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_sub_title2, "tv_user_sub_title");
        tv_user_sub_title2.setText("您当前未开通抖阴VIP");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m6948b(VipListsModel vipListsModel) {
        TextView tvAddress = (TextView) m6964a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        tvAddress.setText("实付:¥" + vipListsModel.getPrice());
        TextView tvTitle2 = (TextView) m6964a(C5205R.C5207id.tvTitle2);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle2");
        tvTitle2.setText(vipListsModel.getTitle());
        LogUtils.m31413b("vipListsModel.title = " + vipListsModel.getTitle());
        TextView tvTitle22 = (TextView) m6964a(C5205R.C5207id.tvTitle2);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle22, "tvTitle2");
        tvTitle22.setVisibility(0);
    }

    /* renamed from: h */
    private final void m6941h() {
        initTitle((TitleView) m6964a(C5205R.C5207id.titleView), "VIP会员");
        TitleView titleView = (TitleView) m6964a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        XTextView rightText = titleView.getRightText();
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        rightText.setTextColor(activity.getResources().getColor(R.color.color_text_white));
        ((TitleView) m6964a(C5205R.C5207id.titleView)).m11733a("充值记录", new View$OnClickListenerC6446g());
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$initTitle$1", "Landroid/view/View$OnClickListener;", "onClick", "", "v", "Landroid/view/View;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$g */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6446g implements View.OnClickListener {
        View$OnClickListenerC6446g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            VipBuyRecordActivity.m6974a(VipDetailActivity4.this.activity, VipBuyRecordActivity.f32246a);
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$getData$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$b */
    /* loaded from: classes2.dex */
    public static final class C6441b extends AbsHttpCallback {
        C6441b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("package"), VipListsModel.class);
                VipDetailActivity4.this.m6951a(JSONUtil.m12168b(result.getDataStr("ad"), Ad2.class));
                if (b != null && (!b.isEmpty())) {
                    VipDetailActivity4.this.m6947b(b);
                }
                VipDetailActivity4.this.setStatusComplete();
            } else {
                VipDetailActivity4.this.setStatusNetworkError();
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            ((XRefreshLayout) VipDetailActivity4.this.m6964a(C5205R.C5207id.refreshLayout)).mo5826q();
        }
    }

    /* renamed from: i */
    private final void m6940i() {
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        a.m11196h(userInfo2.getIs_vip(), new C6441b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6963a(int i, String str, String str2, int i2) {
        Button tv_submit = (Button) m6964a(C5205R.C5207id.tv_submit);
        Intrinsics.checkExpressionValueIsNotNull(tv_submit, "tv_submit");
        tv_submit.setEnabled(false);
        showDialog("加载中..");
        HttpHelper2.m11293a().m11287a(i, str, i2, new C6448i(str2));
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$submit$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$i */
    /* loaded from: classes2.dex */
    public static final class C6448i extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ String f32266b;

        C6448i(String str) {
            this.f32266b = str;
        }

        /* JADX WARN: Type inference failed for: r6v4, types: [T, com.niming.weipa.model.BuyVipModel] */
        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = (BuyVipModel) JSONUtil.m12169a(result.getData(), BuyVipModel.class);
                VipDetailActivity4.this.m6961a((BuyVipModel) objectRef.element);
                BuyVipModel c = VipDetailActivity4.this.m6946c();
                if (c != null) {
                    c.setPrice(this.f32266b);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.type = ");
                BuyVipModel model = (BuyVipModel) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                sb.append(model.getType());
                LogUtils.m31413b(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("buyVipModel.link = ");
                BuyVipModel model2 = (BuyVipModel) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(model2, "model");
                sb2.append(model2.getLink());
                LogUtils.m31413b(sb2.toString());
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
                                        vipDetailActivity4.m6949b(model5);
                                        BuyVipModel model6 = (BuyVipModel) objectRef.element;
                                        Intrinsics.checkExpressionValueIsNotNull(model6, "model");
                                        VipDetailActivity4.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(model6.getLink())));
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    ToastUtils.m30052a("購買成功 - -", new Object[0]);
                                }
                            }
                        } else if (type.equals("wechat")) {
                            ToastUtils.m30052a("尚未开通", new Object[0]);
                        }
                    } else if (type.equals("alipay")) {
                        AlipayManager a = AlipayManager.m12496a();
                        BuyVipModel model7 = (BuyVipModel) objectRef.element;
                        Intrinsics.checkExpressionValueIsNotNull(model7, "model");
                        a.m12495a(model7.getLink(), VipDetailActivity4.this.activity, new C6449a(objectRef));
                    }
                }
            } else {
                VipDetailActivity4 vipDetailActivity42 = VipDetailActivity4.this;
                String message = result.getMessage();
                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                vipDetailActivity42.m6952a(message);
            }
        }

        /* compiled from: VipDetailActivity4.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$submit$1$onSuccess$1", "Lcom/monter/alipay/AlipayManager$Result;", C1708j.f11548c, "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$i$a */
        /* loaded from: classes2.dex */
        public static final class C6449a implements AlipayManager.AbstractC5034a {

            /* renamed from: a */
            final /* synthetic */ Ref.ObjectRef f32267a;

            C6449a(Ref.ObjectRef objectRef) {
                this.f32267a = objectRef;
            }

            @Override // com.monter.alipay.AlipayManager.AbstractC5034a
            /* renamed from: a */
            public void mo6838a(@Nullable String str) {
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.link = ");
                BuyVipModel model = (BuyVipModel) this.f32267a.element;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                sb.append(model.getLink());
                LogUtils.m31413b(sb.toString());
                if (CommonUtils.m6533a().m6531a(str, "resultStatus=\\{(.+?)\\}").equals("9000")) {
                    ToastUtils.m30045b("支付成功，尽情玩耍吧！", new Object[0]);
                } else {
                    ToastUtils.m30045b("支付未完成", new Object[0]);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            VipDetailActivity4.this.dismissDialog();
            Button tv_submit = (Button) VipDetailActivity4.this.m6964a(C5205R.C5207id.tv_submit);
            Intrinsics.checkExpressionValueIsNotNull(tv_submit, "tv_submit");
            tv_submit.setEnabled(true);
        }
    }

    /* compiled from: VipDetailActivity4.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/VipDetailActivity4$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity4$h */
    /* loaded from: classes2.dex */
    public static final class C6447h implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C6447h() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6952a(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6764a(str, "好的");
        a.m6767a(new C6447h());
        a.m6769a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m6949b(BuyVipModel buyVipModel) {
        PayWaitingActivity.C6435a aVar = PayWaitingActivity.f32242a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m6977a(activity, buyVipModel);
    }
}
