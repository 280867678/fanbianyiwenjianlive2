package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.SearchIndexModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.HistroySearchUtil;
import com.niming.weipa.p298ui.focus_on.adapter.FindSamplePagerAdapter;
import com.niming.weipa.p298ui.search.view.HistorySearchView;
import com.niming.weipa.p298ui.search.view.HistorySearchView2;
import com.niming.weipa.p298ui.search.view.HistorySearchViewListener;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindSampleFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0006\u0010\u000b\u001a\u00020\bJ\u0012\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0016J\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u0010\u0010\u0019\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "simpleResultListener", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment$SimpleResultListener;", "getViewRes", "", "initData", "", "initHistory", "initHotSearch", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "datas", "", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "hotDatas", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "onClick", "v", "searchIndex", "setHistorySearchViewData", "setSimpleResultListener", "Companion", "SimpleResultListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindSampleFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5618a f30208j = new C5618a(null);

    /* renamed from: k */
    private AbstractC5619b f30209k;

    /* renamed from: l */
    private HashMap f30210l;

    /* compiled from: FindSampleFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FindSampleFragment$SimpleResultListener;", "", "clickData", "", "data", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5619b {
        /* renamed from: a */
        void mo9903a(@Nullable String str);
    }

    /* renamed from: a */
    public View m9917a(int i) {
        if (this.f30210l == null) {
            this.f30210l = new HashMap();
        }
        View view = (View) this.f30210l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30210l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_find_sample;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9908u();
    }

    /* renamed from: u */
    public void m9908u() {
        HashMap hashMap = this.f30210l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FindSampleFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FindSampleFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$a */
    /* loaded from: classes2.dex */
    public static final class C5618a {
        private C5618a() {
        }

        public /* synthetic */ C5618a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FindSampleFragment m9904a() {
            Bundle bundle = new Bundle();
            FindSampleFragment hVar = new FindSampleFragment();
            hVar.setArguments(bundle);
            return hVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((HistorySearchView2) m9917a(C5205R.C5207id.hot_search_view));
        m9907v();
        m9905x();
    }

    /* renamed from: v */
    private final void m9907v() {
        m9909t();
    }

    /* compiled from: FindSampleFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FindSampleFragment$initHotSearch$1", "Lcom/niming/weipa/ui/search/view/HistorySearchViewListener;", "clickCell", "", CacheEntity.KEY, "", "clickClearAll", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$d */
    /* loaded from: classes2.dex */
    public static final class C5621d implements HistorySearchViewListener {
        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7156a() {
        }

        C5621d() {
        }

        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7155a(@NotNull String key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            HistroySearchUtil.save(key);
            AbstractC5619b bVar = FindSampleFragment.this.f30209k;
            if (bVar != null) {
                bVar.mo9903a(key);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final void m9906w() {
        HistorySearchView2 historySearchView2 = (HistorySearchView2) m9917a(C5205R.C5207id.hot_search_view);
        if (historySearchView2 != null) {
            historySearchView2.setHistorySearchViewListener(new C5621d());
        }
    }

    /* compiled from: FindSampleFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FindSampleFragment$initHistory$1", "Lcom/niming/weipa/ui/search/view/HistorySearchViewListener;", "clickCell", "", CacheEntity.KEY, "", "clickClearAll", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$c */
    /* loaded from: classes2.dex */
    public static final class C5620c implements HistorySearchViewListener {
        C5620c() {
        }

        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7156a() {
            HistroySearchUtil.removeALL();
            FindSampleFragment.this.m9911r();
        }

        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7155a(@Nullable String str) {
            HistroySearchUtil.save(str);
            AbstractC5619b bVar = FindSampleFragment.this.f30209k;
            if (bVar != null) {
                bVar.mo9903a(str);
            }
        }
    }

    /* renamed from: x */
    private final void m9905x() {
        m9911r();
        ((HistorySearchView) m9917a(C5205R.C5207id.history_search_view)).setHistorySearchViewListener(new C5620c());
    }

    /* renamed from: r */
    public final void m9911r() {
        ((HistorySearchView) m9917a(C5205R.C5207id.history_search_view)).setHistories(HistroySearchUtil.getSearchHistories());
    }

    /* renamed from: a */
    public final void m9913a(@NotNull List<? extends SearchIndexModel.TagBean> datas, @NotNull List<? extends SearchIndexModel.HotBean> hotDatas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        Intrinsics.checkParameterIsNotNull(hotDatas, "hotDatas");
        ViewPager viewPager = (ViewPager) m9917a(C5205R.C5207id.viewPager);
        if (viewPager != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new FindSamplePagerAdapter(childFragmentManager, datas, hotDatas));
        }
        ViewPager viewPager2 = (ViewPager) m9917a(C5205R.C5207id.viewPager);
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(datas.size());
        }
        m9910s();
    }

    /* renamed from: s */
    public final void m9910s() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) m9917a(C5205R.C5207id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) m9917a(C5205R.C5207id.viewPager));
        }
    }

    /* renamed from: a */
    public final void m9916a(@Nullable AbstractC5619b bVar) {
        this.f30209k = bVar;
    }

    /* compiled from: FindSampleFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FindSampleFragment$searchIndex$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$e */
    /* loaded from: classes2.dex */
    public static final class C5622e extends AbsHttpCallback {
        C5622e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            FindSampleFragment.this.setStatusComplete();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                SearchIndexModel parseObject = (SearchIndexModel) JSONUtil.m12169a(result.getData(), SearchIndexModel.class);
                FindSampleFragment.this.m9906w();
                ArrayList a = CommonExt.m6539a(new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                List<SearchIndexModel.KeywordBean> keyword = parseObject.getKeyword();
                Intrinsics.checkExpressionValueIsNotNull(keyword, "parseObject.keyword");
                for (SearchIndexModel.KeywordBean it : keyword) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    a.add(it.getKeyword());
                }
                HistorySearchView2 historySearchView2 = (HistorySearchView2) FindSampleFragment.this.m9917a(C5205R.C5207id.hot_search_view);
                if (historySearchView2 != null) {
                    historySearchView2.setHistories(a);
                }
                SearchIndexModel.TagBean tagBean = new SearchIndexModel.TagBean();
                tagBean.setTitle("热播");
                tagBean.setId(-1);
                parseObject.getTag().add(0, tagBean);
                FindSampleFragment hVar = FindSampleFragment.this;
                List<SearchIndexModel.TagBean> tag = parseObject.getTag();
                Intrinsics.checkExpressionValueIsNotNull(tag, "parseObject.tag");
                List<SearchIndexModel.HotBean> hot = parseObject.getHot();
                Intrinsics.checkExpressionValueIsNotNull(hot, "parseObject.hot");
                hVar.m9913a(tag, hot);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: t */
    public final void m9909t() {
        HttpHelper2.m11293a().m11168q(new C5622e());
    }
}
