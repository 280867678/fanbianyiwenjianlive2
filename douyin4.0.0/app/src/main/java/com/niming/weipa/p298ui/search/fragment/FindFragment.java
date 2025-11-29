package com.niming.weipa.p298ui.search.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HotSearchModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.search.adapter.FindAdapter;
import com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment;
import com.niming.weipa.p298ui.search.fragment.SearchAnchorFragment;
import com.niming.weipa.p298ui.search.view.HistorySearchView2;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.OnLazyClickListener;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001>\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010@\u001a\u00020\u000bH\u0016J\b\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001eH\u0002J\b\u0010E\u001a\u00020BH\u0002J\b\u0010F\u001a\u00020BH\u0002J\u0010\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020BH\u0002J\u0012\u0010K\u001a\u00020B2\b\u0010L\u001a\u0004\u0018\u00010MH\u0016J\u0010\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020\u001eH\u0016J\u0010\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020IH\u0016J\b\u0010R\u001a\u00020BH\u0002J\u000e\u0010&\u001a\u00020B2\u0006\u0010S\u001a\u00020#J\u0006\u0010T\u001a\u00020BR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0011j\b\u0012\u0004\u0012\u00020\u0001`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020#0\u0011j\b\u0012\u0004\u0012\u00020#`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001a\u0010&\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000208X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?¨\u0006V"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAdapter;)V", "currentSelected", "", "getCurrentSelected", "()I", "setCurrentSelected", "(I)V", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "history_search_view", "Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "getHistory_search_view", "()Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "setHistory_search_view", "(Lcom/niming/weipa/ui/search/view/HistorySearchView2;)V", "isSearchState", "", "()Z", "setSearchState", "(Z)V", "recommendTitles", "", "getRecommendTitles", "setRecommendTitles", "searchKey", "getSearchKey", "()Ljava/lang/String;", "setSearchKey", "(Ljava/lang/String;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tvHotRecommend2", "Landroid/widget/TextView;", "getTvHotRecommend2", "()Landroid/widget/TextView;", "setTvHotRecommend2", "(Landroid/widget/TextView;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "watcher", "com/niming/weipa/ui/search/fragment/FindFragment$watcher$1", "Lcom/niming/weipa/ui/search/fragment/FindFragment$watcher$1;", "getViewRes", "hiddenNodataHeader", "", "hideHotRecommend", "hide", "initHotListView", "initTabLaout", "initView", "view", "Landroid/view/View;", "initViewPager", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "onLazyClick", "v", "releaseRecycleData", "data", "videoKeywordtopList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindFragment extends AbstractC5212a implements OnLazyClickListener {

    /* renamed from: o */
    public static final C6308a f31959o = new C6308a(null);
    @NotNull

    /* renamed from: j */
    public ViewPager f31960j;
    @NotNull

    /* renamed from: k */
    public SmartTabLayout f31961k;
    @NotNull

    /* renamed from: l */
    public HistorySearchView2 f31962l;
    @NotNull

    /* renamed from: m */
    public TextView f31963m;
    @NotNull

    /* renamed from: n */
    public FindAdapter f31964n;

    /* renamed from: p */
    private boolean f31965p;

    /* renamed from: s */
    private int f31968s;

    /* renamed from: v */
    private HashMap f31971v;
    @NotNull

    /* renamed from: q */
    private String f31966q = "";
    @NotNull

    /* renamed from: r */
    private ArrayList<AbstractC5212a> f31967r = CommonExt.m6539a(new AbstractC5212a[0]);
    @NotNull

    /* renamed from: t */
    private ArrayList<String> f31969t = CommonExt.m6539a("小视频", "影片", "演员");

    /* renamed from: u */
    private final C6314g f31970u = new C6314g();

    /* renamed from: C */
    public void m7368C() {
        HashMap hashMap = this.f31971v;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m7354b(int i) {
        if (this.f31971v == null) {
            this.f31971v = new HashMap();
        }
        View view = (View) this.f31971v.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31971v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_find;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7368C();
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.OnLazyClickListener
    public void onClick(View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    /* renamed from: a */
    public final void m7360a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f31960j = viewPager;
    }

    @NotNull
    /* renamed from: r */
    public final ViewPager m7348r() {
        ViewPager viewPager = this.f31960j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7356a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f31961k = smartTabLayout;
    }

    @NotNull
    /* renamed from: s */
    public final SmartTabLayout m7347s() {
        SmartTabLayout smartTabLayout = this.f31961k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m7357a(@NotNull HistorySearchView2 historySearchView2) {
        Intrinsics.checkParameterIsNotNull(historySearchView2, "<set-?>");
        this.f31962l = historySearchView2;
    }

    @NotNull
    /* renamed from: t */
    public final HistorySearchView2 m7346t() {
        HistorySearchView2 historySearchView2 = this.f31962l;
        if (historySearchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        return historySearchView2;
    }

    /* renamed from: a */
    public final void m7361a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31963m = textView;
    }

    @NotNull
    /* renamed from: u */
    public final TextView m7345u() {
        TextView textView = this.f31963m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m7350c(boolean z) {
        this.f31965p = z;
    }

    /* renamed from: v */
    public final boolean m7344v() {
        return this.f31965p;
    }

    /* renamed from: b */
    public final void m7353b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31966q = str;
    }

    @NotNull
    /* renamed from: w */
    public final String m7343w() {
        return this.f31966q;
    }

    /* renamed from: a */
    public final void m7359a(@NotNull FindAdapter dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f31964n = dVar;
    }

    @NotNull
    /* renamed from: x */
    public final FindAdapter m7342x() {
        FindAdapter dVar = this.f31964n;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return dVar;
    }

    /* renamed from: a */
    public final void m7355a(@NotNull ArrayList<AbstractC5212a> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31967r = arrayList;
    }

    @NotNull
    /* renamed from: y */
    public final ArrayList<AbstractC5212a> m7341y() {
        return this.f31967r;
    }

    /* renamed from: a */
    public final void m7362a(int i) {
        this.f31968s = i;
    }

    /* renamed from: z */
    public final int m7340z() {
        return this.f31968s;
    }

    @NotNull
    /* renamed from: A */
    public final ArrayList<String> m7370A() {
        return this.f31969t;
    }

    /* renamed from: b */
    public final void m7352b(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31969t = arrayList;
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/FindFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$a */
    /* loaded from: classes2.dex */
    public static final class C6308a {
        private C6308a() {
        }

        public /* synthetic */ C6308a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FindFragment m7339a() {
            Bundle bundle = new Bundle();
            FindFragment dVar = new FindFragment();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f31967r = CommonExt.m6539a(SearchShortVideoFragment2.f32028j.m7224a(), SearchLongVideoFragment2.f32024j.m7232a(), SearchAnchorFragment.f31998j.m7266a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.m31413b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.m31413b("onHiddenChanged===暂停播放");
        m7367D();
    }

    /* renamed from: D */
    private final void m7367D() {
        int size = this.f31967r.size();
        for (int i = 0; i < size; i++) {
            switch (i) {
                case 0:
                    AbstractC5212a aVar = this.f31967r.get(i);
                    if (aVar != null) {
                        ((SearchShortVideoFragment2) aVar).m8173y();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                    }
                case 1:
                    AbstractC5212a aVar2 = this.f31967r.get(i);
                    if (aVar2 != null) {
                        ((SearchLongVideoFragment2) aVar2).m8173y();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                    }
                case 2:
                    AbstractC5212a aVar3 = this.f31967r.get(i);
                    if (aVar3 != null) {
                        ((SearchAnchorFragment) aVar3).m7270w();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                    }
            }
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f31960j = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f31961k = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.history_search_view);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.history_search_view)");
        this.f31962l = (HistorySearchView2) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvHotRecommend2);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvHotRecommend2)");
        this.f31963m = (TextView) findViewById4;
        m7365F();
        m7366E();
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$watcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$g */
    /* loaded from: classes2.dex */
    public static final class C6314g implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        C6314g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            s.toString().length();
        }
    }

    /* renamed from: E */
    private final void m7366E() {
        SmartTabLayout smartTabLayout = this.f31961k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f31960j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    /* renamed from: F */
    private final void m7365F() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        this.f31964n = new FindAdapter(this.f31967r, this.f31969t, childFragmentManager);
        ViewPager viewPager = this.f31960j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        FindAdapter dVar = this.f31964n;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        viewPager.setAdapter(dVar);
        ViewPager viewPager2 = this.f31960j;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.setOffscreenPageLimit(4);
        ViewPager viewPager3 = this.f31960j;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager3.m35130a(new C6309b());
        FindAdapter dVar2 = this.f31964n;
        if (dVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar2.mo6675a(1) instanceof SearchLongVideoFragment2) {
            FindAdapter dVar3 = this.f31964n;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a = dVar3.mo6675a(1);
            if (a != null) {
                ((SearchLongVideoFragment2) a).m7390b(new C6310c());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
            }
        }
        FindAdapter dVar4 = this.f31964n;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar4.mo6675a(0) instanceof SearchShortVideoFragment2) {
            FindAdapter dVar5 = this.f31964n;
            if (dVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a2 = dVar5.mo6675a(0);
            if (a2 != null) {
                ((SearchShortVideoFragment2) a2).m7390b(new C6311d());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
            }
        }
        FindAdapter dVar6 = this.f31964n;
        if (dVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar6.mo6675a(2) instanceof SearchAnchorFragment) {
            FindAdapter dVar7 = this.f31964n;
            if (dVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a3 = dVar7.mo6675a(2);
            if (a3 != null) {
                ((SearchAnchorFragment) a3).m7283b(new C6312e());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$b */
    /* loaded from: classes2.dex */
    public static final class C6309b implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C6309b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            FindFragment.this.m7362a(i);
            String w = FindFragment.this.m7343w();
            if (FindFragment.this.m7344v()) {
                FindFragment.this.m7351c(w);
            } else {
                FindFragment.this.m7351c(w);
            }
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$2", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$c */
    /* loaded from: classes2.dex */
    public static final class C6310c implements BaseSearchVideoFragment.AbstractC6301a {
        C6310c() {
        }

        @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment.AbstractC6301a
        /* renamed from: a */
        public void mo7338a(boolean z) {
            FindFragment.this.m7349d(z);
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$3", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$d */
    /* loaded from: classes2.dex */
    public static final class C6311d implements BaseSearchVideoFragment.AbstractC6301a {
        C6311d() {
        }

        @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment.AbstractC6301a
        /* renamed from: a */
        public void mo7338a(boolean z) {
            FindFragment.this.m7349d(z);
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$4", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$e */
    /* loaded from: classes2.dex */
    public static final class C6312e implements SearchAnchorFragment.AbstractC6327b {
        C6312e() {
        }

        @Override // com.niming.weipa.p298ui.search.fragment.SearchAnchorFragment.AbstractC6327b
        /* renamed from: a */
        public void mo7265a(boolean z) {
            FindFragment.this.m7349d(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7349d(boolean z) {
        this.f31965p = z;
        if (z) {
            TextView textView = this.f31963m;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
            }
            textView.setVisibility(8);
            HistorySearchView2 historySearchView2 = this.f31962l;
            if (historySearchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
            }
            historySearchView2.setVisibility(8);
            return;
        }
        TextView textView2 = this.f31963m;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        textView2.setVisibility(0);
        HistorySearchView2 historySearchView22 = this.f31962l;
        if (historySearchView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        historySearchView22.setVisibility(0);
    }

    /* renamed from: G */
    private final void m7364G() {
        m7369B();
    }

    /* renamed from: H */
    private final void m7363H() {
        int i = this.f31968s;
        switch (i) {
            case 0:
                if (this.f31967r.get(i) instanceof SearchShortVideoFragment2) {
                    AbstractC5212a aVar = this.f31967r.get(this.f31968s);
                    if (aVar != null) {
                        ((SearchShortVideoFragment2) aVar).m7400A();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                }
                return;
            case 1:
                if (this.f31967r.get(i) instanceof SearchLongVideoFragment2) {
                    AbstractC5212a aVar2 = this.f31967r.get(this.f31968s);
                    if (aVar2 != null) {
                        ((SearchLongVideoFragment2) aVar2).m7400A();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                }
                return;
            case 2:
                if (this.f31967r.get(i) instanceof SearchAnchorFragment) {
                    AbstractC5212a aVar3 = this.f31967r.get(this.f31968s);
                    if (aVar3 != null) {
                        ((SearchAnchorFragment) aVar3).m7269x();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: c */
    public final void m7351c(@NotNull String data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f31966q = data;
        int i = this.f31968s;
        switch (i) {
            case 0:
                if (this.f31967r.get(i) instanceof SearchShortVideoFragment2) {
                    AbstractC5212a aVar = this.f31967r.get(this.f31968s);
                    if (aVar != null) {
                        ((SearchShortVideoFragment2) aVar).m7387c(data);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                }
                return;
            case 1:
                if (this.f31967r.get(i) instanceof SearchLongVideoFragment2) {
                    AbstractC5212a aVar2 = this.f31967r.get(this.f31968s);
                    if (aVar2 != null) {
                        ((SearchLongVideoFragment2) aVar2).m7387c(data);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                }
                return;
            case 2:
                if (this.f31967r.get(i) instanceof SearchAnchorFragment) {
                    AbstractC5212a aVar3 = this.f31967r.get(this.f31968s);
                    if (aVar3 != null) {
                        ((SearchAnchorFragment) aVar3).m7279c(data);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
                return;
            default:
                return;
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$videoKeywordtopList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$f */
    /* loaded from: classes2.dex */
    public static final class C6313f extends AbsHttpCallback {
        C6313f() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<HotSearchModel> parseArray = JSONUtil.m12168b(result.getData(), HotSearchModel.class);
                ArrayList a = CommonExt.m6539a(new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                for (HotSearchModel it : parseArray) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    a.add(it.getKeyword());
                }
                FindFragment.this.m7346t().setHistories(a);
            }
        }
    }

    /* renamed from: B */
    public final void m7369B() {
        HttpHelper2.m11293a().m11171p(new C6313f());
    }
}
