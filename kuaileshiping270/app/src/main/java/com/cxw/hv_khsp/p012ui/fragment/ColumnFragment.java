package com.cxw.hv_khsp.p012ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.adapter.ColumnAdapter;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.cxw.hv_khsp.p012ui.activity.InfoFlowActivity;
import com.cxw.hv_khsp.p012ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment */
/* loaded from: classes4.dex */
public final class ColumnFragment extends BaseFragment<KhSpViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public int OooOO0O = 1;

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2839OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public C2839OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, TtmlNode.TAG_P);
                SmartRefreshLayout smartRefreshLayout = ColumnFragment.OooOOo0(ColumnFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ColumnFragment.this.OooOo0O().OoooOoo(pageEntity.getRecords());
                } else if (pageEntity.getRecords().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ColumnFragment.this.OooOo0O().OooO0Oo(pageEntity.getRecords());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            ColumnFragment columnFragment = ColumnFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(columnFragment, v0Var, new C2839OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1439gr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ColumnFragment.this.OooOO0O = 1;
            ColumnFragment.this.OooOo0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ColumnFragment.this.OooOO0O++;
            ColumnFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<ColumnAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ColumnAdapter invoke() {
            return new ColumnAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ColumnFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO0OoO0 {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "view");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PageEntity.Record record = (PageEntity.Record) item;
                int id = view.getId();
                if (id == R$id.more) {
                    ColumnFragment columnFragment = ColumnFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("ModuleId", record.getId()), C1976vs.OooO00o("Title", record.getModuleName())};
                    FragmentActivity activity = columnFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, InfoFlowActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                    }
                } else if (id == R$id.thumb1) {
                    ColumnFragment columnFragment2 = ColumnFragment.this;
                    C1795qs[] qsVarArr2 = {C1976vs.OooO00o("ChannelId", record.getProductlist().get(0).getChannelId()), C1976vs.OooO00o("VideoId", record.getProductlist().get(0).getProductId())};
                    FragmentActivity activity2 = columnFragment2.getActivity();
                    if (activity2 != null) {
                        Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                        activity2.startActivity(intent2);
                    }
                } else if (id == R$id.thumb2) {
                    ColumnFragment columnFragment3 = ColumnFragment.this;
                    C1795qs[] qsVarArr3 = {C1976vs.OooO00o("ChannelId", record.getProductlist().get(1).getChannelId()), C1976vs.OooO00o("VideoId", record.getProductlist().get(1).getProductId())};
                    FragmentActivity activity3 = columnFragment3.getActivity();
                    if (activity3 != null) {
                        Intent intent3 = new Intent(activity3, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent3, (C1795qs[]) Arrays.copyOf(qsVarArr3, 2));
                        activity3.startActivity(intent3);
                    }
                } else if (id == R$id.thumb3) {
                    ColumnFragment columnFragment4 = ColumnFragment.this;
                    C1795qs[] qsVarArr4 = {C1976vs.OooO00o("ChannelId", record.getProductlist().get(2).getChannelId()), C1976vs.OooO00o("VideoId", record.getProductlist().get(2).getProductId())};
                    FragmentActivity activity4 = columnFragment4.getActivity();
                    if (activity4 != null) {
                        Intent intent4 = new Intent(activity4, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent4, (C1795qs[]) Arrays.copyOf(qsVarArr4, 2));
                        activity4.startActivity(intent4);
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.PageEntity.Record");
            }
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ColumnFragment columnFragment) {
        return columnFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0O0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().Ooooo0o(new OooO0o());
    }

    public final ColumnAdapter OooOo0O() {
        return (ColumnAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooO.clear();
        this.OooO.put("pageIndex", Integer.valueOf(this.OooOO0O));
        this.OooO.put("pageSize", 20);
        OooO().OooOOOO(this.OooO);
    }
}
