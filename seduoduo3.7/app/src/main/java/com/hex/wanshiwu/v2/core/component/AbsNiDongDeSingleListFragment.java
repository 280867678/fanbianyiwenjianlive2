package com.hex.wanshiwu.v2.core.component;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: AbsNiDongDeSingleListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment */
/* loaded from: classes2.dex */
public abstract class AbsNiDongDeSingleListFragment extends BaseNiDongDeFragment {

    /* renamed from: ea */
    public boolean f29025ea = true;

    /* renamed from: a */
    public static final void m14638a(AbsNiDongDeSingleListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_ni_dong_de_common_single_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        mo9173Qa();
        m14639Ta();
        m14640Sa();
        if (!mo9172Ua()) {
            mo9159n(true);
        }
    }

    @NotNull
    /* renamed from: Na */
    public abstract RecyclerView.LayoutManager mo9176Na();

    @NotNull
    /* renamed from: Oa */
    public abstract Object mo9175Oa();

    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return null;
    }

    /* renamed from: Qa */
    public abstract void mo9173Qa();

    /* renamed from: Ra */
    public void mo11803Ra() {
    }

    /* renamed from: Sa */
    public final void m14640Sa() {
        View R = m38794R();
        View view = null;
        View refreshLayout = R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout);
        Intrinsics.m3926b(refreshLayout, "refreshLayout");
        mo9164a((SmartRefreshLayout) refreshLayout);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.refreshLayout);
        }
        ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.a.a.a
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                AbsNiDongDeSingleListFragment.m14638a(AbsNiDongDeSingleListFragment.this, refreshLayout2);
            }
        });
    }

    /* renamed from: Ta */
    public final void m14639Ta() {
        View R = m38794R();
        View view = null;
        View rv_content = R == null ? null : R.findViewById(C5413R.C5417id.rv_content);
        Intrinsics.m3926b(rv_content, "rv_content");
        mo9288a((RecyclerView) rv_content);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(mo9176Na());
        RecyclerView.ItemDecoration Pa = mo9174Pa();
        if (Pa != null) {
            View R3 = m38794R();
            ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content))).m37547a(Pa);
        }
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.rv_content);
        }
        ((RecyclerView) view).setAdapter((RecyclerView.Adapter) mo9175Oa());
        mo11803Ra();
    }

    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return false;
    }

    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
    }

    /* renamed from: a */
    public abstract void mo9164a(@NotNull SmartRefreshLayout smartRefreshLayout);

    /* renamed from: n */
    public abstract void mo9159n(boolean z);

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        if (this.f29025ea) {
            this.f29025ea = false;
            if (mo9172Ua()) {
                mo9159n(true);
            }
        }
    }
}
