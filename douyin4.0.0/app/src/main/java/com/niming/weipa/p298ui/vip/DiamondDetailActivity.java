package com.niming.weipa.p298ui.vip;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lzy.okgo.model.Progress;
import com.monter.alipay.AlipayManager;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.PayWaitingActivity;
import com.niming.weipa.p298ui.vip.adapter.DiamondDetailAdapter;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u0010J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010 \u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0006\u0010#\u001a\u00020\u0010J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0015H\u0002J\u000e\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0013J\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0019R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006,"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "filterLabel", "", "vipListsModel", "", "Lcom/niming/weipa/model/VipListsModel;", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "showErrorPay", NotificationCompat.f4170an, "showPayDialog", "data", "vipLists", "vipRecharge", "amount", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity */
/* loaded from: classes2.dex */
public final class DiamondDetailActivity extends BaseActivity {

    /* renamed from: b */
    public static final C6420a f32216b = new C6420a(null);
    @NotNull

    /* renamed from: a */
    public DiamondDetailAdapter f32217a;
    @Nullable

    /* renamed from: c */
    private BuyVipModel f32218c;

    /* renamed from: d */
    private HashMap f32219d;

    /* renamed from: b */
    public View m7023b(int i) {
        if (this.f32219d == null) {
            this.f32219d = new HashMap();
        }
        View view = (View) this.f32219d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32219d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public final void m7021c() {
    }

    /* renamed from: f */
    public void m7018f() {
        HashMap hashMap = this.f32219d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_diamond_detail;
    }

    @NotNull
    /* renamed from: a */
    public final DiamondDetailAdapter m7036a() {
        DiamondDetailAdapter bVar = this.f32217a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m7028a(@NotNull DiamondDetailAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f32217a = bVar;
    }

    /* renamed from: a */
    public final void m7034a(@Nullable BuyVipModel buyVipModel) {
        this.f32218c = buyVipModel;
    }

    @Nullable
    /* renamed from: b */
    public final BuyVipModel m7024b() {
        return this.f32218c;
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6420a {
        private C6420a() {
        }

        public /* synthetic */ C6420a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m7016a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DiamondDetailActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        initTitle((TitleView) m7023b(C5205R.C5207id.titleView), "钻石充值");
        ((TitleView) m7023b(C5205R.C5207id.titleView)).m11729c();
        TitleView titleView = (TitleView) m7023b(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(R.color.color_bright_blue));
        ((TitleView) m7023b(C5205R.C5207id.titleView)).m11733a("充值记录", new View$OnClickListenerC6422c());
        TextView tvDiamondNum = (TextView) m7023b(C5205R.C5207id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        tvDiamondNum.setText(String.valueOf(userInfo2.getCoins()));
        ((TextView) m7023b(C5205R.C5207id.tvDiamondDetail)).setOnClickListener(new View$OnClickListenerC6423d());
        m7021c();
        m7017g();
        m7020d();
        m7019e();
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6422c implements View.OnClickListener {
        View$OnClickListenerC6422c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6459a().m6456a("VIP充值-点击充值记录");
            VipBuyRecordActivity.m6974a(DiamondDetailActivity.this.activity, VipBuyRecordActivity.f32246a);
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6423d implements View.OnClickListener {
        View$OnClickListenerC6423d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DiamondDetailDetailActivity.f32231b.m6991a(DiamondDetailActivity.this, DiamondDetailDetailActivity.f32231b.m6993a());
        }
    }

    /* renamed from: g */
    private final void m7017g() {
        this.f32217a = new DiamondDetailAdapter(this);
        RecyclerView recyclerView = (RecyclerView) m7023b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        DiamondDetailAdapter bVar = this.f32217a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(bVar);
        RecyclerView recyclerView2 = (RecyclerView) m7023b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 2));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m7023b(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        DiamondDetailAdapter bVar2 = this.f32217a;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar2.setOnItemClickListener(new C6421b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6421b implements BaseAdapter.AbstractC5107a {
        C6421b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                DiamondDetailActivity.this.m7036a().notifyDataSetHasChanged();
                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                VipListsModel vipListsModel = diamondDetailActivity.m7036a().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "adapter.data[position]");
                diamondDetailActivity.m7033a(vipListsModel);
            }
        }
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        m7019e();
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$refreshData$1", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", C1721d.f11583g, "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6424e implements OnRefreshListener {
        C6424e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public void mo5809a_(@NotNull RefreshLayout refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            DiamondDetailActivity.this.m7019e();
        }
    }

    /* renamed from: d */
    public final void m7020d() {
        ((XRefreshLayout) m7023b(C5205R.C5207id.refreshLayout)).mo5849b(new C6424e());
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$vipRecharge$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6430i extends AbsHttpCallback {
        C6430i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                JSONUtil.m12168b(result.getData(), VipListsModel.PaymentBean.class);
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            DiamondDetailActivity.this.dismissDialog();
        }
    }

    /* renamed from: a */
    public final void m7035a(int i) {
        showDialog();
        HttpHelper2.m11293a().m11241c(i, new C6430i());
    }

    /* renamed from: a */
    public final void m7033a(@NotNull VipListsModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        new VipPayTypeDialogFragment2.C6609a().m6167b(data.getPrice()).m6170a(JSONUtil.m12170a(data)).m6174a().m6181a(new C6426g(data)).m6185a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6426g implements VipPayTypeDialogFragment2.AbstractC6610b {

        /* renamed from: b */
        final /* synthetic */ VipListsModel f32225b;

        C6426g(VipListsModel vipListsModel) {
            this.f32225b = vipListsModel;
        }

        @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.AbstractC6610b
        /* renamed from: a */
        public final void mo6160a(final VipPayTypeDialogFragment2 dialog, int i, String str) {
            DiamondDetailActivity.this.showDialog("加载中..");
            Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
            View e = dialog.m6176e();
            Intrinsics.checkExpressionValueIsNotNull(e, "dialog.tvPay");
            e.setEnabled(false);
            HttpHelper2 a = HttpHelper2.m11293a();
            String price = this.f32225b.getPrice();
            Intrinsics.checkExpressionValueIsNotNull(price, "data.price");
            a.m11290a(Integer.parseInt(price), i, str, 2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.vip.DiamondDetailActivity.g.1
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(@NotNull Result result) {
                    Intrinsics.checkParameterIsNotNull(result, "result");
                    dialog.dismissAllowingStateLoss();
                    if (result.isOk()) {
                        DiamondDetailActivity.this.m7034a((BuyVipModel) JSONUtil.m12169a(result.getData(), BuyVipModel.class));
                        BuyVipModel b = DiamondDetailActivity.this.m7024b();
                        if (b != null) {
                            b.setPrice(C6426g.this.f32225b.getPrice().toString());
                        }
                        Object[] objArr = new Object[1];
                        StringBuilder sb = new StringBuilder();
                        sb.append("buyVipModel.type = ");
                        BuyVipModel b2 = DiamondDetailActivity.this.m7024b();
                        String str2 = null;
                        sb.append(b2 != null ? b2.getType() : null);
                        objArr[0] = sb.toString();
                        LogUtils.m31413b(objArr);
                        Object[] objArr2 = new Object[1];
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("buyVipModel.link = ");
                        BuyVipModel b3 = DiamondDetailActivity.this.m7024b();
                        sb2.append(b3 != null ? b3.getLink() : null);
                        objArr2[0] = sb2.toString();
                        LogUtils.m31413b(objArr2);
                        BuyVipModel b4 = DiamondDetailActivity.this.m7024b();
                        String type = b4 != null ? b4.getType() : null;
                        if (type != null) {
                            int hashCode = type.hashCode();
                            if (hashCode != -1414960566) {
                                if (hashCode != -791770330) {
                                    if (hashCode == 116079 && type.equals("url")) {
                                        BuyVipModel b5 = DiamondDetailActivity.this.m7024b();
                                        if (Intrinsics.areEqual(b5 != null ? b5.getJump() : null, "y")) {
                                            try {
                                                if (DiamondDetailActivity.this.m7024b() != null) {
                                                    DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                                                    BuyVipModel b6 = DiamondDetailActivity.this.m7024b();
                                                    if (b6 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    diamondDetailActivity.m7022b(b6);
                                                }
                                                BuyVipModel b7 = DiamondDetailActivity.this.m7024b();
                                                if (b7 != null) {
                                                    str2 = b7.getLink();
                                                }
                                                DiamondDetailActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            ToastUtils.m30052a("购买成功 - -", new Object[0]);
                                            DiamondDetailActivity.this.finish();
                                        }
                                    }
                                } else if (type.equals("wechat")) {
                                    ToastUtils.m30052a("尚未开通", new Object[0]);
                                }
                            } else if (type.equals("alipay")) {
                                AlipayManager a2 = AlipayManager.m12496a();
                                BuyVipModel b8 = DiamondDetailActivity.this.m7024b();
                                if (b8 != null) {
                                    str2 = b8.getLink();
                                }
                                a2.m12495a(str2, DiamondDetailActivity.this.activity, new C6428a());
                            }
                        }
                    } else {
                        DiamondDetailActivity diamondDetailActivity2 = DiamondDetailActivity.this;
                        String message = result.getMessage();
                        Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                        diamondDetailActivity2.m7027a(message);
                    }
                }

                /* compiled from: DiamondDetailActivity.kt */
                @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$showPayDialog$1$1$onSuccess$2", "Lcom/monter/alipay/AlipayManager$Result;", C1708j.f11548c, "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
                /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$g$1$a */
                /* loaded from: classes2.dex */
                public static final class C6428a implements AlipayManager.AbstractC5034a {
                    C6428a() {
                    }

                    @Override // com.monter.alipay.AlipayManager.AbstractC5034a
                    /* renamed from: a */
                    public void mo6838a(@Nullable String str) {
                        Object[] objArr = new Object[1];
                        StringBuilder sb = new StringBuilder();
                        sb.append("buyVipModel.link = ");
                        BuyVipModel b = DiamondDetailActivity.this.m7024b();
                        sb.append(b != null ? b.getLink() : null);
                        objArr[0] = sb.toString();
                        LogUtils.m31413b(objArr);
                        if (StringsKt.equals$default(DiamondDetailActivity.this.m7026a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null)) {
                            ToastUtils.m30045b("支付成功，尽情玩耍吧！", new Object[0]);
                        } else {
                            ToastUtils.m30045b("支付未完成", new Object[0]);
                        }
                    }
                }

                @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onFinish() {
                    super.onFinish();
                    DiamondDetailActivity.this.dismissDialog();
                    VipPayTypeDialogFragment2 dialog2 = dialog;
                    Intrinsics.checkExpressionValueIsNotNull(dialog2, "dialog");
                    View e2 = dialog2.m6176e();
                    Intrinsics.checkExpressionValueIsNotNull(e2, "dialog.tvPay");
                    e2.setEnabled(true);
                }
            });
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$showErrorPay$1", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6425f implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C6425f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7027a(String str) {
        NoticeAppDialogFragment a = NoticeAppDialogFragment.m6764a(str, "好的");
        a.m6767a(new C6425f());
        a.m6769a(this.activity);
    }

    @Nullable
    /* renamed from: a */
    public final String m7026a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* renamed from: e */
    public final void m7019e() {
        setStatusLoading((XRefreshLayout) m7023b(C5205R.C5207id.refreshLayout));
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        a.m11170p(userInfo2.getIs_vip(), new C6429h());
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$vipLists$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6429h extends AbsHttpCallback {
        C6429h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel> vipListsModel = JSONUtil.m12168b(result.getDataStr("package"), VipListsModel.class);
                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                diamondDetailActivity.m7025a(vipListsModel);
                DiamondDetailActivity.this.m7036a().setData(vipListsModel);
                DiamondDetailActivity.this.setStatusComplete();
                return;
            }
            DiamondDetailActivity.this.setStatusNetworkError();
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m7025a(@NotNull List<? extends VipListsModel> vipListsModel) {
        Intrinsics.checkParameterIsNotNull(vipListsModel, "vipListsModel");
        if (!vipListsModel.isEmpty()) {
            VipListsModel vipListsModel2 = (VipListsModel) vipListsModel.get(0);
            int size = vipListsModel.size();
            for (int i = 0; i < size; i++) {
                VipListsModel vipListsModel3 = (VipListsModel) vipListsModel.get(i);
                String price = vipListsModel3.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price, "itemModel.price");
                int parseInt = Integer.parseInt(price);
                String price2 = vipListsModel2.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price2, "item.price");
                if (parseInt > Integer.parseInt(price2)) {
                    vipListsModel2 = vipListsModel3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7022b(BuyVipModel buyVipModel) {
        PayWaitingActivity.C6435a aVar = PayWaitingActivity.f32242a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m6977a(activity, buyVipModel);
    }
}
