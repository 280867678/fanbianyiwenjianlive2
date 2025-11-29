package com.cxw.hv_mmsh.p019ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mmsh.R$layout;
import com.cxw.hv_mmsh.adapter.AvRecSectionAdapter;
import com.cxw.hv_mmsh.bean.AvRecEntity;
import com.cxw.hv_mmsh.bean.AvRecSection;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.activity.AvRecSectionMoreActivity;
import com.cxw.hv_mmsh.p019ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment */
/* loaded from: classes5.dex */
public final class AvRecFragment extends BaseFragment<MmSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0O = new OooO00o(null);
    public final ArrayList<AvRecSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO */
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
                AvRecSection avRecSection = (AvRecSection) item;
                if (avRecSection.isHeader()) {
                    AvRecFragment avRecFragment = AvRecFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("SectionId", Integer.valueOf(avRecSection.getStationId())), C1976vs.OooO00o("SectionName", avRecSection.getStationName())};
                    FragmentActivity activity = avRecFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, AvRecSectionMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                AvRecFragment avRecFragment2 = AvRecFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoId", Integer.valueOf(avRecSection.getVideoId()))};
                FragmentActivity activity2 = avRecFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.AvRecSection");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AvRecFragment OooO00o() {
            return new AvRecFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends AvRecEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AvRecEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AvRecEntity avRecEntity) {
                C1907tw.OooO0o0(avRecEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                for (AvRecEntity.Data data : avRecEntity.getData()) {
                    AvRecFragment.this.OooO.add(new AvRecSection(data.getStationId(), data.getStationName(), 0, null, null, null, 60, null));
                    for (Video video : data.getVideoList()) {
                        ArrayList arrayList = AvRecFragment.this.OooO;
                        String videoUrl = video.getVideoUrl();
                        arrayList.add(new AvRecSection(0, null, video.getVideoId(), video.getTitle(), videoUrl, video.getCoverImg().get(0), 3, null));
                    }
                }
                AvRecFragment.this.OooOo00().OoooOoo(AvRecFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AvRecEntity avRecEntity) {
                OooO0O0(avRecEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<AvRecEntity> v0Var) {
            AvRecFragment.OooOOo0(AvRecFragment.this).OooO0OO.OooOOo0();
            AvRecFragment avRecFragment = AvRecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(avRecFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvRecFragment.this.OooO().OooO0oO();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvRecFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<AvRecSectionAdapter> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AvRecSectionAdapter invoke() {
            return new AvRecSectionAdapter(R$layout.mmsp_item_section_title_layout, R$layout.mmsp_item_section_content_layout, AvRecFragment.this.OooO);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(AvRecFragment avRecFragment) {
        return avRecFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOOO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(animationInterpolatorC1650mr.OooO0OO(2.0f), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.OooOooO(false);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO());
    }

    public final AvRecSectionAdapter OooOo00() {
        return (AvRecSectionAdapter) this.OooOO0.getValue();
    }
}
