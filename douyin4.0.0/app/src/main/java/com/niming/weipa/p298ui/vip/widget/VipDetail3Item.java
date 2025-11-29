package com.niming.weipa.p298ui.vip.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.monter.alipay.AlipayManager;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.PayWaitingActivity;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipDetail3Item.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0017\u001a\u00020\u0006H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/widget/VipDetail3Item;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VipListsModel;", "context", "Landroid/content/Context;", "order_type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "countDownTimer", "Landroid/os/CountDownTimer;", "getCountDownTimer", "()Landroid/os/CountDownTimer;", "setCountDownTimer", "(Landroid/os/CountDownTimer;)V", "getOrder_type", "()I", "setOrder_type", "(I)V", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "initView", "", "intentPayWait", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "renderFishCounterDown", "countDown", "Lcom/niming/weipa/model/CountDown;", "showErrorPay", NotificationCompat.f4170an, "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item */
/* loaded from: classes2.dex */
public final class VipDetail3Item extends BaseAdapterView<VipListsModel> {
    @Nullable

    /* renamed from: a */
    private CountDownTimer f32389a;

    /* renamed from: b */
    private int f32390b;

    /* renamed from: c */
    private HashMap f32391c;

    /* renamed from: a */
    public View m6851a(int i) {
        if (this.f32391c == null) {
            this.f32391c = new HashMap();
        }
        View view = (View) this.f32391c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32391c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6852a() {
        HashMap hashMap = this.f32391c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vipdetail_item;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipDetail3Item(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ VipListsModel m6840b(VipDetail3Item vipDetail3Item) {
        return (VipListsModel) vipDetail3Item.data;
    }

    @Nullable
    public final CountDownTimer getCountDownTimer() {
        return this.f32389a;
    }

    public final void setCountDownTimer(@Nullable CountDownTimer countDownTimer) {
        this.f32389a = countDownTimer;
    }

    public final int getOrder_type() {
        return this.f32390b;
    }

    public final void setOrder_type(int i) {
        this.f32390b = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipDetail3Item(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32390b = i;
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6478a implements View.OnClickListener {
        View$OnClickListenerC6478a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter adapter = VipDetail3Item.this.adapter;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            for (T item : adapter.getData()) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                int id = item.getId();
                VipListsModel data = VipDetail3Item.m6840b(VipDetail3Item.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                item.setSelected(id == data.getId());
            }
            VipDetail3Item.this.adapter.notifyDataSetChanged();
            String a = JSONUtil.m12170a(VipDetail3Item.m6840b(VipDetail3Item.this));
            VipPayTypeDialogFragment2.C6609a aVar = new VipPayTypeDialogFragment2.C6609a();
            VipListsModel data2 = VipDetail3Item.m6840b(VipDetail3Item.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            aVar.m6167b(data2.getPrice()).m6170a(a).m6174a().m6181a(new C64791()).m6185a((Activity) VipDetail3Item.this.context);
        }

        /* compiled from: VipDetail3Item.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a$1 */
        /* loaded from: classes2.dex */
        static final class C64791 implements VipPayTypeDialogFragment2.AbstractC6610b {
            C64791() {
            }

            @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.AbstractC6610b
            /* renamed from: a */
            public final void mo6160a(final VipPayTypeDialogFragment2 dialog, int i, String str) {
                Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
                View e = dialog.m6176e();
                Intrinsics.checkExpressionValueIsNotNull(e, "dialog.tvPay");
                e.setEnabled(false);
                FireBaseUtil.m6459a().m6456a("VIP充值-点击立即支付");
                HttpHelper2.m11293a().m11287a(i, str, VipDetail3Item.this.getOrder_type(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.vip.widget.VipDetail3Item.a.1.1
                    @Override // com.niming.weipa.p296d.AbsHttpCallback
                    protected void onSuccess(@NotNull Result result) {
                        Intrinsics.checkParameterIsNotNull(result, "result");
                        dialog.dismissAllowingStateLoss();
                        if (result.isOk()) {
                            BuyVipModel buyVipModel = (BuyVipModel) JSONUtil.m12169a(result.getData(), BuyVipModel.class);
                            if (buyVipModel != null) {
                                VipListsModel data = VipDetail3Item.m6840b(VipDetail3Item.this);
                                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                                buyVipModel.setPrice(data.getPrice());
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("buyVipModel.type = ");
                            Intrinsics.checkExpressionValueIsNotNull(buyVipModel, "buyVipModel");
                            sb.append(buyVipModel.getType());
                            LogUtils.m31413b(sb.toString());
                            LogUtils.m31413b("buyVipModel.link = " + buyVipModel.getLink());
                            String type = buyVipModel.getType();
                            if (type != null) {
                                int hashCode = type.hashCode();
                                if (hashCode != -1414960566) {
                                    if (hashCode != -791770330) {
                                        if (hashCode != 116079 || !type.equals("url")) {
                                            return;
                                        }
                                        if (Intrinsics.areEqual(buyVipModel.getJump(), "y")) {
                                            try {
                                                VipDetail3Item.this.m6850a(buyVipModel);
                                                VipDetail3Item.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(buyVipModel.getLink())));
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            ToastUtils.m30052a("购买成功 - -", new Object[0]);
                                            Context context = VipDetail3Item.this.context;
                                            if (context != null) {
                                                ((Activity) context).finish();
                                                return;
                                            }
                                            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                                        }
                                    } else if (type.equals("wechat")) {
                                        ToastUtils.m30052a("尚未开通", new Object[0]);
                                    }
                                } else if (type.equals("alipay")) {
                                    AlipayManager a = AlipayManager.m12496a();
                                    String link = buyVipModel.getLink();
                                    Context context2 = VipDetail3Item.this.context;
                                    if (context2 != null) {
                                        a.m12495a(link, (Activity) context2, new C6481a(buyVipModel));
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                                }
                            }
                        } else {
                            VipDetail3Item vipDetail3Item = VipDetail3Item.this;
                            String message = result.getMessage();
                            Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                            vipDetail3Item.m6842a(message);
                        }
                    }

                    /* compiled from: VipDetail3Item.kt */
                    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$initView$1$1$1$onSuccess$1", "Lcom/monter/alipay/AlipayManager$Result;", C1708j.f11548c, "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
                    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a$1$1$a */
                    /* loaded from: classes2.dex */
                    public static final class C6481a implements AlipayManager.AbstractC5034a {

                        /* renamed from: b */
                        final /* synthetic */ BuyVipModel f32397b;

                        C6481a(BuyVipModel buyVipModel) {
                            this.f32397b = buyVipModel;
                        }

                        @Override // com.monter.alipay.AlipayManager.AbstractC5034a
                        /* renamed from: a */
                        public void mo6838a(@Nullable String str) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("buyVipModel.link = ");
                            BuyVipModel buyVipModel = this.f32397b;
                            Intrinsics.checkExpressionValueIsNotNull(buyVipModel, "buyVipModel");
                            sb.append(buyVipModel.getLink());
                            LogUtils.m31413b(sb.toString());
                            if (StringsKt.equals$default(VipDetail3Item.this.m6841a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null)) {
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
                    }
                });
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ConstraintLayout) m6851a(C5205R.C5207id.cardRoot)).setOnClickListener(new View$OnClickListenerC6478a());
    }

    @Nullable
    /* renamed from: a */
    public final String m6841a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6850a(BuyVipModel buyVipModel) {
        PayWaitingActivity.C6435a aVar = PayWaitingActivity.f32242a;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        aVar.m6977a(context, buyVipModel);
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$c */
    /* loaded from: classes2.dex */
    public static final class C6483c implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C6483c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6842a(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6764a(str, "好的");
        a.m6767a(new C6483c());
        a.m6769a((Activity) this.context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvCardType = (TextView) m6851a(C5205R.C5207id.tvCardType);
        Intrinsics.checkExpressionValueIsNotNull(tvCardType, "tvCardType");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvCardType.setText(((VipListsModel) data).getTitle());
        TextView tvCardDay = (TextView) m6851a(C5205R.C5207id.tvCardDay);
        Intrinsics.checkExpressionValueIsNotNull(tvCardDay, "tvCardDay");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvCardDay.setText(((VipListsModel) data2).getRemark());
        TextView tvCardPrice = (TextView) m6851a(C5205R.C5207id.tvCardPrice);
        Intrinsics.checkExpressionValueIsNotNull(tvCardPrice, "tvCardPrice");
        StringBuilder sb = new StringBuilder();
        sb.append("¥");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        sb.append(((VipListsModel) data3).getPrice());
        tvCardPrice.setText(sb.toString());
        TextView tvRemark = (TextView) m6851a(C5205R.C5207id.tvRemark);
        Intrinsics.checkExpressionValueIsNotNull(tvRemark, "tvRemark");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tvRemark.setText(((VipListsModel) data4).getIntro());
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        if (TextUtils.isEmpty(((VipListsModel) data5).getMark())) {
            TextView tvLabel = (TextView) m6851a(C5205R.C5207id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel, "tvLabel");
            tvLabel.setVisibility(4);
        } else {
            TextView tvLabel2 = (TextView) m6851a(C5205R.C5207id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel2, "tvLabel");
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            tvLabel2.setText(((VipListsModel) data6).getMark());
            TextView tvLabel3 = (TextView) m6851a(C5205R.C5207id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel3, "tvLabel");
            tvLabel3.setVisibility(0);
        }
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        m6849a(((VipListsModel) data7).getCountdown());
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        if (((VipListsModel) data8).isSelected()) {
            ((ConstraintLayout) m6851a(C5205R.C5207id.cardRoot)).setBackgroundResource(R.drawable.shape_color_text_dark_blue_line_r6);
        } else {
            ((ConstraintLayout) m6851a(C5205R.C5207id.cardRoot)).setBackgroundResource(R.drawable.shape_color_text_dark_two_r6);
        }
    }

    /* renamed from: a */
    public final void m6849a(@Nullable CountDown countDown) {
        if (countDown == null) {
            LinearLayout llFishUserContainer = (LinearLayout) m6851a(C5205R.C5207id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer, "llFishUserContainer");
            llFishUserContainer.setVisibility(8);
        } else if (countDown.getCountdown_time() < 0) {
            LinearLayout llFishUserContainer2 = (LinearLayout) m6851a(C5205R.C5207id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer2, "llFishUserContainer");
            llFishUserContainer2.setVisibility(8);
        } else {
            LinearLayout llFishUserContainer3 = (LinearLayout) m6851a(C5205R.C5207id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer3, "llFishUserContainer");
            llFishUserContainer3.setVisibility(0);
            TextView tvFishIntro = (TextView) m6851a(C5205R.C5207id.tvFishIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvFishIntro, "tvFishIntro");
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            CountDown countdown = ((VipListsModel) data).getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "data.countdown");
            tvFishIntro.setText(countdown.getCountdown_intro());
            StringBuilder sb = new StringBuilder();
            sb.append("time = ");
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            CountDown countdown2 = ((VipListsModel) data2).getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown2, "data.countdown");
            sb.append(countdown2.getCountdown_time());
            LogUtils.m31413b(sb.toString());
            if (this.f32389a == null) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                CountDown countdown3 = ((VipListsModel) data3).getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown3, "data.countdown");
                this.f32389a = new CountDownTimerC6482b(countdown3.getCountdown_time(), 1000L).start();
            }
        }
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$renderFishCounterDown$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$b */
    /* loaded from: classes2.dex */
    public static final class CountDownTimerC6482b extends CountDownTimer {
        CountDownTimerC6482b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            String a = TimeUtil.m6625a(j / 1000);
            TextView tvTimeDown = (TextView) VipDetail3Item.this.m6851a(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setText(a + " 后恢复原价");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LinearLayout llFishUserContainer = (LinearLayout) VipDetail3Item.this.m6851a(C5205R.C5207id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer, "llFishUserContainer");
            llFishUserContainer.setVisibility(8);
        }
    }
}
