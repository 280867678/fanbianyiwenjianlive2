package com.hex.wanshiwu.v2.nidongde.xiaozhu.collection;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: XiaoZhuCollectionDashboardFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDashboardFragment */
/* loaded from: classes2.dex */
public final class XiaoZhuCollectionDashboardFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31867fa = new Companion(null);

    /* renamed from: ga */
    public XiaoZhuCollectionDashboardAdapter f31868ga;

    /* compiled from: XiaoZhuCollectionDashboardFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDashboardFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiaoZhuCollectionDashboardFragment m10025a() {
            return new XiaoZhuCollectionDashboardFragment();
        }
    }

    /* renamed from: a */
    public static final void m10027a(XiaoZhuCollectionDashboardFragment this$0, XiaoZhuChannelsResponse xiaoZhuChannelsResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10026a(xiaoZhuChannelsResponse.getChannels());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new StaggeredGridLayoutManager(3, 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), true, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31868ga = new XiaoZhuCollectionDashboardAdapter(this, R.layout.mm_dashboard_item);
        XiaoZhuCollectionDashboardAdapter xiaoZhuCollectionDashboardAdapter = this.f31868ga;
        if (xiaoZhuCollectionDashboardAdapter != null) {
            xiaoZhuCollectionDashboardAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.M.b.h
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    XiaoZhuCollectionDashboardFragment.m10028a(XiaoZhuCollectionDashboardFragment.this, baseQuickAdapter, view, i);
                }
            });
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m10029Va() {
        if (XiaoZhuApi.f31834a.m10081a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XiaoZhuApi a = XiaoZhuApi.f31834a.m10081a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(XiaoZhuApi.DefaultImpls.m10076a(a, 0, 0, null, 7, null).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.M.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuCollectionDashboardFragment.m10027a(XiaoZhuCollectionDashboardFragment.this, (XiaoZhuChannelsResponse) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m10029Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public XiaoZhuCollectionDashboardAdapter mo9175Oa() {
        XiaoZhuCollectionDashboardAdapter xiaoZhuCollectionDashboardAdapter = this.f31868ga;
        if (xiaoZhuCollectionDashboardAdapter != null) {
            return xiaoZhuCollectionDashboardAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xz_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.xz_toolbar);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
    }

    /* renamed from: a */
    public static final void m10028a(XiaoZhuCollectionDashboardFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiaoZhuChannel xiaoZhuChannel = obj instanceof XiaoZhuChannel ? (XiaoZhuChannel) obj : null;
        if (xiaoZhuChannel != null) {
            Context Ea = this$0.m38810Ea();
            XiaoZhuCollectionDetailActivity.Companion companion = XiaoZhuCollectionDetailActivity.Companion;
            Context Ea2 = this$0.m38810Ea();
            Intrinsics.m3926b(Ea2, "requireContext()");
            Ea.startActivity(companion.m10024a(Ea2, String.valueOf(xiaoZhuChannel.getId()), xiaoZhuChannel.getTitle()));
        }
    }

    /* renamed from: a */
    public final void m10026a(List<XiaoZhuChannel> list) {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiaoZhuCollectionDashboardAdapter xiaoZhuCollectionDashboardAdapter = this.f31868ga;
        if (xiaoZhuCollectionDashboardAdapter != null) {
            xiaoZhuCollectionDashboardAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
