package com.niming.weipa.ui.focus_on;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.t;
import com.niming.weipa.ui.focus_on.adapter.k;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.BanSlideViewPager;
import com.niming.weipa.widget.f;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotVideoTabFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020 H\u0002J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010$H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "viewpager", "Lcom/niming/weipa/widget/BanSlideViewPager;", "getViewpager", "()Lcom/niming/weipa/widget/BanSlideViewPager;", "setViewpager", "(Lcom/niming/weipa/widget/BanSlideViewPager;)V", "getViewRes", "", "initRecyclerView", "", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class n extends com.niming.weipa.base.a {
    public static final a G0 = new a(null);
    @NotNull
    public SmartTabLayout B0;
    @NotNull
    public BanSlideViewPager C0;
    @NotNull
    private ArrayList<String> D0 = j.a("長視頻", "短視頻");
    @Nullable
    private k E0;
    private HashMap F0;

    /* compiled from: HotVideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final n a() {
            Bundle bundle = new Bundle();
            n nVar = new n();
            nVar.setArguments(bundle);
            return nVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void A() {
        this.E0 = new k(this.D0, getChildFragmentManager());
        BanSlideViewPager banSlideViewPager = this.C0;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        banSlideViewPager.setAdapter(this.E0);
        BanSlideViewPager banSlideViewPager2 = this.C0;
        if (banSlideViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        banSlideViewPager2.setScrollEnable(true);
    }

    private final void y() {
        f fVar = new f(t.a(17.0f));
        fVar.b(true);
        fVar.d(true);
    }

    private final void z() {
        SmartTabLayout smartTabLayout = this.B0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        BanSlideViewPager banSlideViewPager = this.C0;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(banSlideViewPager);
    }

    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.B0 = smartTabLayout;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_hot_video;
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
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final k u() {
        return this.E0;
    }

    @NotNull
    public final SmartTabLayout v() {
        SmartTabLayout smartTabLayout = this.B0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    @NotNull
    public final ArrayList<String> w() {
        return this.D0;
    }

    @NotNull
    public final BanSlideViewPager x() {
        BanSlideViewPager banSlideViewPager = this.C0;
        if (banSlideViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return banSlideViewPager;
    }

    public final void a(@NotNull BanSlideViewPager banSlideViewPager) {
        Intrinsics.checkParameterIsNotNull(banSlideViewPager, "<set-?>");
        this.C0 = banSlideViewPager;
    }

    public final void a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.D0 = arrayList;
    }

    public final void a(@Nullable k kVar) {
        this.E0 = kVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.C0 = (BanSlideViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.B0 = (SmartTabLayout) findViewById2;
        A();
        z();
        y();
    }
}
