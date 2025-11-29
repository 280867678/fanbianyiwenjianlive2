package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.p298ui.focus_on.adapter.LoufengAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\u001eH\u0016J\u0016\u0010$\u001a\u00020%2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\u0012\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020%H\u0002J\"\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u000102H\u0016J\u0012\u00103\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010-H\u0016J\b\u00105\u001a\u00020%H\u0002J\b\u00106\u001a\u00020%H\u0002J\u0010\u00107\u001a\u00020%2\u0006\u0010\t\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00069"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "data", "Lcom/niming/weipa/model/FloorSearchData;", "getData", "()Lcom/niming/weipa/model/FloorSearchData;", "setData", "(Lcom/niming/weipa/model/FloorSearchData;)V", "isGodLady", "", "()Z", "setGodLady", "(Z)V", "searchTypeJson", "getSearchTypeJson", "setSearchTypeJson", "type", "", "getType", "()I", "setType", "(I)V", "getViewRes", "initBanner", "", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onClick", "v", "showCheckVipAlterDialog", "yuepaCity", "yuepaShopList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.t  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengFragment2 extends AbstractC5212a {

    /* renamed from: k */
    public static final C5651a f30269k = new C5651a(null);
    @NotNull

    /* renamed from: j */
    public LoufengAdapter f30270j;
    @Nullable

    /* renamed from: l */
    private FloorSearchData f30271l;

    /* renamed from: o */
    private boolean f30274o;

    /* renamed from: q */
    private HashMap f30276q;
    @NotNull

    /* renamed from: m */
    private String f30272m = "";
    @NotNull

    /* renamed from: n */
    private String f30273n = "";

    /* renamed from: p */
    private int f30275p = 1;

    /* renamed from: b */
    public View m9754b(int i) {
        if (this.f30276q == null) {
            this.f30276q = new HashMap();
        }
        View view = (View) this.f30276q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30276q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_lou_feng_2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9742x();
    }

    /* renamed from: x */
    public void m9742x() {
        HashMap hashMap = this.f30276q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9762a(@Nullable FloorSearchData floorSearchData) {
        this.f30271l = floorSearchData;
    }

    @Nullable
    /* renamed from: r */
    public final FloorSearchData m9748r() {
        return this.f30271l;
    }

    /* renamed from: b */
    public final void m9752b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30272m = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m9747s() {
        return this.f30272m;
    }

    /* renamed from: a */
    public final void m9761a(@NotNull LoufengAdapter wVar) {
        Intrinsics.checkParameterIsNotNull(wVar, "<set-?>");
        this.f30270j = wVar;
    }

    @NotNull
    /* renamed from: t */
    public final LoufengAdapter m9746t() {
        LoufengAdapter wVar = this.f30270j;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return wVar;
    }

    /* renamed from: c */
    public final void m9751c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30273n = str;
    }

    @NotNull
    /* renamed from: u */
    public final String m9745u() {
        return this.f30273n;
    }

    /* renamed from: c */
    public final void m9750c(boolean z) {
        this.f30274o = z;
    }

    /* renamed from: v */
    public final boolean m9744v() {
        return this.f30274o;
    }

    /* renamed from: a */
    public final void m9763a(int i) {
        this.f30275p = i;
    }

    /* renamed from: w */
    public final int m9743w() {
        return this.f30275p;
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/LouFengFragment2;", "isGodLady", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$a */
    /* loaded from: classes2.dex */
    public static final class C5651a {
        private C5651a() {
        }

        public /* synthetic */ C5651a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ LouFengFragment2 m9739a(C5651a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.m9738a(z);
        }

        @NotNull
        /* renamed from: a */
        public final LouFengFragment2 m9738a(boolean z) {
            Bundle bundle = new Bundle();
            LouFengFragment2 tVar = new LouFengFragment2();
            bundle.putBoolean("isGodLady", z);
            tVar.setArguments(bundle);
            return tVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isGodLady")) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.f30274o = valueOf.booleanValue();
        this.f30275p = this.f30274o ? 2 : 1;
        ((TipView) m9754b(C5205R.C5207id.tvAddress)).setTip("全国");
        m9767A();
        m9766B();
        setStatusLoading((XRefreshLayout) m9754b(C5205R.C5207id.refreshLayout));
        m9740z();
        m9765C();
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment2$showCheckVipAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$h */
    /* loaded from: classes2.dex */
    public static final class C5658h implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C5658h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            FeedbackReplyActivity.m10755a(LouFengFragment2.this.f28719c);
        }
    }

    /* renamed from: y */
    private final void m9741y() {
        AlterDialogFragment.f29350e.m11122a("通过官方认证后可发布约啪信息，快去联系客服认证吧", "立即认证", "取消").m11137b(new C5658h()).show(getChildFragmentManager(), "AlterDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$d */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5654d implements View.OnClickListener {
        View$OnClickListenerC5654d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChooseLouFenAddressActivity.C5504a aVar = ChooseLouFenAddressActivity.f29928a;
            Activity activity = LouFengFragment2.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            ChooseLouFenAddressActivity.C5504a.m10399a(aVar, activity, LouFengFragment2.this.m9747s(), false, false, 12, null);
        }
    }

    /* renamed from: z */
    private final void m9740z() {
        ((TipView) m9754b(C5205R.C5207id.tvAddress)).setOnClickListener(new View$OnClickListenerC5654d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$f */
    /* loaded from: classes2.dex */
    public static final class C5656f implements OnRefreshListener {
        C5656f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengFragment2.this.f29122h = 1;
            LouFengFragment2 tVar = LouFengFragment2.this;
            tVar.m9749d(tVar.m9745u());
        }
    }

    /* renamed from: A */
    private final void m9767A() {
        ((XRefreshLayout) m9754b(C5205R.C5207id.refreshLayout)).mo5849b(new C5656f());
        ((XRefreshLayout) m9754b(C5205R.C5207id.refreshLayout)).mo5851b(new C5657g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$g */
    /* loaded from: classes2.dex */
    public static final class C5657g implements AbstractC6691b {
        C5657g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengFragment2.this.f29122h++;
            LouFengFragment2 tVar = LouFengFragment2.this;
            tVar.m9749d(tVar.m9745u());
        }
    }

    /* renamed from: B */
    private final void m9766B() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30270j = new LoufengAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m9754b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        LoufengAdapter wVar = this.f30270j;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(wVar);
        RecyclerView recyclerView2 = (RecyclerView) m9754b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(17.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) m9754b(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        LoufengAdapter wVar2 = this.f30270j;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        wVar2.setOnItemClickListener(new C5655e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$e */
    /* loaded from: classes2.dex */
    public static final class C5655e implements BaseAdapter.AbstractC5107a {
        C5655e() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                LouFengDetailActivity2.C5527a aVar = LouFengDetailActivity2.f29968a;
                Activity activity = LouFengFragment2.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel loufenModel = LouFengFragment2.this.m9746t().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel, "adapter.data[position]");
                String code = loufenModel.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "adapter.data[position].code");
                aVar.m10290a(activity, code);
            }
        }
    }

    /* renamed from: C */
    private final void m9765C() {
        m9749d("");
        m9764D();
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment2$yuepaCity$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$i */
    /* loaded from: classes2.dex */
    public static final class C5659i extends AbsHttpCallback {
        C5659i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LouFengFragment2 tVar = LouFengFragment2.this;
                String data = result.getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "result.data");
                tVar.m9752b(data);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: D */
    private final void m9764D() {
        HttpHelper2.m11293a().m11153v(new C5659i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m9749d(String str) {
        if (TextUtils.isEmpty(str)) {
            ((TipView) m9754b(C5205R.C5207id.tvAddress)).setTip("全国");
        } else {
            ((TipView) m9754b(C5205R.C5207id.tvAddress)).setTip(str);
        }
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        a.m11264a(channel, userInfo22.getIs_vip(), this.f30275p, str, this.f29122h, new C5660j());
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment2$yuepaShopList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$j */
    /* loaded from: classes2.dex */
    public static final class C5660j extends AbsHttpCallback {
        C5660j() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            LouFengFragment2.this.setStatusComplete();
            ((XRefreshLayout) LouFengFragment2.this.m9754b(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) LouFengFragment2.this.m9754b(C5205R.C5207id.refreshLayout)).mo5826q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<Ad2> ad;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FloorSearchData floorSearchData = (FloorSearchData) JSONUtil.m12169a(result.getData(), FloorSearchData.class);
                if (LouFengFragment2.this.f29122h == 1) {
                    LouFengFragment2.this.m9762a(floorSearchData);
                    if (!(floorSearchData == null || (ad = floorSearchData.getAd()) == null)) {
                        LouFengFragment2.this.m9755a((List<? extends Ad2>) ad);
                    }
                    LoufengAdapter t = LouFengFragment2.this.m9746t();
                    Intrinsics.checkExpressionValueIsNotNull(floorSearchData, "floorSearchData");
                    t.replaceAll(floorSearchData.getShop());
                    floorSearchData.getShop().size();
                    return;
                }
                Intrinsics.checkExpressionValueIsNotNull(floorSearchData, "floorSearchData");
                if (floorSearchData.getShop().size() > 0) {
                    LouFengFragment2.this.m9746t().addAll(floorSearchData.getShop());
                    return;
                }
                LouFengFragment2 tVar = LouFengFragment2.this;
                tVar.f29122h--;
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    public final void m9755a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        for (Ad2 ad2 : list) {
            a.add(ad2.getCover());
        }
        if (a.size() == 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) m9754b(C5205R.C5207id.bannerContainer);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) m9754b(C5205R.C5207id.bannerContainer);
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        Banner banner = (Banner) m9754b(C5205R.C5207id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
        banner.setVisibility(0);
        TextView tvTitle = (TextView) m9754b(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        tvTitle.setText(((Ad2) list.get(0)).getTitle());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
        Banner banner2 = (Banner) m9754b(C5205R.C5207id.banner);
        if (banner2 != null) {
            Context context = getContext();
            if (context != null) {
                banner2.addBannerLifecycleObserver((FragmentActivity) context);
                banner2.setIndicator(new CircleIndicator(getContext()));
                banner2.setAdapter((BannerImageAdapter) objectRef.element);
                banner2.addOnPageChangeListener(new C5652b(objectRef, list));
                TextView tvTitle2 = (TextView) m9754b(C5205R.C5207id.tvTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle");
                tvTitle2.setText(((Ad2) list.get(0)).getTitle());
                banner2.setOnBannerListener(new C5653c(objectRef, list));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment2$initBanner$2$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$b */
    /* loaded from: classes2.dex */
    public static final class C5652b implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f30278b;

        /* renamed from: c */
        final /* synthetic */ List f30279c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5652b(Ref.ObjectRef objectRef, List list) {
            this.f30278b = objectRef;
            this.f30279c = list;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvTitle = (TextView) LouFengFragment2.this.m9754b(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.f30279c.get(i)).getTitle());
        }
    }

    /* compiled from: LouFengFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment2$initBanner$2$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.t$c */
    /* loaded from: classes2.dex */
    public static final class C5653c implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f30281b;

        /* renamed from: c */
        final /* synthetic */ List f30282c;

        C5653c(Ref.ObjectRef objectRef, List list) {
            this.f30281b = objectRef;
            this.f30282c = list;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context context = LouFengFragment2.this.getContext();
            if (context != null) {
                String link = ((Ad2) this.f30282c.get(i)).getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data[position].link");
                ActivityJumpUtil.m6610a((Activity) context, link, false, false, 8, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        String str;
        String str2;
        super.onActivityResult(i, i2, intent);
        if (i == ChooseLouFenAddressActivity.f29928a.m10402a() && i2 == ChooseLouFenAddressActivity.f29928a.m10398b()) {
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = "";
            }
            if (intent == null || (str2 = intent.getStringExtra("city")) == null) {
                str2 = "";
            }
            this.f30273n = str2;
            LogUtils.m31413b("province = " + str + "  city = " + str2);
            if (Intrinsics.areEqual(str, "全部")) {
                this.f30273n = "";
            }
            this.f29122h = 1;
            m9749d(this.f30273n);
        }
    }
}
