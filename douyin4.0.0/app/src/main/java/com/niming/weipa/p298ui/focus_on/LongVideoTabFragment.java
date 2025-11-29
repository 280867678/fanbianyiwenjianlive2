package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.FocusOnChildAdapter;
import com.niming.weipa.p298ui.focus_on.adapter.FocusPlayerAdapter;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LongVideoTabFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0011H\u0002J\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000204H\u0002J\b\u00109\u001a\u000204H\u0002J\u0010\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020(H\u0016J\b\u0010<\u001a\u000204H\u0002J\u0012\u0010=\u001a\u0002042\b\u0010>\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020AH\u0007J\b\u0010\u000f\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u0012\u0012\u0004\u0012\u00020$0\u0010j\b\u0012\u0004\u0012\u00020$`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006D"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;)V", "relationAnchor", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RelationListBean;", "Lkotlin/collections/ArrayList;", "getRelationAnchor", "()Ljava/util/ArrayList;", "setRelationAnchor", "(Ljava/util/ArrayList;)V", "rvFocusOn", "Landroidx/recyclerview/widget/RecyclerView;", "getRvFocusOn", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvFocusOn", "(Landroidx/recyclerview/widget/RecyclerView;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "", "getTabTitle", "setTabTitle", "viewLine", "Landroid/view/View;", "getViewLine", "()Landroid/view/View;", "setViewLine", "(Landroid/view/View;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initRecyclerView", "initTabLayout", "initView", "view", "initViewPager", "onClick", "v", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "updateVideoData", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.q  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LongVideoTabFragment extends AbstractC5212a {

    /* renamed from: n */
    public static final C5645a f30245n = new C5645a(null);
    @NotNull

    /* renamed from: j */
    public SmartTabLayout f30246j;
    @NotNull

    /* renamed from: k */
    public ViewPager f30247k;
    @NotNull

    /* renamed from: l */
    public RecyclerView f30248l;
    @NotNull

    /* renamed from: m */
    public View f30249m;
    @Nullable

    /* renamed from: o */
    private FocusPlayerAdapter f30250o;
    @NotNull

    /* renamed from: p */
    private ArrayList<String> f30251p = CommonExt.m6539a("短視頻", "長視頻");
    @NotNull

    /* renamed from: q */
    private ArrayList<RelationListBean> f30252q = CommonExt.m6539a(new RelationListBean[0]);
    @Nullable

    /* renamed from: r */
    private FocusOnChildAdapter f30253r;

    /* renamed from: s */
    private HashMap f30254s;

    /* renamed from: a */
    public View m9814a(int i) {
        if (this.f30254s == null) {
            this.f30254s = new HashMap();
        }
        View view = (View) this.f30254s.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30254s.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_tab_and_viewpager;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9791z();
    }

    /* renamed from: z */
    public void m9791z() {
        HashMap hashMap = this.f30254s;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9804a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f30246j = smartTabLayout;
    }

    @NotNull
    /* renamed from: r */
    public final SmartTabLayout m9799r() {
        SmartTabLayout smartTabLayout = this.f30246j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m9812a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f30247k = viewPager;
    }

    @NotNull
    /* renamed from: s */
    public final ViewPager m9798s() {
        ViewPager viewPager = this.f30247k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m9813a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f30248l = recyclerView;
    }

    @NotNull
    /* renamed from: t */
    public final RecyclerView m9797t() {
        RecyclerView recyclerView = this.f30248l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        return recyclerView;
    }

    /* renamed from: b */
    public final void m9802b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30249m = view;
    }

    @NotNull
    /* renamed from: u */
    public final View m9796u() {
        View view = this.f30249m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
        }
        return view;
    }

    /* renamed from: a */
    public final void m9808a(@Nullable FocusPlayerAdapter lVar) {
        this.f30250o = lVar;
    }

    @Nullable
    /* renamed from: v */
    public final FocusPlayerAdapter m9795v() {
        return this.f30250o;
    }

    /* renamed from: a */
    public final void m9803a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30251p = arrayList;
    }

    @NotNull
    /* renamed from: w */
    public final ArrayList<String> m9794w() {
        return this.f30251p;
    }

    /* renamed from: b */
    public final void m9800b(@NotNull ArrayList<RelationListBean> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30252q = arrayList;
    }

    @NotNull
    /* renamed from: x */
    public final ArrayList<RelationListBean> m9793x() {
        return this.f30252q;
    }

    /* renamed from: a */
    public final void m9809a(@Nullable FocusOnChildAdapter kVar) {
        this.f30253r = kVar;
    }

    @Nullable
    /* renamed from: y */
    public final FocusOnChildAdapter m9792y() {
        return this.f30253r;
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.q$a */
    /* loaded from: classes2.dex */
    public static final class C5645a {
        private C5645a() {
        }

        public /* synthetic */ C5645a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LongVideoTabFragment m9790a() {
            Bundle bundle = new Bundle();
            LongVideoTabFragment qVar = new LongVideoTabFragment();
            qVar.setArguments(bundle);
            return qVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f30247k = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f30246j = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.rvFocusOn)");
        this.f30248l = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.viewLine);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.viewLine)");
        this.f30249m = findViewById4;
        m9818B();
        m9817C();
        m9819A();
        m9816D();
    }

    /* renamed from: A */
    private final void m9819A() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(17.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30250o = new FocusPlayerAdapter(activity);
        RecyclerView recyclerView = this.f30248l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView.setAdapter(this.f30250o);
        RecyclerView recyclerView2 = this.f30248l;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c, 0, false));
        RecyclerView recyclerView3 = this.f30248l;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView3.addItemDecoration(fVar);
        FocusPlayerAdapter lVar = this.f30250o;
        if (lVar != null) {
            lVar.setOnItemClickListener(new C5647c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.q$c */
    /* loaded from: classes2.dex */
    public static final class C5647c implements BaseAdapter.AbstractC5107a {
        C5647c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                if (i3 == R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    RelationListBean relationListBean = LongVideoTabFragment.this.m9793x().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean, "relationAnchor[position]");
                    userBean.setAvatar(relationListBean.getAvatar());
                    RelationListBean relationListBean2 = LongVideoTabFragment.this.m9793x().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean2, "relationAnchor[position]");
                    userBean.setCode(relationListBean2.getCode());
                    RelationListBean relationListBean3 = LongVideoTabFragment.this.m9793x().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean3, "relationAnchor[position]");
                    userBean.setNick(relationListBean3.getNick());
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
                    Activity activity = LongVideoTabFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m8153a(activity, videoInfo2);
                } else if (i3 == R.id.ivBlueAdd) {
                    LongVideoTabFragment qVar = LongVideoTabFragment.this;
                    RelationListBean relationListBean4 = qVar.m9793x().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean4, "relationAnchor[position]");
                    qVar.m9810a(relationListBean4);
                }
            }
        }
    }

    /* renamed from: B */
    private final void m9818B() {
        this.f30253r = new FocusOnChildAdapter(this.f30251p, getChildFragmentManager());
        ViewPager viewPager = this.f30247k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(this.f30253r);
    }

    /* renamed from: C */
    private final void m9817C() {
        SmartTabLayout smartTabLayout = this.f30246j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f30247k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9811a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        m9816D();
        m9815E();
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LongVideoTabFragment$relationAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.q$d */
    /* loaded from: classes2.dex */
    public static final class C5648d extends AbsHttpCallback {
        C5648d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m12168b(result.getData(), RelationListBean.class)) != null) {
                LongVideoTabFragment qVar = LongVideoTabFragment.this;
                if (b != null) {
                    qVar.m9800b((ArrayList) b);
                    LongVideoTabFragment.this.m9796u().setVisibility(b.size() > 0 ? 0 : 8);
                    FocusPlayerAdapter v = LongVideoTabFragment.this.m9795v();
                    if (v != null) {
                        v.replaceAll(b);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RelationListBean> /* = java.util.ArrayList<com.niming.weipa.model.RelationListBean> */");
            }
        }
    }

    /* renamed from: D */
    private final void m9816D() {
        HttpHelper2.m11293a().m11150w(new C5648d());
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/LongVideoTabFragment$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.q$b */
    /* loaded from: classes2.dex */
    public static final class C5646b extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f30256b;

        C5646b(RelationListBean relationListBean) {
            this.f30256b = relationListBean;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            LongVideoTabFragment.this.m11483q();
            if (result.isOk()) {
                LongVideoTabFragment.this.m9793x().remove(this.f30256b);
                FocusPlayerAdapter v = LongVideoTabFragment.this.m9795v();
                if (v != null) {
                    v.replaceAll(LongVideoTabFragment.this.m9793x());
                }
                LongVideoTabFragment.this.m9815E();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9810a(RelationListBean relationListBean) {
        HttpHelper2.m11293a().m11179m(relationListBean.getCode(), new C5646b(relationListBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final void m9815E() {
        FocusOnChildAdapter kVar = this.f30253r;
        Object obj = null;
        if ((kVar != null ? kVar.m10085d() : null) instanceof FocusOnChildShortVideoFragment) {
            FocusOnChildAdapter kVar2 = this.f30253r;
            if (kVar2 != null) {
                obj = kVar2.m10085d();
            }
            if (obj != null) {
                ((FocusOnChildShortVideoFragment) obj).m9887t();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        }
        FocusOnChildAdapter kVar3 = this.f30253r;
        if ((kVar3 != null ? kVar3.m10085d() : null) instanceof FocusOnChildLongVideoFragment) {
            FocusOnChildAdapter kVar4 = this.f30253r;
            if (kVar4 != null) {
                obj = kVar4.m10085d();
            }
            if (obj != null) {
                ((FocusOnChildLongVideoFragment) obj).m9896t();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
        }
    }
}
