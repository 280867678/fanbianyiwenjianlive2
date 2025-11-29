package com.niming.weipa.ui.focus_on;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.db.HistroySearchUtil;
import com.niming.weipa.model.SearchIndexModel;
import com.niming.weipa.ui.search.view.HistorySearchView;
import com.niming.weipa.ui.search.view.HistorySearchView2;
import com.niming.weipa.utils.j;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindSampleFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0006\u0010\u000b\u001a\u00020\bJ\u0012\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0016J\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u0010\u0010\u0019\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "simpleResultListener", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment$SimpleResultListener;", "getViewRes", "", "initData", "", "initHistory", "initHotSearch", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "datas", "", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "hotDatas", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "onClick", "v", "searchIndex", "setHistorySearchViewData", "setSimpleResultListener", "Companion", "SimpleResultListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class h extends com.niming.weipa.base.a {
    public static final a D0 = new a(null);
    private b B0;
    private HashMap C0;

    /* compiled from: FindSampleFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final h a() {
            Bundle bundle = new Bundle();
            h hVar = new h();
            hVar.setArguments(bundle);
            return hVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FindSampleFragment.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(@Nullable String str);
    }

    /* compiled from: FindSampleFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.niming.weipa.ui.search.view.a {
        d() {
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a() {
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a(@NotNull String key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            HistroySearchUtil.save(key);
            b bVar = h.this.B0;
            if (bVar != null) {
                bVar.a(key);
            }
        }
    }

    /* compiled from: FindSampleFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            h.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                SearchIndexModel parseObject = (SearchIndexModel) g.b(result.getData(), SearchIndexModel.class);
                h.this.z();
                ArrayList a2 = j.a(new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                List<SearchIndexModel.KeywordBean> keyword = parseObject.getKeyword();
                Intrinsics.checkExpressionValueIsNotNull(keyword, "parseObject.keyword");
                for (SearchIndexModel.KeywordBean it : keyword) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    a2.add(it.getKeyword());
                }
                HistorySearchView2 historySearchView2 = (HistorySearchView2) h.this.a(R.id.hot_search_view);
                if (historySearchView2 != null) {
                    historySearchView2.setHistories(a2);
                }
                SearchIndexModel.TagBean tagBean = new SearchIndexModel.TagBean();
                tagBean.setTitle("热播");
                tagBean.setId(-1);
                parseObject.getTag().add(0, tagBean);
                h hVar = h.this;
                List<SearchIndexModel.TagBean> tag = parseObject.getTag();
                Intrinsics.checkExpressionValueIsNotNull(tag, "parseObject.tag");
                List<SearchIndexModel.HotBean> hot = parseObject.getHot();
                Intrinsics.checkExpressionValueIsNotNull(hot, "parseObject.hot");
                hVar.a(tag, hot);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void x() {
        v();
    }

    private final void y() {
        w();
        ((HistorySearchView) a(R.id.history_search_view)).setHistorySearchViewListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        HistorySearchView2 historySearchView2 = (HistorySearchView2) a(R.id.hot_search_view);
        if (historySearchView2 != null) {
            historySearchView2.setHistorySearchViewListener(new d());
        }
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_find_sample;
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
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void u() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) a(R.id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) a(R.id.viewPager));
        }
    }

    public final void v() {
        com.niming.weipa.e.c.b().n(new e());
    }

    public final void w() {
        ((HistorySearchView) a(R.id.history_search_view)).setHistories(HistroySearchUtil.getSearchHistories());
    }

    /* compiled from: FindSampleFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.niming.weipa.ui.search.view.a {
        c() {
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a() {
            HistroySearchUtil.removeALL();
            h.this.w();
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a(@Nullable String str) {
            HistroySearchUtil.save(str);
            b bVar = h.this.B0;
            if (bVar != null) {
                bVar.a(str);
            }
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((HistorySearchView2) a(R.id.hot_search_view));
        x();
        y();
    }

    public final void a(@NotNull List<? extends SearchIndexModel.TagBean> datas, @NotNull List<? extends SearchIndexModel.HotBean> hotDatas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        Intrinsics.checkParameterIsNotNull(hotDatas, "hotDatas");
        ViewPager viewPager = (ViewPager) a(R.id.viewPager);
        if (viewPager != null) {
            androidx.fragment.app.g childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new com.niming.weipa.ui.focus_on.adapter.g(childFragmentManager, datas, hotDatas));
        }
        ViewPager viewPager2 = (ViewPager) a(R.id.viewPager);
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(datas.size());
        }
        u();
    }

    public final void a(@Nullable b bVar) {
        this.B0 = bVar;
    }
}
