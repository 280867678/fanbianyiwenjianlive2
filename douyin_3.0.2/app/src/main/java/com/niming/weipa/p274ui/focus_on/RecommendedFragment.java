package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.LogUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.adapter.RecommendedAdapter;
import com.niming.weipa.p274ui.focus_on.widget.RecommendModelVideo1View;
import com.niming.weipa.p274ui.search.view.NoDataEmptyView;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0007J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006*"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecyclerView", "", "initRefresh", "initView", "view", "Landroid/view/View;", "loadData", "loadNet", "", "onClick", "v", "onDestroy", "onDestroyView", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "videoModule", "videoModuleCache", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C5060a f27630j = new C5060a(null);
    @Nullable

    /* renamed from: k */
    private RecommendedAdapter f27631k;
    @Nullable

    /* renamed from: l */
    private RecyclerView f27632l;
    @Nullable

    /* renamed from: m */
    private XRefreshLayout f27633m;

    /* renamed from: n */
    private HashMap f27634n;

    /* renamed from: a */
    public View m8147a(int i) {
        if (this.f27634n == null) {
            this.f27634n = new HashMap();
        }
        View view = (View) this.f27634n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27634n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_recommended;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    /* renamed from: x */
    public void m8136x() {
        HashMap hashMap = this.f27634n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8143a(@Nullable RecommendedAdapter nVar) {
        this.f27631k = nVar;
    }

    @Nullable
    /* renamed from: s */
    public final RecommendedAdapter m8141s() {
        return this.f27631k;
    }

    /* renamed from: a */
    public final void m8146a(@Nullable RecyclerView recyclerView) {
        this.f27632l = recyclerView;
    }

    @Nullable
    /* renamed from: t */
    public final RecyclerView m8140t() {
        return this.f27632l;
    }

    /* renamed from: a */
    public final void m8145a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f27633m = xRefreshLayout;
    }

    @Nullable
    /* renamed from: u */
    public final XRefreshLayout m8139u() {
        return this.f27633m;
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/RecommendedFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.o$a */
    /* loaded from: classes2.dex */
    public static final class C5060a {
        private C5060a() {
        }

        public /* synthetic */ C5060a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RecommendedFragment m8133a() {
            Bundle bundle = new Bundle();
            RecommendedFragment oVar = new RecommendedFragment();
            oVar.setArguments(bundle);
            return oVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f27632l = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f27633m = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f27633m);
        m8134z();
        m8135y();
        m8142c(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8144a(@NotNull NoticeEvent notice) {
        boolean z;
        boolean z2;
        int i;
        List<RecommendModel> data;
        RecommendModel recommendModel;
        List<RecommendModel> data2;
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        LogUtils.m27672b("adapterVisibleList", "notice");
        if (notice.isCode(1)) {
            Object data3 = notice.getData();
            if (data3 != null) {
                z2 = ((Integer) data3).intValue() == 1;
                z = z2;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        } else {
            z2 = true;
            z = true;
        }
        if (notice.isCode(2)) {
            z2 = true;
        } else if (notice.isCode(3)) {
            z2 = false;
        }
        RecommendedAdapter nVar = this.f27631k;
        ArrayList<Integer> g = nVar != null ? nVar.m8421g() : null;
        if (g != null) {
            CollectionsKt.sort(g);
        }
        if (g == null) {
            Intrinsics.throwNpe();
        }
        Iterator<Integer> it = g.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = 0;
                break;
            }
            Integer i2 = it.next();
            LogUtils.m27672b("adapterVisibleList", "i = " + i2);
            RecommendedAdapter nVar2 = this.f27631k;
            if (nVar2 == null || (data2 = nVar2.getData()) == null) {
                recommendModel = null;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(i2, "i");
                recommendModel = data2.get(i2.intValue());
            }
            if (Intrinsics.areEqual(recommendModel != null ? recommendModel.getModule() : null, RecommendModel.CLIENT_MODULE_VIDEO_1)) {
                Intrinsics.checkExpressionValueIsNotNull(i2, "i");
                i = i2.intValue();
                break;
            }
        }
        RecyclerView recyclerView = this.f27632l;
        RecyclerView.AbstractC0832u j = recyclerView != null ? recyclerView.m32906j(i) : null;
        if ((j != null ? j.f6243a : null) instanceof RecommendModelVideo1View) {
            View view = j.f6243a;
            if (view != null) {
                RecommendModelVideo1View recommendModelVideo1View = (RecommendModelVideo1View) view;
                LogUtils.m27672b("adapterVisibleList", "isPlay = " + z2);
                if (z2) {
                    recommendModelVideo1View.m8094c();
                } else {
                    recommendModelVideo1View.m8096b();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View");
            }
        }
        if (!z) {
            LogUtils.m27672b("adapterVisibleList", "isCurrentTab = " + z);
            RecommendedAdapter nVar3 = this.f27631k;
            IntRange indices = (nVar3 == null || (data = nVar3.getData()) == null) ? null : CollectionsKt.getIndices(data);
            if (indices == null) {
                Intrinsics.throwNpe();
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            if (first <= last) {
                while (true) {
                    RecyclerView recyclerView2 = this.f27632l;
                    RecyclerView.AbstractC0832u j2 = recyclerView2 != null ? recyclerView2.m32906j(first) : null;
                    if ((j2 != null ? j2.f6243a : null) instanceof RecommendModelVideo1View) {
                        View view2 = j2.f6243a;
                        if (view2 != null) {
                            ((RecommendModelVideo1View) view2).m8103a();
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View");
                        }
                    }
                    if (first != last) {
                        first++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.o$c */
    /* loaded from: classes2.dex */
    public static final class C5062c implements OnRefreshListener {
        C5062c() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecommendedFragment.this.m8137w();
        }
    }

    /* renamed from: y */
    private final void m8135y() {
        XRefreshLayout xRefreshLayout = this.f27633m;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5928b(new C5062c());
        }
        XRefreshLayout xRefreshLayout2 = this.f27633m;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5944N(false);
        }
    }

    /* renamed from: z */
    private final void m8134z() {
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f27631k = new RecommendedAdapter(activity);
        RecyclerView recyclerView = this.f27632l;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f26512c));
        }
        RecyclerView recyclerView2 = this.f27632l;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f27631k);
        }
        RecyclerView recyclerView3 = this.f27632l;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        RecyclerView recyclerView4 = this.f27632l;
        if (recyclerView4 != null) {
            recyclerView4.mo9914a(new C5061b());
        }
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, m3936d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$initRecyclerView$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.o$b */
    /* loaded from: classes2.dex */
    public static final class C5061b extends RecyclerView.AbstractC0819k {
        C5061b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(@NotNull RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
            super.mo8132a(recyclerView, i, i2);
            if (i2 > 0) {
                LogUtils.m27672b("onScrolled", "手指向上");
            } else {
                LogUtils.m27672b("onScrolled", "手指向下");
            }
        }
    }

    /* renamed from: c */
    public final void m8142c(boolean z) {
        LogUtils.m27671b("loadNet = " + z);
        if (z) {
            m8137w();
        } else {
            m8138v();
        }
    }

    /* renamed from: v */
    public final void m8138v() {
        m8137w();
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$videoModule$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.o$d */
    /* loaded from: classes2.dex */
    public static final class C5063d extends AbsHttpCallback {
        C5063d() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), RecommendModel.class);
                if (b.size() == 0) {
                    RecommendedAdapter s = RecommendedFragment.this.m8141s();
                    if (s != null) {
                        s.removeHeaderView();
                    }
                    NoDataEmptyView noDataEmptyView = new NoDataEmptyView(RecommendedFragment.this.getContext());
                    RecommendedAdapter s2 = RecommendedFragment.this.m8141s();
                    if (s2 != null) {
                        s2.addHeaderView(noDataEmptyView);
                    }
                } else {
                    RecommendedAdapter s3 = RecommendedFragment.this.m8141s();
                    if (s3 != null) {
                        s3.removeHeaderView();
                    }
                }
                RecommendedAdapter s4 = RecommendedFragment.this.m8141s();
                if (s4 != null) {
                    s4.replaceAll(b);
                }
            }
            RecommendedFragment.this.setStatusComplete();
            XRefreshLayout u = RecommendedFragment.this.m8139u();
            if (u != null) {
                u.mo5905q();
            }
        }
    }

    /* renamed from: w */
    public final void m8137w() {
        HttpHelper2.m8877a().m8803p(new C5063d());
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f27631k = null;
        this.f27632l = null;
        this.f27633m = null;
        LogUtils.m27671b("onDestroyView RecommendedFragment");
        m8136x();
    }
}
