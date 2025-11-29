package com.niming.weipa.p274ui.search.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lili.dwalulu.R;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.ClickUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.HotSearchModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.search.adapter.FindAdapter;
import com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment;
import com.niming.weipa.p274ui.search.fragment.SearchAnchorFragment;
import com.niming.weipa.p274ui.search.fragment.SearchLabelFragment2;
import com.niming.weipa.p274ui.search.view.HistorySearchView2;
import com.niming.weipa.p274ui.search.view.HistorySearchViewListener;
import com.niming.weipa.utils.C5502h;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.OnLazyClickListener;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f*\u0001B\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0001XB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010D\u001a\u00020\u000bH\u0016J\b\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020$H\u0002J\b\u0010I\u001a\u00020FH\u0002J\b\u0010J\u001a\u00020FH\u0002J\u0010\u0010K\u001a\u00020F2\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010N\u001a\u00020FH\u0002J\u0010\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020$H\u0016J\u0010\u0010Q\u001a\u00020F2\u0006\u0010R\u001a\u00020MH\u0016J\b\u0010S\u001a\u00020FH\u0002J\u0010\u0010T\u001a\u00020F2\u0006\u0010U\u001a\u00020)H\u0002J\u000e\u0010V\u001a\u00020F2\u0006\u0010#\u001a\u00020$J\u0006\u0010W\u001a\u00020FR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0017j\b\u0012\u0004\u0012\u00020\u0001`\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u0012\u0012\u0004\u0012\u00020)0\u0017j\b\u0012\u0004\u0012\u00020)`\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001a\u0010,\u001a\u00020-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u001a\u0010;\u001a\u00020<X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0010\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010C¨\u0006Y"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAdapter;)V", "currentSelected", "", "getCurrentSelected", "()I", "setCurrentSelected", "(I)V", "etSearch", "Landroid/widget/EditText;", "getEtSearch", "()Landroid/widget/EditText;", "setEtSearch", "(Landroid/widget/EditText;)V", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "history_search_view", "Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "getHistory_search_view", "()Lcom/niming/weipa/ui/search/view/HistorySearchView2;", "setHistory_search_view", "(Lcom/niming/weipa/ui/search/view/HistorySearchView2;)V", "isSearchState", "", "()Z", "setSearchState", "(Z)V", "recommendTitles", "", "getRecommendTitles", "setRecommendTitles", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tvHotRecommend2", "Landroid/widget/TextView;", "getTvHotRecommend2", "()Landroid/widget/TextView;", "setTvHotRecommend2", "(Landroid/widget/TextView;)V", "tvSearch", "getTvSearch", "setTvSearch", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "watcher", "com/niming/weipa/ui/search/fragment/FindFragment$watcher$1", "Lcom/niming/weipa/ui/search/fragment/FindFragment$watcher$1;", "getViewRes", "hiddenNodataHeader", "", "hideHotRecommend", "hide", "initHotListView", "initTabLaout", "initView", "view", "Landroid/view/View;", "initViewPager", "onHiddenChanged", "hidden", "onLazyClick", "v", "releaseRecycleData", "searchKey", "data", "showSearchText", "videoKeywordtopList", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindFragment extends AbstractC4808a implements OnLazyClickListener {

    /* renamed from: q */
    public static final C5309a f28538q = new C5309a(null);
    @NotNull

    /* renamed from: j */
    public ViewPager f28539j;
    @NotNull

    /* renamed from: k */
    public SmartTabLayout f28540k;
    @NotNull

    /* renamed from: l */
    public EditText f28541l;
    @NotNull

    /* renamed from: m */
    public HistorySearchView2 f28542m;
    @NotNull

    /* renamed from: n */
    public TextView f28543n;
    @NotNull

    /* renamed from: o */
    public TextView f28544o;
    @NotNull

    /* renamed from: p */
    public FindAdapter f28545p;

    /* renamed from: r */
    private boolean f28546r;

    /* renamed from: t */
    private int f28548t;

    /* renamed from: w */
    private HashMap f28551w;
    @NotNull

    /* renamed from: s */
    private ArrayList<AbstractC4808a> f28547s = CommonExt.m6454a(SearchLongVideoFragment2.f28587j.m6944a(), SearchShortVideoFragment2.f28591j.m6936a(), SearchLabelFragment2.f28574j.m6948a(), SearchAnchorFragment.f28561j.m6977a());
    @NotNull

    /* renamed from: u */
    private ArrayList<String> f28549u = CommonExt.m6454a("長視頻", "短視頻", "標籤", "主播");

    /* renamed from: v */
    private final C5319k f28550v = new C5319k();

    /* renamed from: E */
    public void m7039E() {
        HashMap hashMap = this.f28551w;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m7022b(int i) {
        if (this.f28551w == null) {
            this.f28551w = new HashMap();
        }
        View view = (View) this.f28551w.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28551w.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_find;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7039E();
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$b */
    /* loaded from: classes2.dex */
    static final class C5310b extends Lambda implements Function1<TextView, Unit> {
        C5310b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7006a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7006a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClickUtils b = ClickUtils.m9801b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            b.m9800c();
            if (FindFragment.this.m7009y()) {
                FindFragment.this.m7034J();
                FindFragment.this.m7016e(false);
                FindFragment.this.m7020b("");
                return;
            }
            FindFragment.this.m7020b(FindFragment.this.m7013u().getText().toString());
        }
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.OnLazyClickListener
    public void onClick(View view) {
        OnLazyClickListener.C5523a.m6366a(this, view);
    }

    /* renamed from: a */
    public final void m7030a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f28539j = viewPager;
    }

    @NotNull
    /* renamed from: s */
    public final ViewPager m7015s() {
        ViewPager viewPager = this.f28539j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7024a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f28540k = smartTabLayout;
    }

    @NotNull
    /* renamed from: t */
    public final SmartTabLayout m7014t() {
        SmartTabLayout smartTabLayout = this.f28540k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m7032a(@NotNull EditText editText) {
        Intrinsics.checkParameterIsNotNull(editText, "<set-?>");
        this.f28541l = editText;
    }

    @NotNull
    /* renamed from: u */
    public final EditText m7013u() {
        EditText editText = this.f28541l;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        }
        return editText;
    }

    /* renamed from: a */
    public final void m7025a(@NotNull HistorySearchView2 historySearchView2) {
        Intrinsics.checkParameterIsNotNull(historySearchView2, "<set-?>");
        this.f28542m = historySearchView2;
    }

    @NotNull
    /* renamed from: v */
    public final HistorySearchView2 m7012v() {
        HistorySearchView2 historySearchView2 = this.f28542m;
        if (historySearchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        return historySearchView2;
    }

    /* renamed from: a */
    public final void m7031a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28543n = textView;
    }

    @NotNull
    /* renamed from: w */
    public final TextView m7011w() {
        TextView textView = this.f28543n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m7021b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28544o = textView;
    }

    @NotNull
    /* renamed from: x */
    public final TextView m7010x() {
        TextView textView = this.f28544o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m7018c(boolean z) {
        this.f28546r = z;
    }

    /* renamed from: y */
    public final boolean m7009y() {
        return this.f28546r;
    }

    /* renamed from: a */
    public final void m7029a(@NotNull FindAdapter dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f28545p = dVar;
    }

    @NotNull
    /* renamed from: z */
    public final FindAdapter m7008z() {
        FindAdapter dVar = this.f28545p;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return dVar;
    }

    @NotNull
    /* renamed from: A */
    public final ArrayList<AbstractC4808a> m7043A() {
        return this.f28547s;
    }

    /* renamed from: a */
    public final void m7023a(@NotNull ArrayList<AbstractC4808a> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28547s = arrayList;
    }

    /* renamed from: B */
    public final int m7042B() {
        return this.f28548t;
    }

    /* renamed from: a */
    public final void m7033a(int i) {
        this.f28548t = i;
    }

    @NotNull
    /* renamed from: C */
    public final ArrayList<String> m7041C() {
        return this.f28549u;
    }

    /* renamed from: b */
    public final void m7019b(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28549u = arrayList;
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/FindFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$a */
    /* loaded from: classes2.dex */
    public static final class C5309a {
        private C5309a() {
        }

        public /* synthetic */ C5309a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FindFragment m7007a() {
            Bundle bundle = new Bundle();
            FindFragment cVar = new FindFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.m27671b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.m27671b("onHiddenChanged===暂停播放");
        m7038F();
    }

    /* renamed from: F */
    private final void m7038F() {
        int size = this.f28547s.size();
        for (int i = 0; i < size; i++) {
            switch (i) {
                case 0:
                    AbstractC4808a aVar = this.f28547s.get(i);
                    if (aVar != null) {
                        ((SearchLongVideoFragment2) aVar).m7341x();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                    }
                case 1:
                    AbstractC4808a aVar2 = this.f28547s.get(i);
                    if (aVar2 != null) {
                        ((SearchShortVideoFragment2) aVar2).m7341x();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                    }
                case 2:
                    AbstractC4808a aVar3 = this.f28547s.get(i);
                    if (aVar3 != null) {
                        ((SearchLabelFragment2) aVar3).m6951x();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLabelFragment2");
                    }
                case 3:
                    AbstractC4808a aVar4 = this.f28547s.get(i);
                    if (aVar4 != null) {
                        ((SearchAnchorFragment) aVar4).m6980x();
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                    }
            }
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f28539j = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f28540k = (SmartTabLayout) findViewById2;
        View findViewById3 = view.findViewById(R.id.et_search);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.et_search)");
        this.f28541l = (EditText) findViewById3;
        View findViewById4 = view.findViewById(R.id.history_search_view);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.history_search_view)");
        this.f28542m = (HistorySearchView2) findViewById4;
        View findViewById5 = view.findViewById(R.id.tvHotRecommend2);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tvHotRecommend2)");
        this.f28543n = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.tvSearch);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.tvSearch)");
        this.f28544o = (TextView) findViewById6;
        TextView textView = this.f28544o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
        }
        C5502h.m6472a(textView, 0L, new C5310b(), 1, null);
        EditText editText = this.f28541l;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        }
        editText.setOnEditorActionListener(new C5311c());
        HistorySearchView2 historySearchView2 = this.f28542m;
        if (historySearchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        historySearchView2.setHistorySearchViewListener(new C5312d());
        EditText editText2 = this.f28541l;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        }
        editText2.addTextChangedListener(this.f28550v);
        m7035I();
        m7036H();
        m7037G();
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3936d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onEditorAction"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$c */
    /* loaded from: classes2.dex */
    static final class C5311c implements TextView.OnEditorActionListener {
        C5311c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            FindFragment.this.m7020b(FindFragment.this.m7013u().getText().toString());
            return true;
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initView$3", "Lcom/niming/weipa/ui/search/view/HistorySearchViewListener;", "clickCell", "", CacheEntity.KEY, "", "clickClearAll", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$d */
    /* loaded from: classes2.dex */
    public static final class C5312d implements HistorySearchViewListener {
        @Override // com.niming.weipa.p274ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo6883a() {
        }

        C5312d() {
        }

        @Override // com.niming.weipa.p274ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo6882a(@NotNull String key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            FindFragment.this.m7020b(key);
            FindFragment.this.m7013u().setText(key);
            FindFragment.this.m7013u().setSelection(key.length());
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$watcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f17432L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$k */
    /* loaded from: classes2.dex */
    public static final class C5319k implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        C5319k() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            String obj = s.toString();
            FindFragment.this.m7017d(false);
            obj.length();
        }
    }

    /* renamed from: G */
    private final void m7037G() {
        SmartTabLayout smartTabLayout = this.f28540k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f28539j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    /* renamed from: H */
    private final void m7036H() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        this.f28545p = new FindAdapter(this.f28547s, this.f28549u, childFragmentManager);
        ViewPager viewPager = this.f28539j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        FindAdapter dVar = this.f28545p;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        viewPager.setAdapter(dVar);
        ViewPager viewPager2 = this.f28539j;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.setOffscreenPageLimit(4);
        ViewPager viewPager3 = this.f28539j;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager3.m31144a(new C5313e());
        FindAdapter dVar2 = this.f28545p;
        if (dVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar2.mo6500a(0) instanceof SearchLongVideoFragment2) {
            FindAdapter dVar3 = this.f28545p;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a = dVar3.mo6500a(0);
            if (a != null) {
                ((SearchLongVideoFragment2) a).m7052b(new C5314f());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
            }
        }
        FindAdapter dVar4 = this.f28545p;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar4.mo6500a(1) instanceof SearchShortVideoFragment2) {
            FindAdapter dVar5 = this.f28545p;
            if (dVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a2 = dVar5.mo6500a(1);
            if (a2 != null) {
                ((SearchShortVideoFragment2) a2).m7052b(new C5315g());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
            }
        }
        FindAdapter dVar6 = this.f28545p;
        if (dVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar6.mo6500a(2) instanceof SearchLabelFragment2) {
            FindAdapter dVar7 = this.f28545p;
            if (dVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a3 = dVar7.mo6500a(2);
            if (a3 != null) {
                ((SearchLabelFragment2) a3).m6964b(new C5316h());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLabelFragment2");
            }
        }
        FindAdapter dVar8 = this.f28545p;
        if (dVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (dVar8.mo6500a(3) instanceof SearchAnchorFragment) {
            FindAdapter dVar9 = this.f28545p;
            if (dVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            Fragment a4 = dVar9.mo6500a(3);
            if (a4 != null) {
                ((SearchAnchorFragment) a4).m6993b(new C5317i());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$e */
    /* loaded from: classes2.dex */
    public static final class C5313e implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5313e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            FindFragment.this.m7033a(i);
            String obj = FindFragment.this.m7013u().getText().toString();
            if (FindFragment.this.m7009y()) {
                FindFragment.this.m7020b(obj);
            } else {
                FindFragment.this.m7020b("");
            }
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$2", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$f */
    /* loaded from: classes2.dex */
    public static final class C5314f implements BaseSearchVideoFragment.AbstractC5306a {
        C5314f() {
        }

        @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment.AbstractC5306a
        /* renamed from: a */
        public void mo7005a(boolean z) {
            FindFragment.this.m7016e(z);
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$3", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$g */
    /* loaded from: classes2.dex */
    public static final class C5315g implements BaseSearchVideoFragment.AbstractC5306a {
        C5315g() {
        }

        @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment.AbstractC5306a
        /* renamed from: a */
        public void mo7005a(boolean z) {
            FindFragment.this.m7016e(z);
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$4", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$h */
    /* loaded from: classes2.dex */
    public static final class C5316h implements SearchLabelFragment2.AbstractC5328b {
        C5316h() {
        }

        @Override // com.niming.weipa.p274ui.search.fragment.SearchLabelFragment2.AbstractC5328b
        /* renamed from: a */
        public void mo6947a(boolean z) {
            FindFragment.this.m7016e(z);
        }
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$initViewPager$5", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$i */
    /* loaded from: classes2.dex */
    public static final class C5317i implements SearchAnchorFragment.AbstractC5321b {
        C5317i() {
        }

        @Override // com.niming.weipa.p274ui.search.fragment.SearchAnchorFragment.AbstractC5321b
        /* renamed from: a */
        public void mo6976a(boolean z) {
            FindFragment.this.m7016e(z);
        }
    }

    /* renamed from: d */
    public final void m7017d(boolean z) {
        if (z) {
            TextView textView = this.f28544o;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
            }
            textView.setText("取消");
            return;
        }
        TextView textView2 = this.f28544o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSearch");
        }
        textView2.setText("搜索");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m7016e(boolean z) {
        this.f28546r = z;
        m7017d(this.f28546r);
        if (z) {
            TextView textView = this.f28543n;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
            }
            textView.setVisibility(8);
            HistorySearchView2 historySearchView2 = this.f28542m;
            if (historySearchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
            }
            historySearchView2.setVisibility(8);
            return;
        }
        TextView textView2 = this.f28543n;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHotRecommend2");
        }
        textView2.setVisibility(0);
        HistorySearchView2 historySearchView22 = this.f28542m;
        if (historySearchView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_search_view");
        }
        historySearchView22.setVisibility(0);
    }

    /* renamed from: I */
    private final void m7035I() {
        m7040D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public final void m7034J() {
        int i = this.f28548t;
        switch (i) {
            case 0:
                if (this.f28547s.get(i) instanceof SearchLongVideoFragment2) {
                    AbstractC4808a aVar = this.f28547s.get(this.f28548t);
                    if (aVar != null) {
                        ((SearchLongVideoFragment2) aVar).m7062A();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                }
                return;
            case 1:
                if (this.f28547s.get(i) instanceof SearchShortVideoFragment2) {
                    AbstractC4808a aVar2 = this.f28547s.get(this.f28548t);
                    if (aVar2 != null) {
                        ((SearchShortVideoFragment2) aVar2).m7062A();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                }
                return;
            case 2:
                if (this.f28547s.get(i) instanceof SearchLabelFragment2) {
                    AbstractC4808a aVar3 = this.f28547s.get(this.f28548t);
                    if (aVar3 != null) {
                        ((SearchLabelFragment2) aVar3).m6950y();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLabelFragment2");
                }
                return;
            case 3:
                if (this.f28547s.get(i) instanceof SearchAnchorFragment) {
                    AbstractC4808a aVar4 = this.f28547s.get(this.f28548t);
                    if (aVar4 != null) {
                        ((SearchAnchorFragment) aVar4).m6979y();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7020b(String str) {
        int i = this.f28548t;
        switch (i) {
            case 0:
                if (this.f28547s.get(i) instanceof SearchLongVideoFragment2) {
                    AbstractC4808a aVar = this.f28547s.get(this.f28548t);
                    if (aVar != null) {
                        ((SearchLongVideoFragment2) aVar).m7049c(str);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLongVideoFragment2");
                    }
                }
                break;
            case 1:
                if (this.f28547s.get(i) instanceof SearchShortVideoFragment2) {
                    AbstractC4808a aVar2 = this.f28547s.get(this.f28548t);
                    if (aVar2 != null) {
                        ((SearchShortVideoFragment2) aVar2).m7049c(str);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchShortVideoFragment2");
                    }
                }
                break;
            case 2:
                if (this.f28547s.get(i) instanceof SearchLabelFragment2) {
                    AbstractC4808a aVar3 = this.f28547s.get(this.f28548t);
                    if (aVar3 != null) {
                        ((SearchLabelFragment2) aVar3).m6960c(str);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchLabelFragment2");
                    }
                }
                break;
            case 3:
                if (this.f28547s.get(i) instanceof SearchAnchorFragment) {
                    AbstractC4808a aVar4 = this.f28547s.get(this.f28548t);
                    if (aVar4 != null) {
                        ((SearchAnchorFragment) aVar4).m6989c(str);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.fragment.SearchAnchorFragment");
                    }
                }
                break;
        }
        EditText editText = this.f28541l;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        }
        KeyboardUtils.m27121b(editText);
    }

    /* compiled from: FindFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/FindFragment$videoKeywordtopList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.c$j */
    /* loaded from: classes2.dex */
    public static final class C5318j extends AbsHttpCallback {
        C5318j() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FindFragment.this.m7012v().setHistories(JSONUtil.m9778b(result.getData(), HotSearchModel.class));
            }
        }
    }

    /* renamed from: D */
    public final void m7040D() {
        HttpHelper2.m8877a().m8805o(new C5318j());
    }
}
