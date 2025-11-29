package com.niming.weipa.p274ui.vip.widget;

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
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.monter.alipay.AlipayManager;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aJ\b\u0010\u001d\u001a\u00020\u0006H\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\u0010\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001aH\u0002J\b\u0010%\u001a\u00020\u001fH\u0014R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/widget/VipDetail3Item;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VipListsModel;", "context", "Landroid/content/Context;", "order_type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "clickAble", "", "getClickAble", "()Z", "setClickAble", "(Z)V", "countDownTimer", "Landroid/os/CountDownTimer;", "getCountDownTimer", "()Landroid/os/CountDownTimer;", "setCountDownTimer", "(Landroid/os/CountDownTimer;)V", "getOrder_type", "()I", "setOrder_type", "(I)V", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "initView", "", "renderFishCounterDown", "countDown", "Lcom/niming/weipa/model/CountDown;", "showErrorPay", NotificationCompat.f2839al, "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item */
/* loaded from: classes2.dex */
public final class VipDetail3Item extends BaseAdapterView<VipListsModel> {

    /* renamed from: a */
    private boolean f28902a;
    @Nullable

    /* renamed from: b */
    private CountDownTimer f28903b;

    /* renamed from: c */
    private int f28904c;

    /* renamed from: d */
    private HashMap f28905d;

