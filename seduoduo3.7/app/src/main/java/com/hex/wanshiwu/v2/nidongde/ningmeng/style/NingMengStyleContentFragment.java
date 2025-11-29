package com.hex.wanshiwu.v2.nidongde.ningmeng.style;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMStyleUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengStyleContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStyleContentFragment */
/* loaded from: classes2.dex */
public final class NingMengStyleContentFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31074fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public final NingMengStyleContentAdapter f31075ga = new NingMengStyleContentAdapter(R.layout.fg_style_item);
    @Nullable

    /* renamed from: ha */
    public ArrayList<NingMengLabel> f31076ha;

    /* compiled from: NingMengStyleContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStyleContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengStyleContentFragment m11741a(@NotNull List<NingMengLabel> styles) {
            Intrinsics.m3923c(styles, "styles");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(styles));
            NingMengStyleContentFragment ningMengStyleContentFragment = new NingMengStyleContentFragment();
            ningMengStyleContentFragment.m38703m(bundle);
            return ningMengStyleContentFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31076ha = m38812Da().getParcelableArrayList("key_activity_param_1");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 3);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        return this.f31075ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31075ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.v.d.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NingMengStyleContentFragment.m11744a(NingMengStyleContentFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11745Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31075ga.m31943r().m31810h();
        ArrayList<NingMengLabel> arrayList = this.f31076ha;
        if (arrayList != null) {
            m11742a(arrayList);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m11745Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.fg_action_bar_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.v.d.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                NingMengStyleContentFragment.m11743a(NingMengStyleContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final void m11743a(NingMengStyleContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m11744a(NingMengStyleContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        NingMengLabel ningMengLabel = obj instanceof NingMengLabel ? (NingMengLabel) obj : null;
        if (ningMengLabel != null) {
            NingMengStyleDetailActivity.Companion companion = NingMengStyleDetailActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m11740a(Ca, NMStyleUtil.f31084a.m11720a(ningMengLabel.getVlId()), ningMengLabel.getVlName()));
        }
    }

    /* renamed from: a */
    public final void m11742a(ArrayList<NingMengLabel> arrayList) {
        this.f31075ga.m31976b(arrayList);
    }
}
