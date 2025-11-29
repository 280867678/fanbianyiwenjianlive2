package com.cxw.hv_xj.p023ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.cxw.hv_xj.adapter.ActressAdapter;
import com.cxw.hv_xj.adapter.BaseSectionAdapter;
import com.cxw.hv_xj.bean.BaseSection;
import com.cxw.hv_xj.bean.ChannelEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.databinding.XjFragmentChannelBinding;
import com.cxw.hv_xj.net.XjViewModel;
import com.cxw.hv_xj.p023ui.activity.ChannelSectionMoreActivity;
import com.cxw.hv_xj.p023ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment */
/* loaded from: classes5.dex */
public final class ChannelFragment extends BaseFragment<XjViewModel, XjFragmentChannelBinding> {
    public final ArrayList<BaseSection> OooO = new ArrayList<>();
    public int OooOO0 = 1;
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                BaseSection baseSection = (BaseSection) item;
                if (baseSection.isHeader()) {
                    ChannelFragment channelFragment = ChannelFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("SpId", baseSection.getSpid()), C1976vs.OooO00o("Title", baseSection.getName())};
                    FragmentActivity activity = channelFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ChannelSectionMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                ChannelFragment channelFragment2 = ChannelFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", baseSection.getVodid()), C1976vs.OooO00o("Pic", baseSection.getCover())};
                FragmentActivity activity2 = channelFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.BaseSection");
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ChannelEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2962OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChannelEntity, C2122zs> {
            public C2962OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChannelEntity channelEntity) {
                C1907tw.OooO0o0(channelEntity, "c");
                ChannelFragment.this.OooOo(channelEntity.getActorrows());
                for (ChannelEntity.Row row : channelEntity.getRows()) {
                    ChannelFragment.this.OooO.add(new BaseSection(row.getSpname(), row.getSpid(), null, null, null, null, 60, null));
                    for (Vod vod : C1832rt.OooOo0O(row.getVodrows(), 6)) {
                        ChannelFragment.this.OooO.add(new BaseSection(null, null, vod.getVodid(), vod.getTitle(), vod.getCoverpic(), vod.getDuration(), 3, null));
                    }
                }
                SmartRefreshLayout smartRefreshLayout = ChannelFragment.OooOOo0(ChannelFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ChannelFragment.this.OooOo0o().OoooOoo(ChannelFragment.this.OooO);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ChannelFragment.this.OooOo0o().OooO0Oo(ChannelFragment.this.OooO);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChannelEntity channelEntity) {
                OooO0O0(channelEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                ChannelFragment.OooOOo0(ChannelFragment.this).OooO0OO.OooOOo0();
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
        public final void onChanged(AbstractC1948v0<ChannelEntity> v0Var) {
            ChannelFragment channelFragment = ChannelFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(channelFragment, v0Var, new C2962OooO00o(), new OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChannelFragment.this.OooOO0 = 1;
            ChannelFragment.this.OooO().OooO0oo(ChannelFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChannelFragment.this.OooOO0++;
            ChannelFragment.this.OooO().OooO0oo(ChannelFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<BaseSectionAdapter> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseSectionAdapter invoke() {
            return new BaseSectionAdapter(R$layout.xj_item_base_section_title_layout, R$layout.xj_item_base_section_content_layout, ChannelFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.ChannelFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ChannelEntity.Actorrow actorrow = (ChannelEntity.Actorrow) item;
                ChannelFragment channelFragment = ChannelFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("SpId", actorrow.getSpid()), C1976vs.OooO00o("Title", actorrow.getIntro())};
                FragmentActivity activity = channelFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ChannelSectionMoreActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.ChannelEntity.Actorrow");
        }
    }

    public static final /* synthetic */ XjFragmentChannelBinding OooOOo0(ChannelFragment channelFragment) {
        return channelFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        XjFragmentChannelBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0Oo);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(4), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.Oooo00o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooO());
    }

    public final void OooOo(List<ChannelEntity.Actorrow> list) {
        if (OooOo0o().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.xj_item_channel_actress_header_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                ActressAdapter actressAdapter = new ActressAdapter(0, 1, null);
                RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R$id.actress_rv);
                C1907tw.OooO0Oo(recyclerView2, "actressRv");
                CustomViewExtKt.OooO0Oo(recyclerView2, new LinearLayoutManager(getContext(), 0, false), actressAdapter, false, 4, null);
                actressAdapter.OoooOoo(list);
                actressAdapter.OooooOo(new OooOO0());
                BaseSectionAdapter OooOo0o = OooOo0o();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OooO0o(OooOo0o, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final BaseSectionAdapter OooOo0o() {
        return (BaseSectionAdapter) this.OooOO0O.getValue();
    }
}