    /* renamed from: a */
    public View m6673a(int i) {
        if (this.f28905d == null) {
            this.f28905d = new HashMap();
        }
        View view = (View) this.f28905d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28905d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6674a() {
        HashMap hashMap = this.f28905d;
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
        this.f28902a = true;
    }

    /* renamed from: b */
    public static final /* synthetic */ VipListsModel m6664b(VipDetail3Item vipDetail3Item) {
        return (VipListsModel) vipDetail3Item.data;
    }

    public final boolean getClickAble() {
        return this.f28902a;
    }

    public final void setClickAble(boolean z) {
        this.f28902a = z;
    }

    @Nullable
    public final CountDownTimer getCountDownTimer() {
        return this.f28903b;
    }

    public final void setCountDownTimer(@Nullable CountDownTimer countDownTimer) {
        this.f28903b = countDownTimer;
    }

    public final int getOrder_type() {
        return this.f28904c;
    }

    public final void setOrder_type(int i) {
        this.f28904c = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipDetail3Item(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f28904c = i;
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5442a implements View.OnClickListener {
        View$OnClickListenerC5442a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter adapter = VipDetail3Item.this.adapter;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            for (T item : adapter.getData()) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                int id = item.getId();
                VipListsModel data = VipDetail3Item.m6664b(VipDetail3Item.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                item.setSelected(id == data.getId());
            }
            VipDetail3Item.this.adapter.notifyDataSetChanged();
            String a = JSONUtil.m9780a(VipDetail3Item.m6664b(VipDetail3Item.this));
            VipPayTypeDialogFragment2.C5550a aVar = new VipPayTypeDialogFragment2.C5550a();
            VipListsModel data2 = VipDetail3Item.m6664b(VipDetail3Item.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            aVar.m6214b(data2.getPrice()).m6217a(a).m6221a().m6228a(new C54431()).m6225c((Activity) VipDetail3Item.this.context);
        }

        /* compiled from: VipDetail3Item.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3936d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, m3935k = 3, m3934mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a$1 */
        /* loaded from: classes2.dex */
        static final class C54431 implements VipPayTypeDialogFragment2.AbstractC5551b {
            C54431() {
            }

            @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.AbstractC5551b
            /* renamed from: a */
            public final void mo6207a(final VipPayTypeDialogFragment2 vipPayTypeDialogFragment2, int i, String str) {
                if (VipDetail3Item.this.getClickAble()) {
                    VipDetail3Item.this.setClickAble(false);
                    FireBaseUtil.m6407a().m6404a("VIP充值-点击立即支付");
                    HttpHelper2.m8877a().m8874a(i, str, VipDetail3Item.this.getOrder_type(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.vip.widget.VipDetail3Item.a.1.1
                        @Override // com.niming.weipa.p272d.AbsHttpCallback
                        protected void onSuccess(@NotNull Result result) {
                            Intrinsics.checkParameterIsNotNull(result, "result");
                            VipDetail3Item.this.setClickAble(true);
                            vipPayTypeDialogFragment2.dismissAllowingStateLoss();
                            if (result.isOk()) {
                                BuyVipModel buyVipModel = (BuyVipModel) JSONUtil.m9779a(result.getData(), BuyVipModel.class);
                                StringBuilder sb = new StringBuilder();
                                sb.append("payment_type = ");
                                Intrinsics.checkExpressionValueIsNotNull(buyVipModel, "buyVipModel");
                                sb.append(buyVipModel.getType());
                                LogUtils.m27671b(sb.toString());
                                LogUtils.m27671b("buyVipModel.link = " + buyVipModel.getLink());
                                String type = buyVipModel.getType();
                                if (type != null) {
                                    int hashCode = type.hashCode();
                                    if (hashCode != -1414960566) {
                                        if (hashCode != -791770330) {
                                            if (hashCode != 116079 || !type.equals("url")) {
                                                return;
                                            }
                                            if (buyVipModel.getJump()) {
                                                try {
                                                    VipDetail3Item.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(buyVipModel.getLink())));
                                                } catch (Exception unused) {
                                                }
                                            } else {
                                                ToastUtils.m26594a("購買成功 - -", new Object[0]);
                                                Context context = VipDetail3Item.this.context;
                                                if (context != null) {
                                                    ((Activity) context).finish();
                                                    return;
                                                }
                                                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                                            }
                                        } else if (type.equals("wechat")) {
                                            ToastUtils.m26594a("尚未开通", new Object[0]);
                                        }
                                    } else if (type.equals("alipay")) {
                                        AlipayManager a = AlipayManager.m10084a();
                                        String link = buyVipModel.getLink();
                                        Context context2 = VipDetail3Item.this.context;
                                        if (context2 != null) {
                                            a.m10083a(link, (Activity) context2, new C5445a(buyVipModel));
                                            return;
                                        }
                                        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                                    }
                                }
                            } else {
                                VipDetail3Item vipDetail3Item = VipDetail3Item.this;
                                String message = result.getMessage();
                                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                                vipDetail3Item.m6666a(message);
                            }
                        }

                        /* compiled from: VipDetail3Item.kt */
                        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3936d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$initView$1$1$1$onSuccess$1", "Lcom/monter/alipay/AlipayManager$Result;", C1496j.f10018c, "", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
                        /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$a$1$1$a */
                        /* loaded from: classes2.dex */
                        public static final class C5445a implements AlipayManager.AbstractC4645a {

                            /* renamed from: b */
                            final /* synthetic */ BuyVipModel f28911b;

                            C5445a(BuyVipModel buyVipModel) {
                                this.f28911b = buyVipModel;
                            }

                            @Override // com.monter.alipay.AlipayManager.AbstractC4645a
                            /* renamed from: a */
                            public void mo6662a(@Nullable String str) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("buyVipModel.link = ");
                                BuyVipModel buyVipModel = this.f28911b;
                                Intrinsics.checkExpressionValueIsNotNull(buyVipModel, "buyVipModel");
                                sb.append(buyVipModel.getLink());
                                LogUtils.m27671b(sb.toString());
                                if (StringsKt.equals$default(VipDetail3Item.this.m6665a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null)) {
                                    ToastUtils.m26588b("支付成功，尽情玩耍吧！", new Object[0]);
                                } else {
                                    ToastUtils.m26588b("支付未完成", new Object[0]);
                                }
                            }
                        }

                        @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                        public void onFinish() {
                            super.onFinish();
                            VipDetail3Item.this.setClickAble(true);
                        }
                    });
                }
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ConstraintLayout) m6673a(C4800R.C4802id.cardRoot)).setOnClickListener(new View$OnClickListenerC5442a());
    }

    @Nullable
    /* renamed from: a */
    public final String m6665a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3936d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$c */
    /* loaded from: classes2.dex */
    public static final class C5447c implements NoticeAppDialogFragment.AbstractC5464a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
        /* renamed from: a */
        public void mo6587a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
        /* renamed from: b */
        public void mo6586b() {
        }

