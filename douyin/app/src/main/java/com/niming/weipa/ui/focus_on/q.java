package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.k;
import com.niming.weipa.ui.focus_on.adapter.l;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.f;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.zeroone_twenty_five_0125.R;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0011H\u0002J\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000204H\u0002J\b\u00109\u001a\u000204H\u0002J\u0010\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020(H\u0016J\b\u0010<\u001a\u000204H\u0002J\u0012\u0010=\u001a\u0002042\b\u0010>\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020AH\u0007J\b\u0010\u000f\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u0012\u0012\u0004\u0012\u00020$0\u0010j\b\u0012\u0004\u0012\u00020$`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006D"}, d2 = {"Lcom/niming/weipa/ui/focus_on/LongVideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;)V", "relationAnchor", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RelationListBean;", "Lkotlin/collections/ArrayList;", "getRelationAnchor", "()Ljava/util/ArrayList;", "setRelationAnchor", "(Ljava/util/ArrayList;)V", "rvFocusOn", "Landroidx/recyclerview/widget/RecyclerView;", "getRvFocusOn", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvFocusOn", "(Landroidx/recyclerview/widget/RecyclerView;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "", "getTabTitle", "setTabTitle", "viewLine", "Landroid/view/View;", "getViewLine", "()Landroid/view/View;", "setViewLine", "(Landroid/view/View;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initRecyclerView", "initTabLayout", "initView", "view", "initViewPager", "onClick", "v", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "updateVideoData", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class q extends com.niming.weipa.base.a {
    public static final a K0 = new a(null);
    @NotNull
    public SmartTabLayout B0;
    @NotNull
    public ViewPager C0;
    @NotNull
    public RecyclerView D0;
    @NotNull
    public View E0;
    @Nullable
    private l F0;
    @NotNull
    private ArrayList<String> G0 = j.a("短視頻", "長視頻");
    @NotNull
    private ArrayList<RelationListBean> H0 = j.a(new RelationListBean[0]);
    @Nullable
    private k I0;
    private HashMap J0;

    /* compiled from: LongVideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final q a() {
            Bundle bundle = new Bundle();
            q qVar = new q();
            qVar.setArguments(bundle);
            return qVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: LongVideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelationListBean f8651b;

        b(RelationListBean relationListBean) {
            this.f8651b = relationListBean;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            q.this.o();
            if (result.isOk()) {
                q.this.w().remove(this.f8651b);
                l u = q.this.u();
                if (u != null) {
                    u.replaceAll(q.this.w());
                }
                q.this.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LongVideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements a.b {
        c() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                if (i3 == R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    RelationListBean relationListBean = q.this.w().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean, "relationAnchor[position]");
                    userBean.setAvatar(relationListBean.getAvatar());
                    RelationListBean relationListBean2 = q.this.w().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean2, "relationAnchor[position]");
                    userBean.setCode(relationListBean2.getCode());
                    RelationListBean relationListBean3 = q.this.w().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean3, "relationAnchor[position]");
                    userBean.setNick(relationListBean3.getNick());
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                    Activity activity = ((com.niming.framework.base.a) q.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.a(activity, videoInfo2);
                } else if (i3 == R.id.ivBlueAdd) {
                    q qVar = q.this;
                    RelationListBean relationListBean4 = qVar.w().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(relationListBean4, "relationAnchor[position]");
                    qVar.a(relationListBean4);
                }
            }
        }
    }

    /* compiled from: LongVideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List a2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (a2 = g.a(result.getData(), RelationListBean.class)) != null) {
                q qVar = q.this;
                if (a2 != null) {
                    qVar.a((ArrayList) a2);
                    q.this.A().setVisibility(a2.size() > 0 ? 0 : 8);
                    l u = q.this.u();
                    if (u != null) {
                        u.replaceAll(a2);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RelationListBean> /* = java.util.ArrayList<com.niming.weipa.model.RelationListBean> */");
            }
        }
    }

    private final void C() {
        f fVar = new f(t.a(17.0f));
        fVar.b(true);
        fVar.d(true);
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.F0 = new l(activity);
        RecyclerView recyclerView = this.D0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView.setAdapter(this.F0);
        RecyclerView recyclerView2 = this.D0;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.q0, 0, false));
        RecyclerView recyclerView3 = this.D0;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        recyclerView3.addItemDecoration(fVar);
        l lVar = this.F0;
        if (lVar != null) {
            lVar.setOnItemClickListener(new c());
        }
    }

    private final void D() {
        SmartTabLayout smartTabLayout = this.B0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.C0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    private final void E() {
        this.I0 = new k(this.G0, getChildFragmentManager());
        ViewPager viewPager = this.C0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(this.I0);
    }

    private final void F() {
        com.niming.weipa.e.c.b().l(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        k kVar = this.I0;
        Object obj = null;
        if ((kVar != null ? kVar.m6d() : null) instanceof j) {
            k kVar2 = this.I0;
            if (kVar2 != null) {
                obj = kVar2.m6d();
            }
            if (obj != null) {
                ((j) obj).y();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        }
        k kVar3 = this.I0;
        if ((kVar3 != null ? kVar3.m6d() : null) instanceof i) {
            k kVar4 = this.I0;
            if (kVar4 != null) {
                obj = kVar4.m6d();
            }
            if (obj != null) {
                ((i) obj).A();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
        }
    }

    @NotNull
    public final View A() {
        View view = this.E0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
        }
        return view;
    }

    @NotNull
    public final ViewPager B() {
        ViewPager viewPager = this.C0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    public View a(int i) {
        if (this.J0 == null) {
            this.J0 = new HashMap();
        }
        View view = (View) this.J0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.J0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_tab_and_viewpager;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.J0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final l u() {
        return this.F0;
    }

    @Nullable
    public final k v() {
        return this.I0;
    }

    @NotNull
    public final ArrayList<RelationListBean> w() {
        return this.H0;
    }

    @NotNull
    public final RecyclerView x() {
        RecyclerView recyclerView = this.D0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFocusOn");
        }
        return recyclerView;
    }

    @NotNull
    public final SmartTabLayout y() {
        SmartTabLayout smartTabLayout = this.B0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    @NotNull
    public final ArrayList<String> z() {
        return this.G0;
    }

    public final void b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.E0 = view;
    }

    public final void b(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.G0 = arrayList;
    }

    public final void a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.B0 = smartTabLayout;
    }

    public final void a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.C0 = viewPager;
    }

    public final void a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.D0 = recyclerView;
    }

    public final void a(@Nullable l lVar) {
        this.F0 = lVar;
    }

    public final void a(@NotNull ArrayList<RelationListBean> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.H0 = arrayList;
    }

    public final void a(@Nullable k kVar) {
        this.I0 = kVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.C0 = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.B0 = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.rvFocusOn)");
        this.D0 = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.viewLine);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.viewLine)");
        this.E0 = findViewById4;
        E();
        D();
        C();
        F();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        F();
        G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RelationListBean relationListBean) {
        com.niming.weipa.e.c.b().k(relationListBean.getCode(), new b(relationListBean));
    }
}
