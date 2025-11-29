package com.niming.weipa.p298ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PayWaitingActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/PayWaitingActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "getViewRes", "", "initListener", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderUI", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.PayWaitingActivity */
/* loaded from: classes2.dex */
public final class PayWaitingActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6435a f32242a = new C6435a(null);
    @Nullable

    /* renamed from: b */
    private BuyVipModel f32243b;

    /* renamed from: c */
    private HashMap f32244c;

    @JvmStatic
    /* renamed from: a */
    public static final void m6984a(@NotNull Context context, @NotNull BuyVipModel buyVipModel) {
        f32242a.m6977a(context, buyVipModel);
    }

    /* renamed from: a */
    public View m6985a(int i) {
        if (this.f32244c == null) {
            this.f32244c = new HashMap();
        }
        View view = (View) this.f32244c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32244c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m6980b() {
        HashMap hashMap = this.f32244c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_pay_wait;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayWaitingActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.PayWaitingActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6436b extends Lambda implements Function1<Button, Unit> {
        C6436b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Button button) {
            m6976a(button);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m6976a(Button button) {
            VipBuyRecordActivity.m6974a(PayWaitingActivity.this.activity, VipBuyRecordActivity.f32246a);
            PayWaitingActivity.this.finish();
        }
    }

    @Nullable
    /* renamed from: a */
    public final BuyVipModel m6986a() {
        return this.f32243b;
    }

    /* renamed from: a */
    public final void m6983a(@Nullable BuyVipModel buyVipModel) {
        this.f32243b = buyVipModel;
    }

    /* compiled from: PayWaitingActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/PayWaitingActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.PayWaitingActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6435a {
        private C6435a() {
        }

        public /* synthetic */ C6435a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m6977a(@NotNull Context context, @NotNull BuyVipModel buyVipModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(buyVipModel, "buyVipModel");
            Intent intent = new Intent(context, PayWaitingActivity.class);
            intent.putExtra("buyVipModel", buyVipModel);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("buyVipModel");
        if (serializableExtra != null) {
            this.f32243b = (BuyVipModel) serializableExtra;
            initTitle((TitleView) m6985a(C5205R.C5207id.titleView));
            m6978d();
            m6979c();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.BuyVipModel");
    }

    /* renamed from: c */
    private final void m6979c() {
        C6545i.m6557a((Button) m6985a(C5205R.C5207id.btnChargeHistory), 0L, new C6436b(), 1, null);
    }

    /* renamed from: d */
    private final void m6978d() {
        BuyVipModel.OrderInfoBean order_info;
        BuyVipModel.OrderInfoBean order_info2;
        BuyVipModel.OrderInfoBean order_info3;
        BuyVipModel.OrderInfoBean order_info4;
        TextView tvAddress = (TextView) m6985a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("¥ ");
        BuyVipModel buyVipModel = this.f32243b;
        String str = null;
        sb.append(buyVipModel != null ? buyVipModel.getPrice() : null);
        tvAddress.setText(sb.toString());
        TextView tvChargeContent = (TextView) m6985a(C5205R.C5207id.tvChargeContent);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeContent, "tvChargeContent");
        BuyVipModel buyVipModel2 = this.f32243b;
        tvChargeContent.setText((buyVipModel2 == null || (order_info4 = buyVipModel2.getOrder_info()) == null) ? null : order_info4.getTitle());
        TextView tvChargeType = (TextView) m6985a(C5205R.C5207id.tvChargeType);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeType, "tvChargeType");
        BuyVipModel buyVipModel3 = this.f32243b;
        tvChargeType.setText((buyVipModel3 == null || (order_info3 = buyVipModel3.getOrder_info()) == null) ? null : order_info3.getPay_type());
        TextView tvTradingTime = (TextView) m6985a(C5205R.C5207id.tvTradingTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTradingTime, "tvTradingTime");
        BuyVipModel buyVipModel4 = this.f32243b;
        tvTradingTime.setText((buyVipModel4 == null || (order_info2 = buyVipModel4.getOrder_info()) == null) ? null : order_info2.getCreated_at());
        TextView tvOrderSn = (TextView) m6985a(C5205R.C5207id.tvOrderSn);
        Intrinsics.checkExpressionValueIsNotNull(tvOrderSn, "tvOrderSn");
        BuyVipModel buyVipModel5 = this.f32243b;
        if (!(buyVipModel5 == null || (order_info = buyVipModel5.getOrder_info()) == null)) {
            str = order_info.getOrder_sn();
        }
        tvOrderSn.setText(str);
    }
}
