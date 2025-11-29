package com.niming.weipa.p298ui.game;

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
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lzy.okgo.model.Progress;
import com.monter.alipay.AlipayManager;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.vip.DiamondDetailDetailActivity;
import com.niming.weipa.p298ui.vip.PayWaitingActivity;
import com.niming.weipa.p298ui.vip.VipBuyRecordActivity;
import com.niming.weipa.p298ui.vip.adapter.MyWalterAdapter;
import com.niming.weipa.p298ui.vip.widget.PayTypeView;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyWalterActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020\u0016J\b\u0010 \u001a\u00020\u0016H\u0002J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0006\u0010(\u001a\u00020\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\nH\u0002J\u0006\u0010+\u001a\u00020\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006-"}, m3940d2 = {"Lcom/niming/weipa/ui/game/MyWalterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/MyWalterAdapter;)V", "balance", "", "getBalance", "()Ljava/lang/String;", "setBalance", "(Ljava/lang/String;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "buy", "", "data", "Lcom/niming/weipa/model/VipListsModel;", "paymentId", "getSubUtilSimple", "soap", "rgex", "getViewRes", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "showErrorPay", NotificationCompat.f4170an, "vipLists", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.game.MyWalterActivity */
/* loaded from: classes2.dex */
public final class MyWalterActivity extends BaseActivity {

    /* renamed from: b */
    public static final C5794a f30568b = new C5794a(null);
    @NotNull

    /* renamed from: a */
    public MyWalterAdapter f30569a;
    @Nullable

    /* renamed from: c */
    private BuyVipModel f30570c;
    @NotNull

    /* renamed from: d */
    private String f30571d = "0";

    /* renamed from: e */
    private HashMap f30572e;

    /* renamed from: a */
    public View m9243a(int i) {
        if (this.f30572e == null) {
            this.f30572e = new HashMap();
        }
        View view = (View) this.f30572e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30572e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public final void m9227e() {
    }

    /* renamed from: g */
    public void m9225g() {
        HashMap hashMap = this.f30572e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_my_walter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5797c extends Lambda implements Function1<TextView, Unit> {
        C5797c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9222a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9222a(TextView textView) {
            FeedbackReplyActivity.m10755a(MyWalterActivity.this.activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5798d extends Lambda implements Function1<TextView, Unit> {
        C5798d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9221a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9221a(TextView textView) {
            DiamondDetailDetailActivity.C6431a aVar = DiamondDetailDetailActivity.f32231b;
            Activity activity = MyWalterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6991a(activity, DiamondDetailDetailActivity.f32231b.m6990b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5799e extends Lambda implements Function1<TextView, Unit> {
        C5799e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9220a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9220a(TextView textView) {
            VipListsModel vipListsModel = null;
            List<VipListsModel> data = MyWalterActivity.this.m9244a().getData();
            Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
            for (VipListsModel it : data) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isSelected()) {
                    vipListsModel = it;
                }
            }
            if (vipListsModel == null) {
                ToastUtils.m30052a("请选择购买项目呢", new Object[0]);
                return;
            }
            PayTypeView pay_type_view = (PayTypeView) MyWalterActivity.this.m9243a(C5205R.C5207id.pay_type_view);
            Intrinsics.checkExpressionValueIsNotNull(pay_type_view, "pay_type_view");
            VipListsModel.PaymentBean selectedPayType = pay_type_view.getSelectedPayType();
            if (selectedPayType == null) {
                ToastUtils.m30052a("请选择支付方式呢", new Object[0]);
                return;
            }
            MyWalterActivity myWalterActivity = MyWalterActivity.this;
            if (vipListsModel == null) {
                Intrinsics.throwNpe();
            }
            String id = selectedPayType.getId();
            Intrinsics.checkExpressionValueIsNotNull(id, "paytype.id");
            myWalterActivity.m9241a(vipListsModel, id);
        }
    }

    @NotNull
    /* renamed from: a */
    public final MyWalterAdapter m9244a() {
        MyWalterAdapter dVar = this.f30569a;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return dVar;
    }

    /* renamed from: a */
    public final void m9235a(@NotNull MyWalterAdapter dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f30569a = dVar;
    }

    /* renamed from: a */
    public final void m9242a(@Nullable BuyVipModel buyVipModel) {
        this.f30570c = buyVipModel;
    }

    @Nullable
    /* renamed from: b */
    public final BuyVipModel m9232b() {
        return this.f30570c;
    }

    /* renamed from: a */
    public final void m9234a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30571d = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m9229c() {
        return this.f30571d;
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/game/MyWalterActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "balance", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5794a {
        private C5794a() {
        }

        public /* synthetic */ C5794a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m9223a(@NotNull Context context, @NotNull String balance) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(balance, "balance");
            Intent intent = new Intent(context, MyWalterActivity.class);
            intent.putExtra("balance", balance);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("balance");
        if (stringExtra == null) {
            stringExtra = "0";
        }
        this.f30571d = stringExtra;
        setTranslucentBar();
        initTitle((TitleView) m9243a(C5205R.C5207id.titleView), "我的钱包");
        ((TitleView) m9243a(C5205R.C5207id.titleView)).m11729c();
        TitleView titleView = (TitleView) m9243a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(R.color.color_text_white));
        ((TitleView) m9243a(C5205R.C5207id.titleView)).m11733a("充值记录", new View$OnClickListenerC5801g());
        SpannableStringBuilder j = new SpanUtils().m31160a((CharSequence) "付款未到账？").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) "联系在线客服").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31134j();
        TextView tvContactFeedback = (TextView) m9243a(C5205R.C5207id.tvContactFeedback);
        Intrinsics.checkExpressionValueIsNotNull(tvContactFeedback, "tvContactFeedback");
        tvContactFeedback.setText(j);
        m9228d();
        m9224h();
        m9227e();
        m9226f();
        TextView tvCurrentBalanceNum = (TextView) m9243a(C5205R.C5207id.tvCurrentBalanceNum);
        Intrinsics.checkExpressionValueIsNotNull(tvCurrentBalanceNum, "tvCurrentBalanceNum");
        tvCurrentBalanceNum.setText("¥ " + this.f30571d);
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$g */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5801g implements View.OnClickListener {
        View$OnClickListenerC5801g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VipBuyRecordActivity.m6974a(MyWalterActivity.this.activity, VipBuyRecordActivity.f32247b);
        }
    }

    /* renamed from: h */
    private final void m9224h() {
        this.f30569a = new MyWalterAdapter(this);
        RecyclerView recyclerView = (RecyclerView) m9243a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        MyWalterAdapter dVar = this.f30569a;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(dVar);
        RecyclerView recyclerView2 = (RecyclerView) m9243a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 3));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(true);
        ((RecyclerView) m9243a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        MyWalterAdapter dVar2 = this.f30569a;
        if (dVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        dVar2.setOnItemClickListener(new C5800f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5800f implements BaseAdapter.AbstractC5107a {
        C5800f() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                MyWalterActivity.this.m9244a().notifyDataSetHasChanged();
                VipListsModel vipListsModel = MyWalterActivity.this.m9244a().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "adapter.data[position]");
                ((PayTypeView) MyWalterActivity.this.m9243a(C5205R.C5207id.pay_type_view)).setData(vipListsModel.getPayment());
            }
        }
    }

    /* renamed from: d */
    public final void m9228d() {
        C6545i.m6557a((TextView) m9243a(C5205R.C5207id.tvContactFeedback), 0L, new C5797c(), 1, null);
        C6545i.m6557a((TextView) m9243a(C5205R.C5207id.tvWithdraw), 0L, new C5798d(), 1, null);
        C6545i.m6557a((TextView) m9243a(C5205R.C5207id.tvMakeSure), 0L, new C5799e(), 1, null);
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        m9226f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9241a(VipListsModel vipListsModel, String str) {
        showDialog("加载中..");
        TextView tvMakeSure = (TextView) m9243a(C5205R.C5207id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        tvMakeSure.setEnabled(false);
        HttpHelper2 a = HttpHelper2.m11293a();
        String price = vipListsModel.getPrice();
        Intrinsics.checkExpressionValueIsNotNull(price, "data.price");
        a.m11290a(Integer.parseInt(price), vipListsModel.getId(), str, 4, new C5795b(vipListsModel));
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/game/MyWalterActivity$buy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5795b extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ VipListsModel f30574b;

        C5795b(VipListsModel vipListsModel) {
            this.f30574b = vipListsModel;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MyWalterActivity.this.m9242a((BuyVipModel) JSONUtil.m12169a(result.getData(), BuyVipModel.class));
                BuyVipModel b = MyWalterActivity.this.m9232b();
                if (b != null) {
                    b.setPrice(this.f30574b.getPrice().toString());
                }
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.type = ");
                BuyVipModel b2 = MyWalterActivity.this.m9232b();
                String str = null;
                sb.append(b2 != null ? b2.getType() : null);
                objArr[0] = sb.toString();
                LogUtils.m31413b(objArr);
                Object[] objArr2 = new Object[1];
                StringBuilder sb2 = new StringBuilder();
                sb2.append("buyVipModel.link = ");
                BuyVipModel b3 = MyWalterActivity.this.m9232b();
                sb2.append(b3 != null ? b3.getLink() : null);
                objArr2[0] = sb2.toString();
                LogUtils.m31413b(objArr2);
                BuyVipModel b4 = MyWalterActivity.this.m9232b();
                String type = b4 != null ? b4.getType() : null;
                if (type != null) {
                    int hashCode = type.hashCode();
                    if (hashCode != -1414960566) {
                        if (hashCode != -791770330) {
                            if (hashCode == 116079 && type.equals("url")) {
                                BuyVipModel b5 = MyWalterActivity.this.m9232b();
                                if (Intrinsics.areEqual(b5 != null ? b5.getJump() : null, "y")) {
                                    try {
                                        if (MyWalterActivity.this.m9232b() != null) {
                                            MyWalterActivity myWalterActivity = MyWalterActivity.this;
                                            BuyVipModel b6 = MyWalterActivity.this.m9232b();
                                            if (b6 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            myWalterActivity.m9231b(b6);
                                        }
                                        BuyVipModel b7 = MyWalterActivity.this.m9232b();
                                        if (b7 != null) {
                                            str = b7.getLink();
                                        }
                                        MyWalterActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    ToastUtils.m30052a("购买成功 - -", new Object[0]);
                                    MyWalterActivity.this.finish();
                                }
                            }
                        } else if (type.equals("wechat")) {
                            ToastUtils.m30052a("尚未开通", new Object[0]);
                        }
                    } else if (type.equals("alipay")) {
                        AlipayManager a = AlipayManager.m12496a();
                        BuyVipModel b8 = MyWalterActivity.this.m9232b();
                        if (b8 != null) {
                            str = b8.getLink();
                        }
                        a.m12495a(str, MyWalterActivity.this.activity, new C5796a());
                    }
                }
            } else {
                MyWalterActivity myWalterActivity2 = MyWalterActivity.this;
                String message = result.getMessage();
                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                myWalterActivity2.m9230b(message);
            }
        }

        /* compiled from: MyWalterActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/game/MyWalterActivity$buy$1$onSuccess$2", "Lcom/monter/alipay/AlipayManager$Result;", C1708j.f11548c, "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$b$a */
        /* loaded from: classes2.dex */
        public static final class C5796a implements AlipayManager.AbstractC5034a {
            C5796a() {
            }

            @Override // com.monter.alipay.AlipayManager.AbstractC5034a
            /* renamed from: a */
            public void mo6838a(@Nullable String str) {
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("buyVipModel.link = ");
                BuyVipModel b = MyWalterActivity.this.m9232b();
                sb.append(b != null ? b.getLink() : null);
                objArr[0] = sb.toString();
                LogUtils.m31413b(objArr);
                if (StringsKt.equals$default(MyWalterActivity.this.m9233a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null)) {
                    ToastUtils.m30045b("支付成功，尽情玩耍吧！", new Object[0]);
                } else {
                    ToastUtils.m30045b("支付未完成", new Object[0]);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MyWalterActivity.this.dismissDialog();
            TextView tvMakeSure = (TextView) MyWalterActivity.this.m9243a(C5205R.C5207id.tvMakeSure);
            Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
            tvMakeSure.setEnabled(true);
        }
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/game/MyWalterActivity$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5802h implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C5802h() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9230b(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6764a(str, "好的");
        a.m6767a(new C5802h());
        a.m6769a(this.activity);
    }

    @Nullable
    /* renamed from: a */
    public final String m9233a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* renamed from: f */
    public final void m9226f() {
        setStatusLoading((RecyclerView) m9243a(C5205R.C5207id.recyclerView));
        HttpHelper2.m11293a().m11305E(new C5803i());
    }

    /* compiled from: MyWalterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/game/MyWalterActivity$vipLists$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.MyWalterActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5803i extends AbsHttpCallback {
        C5803i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VipListsModel> vipListsModel = JSONUtil.m12168b(result.getData(), VipListsModel.class);
                if (vipListsModel.size() > 0) {
                    Object obj = vipListsModel.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "vipListsModel[0]");
                    ((VipListsModel) obj).setSelected(true);
                }
                MyWalterActivity.this.m9244a().addAll(vipListsModel);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                for (VipListsModel it : vipListsModel) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (it.isSelected()) {
                        ((PayTypeView) MyWalterActivity.this.m9243a(C5205R.C5207id.pay_type_view)).setData(it.getPayment());
                    }
                }
                return;
            }
            MyWalterActivity.this.setStatusNetworkError();
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MyWalterActivity.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9231b(BuyVipModel buyVipModel) {
        PayWaitingActivity.C6435a aVar = PayWaitingActivity.f32242a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m6977a(activity, buyVipModel);
    }
}
