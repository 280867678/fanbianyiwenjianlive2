package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.adapter.FocusOnChildAdapter;
import com.niming.weipa.p274ui.focus_on.adapter.FocusPlayerAdapter;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0011H\u0002J\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000204H\u0002J\b\u00109\u001a\u000204H\u0002J\u0010\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020(H\u0016J\b\u0010<\u001a\u000204H\u0002J\u0012\u0010=\u001a\u0002042\b\u0010>\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020AH\u0007J\b\u0010\u000f\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u0012\u0012\u0004\u0012\u00020$0\u0010j\b\u0012\u0004\u0012\u00020$`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006D"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;)V", "relationAnchor", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RelationListBean;", "Lkotlin/collections/ArrayList;", "getRelationAnchor", "()Ljava/util/ArrayList;", "setRelationAnchor", "(Ljava/util/ArrayList;)V", "rvFocusOn", "Landroidx/recyclerview/widget/RecyclerView;", "getRvFocusOn", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvFocusOn", "(Landroidx/recyclerview/widget/RecyclerView;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "", "getTabTitle", "setTabTitle", "viewLine", "Landroid/view/View;", "getViewLine", "()Landroid/view/View;", "setViewLine", "(Landroid/view/View;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initRecyclerView", "initTabLayout", "initView", "view", "initViewPager", "onClick", "v", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "updateVideoData", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LongVideoTabFragment extends AbstractC4808a {

    /* renamed from: n */
    public static final C5023a f27544n = new C5023a(null);
    @NotNull

    /* renamed from: j */
    public SmartTabLayout f27545j;
    @NotNull

    /* renamed from: k */
    public ViewPager f27546k;
    @NotNull

    /* renamed from: l */
    public RecyclerView f27547l;
    @NotNull

    /* renamed from: m */
    public View f27548m;
    @Nullable

    /* renamed from: o */
    private FocusPlayerAdapter f27549o;
    @NotNull

    /* renamed from: p */
    private ArrayList<String> f27550p = CommonExt.m6454a("短視頻", "長視頻");
    @NotNull

    /* renamed from: q */
    private ArrayList<RelationListBean> f27551q = CommonExt.m6454a(new RelationListBean[0]);
    @Nullable

    /* renamed from: r */
    private FocusOnChildAdapter f27552r;

    /* renamed from: s */
    private HashMap f27553s;

    /* renamed from: A */
    public void m8306A() {
        HashMap hashMap = this.f27553s;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m8300a(int i) {
        if (this.f27553s == null) {
            this.f27553s = new HashMap();
        }
        View view = (View) this.f27553s.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27553s.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_tab_and_viewpager;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8306A();
    }

    /* renamed from: a */
    public final void m8290a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f27545j = smartTabLayout;
    }

    @NotNull
    /* renamed from: s */
    public final SmartTabLayout m8285s() {
        SmartTabLayout smartTabLayout = this.f27545j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m8298a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f27546k = viewPager;
    }

    @NotNull
    /* renamed from: t */
    public final ViewPager m8284t() {
        ViewPager viewPager = this.f27546k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m8299a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f27547l = recyclerView;
    }

    @NotNull
    /* renamed from: u */
    public final RecyclerView m8283u() {
        RecyclerView recyclerView = this.f27547l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        return recyclerView;
    }

    /* renamed from: b */
    public final void m8288b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f27548m = view;
    }

    @NotNull
    /* renamed from: v */
    public final View m8282v() {
        View view = this.f27548m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
        }
        return view;
    }

    /* renamed from: a */
    public final void m8294a(@Nullable FocusPlayerAdapter fVar) {
        this.f27549o = fVar;
    }

    @Nullable
    /* renamed from: w */
    public final FocusPlayerAdapter m8281w() {
        return this.f27549o;
    }

    /* renamed from: a */
    public final void m8289a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27550p = arrayList;
    }

    @NotNull
    /* renamed from: x */
    public final ArrayList<String> m8280x() {
        return this.f27550p;
    }

    /* renamed from: b */
    public final void m8286b(@NotNull ArrayList<RelationListBean> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27551q = arrayList;
    }

    @NotNull
    /* renamed from: y */
    public final ArrayList<RelationListBean> m8279y() {
        return this.f27551q;
    }

    /* renamed from: a */
    public final void m8295a(@Nullable FocusOnChildAdapter eVar) {
        this.f27552r = eVar;
    }

    @Nullable
    /* renamed from: z */
    public final FocusOnChildAdapter m8278z() {
        return this.f27552r;
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.e$a */
    /* loaded from: classes2.dex */
    public static final class C5023a {
        private C5023a() {
        }

        public /* synthetic */ C5023a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LongVideoTabFragment m8277a() {
            Bundle bundle = new Bundle();
            LongVideoTabFragment eVar = new LongVideoTabFragment();
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f27546k = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f27545j = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.rvFocusOn)");
        this.f27547l = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.viewLine);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.viewLine)");
        this.f27548m = findViewById4;
        m8304C();
        m8303D();
        m8305B();
        m8302E();
    }

    /* renamed from: B */
    private final void m8305B() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(17.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f27549o = new FocusPlayerAdapter(activity);
        RecyclerView recyclerView = this.f27547l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView.setAdapter(this.f27549o);
        RecyclerView recyclerView2 = this.f27547l;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f26512c, 0, false));
        RecyclerView recyclerView3 = this.f27547l;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView3.m32970a(cVar);
        FocusPlayerAdapter fVar = this.f27549o;
        if (fVar != null) {
            fVar.setOnItemClickListener(new C5025c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.e$c */
    /* loaded from: classes2.dex */
    public static final class C5025c implements BaseAdapter.AbstractC4722a {
        C5025c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            if (i3 == R.id.ivAvatar) {
                VideoInfo2 videoInfo2 = new VideoInfo2();
                VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                RelationListBean relationListBean = LongVideoTabFragment.this.m8279y().get(i);
                Intrinsics.checkExpressionValueIsNotNull(relationListBean, "relationAnchor[position]");
                userBean.setAvatar(relationListBean.getAvatar());
                RelationListBean relationListBean2 = LongVideoTabFragment.this.m8279y().get(i);
                Intrinsics.checkExpressionValueIsNotNull(relationListBean2, "relationAnchor[position]");
                userBean.setCode(relationListBean2.getCode());
                RelationListBean relationListBean3 = LongVideoTabFragment.this.m8279y().get(i);
                Intrinsics.checkExpressionValueIsNotNull(relationListBean3, "relationAnchor[position]");
                userBean.setNick(relationListBean3.getNick());
                videoInfo2.setUser(userBean);
                PersonalHomePageActivity.m7324a(LongVideoTabFragment.this.f26512c, videoInfo2);
            } else if (i3 == R.id.ivBlueAdd) {
                LongVideoTabFragment eVar = LongVideoTabFragment.this;
                RelationListBean relationListBean4 = eVar.m8279y().get(i);
                Intrinsics.checkExpressionValueIsNotNull(relationListBean4, "relationAnchor[position]");
                eVar.m8296a(relationListBean4);
            }
        }
    }

    /* renamed from: C */
    private final void m8304C() {
        this.f27552r = new FocusOnChildAdapter(this.f27550p, getChildFragmentManager());
        ViewPager viewPager = this.f27546k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(this.f27552r);
    }

    /* renamed from: D */
    private final void m8303D() {
        SmartTabLayout smartTabLayout = this.f27545j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f27546k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8297a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        m8302E();
        m8301F();
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/LongVideoTabFragment$relationAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.e$d */
    /* loaded from: classes2.dex */
    public static final class C5026d extends AbsHttpCallback {
        C5026d() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m9778b(result.getData(), RelationListBean.class)) != null) {
                LongVideoTabFragment eVar = LongVideoTabFragment.this;
                if (b != null) {
                    eVar.m8286b((ArrayList) b);
                    LongVideoTabFragment.this.m8282v().setVisibility(b.size() > 0 ? 0 : 8);
                    FocusPlayerAdapter w = LongVideoTabFragment.this.m8281w();
                    if (w != null) {
                        w.replaceAll(b);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RelationListBean> /* = java.util.ArrayList<com.niming.weipa.model.RelationListBean> */");
            }
        }
    }

    /* renamed from: E */
    private final void m8302E() {
        HttpHelper2.m8877a().m8795t(new C5026d());
    }

    /* compiled from: LongVideoTabFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/LongVideoTabFragment$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.e$b */
    /* loaded from: classes2.dex */
    public static final class C5024b extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f27555b;

        C5024b(RelationListBean relationListBean) {
            this.f27555b = relationListBean;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            LongVideoTabFragment.this.m9131r();
            if (result.isOk()) {
                LongVideoTabFragment.this.m8279y().remove(this.f27555b);
                FocusPlayerAdapter w = LongVideoTabFragment.this.m8281w();
                if (w != null) {
                    w.replaceAll(LongVideoTabFragment.this.m8279y());
                }
                LongVideoTabFragment.this.m8301F();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8296a(RelationListBean relationListBean) {
        HttpHelper2.m8877a().m8818j(relationListBean.getCode(), new C5024b(relationListBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public final void m8301F() {
        FocusOnChildAdapter eVar = this.f27552r;
        Object obj = null;
        if ((eVar != null ? eVar.m8463d() : null) instanceof FocusOnChildShortVideoFragment) {
            FocusOnChildAdapter eVar2 = this.f27552r;
            if (eVar2 != null) {
                obj = eVar2.m8463d();
            }
            if (obj != null) {
                ((FocusOnChildShortVideoFragment) obj).m8332t();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        }
        FocusOnChildAdapter eVar3 = this.f27552r;
        if ((eVar3 != null ? eVar3.m8463d() : null) instanceof FocusOnChildLongVideoFragment) {
            FocusOnChildAdapter eVar4 = this.f27552r;
            if (eVar4 != null) {
                obj = eVar4.m8463d();
            }
            if (obj != null) {
                ((FocusOnChildLongVideoFragment) obj).m8341v();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
        }
    }
}
