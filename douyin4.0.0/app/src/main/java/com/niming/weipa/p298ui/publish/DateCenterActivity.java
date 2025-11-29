package com.niming.weipa.p298ui.publish;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DateCenterModel;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.p298ui.focus_on.activity.MMShowDetailsActivity;
import com.niming.weipa.p298ui.publish.AddLadyActivity;
import com.niming.weipa.p298ui.publish.ChangeIntroActivity;
import com.niming.weipa.p298ui.publish.adapter.DateCenterAdapter;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateCenterActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J \u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u0012\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020(H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006."}, m3940d2 = {"Lcom/niming/weipa/ui/publish/DateCenterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "dateCenterModel", "Lcom/niming/weipa/model/DateCenterModel;", "getDateCenterModel", "()Lcom/niming/weipa/model/DateCenterModel;", "setDateCenterModel", "(Lcom/niming/weipa/model/DateCenterModel;)V", "province", "getProvince", "setProvince", "getViewRes", "", "initListener", "", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "showHaveData", "isHaveData", "", "yuepaShopMMList", "shop_code", "yuepaShopMyInfo", "isLoadMMList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.DateCenterActivity */
/* loaded from: classes2.dex */
public final class DateCenterActivity extends BaseActivity {

    /* renamed from: b */
    public static final C6195a f31725b = new C6195a(null);

    /* renamed from: f */
    private static int f31726f = 11;

    /* renamed from: g */
    private static int f31727g = 12;
    @NotNull

    /* renamed from: a */
    public DateCenterAdapter f31728a;
    @NotNull

    /* renamed from: c */
    private String f31729c = "";
    @NotNull

    /* renamed from: d */
    private String f31730d = "";
    @Nullable

    /* renamed from: e */
    private DateCenterModel f31731e;

    /* renamed from: h */
    private HashMap f31732h;

    @JvmStatic
    /* renamed from: a */
    public static final void m7739a(@NotNull Context context) {
        f31725b.m7711a(context);
    }

    /* renamed from: c */
    public View m7721c(int i) {
        if (this.f31732h == null) {
            this.f31732h = new HashMap();
        }
        View view = (View) this.f31732h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31732h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: g */
    public void m7717g() {
        HashMap hashMap = this.f31732h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_date_center;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6196b extends Lambda implements Function1<TextView, Unit> {
        C6196b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7708a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7708a(TextView textView) {
            DateCenterModel d = DateCenterActivity.this.m7720d();
            if (d != null) {
                ChangeIntroActivity.C6189a aVar = ChangeIntroActivity.f31716a;
                Activity activity = DateCenterActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7743a(activity, true, d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6197c extends Lambda implements Function1<TextView, Unit> {
        C6197c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7707a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7707a(TextView textView) {
            DateCenterModel d = DateCenterActivity.this.m7720d();
            if (d != null) {
                ChangeIntroActivity.C6189a aVar = ChangeIntroActivity.f31716a;
                Activity activity = DateCenterActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7743a(activity, false, d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6198d extends Lambda implements Function1<TextView, Unit> {
        C6198d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7706a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7706a(TextView textView) {
            AddLadyActivity.C6171a aVar = AddLadyActivity.f31678c;
            Activity activity = DateCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            AddLadyActivity.C6171a.m7760a(aVar, activity, null, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/niming/weipa/widget/TipView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6199e extends Lambda implements Function1<TipView, Unit> {
        C6199e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TipView tipView) {
            m7705a(tipView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7705a(TipView tipView) {
            ChooseLouFenAddressActivity.C5504a aVar = ChooseLouFenAddressActivity.f29928a;
            Activity activity = DateCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            DateCenterModel d = DateCenterActivity.this.m7720d();
            String a = JSONUtil.m12170a(d != null ? d.getMm_citydata() : null);
            Intrinsics.checkExpressionValueIsNotNull(a, "JSONUtil.toJSONString(da…CenterModel?.mm_citydata)");
            ChooseLouFenAddressActivity.C5504a.m10399a(aVar, activity, a, false, true, 4, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public final DateCenterAdapter m7741a() {
        DateCenterAdapter aVar = this.f31728a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return aVar;
    }

    /* renamed from: a */
    public final void m7731a(@NotNull DateCenterAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31728a = aVar;
    }

    /* renamed from: a */
    public final void m7730a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31729c = str;
    }

    @NotNull
    /* renamed from: b */
    public final String m7727b() {
        return this.f31729c;
    }

    /* renamed from: b */
    public final void m7724b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31730d = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m7722c() {
        return this.f31730d;
    }

    /* renamed from: a */
    public final void m7738a(@Nullable DateCenterModel dateCenterModel) {
        this.f31731e = dateCenterModel;
    }

    @Nullable
    /* renamed from: d */
    public final DateCenterModel m7720d() {
        return this.f31731e;
    }

    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/DateCenterActivity$Companion;", "", "()V", "CHOOSE_ADDRESS_REQUEST_CODE", "", "getCHOOSE_ADDRESS_REQUEST_CODE", "()I", "setCHOOSE_ADDRESS_REQUEST_CODE", "(I)V", "CHOOSE_ADDRESS_RESULT_CODE", "getCHOOSE_ADDRESS_RESULT_CODE", "setCHOOSE_ADDRESS_RESULT_CODE", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6195a {
        private C6195a() {
        }

        public /* synthetic */ C6195a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m7713a() {
            return DateCenterActivity.f31726f;
        }

        /* renamed from: a */
        public final void m7712a(int i) {
            DateCenterActivity.f31726f = i;
        }

        /* renamed from: b */
        public final int m7710b() {
            return DateCenterActivity.f31727g;
        }

        /* renamed from: b */
        public final void m7709b(int i) {
            DateCenterActivity.f31727g = i;
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7711a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DateCenterActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m7721c(C5205R.C5207id.titleView), "约啪中心");
        m7714j();
        m7715i();
        showLoading();
        m7732a(this, false, 1, (Object) null);
        m7716h();
    }

    /* renamed from: h */
    private final void m7716h() {
        C6545i.m6557a((TextView) m7721c(C5205R.C5207id.tvContact), 0L, new C6196b(), 1, null);
        C6545i.m6557a((TextView) m7721c(C5205R.C5207id.tvServiceIntro), 0L, new C6197c(), 1, null);
        C6545i.m6557a((TextView) m7721c(C5205R.C5207id.tvAddLadyData), 0L, new C6198d(), 1, null);
        C6545i.m6557a((TipView) m7721c(C5205R.C5207id.tvAddress), 0L, new C6199e(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6202h implements AbstractC6691b {
        C6202h() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            String code;
            Intrinsics.checkParameterIsNotNull(it, "it");
            DateCenterActivity.this.currentPage++;
            DateCenterModel d = DateCenterActivity.this.m7720d();
            if (d != null && (code = d.getCode()) != null) {
                DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                dateCenterActivity.m7729a(code, dateCenterActivity.m7727b(), DateCenterActivity.this.m7722c());
            }
        }
    }

    /* renamed from: i */
    private final void m7715i() {
        ((XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout)).mo5851b(new C6202h());
        ((XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout)).mo5849b(new C6203i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6203i implements OnRefreshListener {
        C6203i() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            String code;
            Intrinsics.checkParameterIsNotNull(it, "it");
            DateCenterActivity.this.currentPage = 1;
            DateCenterModel d = DateCenterActivity.this.m7720d();
            if (d != null && (code = d.getCode()) != null) {
                DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                dateCenterActivity.m7729a(code, dateCenterActivity.m7727b(), DateCenterActivity.this.m7722c());
            }
        }
    }

    /* renamed from: j */
    private final void m7714j() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31728a = new DateCenterAdapter(activity, true);
        RecyclerView recyclerView = (RecyclerView) m7721c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        DateCenterAdapter aVar = this.f31728a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(aVar);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.activity, 2);
        gridLayoutManager.m36811a(new C6201g());
        RecyclerView recyclerView2 = (RecyclerView) m7721c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m7721c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        DateCenterAdapter aVar2 = this.f31728a;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        aVar2.setOnItemClickListener(new C6200f());
    }

    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/publish/DateCenterActivity$initRecyclerView$onSpanSizeLookup$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6201g extends GridLayoutManager.AbstractC0916b {
        C6201g() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            return DateCenterActivity.this.m7741a().getData().size() == 0 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6200f implements BaseAdapter.AbstractC5107a {
        C6200f() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                MMShowDetailsActivity.C5536a aVar = MMShowDetailsActivity.f29989a;
                Activity activity = DateCenterActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel2 loufenModel2 = DateCenterActivity.this.m7741a().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel2, "adapter.data[position]");
                aVar.m10280a(activity, loufenModel2);
            }
        }
    }

    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/publish/DateCenterActivity$yuepaShopMyInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$k */
    /* loaded from: classes2.dex */
    public static final class C6205k extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ boolean f31739b;

        C6205k(boolean z) {
            this.f31739b = z;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            DateCenterModel parseObject = (DateCenterModel) JSONUtil.m12169a(result.getData(), DateCenterModel.class);
            DateCenterActivity.this.m7738a(parseObject);
            DateCenterActivity dateCenterActivity = DateCenterActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
            dateCenterActivity.m7723b(parseObject.getMm_citydata().size() > 0);
            if (parseObject.getMm_citydata().size() > 0) {
                ((TipView) DateCenterActivity.this.m7721c(C5205R.C5207id.tvAddress)).setTip("全部");
                if (this.f31739b) {
                    DateCenterActivity dateCenterActivity2 = DateCenterActivity.this;
                    String code = parseObject.getCode();
                    Intrinsics.checkExpressionValueIsNotNull(code, "parseObject.code");
                    dateCenterActivity2.m7729a(code, DateCenterActivity.this.m7727b(), DateCenterActivity.this.m7722c());
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            DateCenterActivity.this.hideLoading();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m7732a(DateCenterActivity dateCenterActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        dateCenterActivity.m7728a(z);
    }

    /* renamed from: a */
    private final void m7728a(boolean z) {
        HttpHelper2.m11293a().m11313A(new C6205k(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7723b(boolean z) {
        ((XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout)).mo5865N(z);
        ((XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout)).mo5864O(z);
        if (z) {
            TextView tvNoDodyTips = (TextView) m7721c(C5205R.C5207id.tvNoDodyTips);
            Intrinsics.checkExpressionValueIsNotNull(tvNoDodyTips, "tvNoDodyTips");
            tvNoDodyTips.setVisibility(8);
            TipView tvAddress = (TipView) m7721c(C5205R.C5207id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
            tvAddress.setVisibility(0);
            XRefreshLayout refreshLayout = (XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout);
            Intrinsics.checkExpressionValueIsNotNull(refreshLayout, "refreshLayout");
            refreshLayout.setVisibility(0);
            return;
        }
        TextView tvNoDodyTips2 = (TextView) m7721c(C5205R.C5207id.tvNoDodyTips);
        Intrinsics.checkExpressionValueIsNotNull(tvNoDodyTips2, "tvNoDodyTips");
        tvNoDodyTips2.setVisibility(0);
        TipView tvAddress2 = (TipView) m7721c(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
        tvAddress2.setVisibility(4);
        XRefreshLayout refreshLayout2 = (XRefreshLayout) m7721c(C5205R.C5207id.refreshLayout);
        Intrinsics.checkExpressionValueIsNotNull(refreshLayout2, "refreshLayout");
        refreshLayout2.setVisibility(8);
    }

    /* compiled from: DateCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/publish/DateCenterActivity$yuepaShopMMList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.DateCenterActivity$j */
    /* loaded from: classes2.dex */
    public static final class C6204j extends AbsHttpCallback {
        C6204j() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) DateCenterActivity.this.m7721c(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) DateCenterActivity.this.m7721c(C5205R.C5207id.refreshLayout)).mo5826q();
            DateCenterActivity.this.hideLoading();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LoufenModel2.class);
                if (DateCenterActivity.this.currentPage == 1) {
                    if (b.size() > 0) {
                        DateCenterActivity.this.m7741a().replaceAll(b);
                    } else {
                        DateCenterActivity.this.m7723b(false);
                    }
                } else if (b.size() > 0) {
                    DateCenterActivity.this.m7741a().addAll(b);
                } else {
                    DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                    dateCenterActivity.currentPage--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7729a(String str, String str2, String str3) {
        HttpHelper2.m11293a().m11261a(str, str3, str2, this.currentPage, new C6204j());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        String str;
        String str2;
        String str3;
        String code;
        super.onActivityResult(i, i2, intent);
        boolean z = true;
        if (i == f31726f && i2 == f31727g) {
            if (intent == null || (str2 = intent.getStringExtra("province")) == null) {
                str2 = "";
            }
            if (intent == null || (str3 = intent.getStringExtra("city")) == null) {
                str3 = "";
            }
            this.f31729c = str3;
            this.f31730d = str2;
            if (Intrinsics.areEqual(str2, "全部")) {
                this.f31730d = "";
                this.f31729c = "";
                ((TipView) m7721c(C5205R.C5207id.tvAddress)).setTip("全部");
            } else {
                ((TipView) m7721c(C5205R.C5207id.tvAddress)).setTip(CollectionsKt.joinToString$default(CommonExt.m6539a(str2, str3), "·", null, null, 0, null, null, 62, null));
            }
            LogUtils.m31413b("province = " + str2 + "  city = " + str3);
            this.currentPage = 1;
            DateCenterModel dateCenterModel = this.f31731e;
            if (!(dateCenterModel == null || (code = dateCenterModel.getCode()) == null)) {
                m7729a(code, this.f31729c, this.f31730d);
            }
        } else if (i == 11 && i2 == 333) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("LoufenModel2") : null;
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("isUpdateFloor", false) : false;
            if (serializableExtra == null) {
                return;
            }
            if (serializableExtra != null) {
                LoufenModel2 loufenModel2 = (LoufenModel2) serializableExtra;
                if (booleanExtra) {
                    DateCenterAdapter aVar = this.f31728a;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    List<LoufenModel2> data = aVar.getData();
                    Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                    int i3 = -1;
                    for (LoufenModel2 loufenModel22 : data) {
                        if (loufenModel22 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
                        } else if (loufenModel22.getId() == loufenModel2.getId()) {
                            DateCenterAdapter aVar2 = this.f31728a;
                            if (aVar2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            }
                            i3 = aVar2.getData().indexOf(loufenModel22);
                        }
                    }
                    if (i3 != -1) {
                        DateCenterAdapter aVar3 = this.f31728a;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        }
                        aVar3.remove(i3);
                        DateCenterAdapter aVar4 = this.f31728a;
                        if (aVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        }
                        aVar4.add(i3, loufenModel2);
                        return;
                    }
                    return;
                }
                DateCenterAdapter aVar5 = this.f31728a;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                if (aVar5.getData().size() == 0) {
                    DateCenterAdapter aVar6 = this.f31728a;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    aVar6.add(loufenModel2);
                } else {
                    DateCenterAdapter aVar7 = this.f31728a;
                    if (aVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    aVar7.add(0, loufenModel2);
                }
                m7728a(false);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
        } else if (i == ChangeIntroActivity.f31716a.m7744a() && i2 == ChangeIntroActivity.f31716a.m7742b()) {
            if (intent != null) {
                z = intent.getBooleanExtra("isChangeContact", true);
            }
            if (intent == null || (str = intent.getStringExtra(FirebaseAnalytics.C4375b.f24926N)) == null) {
                str = "";
            }
            if (z) {
                DateCenterModel dateCenterModel2 = this.f31731e;
                if (dateCenterModel2 != null) {
                    dateCenterModel2.setContact(str);
                    return;
                }
                return;
            }
            DateCenterModel dateCenterModel3 = this.f31731e;
            if (dateCenterModel3 != null) {
                dateCenterModel3.setServing_intro(str);
            }
        }
    }
}
