package com.niming.weipa.ui.search.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.net.Result;
import com.niming.weipa.model.HotSearchModel;
import com.niming.weipa.ui.search.fragment.b;
import com.niming.weipa.ui.search.fragment.g;
import com.niming.weipa.ui.search.view.HistorySearchView2;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.x;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001>\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010@\u001a\u00020\u000bH\u0016J\b\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001eH\u0002J\b\u0010E\u001a\u00020BH\u0002J\b\u0010F\u001a\u00020BH\u0002J\u0010\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020BH\u0002J\u0012\u0010K\u001a\u00020B2\b\u0010L\u001a\u0004\u0018\u00010MH\u0016J\u0010\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020\u001eH\u0016J\u0010\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020IH\u0016J\b\u0010R\u001a\u00020BH\u0002J\u000e\u0010&\u001a\u00020B2\u0006\u0010S\u001a\u00020#J\u0006\u0010T\u001a\u00020BR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0011j\b\u0012\u0004\u0012\u00020\u0001`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020#0\u0011j\b\u0012\u0004\u0012\u00020#`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001a\u0010&\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000208X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?¨\u0006V"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAdapter;)V", "currentSelected", "", "getCurrentSelected", "()I", "setCurrentSelected", "(I)V", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "history_search_view", "Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "getHistory_search_view", "()Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "setHistory_search_view", "(Lcom/niming/weipa/ui/search/view/HistorySearchView2;)V", "isSearchState", "", "()Z", "setSearchState", "(Z)V", "recommendTitles", "", "getRecommendTitles", "setRecommendTitles", "searchKey", "getSearchKey", "()Ljava/lang/String;", "setSearchKey", "(Ljava/lang/String;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tvHotRecommend2", "Landroid/widget/TextView;", "getTvHotRecommend2", "()Landroid/widget/TextView;", "setTvHotRecommend2", "(Landroid/widget/TextView;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "watcher", "com/niming/weipa/ui/search/fragment/FindFragment$watcher$1", "Lcom/niming/weipa/ui/search/fragment/FindFragment$watcher$1;", "getViewRes", "hiddenNodataHeader", "", "hideHotRecommend", "hide", "initHotListView", "initTabLaout", "initView", "view", "Landroid/view/View;", "initViewPager", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "onLazyClick", "v", "releaseRecycleData", "data", "videoKeywordtopList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d extends com.niming.weipa.base.a implements x {
    public static final a N0 = new a(null);
    @NotNull
    public ViewPager B0;
    @NotNull
    public SmartTabLayout C0;
    @NotNull
    public HistorySearchView2 D0;
    @NotNull
    public TextView E0;
    private boolean F0;
    @NotNull
    public com.niming.weipa.f.b.b.d H0;
    private int J0;
    private HashMap M0;
    @NotNull
    private String G0 = "";
    @NotNull
    private ArrayList<com.niming.weipa.base.a> I0 = j.a(new com.niming.weipa.base.a[0]);
    @NotNull
    private ArrayList<String> K0 = j.a("小视频", "影片", "演员");
    private final g L0 = new g();

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final d a() {
            Bundle bundle = new Bundle();
            d dVar = new d();
            dVar.setArguments(bundle);
            return dVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements ViewPager.h {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            d.this.b(i);
            String z = d.this.z();
            if (d.this.D()) {
                d.this.b(z);
            } else {
                d.this.b(z);
            }
        }
    }

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements b.a {
        c() {
        }

        @Override // com.niming.weipa.ui.search.fragment.b.a
        public void a(boolean z) {
            d.this.d(z);
        }
    }

    /* compiled from: FindFragment.kt */
    /* renamed from: com.niming.weipa.ui.search.fragment.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0338d implements b.a {
        C0338d() {
        }

        @Override // com.niming.weipa.ui.search.fragment.b.a
        public void a(boolean z) {
            d.this.d(z);
        }
    }

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements g.b {
        e() {
        }

        @Override // com.niming.weipa.ui.search.fragment.g.b
        public void a(boolean z) {
            d.this.d(z);
        }
    }

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<HotSearchModel> parseArray = com.niming.framework.b.g.a(result.getData(), HotSearchModel.class);
                ArrayList a2 = j.a(new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                for (HotSearchModel it : parseArray) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    a2.add(it.getKeyword());
                }
                d.this.x().setHistories(a2);
            }
        }
    }

    /* compiled from: FindFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements TextWatcher {
        g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            s.toString().length();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }
    }

    private final void F() {
        int i = this.J0;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (this.I0.get(i) instanceof com.niming.weipa.ui.search.fragment.g)) {
                    com.niming.weipa.base.a aVar = this.I0.get(this.J0);
                    if (aVar != null) {
                        ((com.niming.weipa.ui.search.fragment.g) aVar).z();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
            } else if (this.I0.get(i) instanceof i) {
                com.niming.weipa.base.a aVar2 = this.I0.get(this.J0);
                if (aVar2 != null) {
                    ((i) aVar2).E();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
            }
        } else if (this.I0.get(i) instanceof j) {
            com.niming.weipa.base.a aVar3 = this.I0.get(this.J0);
            if (aVar3 != null) {
                ((j) aVar3).E();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
        }
    }

    private final void G() {
        E();
    }

    private final void H() {
        SmartTabLayout smartTabLayout = this.C0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.B0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    private final void I() {
        ArrayList<com.niming.weipa.base.a> arrayList = this.I0;
        ArrayList<String> arrayList2 = this.K0;
        androidx.fragment.app.g childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        this.H0 = new com.niming.weipa.f.b.b.d(arrayList, arrayList2, childFragmentManager);
        ViewPager viewPager = this.B0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        com.niming.weipa.f.b.b.d dVar = this.H0;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        viewPager.setAdapter(dVar);
        ViewPager viewPager2 = this.B0;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.setOffscreenPageLimit(4);
        ViewPager viewPager3 = this.B0;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager3.a(new b());
        com.niming.weipa.f.b.b.d dVar2 = this.H0;
        if (dVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar2.c(1) instanceof i) {
            com.niming.weipa.f.b.b.d dVar3 = this.H0;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment c2 = dVar3.c(1);
            if (c2 != null) {
                ((i) c2).a((b.a) new c());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
            }
        }
        com.niming.weipa.f.b.b.d dVar4 = this.H0;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar4.c(0) instanceof j) {
            com.niming.weipa.f.b.b.d dVar5 = this.H0;
            if (dVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment c3 = dVar5.c(0);
            if (c3 != null) {
                ((j) c3).a((b.a) new C0338d());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
            }
        }
        com.niming.weipa.f.b.b.d dVar6 = this.H0;
        if (dVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar6.c(2) instanceof com.niming.weipa.ui.search.fragment.g) {
            com.niming.weipa.f.b.b.d dVar7 = this.H0;
            if (dVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment c4 = dVar7.c(2);
            if (c4 != null) {
                ((com.niming.weipa.ui.search.fragment.g) c4).a((g.b) new e());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
        }
    }

    private final void J() {
        int size = this.I0.size();
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                com.niming.weipa.base.a aVar = this.I0.get(i);
                if (aVar != null) {
                    ((j) aVar).x();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                }
            } else if (i == 1) {
                com.niming.weipa.base.a aVar2 = this.I0.get(i);
                if (aVar2 != null) {
                    ((i) aVar2).x();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                }
            } else if (i == 2) {
                com.niming.weipa.base.a aVar3 = this.I0.get(i);
                if (aVar3 != null) {
                    ((com.niming.weipa.ui.search.fragment.g) aVar3).B();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z) {
        this.F0 = z;
        if (z) {
            TextView textView = this.E0;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
            }
            textView.setVisibility(8);
            HistorySearchView2 historySearchView2 = this.D0;
            if (historySearchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
            }
            historySearchView2.setVisibility(8);
            return;
        }
        TextView textView2 = this.E0;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        textView2.setVisibility(0);
        HistorySearchView2 historySearchView22 = this.D0;
        if (historySearchView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        historySearchView22.setVisibility(0);
    }

    @NotNull
    public final SmartTabLayout A() {
        SmartTabLayout smartTabLayout = this.C0;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    @NotNull
    public final TextView B() {
        TextView textView = this.E0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        return textView;
    }

    @NotNull
    public final ViewPager C() {
        ViewPager viewPager = this.B0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    public final boolean D() {
        return this.F0;
    }

    public final void E() {
        com.niming.weipa.e.c.b().C(new f());
    }

    public View a(int i) {
        if (this.M0 == null) {
            this.M0 = new HashMap();
        }
        View view = (View) this.M0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.M0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(int i) {
        this.J0 = i;
    }

    public final void c(boolean z) {
        this.F0 = z;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_find;
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.x
    public void onClick(View view) {
        x.a.a(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.I0 = j.a(j.K0.a(), i.L0.a(), com.niming.weipa.ui.search.fragment.g.I0.a());
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.b("onHiddenChanged===暂停播放");
        J();
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    public void t() {
        HashMap hashMap = this.M0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.f.b.b.d u() {
        com.niming.weipa.f.b.b.d dVar = this.H0;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return dVar;
    }

    public final int v() {
        return this.J0;
    }

    @NotNull
    public final ArrayList<com.niming.weipa.base.a> w() {
        return this.I0;
    }

    @NotNull
    public final HistorySearchView2 x() {
        HistorySearchView2 historySearchView2 = this.D0;
        if (historySearchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        return historySearchView2;
    }

    @NotNull
    public final ArrayList<String> y() {
        return this.K0;
    }

    @NotNull
    public final String z() {
        return this.G0;
    }

    public final void a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.B0 = viewPager;
    }

    public final void b(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.K0 = arrayList;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.G0 = str;
    }

    public final void a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.C0 = smartTabLayout;
    }

    public final void b(@NotNull String data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.G0 = data;
        int i = this.J0;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (this.I0.get(i) instanceof com.niming.weipa.ui.search.fragment.g)) {
                    com.niming.weipa.base.a aVar = this.I0.get(this.J0);
                    if (aVar != null) {
                        ((com.niming.weipa.ui.search.fragment.g) aVar).b(data);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
            } else if (this.I0.get(i) instanceof i) {
                com.niming.weipa.base.a aVar2 = this.I0.get(this.J0);
                if (aVar2 != null) {
                    ((i) aVar2).b(data);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
            }
        } else if (this.I0.get(i) instanceof j) {
            com.niming.weipa.base.a aVar3 = this.I0.get(this.J0);
            if (aVar3 != null) {
                ((j) aVar3).b(data);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
        }
    }

    public final void a(@NotNull HistorySearchView2 historySearchView2) {
        Intrinsics.checkParameterIsNotNull(historySearchView2, "<set-?>");
        this.D0 = historySearchView2;
    }

    public final void a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.E0 = textView;
    }

    public final void a(@NotNull com.niming.weipa.f.b.b.d dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.H0 = dVar;
    }

    public final void a(@NotNull ArrayList<com.niming.weipa.base.a> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.I0 = arrayList;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.B0 = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.C0 = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.history_search_view);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.history_search_view)");
        this.D0 = (HistorySearchView2) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvHotRecommend2);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvHotRecommend2)");
        this.E0 = (TextView) findViewById4;
        I();
        H();
    }
}
