package com.niming.weipa.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.utils.i;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/ui/vip/PayWaitingActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "getViewRes", "", "initListener", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderUI", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PayWaitingActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @Nullable
    private BuyVipModel o0;
    private HashMap p0;

    /* compiled from: PayWaitingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull BuyVipModel buyVipModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(buyVipModel, "buyVipModel");
            Intent intent = new Intent(context, PayWaitingActivity.class);
            intent.putExtra("buyVipModel", buyVipModel);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayWaitingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<Button, Unit> {
        b() {
            super(1);
        }

        public final void a(Button button) {
            VipBuyRecordActivity.a(((com.niming.framework.base.BaseActivity) PayWaitingActivity.this).activity, VipBuyRecordActivity.r0);
            PayWaitingActivity.this.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Button button) {
            a(button);
            return Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull BuyVipModel buyVipModel) {
        q0.a(context, buyVipModel);
    }

    private final void d() {
        i.a((Button) a(R.id.btnChargeHistory), 0L, new b(), 1, null);
    }

    private final void g() {
        BuyVipModel.OrderInfoBean order_info;
        BuyVipModel.OrderInfoBean order_info2;
        BuyVipModel.OrderInfoBean order_info3;
        BuyVipModel.OrderInfoBean order_info4;
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("¥ ");
        BuyVipModel buyVipModel = this.o0;
        String str = null;
        sb.append(buyVipModel != null ? buyVipModel.getPrice() : null);
        tvAddress.setText(sb.toString());
        TextView tvChargeContent = (TextView) a(R.id.tvChargeContent);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeContent, "tvChargeContent");
        BuyVipModel buyVipModel2 = this.o0;
        tvChargeContent.setText((buyVipModel2 == null || (order_info4 = buyVipModel2.getOrder_info()) == null) ? null : order_info4.getTitle());
        TextView tvChargeType = (TextView) a(R.id.tvChargeType);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeType, "tvChargeType");
        BuyVipModel buyVipModel3 = this.o0;
        tvChargeType.setText((buyVipModel3 == null || (order_info3 = buyVipModel3.getOrder_info()) == null) ? null : order_info3.getPay_type());
        TextView tvTradingTime = (TextView) a(R.id.tvTradingTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTradingTime, "tvTradingTime");
        BuyVipModel buyVipModel4 = this.o0;
        tvTradingTime.setText((buyVipModel4 == null || (order_info2 = buyVipModel4.getOrder_info()) == null) ? null : order_info2.getCreated_at());
        TextView tvOrderSn = (TextView) a(R.id.tvOrderSn);
        Intrinsics.checkExpressionValueIsNotNull(tvOrderSn, "tvOrderSn");
        BuyVipModel buyVipModel5 = this.o0;
        if (!(buyVipModel5 == null || (order_info = buyVipModel5.getOrder_info()) == null)) {
            str = order_info.getOrder_sn();
        }
        tvOrderSn.setText(str);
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

    @Nullable
    public final BuyVipModel c() {
        return this.o0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_pay_wait;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("buyVipModel");
        if (serializableExtra != null) {
            this.o0 = (BuyVipModel) serializableExtra;
            initTitle((TitleView) a(R.id.titleView));
            g();
            d();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.BuyVipModel");
    }

    public final void a(@Nullable BuyVipModel buyVipModel) {
        this.o0 = buyVipModel;
    }
}