        C5447c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6666a(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6590a(str, "好的");
        a.m6593a(new C5447c());
        a.m6588c((Activity) this.context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvCardType = (TextView) m6673a(C4800R.C4802id.tvCardType);
        Intrinsics.checkExpressionValueIsNotNull(tvCardType, "tvCardType");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvCardType.setText(((VipListsModel) data).getTitle());
        TextView tvCardDay = (TextView) m6673a(C4800R.C4802id.tvCardDay);
        Intrinsics.checkExpressionValueIsNotNull(tvCardDay, "tvCardDay");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvCardDay.setText(((VipListsModel) data2).getRemark());
        TextView tvCardPrice = (TextView) m6673a(C4800R.C4802id.tvCardPrice);
        Intrinsics.checkExpressionValueIsNotNull(tvCardPrice, "tvCardPrice");
        StringBuilder sb = new StringBuilder();
        sb.append("¥");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        sb.append(((VipListsModel) data3).getPrice());
        tvCardPrice.setText(sb.toString());
        TextView tvRemark = (TextView) m6673a(C4800R.C4802id.tvRemark);
        Intrinsics.checkExpressionValueIsNotNull(tvRemark, "tvRemark");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tvRemark.setText(((VipListsModel) data4).getIntro());
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        if (TextUtils.isEmpty(((VipListsModel) data5).getMark())) {
            TextView tvLabel = (TextView) m6673a(C4800R.C4802id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel, "tvLabel");
            tvLabel.setVisibility(4);
        } else {
            TextView tvLabel2 = (TextView) m6673a(C4800R.C4802id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel2, "tvLabel");
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            tvLabel2.setText(((VipListsModel) data6).getMark());
            TextView tvLabel3 = (TextView) m6673a(C4800R.C4802id.tvLabel);
            Intrinsics.checkExpressionValueIsNotNull(tvLabel3, "tvLabel");
            tvLabel3.setVisibility(0);
        }
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        m6672a(((VipListsModel) data7).getCountdown());
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        if (((VipListsModel) data8).isSelected()) {
            ((ConstraintLayout) m6673a(C4800R.C4802id.cardRoot)).setBackgroundResource(R.drawable.shape_color_text_dark_blue_line_r6);
        } else {
            ((ConstraintLayout) m6673a(C4800R.C4802id.cardRoot)).setBackgroundResource(R.drawable.shape_color_text_dark_two_r6);
        }
    }

    /* renamed from: a */
    public final void m6672a(@Nullable CountDown countDown) {
        if (countDown == null) {
            LinearLayout llFishUserContainer = (LinearLayout) m6673a(C4800R.C4802id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer, "llFishUserContainer");
            llFishUserContainer.setVisibility(8);
        } else if (countDown.getTime() < 0) {
            LinearLayout llFishUserContainer2 = (LinearLayout) m6673a(C4800R.C4802id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer2, "llFishUserContainer");
            llFishUserContainer2.setVisibility(8);
        } else {
            LinearLayout llFishUserContainer3 = (LinearLayout) m6673a(C4800R.C4802id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer3, "llFishUserContainer");
            llFishUserContainer3.setVisibility(0);
            TextView tvFishIntro = (TextView) m6673a(C4800R.C4802id.tvFishIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvFishIntro, "tvFishIntro");
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            CountDown countdown = ((VipListsModel) data).getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "data.countdown");
            tvFishIntro.setText(countdown.getIntro());
            StringBuilder sb = new StringBuilder();
            sb.append("time = ");
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            CountDown countdown2 = ((VipListsModel) data2).getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown2, "data.countdown");
            sb.append(countdown2.getTime());
            LogUtils.m27671b(sb.toString());
            if (this.f28903b == null) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                CountDown countdown3 = ((VipListsModel) data3).getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown3, "data.countdown");
                this.f28903b = new CountDownTimerC5446b(countdown3.getTime(), 1000L).start();
            }
        }
    }

    /* compiled from: VipDetail3Item.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/ui/vip/widget/VipDetail3Item$renderFishCounterDown$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.widget.VipDetail3Item$b */
    /* loaded from: classes2.dex */
    public static final class CountDownTimerC5446b extends CountDownTimer {
        CountDownTimerC5446b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            String a = TimeUtil.m6331a(((int) j) / 1000);
            TextView tvFishTimeDown = (TextView) VipDetail3Item.this.m6673a(C4800R.C4802id.tvFishTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvFishTimeDown, "tvFishTimeDown");
            tvFishTimeDown.setText(a + " 后恢复原价");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LinearLayout llFishUserContainer = (LinearLayout) VipDetail3Item.this.m6673a(C4800R.C4802id.llFishUserContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishUserContainer, "llFishUserContainer");
            llFishUserContainer.setVisibility(8);
        }
    }
}
