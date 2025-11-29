package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.p298ui.focus_on.adapter.FocusOnChildAdapter;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.BanSlideViewPager;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotVideoTabFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020 H\u0002J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010$H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006)"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "viewpager", "Lcom/niming/weipa/widget/BanSlideViewPager;", "getViewpager", "()Lcom/niming/weipa/widget/BanSlideViewPager;", "setViewpager", "(Lcom/niming/weipa/widget/BanSlideViewPager;)V", "getViewRes", "", "initRecyclerView", "", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotVideoTabFragment extends AbstractC5212a {

    /* renamed from: l */
    public static final C5632a f30228l = new C5632a(null);
    @NotNull

    /* renamed from: j */
    public SmartTabLayout f30229j;
    @NotNull

    /* renamed from: k */
    public BanSlideViewPager f30230k;
    @NotNull

    /* renamed from: m */
    private ArrayList<String> f30231m = CommonExt.m6539a("長視頻", "短視頻");
    @Nullable

    /* renamed from: n */
    private FocusOnChildAdapter f30232n;

    /* renamed from: o */
    private HashMap f30233o;

    /* renamed from: a */
    public View m9864a(int i) {
        if (this.f30233o == null) {
            this.f30233o = new HashMap();
        }
        View view = (View) this.f30233o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30233o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_hot_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9855v();
    }

    /* renamed from: v */
    public void m9855v() {
        HashMap hashMap = this.f30233o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9861a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f30229j = smartTabLayout;
    }

    @NotNull
    /* renamed from: r */
    public final SmartTabLayout m9859r() {
        SmartTabLayout smartTabLayout = this.f30229j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m9862a(@NotNull BanSlideViewPager banSlideViewPager) {
        Intrinsics.checkParameterIsNotNull(banSlideViewPager, "<set-?>");
        this.f30230k = banSlideViewPager;
    }

    @NotNull
    /* renamed from: s */
    public final BanSlideViewPager m9858s() {
        BanSlideViewPager banSlideViewPager = this.f30230k;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return banSlideViewPager;
    }

    /* renamed from: a */
    public final void m9860a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30231m = arrayList;
    }

    @NotNull
    /* renamed from: t */
    public final ArrayList<String> m9857t() {
        return this.f30231m;
    }

    /* renamed from: a */
    public final void m9863a(@Nullable FocusOnChildAdapter kVar) {
        this.f30232n = kVar;
    }

    @Nullable
    /* renamed from: u */
    public final FocusOnChildAdapter m9856u() {
        return this.f30232n;
    }

    /* compiled from: HotVideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.n$a */
    /* loaded from: classes2.dex */
    public static final class C5632a {
        private C5632a() {
        }

        public /* synthetic */ C5632a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HotVideoTabFragment m9851a() {
            Bundle bundle = new Bundle();
            HotVideoTabFragment nVar = new HotVideoTabFragment();
            nVar.setArguments(bundle);
            return nVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f30230k = (BanSlideViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f30229j = (SmartTabLayout) findViewById2;
        m9853x();
        m9852y();
        m9854w();
    }

    /* renamed from: w */
    private final void m9854w() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(17.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
    }

    /* renamed from: x */
    private final void m9853x() {
        this.f30232n = new FocusOnChildAdapter(this.f30231m, getChildFragmentManager());
        BanSlideViewPager banSlideViewPager = this.f30230k;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        banSlideViewPager.setAdapter(this.f30232n);
        BanSlideViewPager banSlideViewPager2 = this.f30230k;
        if (banSlideViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        banSlideViewPager2.setScrollEnable(true);
    }

    /* renamed from: y */
    private final void m9852y() {
        SmartTabLayout smartTabLayout = this.f30229j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        BanSlideViewPager banSlideViewPager = this.f30230k;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(banSlideViewPager);
    }
}
