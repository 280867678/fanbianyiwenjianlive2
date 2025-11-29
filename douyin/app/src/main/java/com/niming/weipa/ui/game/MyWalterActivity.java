package com.niming.weipa.ui.game;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.monter.alipay.a;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.vip.DiamondDetailDetailActivity;
import com.niming.weipa.ui.vip.PayWaitingActivity;
import com.niming.weipa.ui.vip.VipBuyRecordActivity;
import com.niming.weipa.ui.vip.widget.PayTypeView;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyWalterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020\u0016J\b\u0010 \u001a\u00020\u0016H\u0002J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0006\u0010(\u001a\u00020\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\nH\u0002J\u000e\u0010+\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010,\u001a\u00020\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/game/MyWalterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;)V", "balance", "", "getBalance", "()Ljava/lang/String;", "setBalance", "(Ljava/lang/String;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "buy", "", "data", "Lcom/niming/weipa/model/VipListsModel;", "paymentId", "getSubUtilSimple", "soap", "rgex", "getViewRes", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "showErrorPay", NotificationCompat.n0, "showPayDialog", "vipLists", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MyWalterActivity extends BaseActivity {
    public static final a s0 = new a(null);
    @NotNull
    public com.niming.weipa.ui.vip.b.d o0;
    @Nullable
    private BuyVipModel p0;
    @NotNull
    private String q0 = "0";
    private HashMap r0;

    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull String balance) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(balance, "balance");
            Intent intent = new Intent(context, MyWalterActivity.class);
            intent.putExtra("balance", balance);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/game/MyWalterActivity$buy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VipListsModel f8769b;

        /* compiled from: MyWalterActivity.kt */
        /* loaded from: classes2.dex */
        public static final class a implements a.b {
            a() {
            }

            @Override // com.monter.alipay.a.b
            public void a(@Nullable String str) {
                boolean equals$default;
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.link = ");
                BuyVipModel g = MyWalterActivity.this.g();
                sb.append(g != null ? g.getLink() : null);
                objArr[0] = sb.toString();
                LogUtils.b(objArr);
                equals$default = StringsKt__StringsJVMKt.equals$default(MyWalterActivity.this.a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null);
                if (equals$default) {
                    ToastUtils.b("支付成功，尽情玩耍吧！", new Object[0]);
                } else {
                    ToastUtils.b("支付未完成", new Object[0]);
                }
            }
        }

        b(VipListsModel vipListsModel) {
            this.f8769b = vipListsModel;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            MyWalterActivity.this.dismissDialog();
            TextView tvMakeSure = (TextView) MyWalterActivity.this.a(R.id.tvMakeSure);
            Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
            tvMakeSure.setEnabled(true);
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MyWalterActivity.this.a((BuyVipModel) com.niming.framework.b.g.b(result.getData(), BuyVipModel.class));
                BuyVipModel g = MyWalterActivity.this.g();
                if (g != null) {
                    g.setPrice(this.f8769b.getPrice().toString());
                }
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.type = ");
                BuyVipModel g2 = MyWalterActivity.this.g();
                String str = null;
                sb.append(g2 != null ? g2.getType() : null);
                objArr[0] = sb.toString();
                LogUtils.b(objArr);
                Object[] objArr2 = new Object[1];
                StringBuilder sb2 = new StringBuilder();
                sb2.append("buyVipModel.link = ");
                BuyVipModel g3 = MyWalterActivity.this.g();
                sb2.append(g3 != null ? g3.getLink() : null);
                objArr2[0] = sb2.toString();
                LogUtils.b(objArr2);
                BuyVipModel g4 = MyWalterActivity.this.g();
                String type = g4 != null ? g4.getType() : null;
                if (type != null) {
                    int hashCode = type.hashCode();
                    if (hashCode != -1414960566) {
                        if (hashCode != -791770330) {
                            if (hashCode == 116079 && type.equals("url")) {
                                BuyVipModel g5 = MyWalterActivity.this.g();
                                if (Intrinsics.areEqual(g5 != null ? g5.getJump() : null, "y")) {
                                    try {
                                        if (MyWalterActivity.this.g() != null) {
                                            MyWalterActivity myWalterActivity = MyWalterActivity.this;
                                            BuyVipModel g6 = MyWalterActivity.this.g();
                                            if (g6 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            myWalterActivity.b(g6);
                                        }
                                        BuyVipModel g7 = MyWalterActivity.this.g();
                                        if (g7 != null) {
                                            str = g7.getLink();
                                        }
                                        MyWalterActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    ToastUtils.c("购买成功 - -", new Object[0]);
                                    MyWalterActivity.this.finish();
                                }
                            }
                        } else if (type.equals("wechat")) {
                            ToastUtils.c("尚未开通", new Object[0]);
                        }
                    } else if (type.equals("alipay")) {
                        com.monter.alipay.a a2 = com.monter.alipay.a.a();
                        BuyVipModel g8 = MyWalterActivity.this.g();
                        if (g8 != null) {
                            str = g8.getLink();
                        }
                        a2.a(str, ((com.niming.framework.base.BaseActivity) MyWalterActivity.this).activity, new a());
                    }
                }
            } else {
                MyWalterActivity myWalterActivity2 = MyWalterActivity.this;
                String message = result.getMessage();
                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                myWalterActivity2.c(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            FeedbackReplyActivity.a(((com.niming.framework.base.BaseActivity) MyWalterActivity.this).activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            DiamondDetailDetailActivity.a aVar = DiamondDetailDetailActivity.v0;
            Activity activity = ((com.niming.framework.base.BaseActivity) MyWalterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, DiamondDetailDetailActivity.v0.b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            List<VipListsModel> data = MyWalterActivity.this.c().getData();
            Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
            VipListsModel vipListsModel = null;
            for (VipListsModel it : data) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isSelected()) {
                    vipListsModel = it;
                }
            }
            if (vipListsModel == null) {
                ToastUtils.c("请选择购买项目呢", new Object[0]);
                return;
            }
            PayTypeView pay_type_view = (PayTypeView) MyWalterActivity.this.a(R.id.pay_type_view);
            Intrinsics.checkExpressionValueIsNotNull(pay_type_view, "pay_type_view");
            VipListsModel.PaymentBean selectedPayType = pay_type_view.getSelectedPayType();
            if (selectedPayType == null) {
                ToastUtils.c("请选择支付方式呢", new Object[0]);
                return;
            }
            MyWalterActivity myWalterActivity = MyWalterActivity.this;
            if (vipListsModel == null) {
                Intrinsics.throwNpe();
            }
            String id = selectedPayType.getId();
            Intrinsics.checkExpressionValueIsNotNull(id, "paytype.id");
            myWalterActivity.a(vipListsModel, id);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements a.b {
        f() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                MyWalterActivity.this.c().notifyDataSetHasChanged();
                MyWalterActivity myWalterActivity = MyWalterActivity.this;
                VipListsModel vipListsModel = myWalterActivity.c().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "adapter.data[position]");
                myWalterActivity.a(vipListsModel);
            }
        }
    }

    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VipBuyRecordActivity.a(((com.niming.framework.base.BaseActivity) MyWalterActivity.this).activity, VipBuyRecordActivity.s0);
        }
    }

    /* compiled from: MyWalterActivity.kt */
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class i implements VipPayTypeDialogFragment2.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VipListsModel f8773b;

        /* compiled from: MyWalterActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/game/MyWalterActivity$showPayDialog$1$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ VipPayTypeDialogFragment2 f8775b;

            /* compiled from: MyWalterActivity.kt */
            /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$i$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static final class C0311a implements a.b {
                C0311a() {
                }

                @Override // com.monter.alipay.a.b
                public void a(@Nullable String str) {
                    boolean equals$default;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.link = ");
                    BuyVipModel g = MyWalterActivity.this.g();
                    sb.append(g != null ? g.getLink() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    equals$default = StringsKt__StringsJVMKt.equals$default(MyWalterActivity.this.a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null);
                    if (equals$default) {
                        ToastUtils.b("支付成功，尽情玩耍吧！", new Object[0]);
                    } else {
                        ToastUtils.b("支付未完成", new Object[0]);
                    }
                }
            }

            a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2) {
                this.f8775b = vipPayTypeDialogFragment2;
            }

            @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
            public void onFinish() {
                super.onFinish();
                MyWalterActivity.this.dismissDialog();
                VipPayTypeDialogFragment2 dialog = this.f8775b;
                Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
                View o = dialog.o();
                Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
                o.setEnabled(true);
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.f8775b.dismissAllowingStateLoss();
                if (result.isOk()) {
                    MyWalterActivity.this.a((BuyVipModel) com.niming.framework.b.g.b(result.getData(), BuyVipModel.class));
                    BuyVipModel g = MyWalterActivity.this.g();
                    if (g != null) {
                        g.setPrice(i.this.f8773b.getPrice().toString());
                    }
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.type = ");
                    BuyVipModel g2 = MyWalterActivity.this.g();
                    String str = null;
                    sb.append(g2 != null ? g2.getType() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("buyVipModel.link = ");
                    BuyVipModel g3 = MyWalterActivity.this.g();
                    sb2.append(g3 != null ? g3.getLink() : null);
                    objArr2[0] = sb2.toString();
                    LogUtils.b(objArr2);
                    BuyVipModel g4 = MyWalterActivity.this.g();
                    String type = g4 != null ? g4.getType() : null;
                    if (type != null) {
                        int hashCode = type.hashCode();
                        if (hashCode != -1414960566) {
                            if (hashCode != -791770330) {
                                if (hashCode == 116079 && type.equals("url")) {
                                    BuyVipModel g5 = MyWalterActivity.this.g();
                                    if (Intrinsics.areEqual(g5 != null ? g5.getJump() : null, "y")) {
                                        try {
                                            if (MyWalterActivity.this.g() != null) {
                                                MyWalterActivity myWalterActivity = MyWalterActivity.this;
                                                BuyVipModel g6 = MyWalterActivity.this.g();
                                                if (g6 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                myWalterActivity.b(g6);
                                            }
                                            BuyVipModel g7 = MyWalterActivity.this.g();
                                            if (g7 != null) {
                                                str = g7.getLink();
                                            }
                                            MyWalterActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                        } catch (Exception unused) {
                                        }
                                    } else {
                                        ToastUtils.c("购买成功 - -", new Object[0]);
                                        MyWalterActivity.this.finish();
                                    }
                                }
                            } else if (type.equals("wechat")) {
                                ToastUtils.c("尚未开通", new Object[0]);
                            }
                        } else if (type.equals("alipay")) {
                            com.monter.alipay.a a2 = com.monter.alipay.a.a();
                            BuyVipModel g8 = MyWalterActivity.this.g();
                            if (g8 != null) {
                                str = g8.getLink();
                            }
                            a2.a(str, ((com.niming.framework.base.BaseActivity) MyWalterActivity.this).activity, new C0311a());
                        }
                    }
                } else {
                    MyWalterActivity myWalterActivity2 = MyWalterActivity.this;
                    String message = result.getMessage();
                    Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                    myWalterActivity2.c(message);
                }
            }
        }

        i(VipListsModel vipListsModel) {
            this.f8773b = vipListsModel;
        }

        @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.b
        public final void a(VipPayTypeDialogFragment2 dialog, int i, String str) {
            MyWalterActivity.this.showDialog("加载中..");
            Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
            View o = dialog.o();
            Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
            o.setEnabled(false);
            com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
            String price = this.f8773b.getPrice();
            Intrinsics.checkExpressionValueIsNotNull(price, "data.price");
            b2.a(Integer.parseInt(price), i, str, 4, new a(dialog));
        }
    }

    /* compiled from: MyWalterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            MyWalterActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VipListsModel> vipListsModel = com.niming.framework.b.g.a(result.getData(), VipListsModel.class);
                if (vipListsModel.size() > 0) {
                    Object obj = vipListsModel.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "vipListsModel[0]");
                    ((VipListsModel) obj).setSelected(true);
                }
                MyWalterActivity.this.c().addAll(vipListsModel);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                for (VipListsModel it : vipListsModel) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (it.isSelected()) {
                        ((PayTypeView) MyWalterActivity.this.a(R.id.pay_type_view)).setData(it.getPayment());
                    }
                }
                return;
            }
            MyWalterActivity.this.setStatusNetworkError();
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void k() {
        this.o0 = new com.niming.weipa.ui.vip.b.d(this);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        com.niming.weipa.ui.vip.b.d dVar = this.o0;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(dVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 3));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
        fVar.b(false);
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.vip.b.d dVar2 = this.o0;
        if (dVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        dVar2.setOnItemClickListener(new f());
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

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.q0 = str;
    }

    @NotNull
    public final com.niming.weipa.ui.vip.b.d c() {
        com.niming.weipa.ui.vip.b.d dVar = this.o0;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return dVar;
    }

    @NotNull
    public final String d() {
        return this.q0;
    }

    @Nullable
    public final BuyVipModel g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_my_walter;
    }

    public final void h() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvContactFeedback), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvWithdraw), 0L, new d(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvMakeSure), 0L, new e(), 1, null);
    }

    public final void i() {
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("balance");
        if (stringExtra == null) {
            stringExtra = "0";
        }
        this.q0 = stringExtra;
        setTranslucentBar();
        initTitle((TitleView) a(R.id.titleView), "我的钱包");
        ((TitleView) a(R.id.titleView)).a();
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white));
        ((TitleView) a(R.id.titleView)).b("充值记录", new g());
        SpannableStringBuilder b2 = new SpanUtils().a((CharSequence) "付款未到账？").a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white))).a((CharSequence) "联系在线客服").a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_bright_blue))).b();
        TextView tvContactFeedback = (TextView) a(R.id.tvContactFeedback);
        Intrinsics.checkExpressionValueIsNotNull(tvContactFeedback, "tvContactFeedback");
        tvContactFeedback.setText(b2);
        h();
        k();
        i();
        j();
        TextView tvCurrentBalanceNum = (TextView) a(R.id.tvCurrentBalanceNum);
        Intrinsics.checkExpressionValueIsNotNull(tvCurrentBalanceNum, "tvCurrentBalanceNum");
        tvCurrentBalanceNum.setText("¥ " + this.q0);
    }

    public final void j() {
        setStatusLoading((RecyclerView) a(R.id.recyclerView));
        com.niming.weipa.e.c.b().g(new j());
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(BuyVipModel buyVipModel) {
        PayWaitingActivity.a aVar = PayWaitingActivity.q0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity, buyVipModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a(str, "好的");
        a2.a(new h());
        a2.c(this.activity);
    }

    public final void a(@NotNull com.niming.weipa.ui.vip.b.d dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.o0 = dVar;
    }

    public final void a(@Nullable BuyVipModel buyVipModel) {
        this.p0 = buyVipModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VipListsModel vipListsModel, String str) {
        showDialog("加载中..");
        TextView tvMakeSure = (TextView) a(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        tvMakeSure.setEnabled(false);
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        String price = vipListsModel.getPrice();
        Intrinsics.checkExpressionValueIsNotNull(price, "data.price");
        b2.a(Integer.parseInt(price), vipListsModel.getId(), str, 4, new b(vipListsModel));
    }

    @Nullable
    public final String a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    public final void a(@NotNull VipListsModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        new VipPayTypeDialogFragment2.a().b(data.getPrice()).a(com.niming.framework.b.g.a(data)).a().a(new i(data)).c(this.activity);
    }
}
