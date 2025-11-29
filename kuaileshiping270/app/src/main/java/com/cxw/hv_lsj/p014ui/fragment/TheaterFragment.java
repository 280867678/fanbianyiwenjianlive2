package com.cxw.hv_lsj.p014ui.fragment;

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
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.adapter.TheaterAdapter;
import com.cxw.hv_lsj.bean.StationsEntity;
import com.cxw.hv_lsj.bean.TheaterT;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.PlayVideoLongActivity;
import com.cxw.hv_lsj.p014ui.activity.StationMoreActivity;
import com.google.android.exoplayer2.util.AbstractC1404fr;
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
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment */
/* loaded from: classes4.dex */
public final class TheaterFragment extends BaseFragment<LsjViewModel, BaseRefreshRvLayoutBinding> {
    public List<TheaterT> OooO = new ArrayList();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends StationsEntity>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2869OooO00o extends AbstractC1943uw implements AbstractC2015wv<StationsEntity, C2122zs> {
            public C2869OooO00o() {
                super(1);
            }

            public final void OooO0O0(StationsEntity stationsEntity) {
                C1907tw.OooO0o0(stationsEntity, "s");
                for (StationsEntity.Value value : stationsEntity.getData()) {
                    TheaterFragment.OooOOo0(TheaterFragment.this).OooO0OO.OooOOo0();
                    TheaterFragment.this.OooO.add(new TheaterT(value.getStationId(), value.getStationName(), value.getType(), 0, null, null, 56, null));
                    for (StationsEntity.Value.Video video : value.getVideoList()) {
                        TheaterFragment.this.OooO.add(new TheaterT(0, null, 0, video.getVideoId(), video.getCoverImg().get(0), video.getTitle(), 7, null));
                    }
                    TheaterFragment.this.OooOo00().OoooOoo(TheaterFragment.this.OooO);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(StationsEntity stationsEntity) {
                OooO0O0(stationsEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<StationsEntity> v0Var) {
            TheaterFragment theaterFragment = TheaterFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(theaterFragment, v0Var, new C2869OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            TheaterFragment.this.OooO.clear();
            TheaterFragment.this.OooO().OooOoo();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<TheaterAdapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final TheaterAdapter invoke() {
            return new TheaterAdapter(R$layout.lsj_item_base_section_title_layout, R$layout.lsj_item_base_section_content_layout, TheaterFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TheaterFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                TheaterT theaterT = (TheaterT) item;
                if (theaterT.isHeader()) {
                    TheaterFragment theaterFragment = TheaterFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("StationId", Integer.valueOf(theaterT.getStationId())), C1976vs.OooO00o("title", theaterT.getStationName())};
                    FragmentActivity activity = theaterFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, StationMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                TheaterFragment theaterFragment2 = TheaterFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", Integer.valueOf(theaterT.getVodId()))};
                FragmentActivity activity2 = theaterFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoLongActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.TheaterT");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(TheaterFragment theaterFragment) {
        return theaterFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().Oooo0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(animationInterpolatorC1650mr.OooO0OO(2.0f), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.OooOooO(false);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO0o());
    }

    public final TheaterAdapter OooOo00() {
        return (TheaterAdapter) this.OooOO0.getValue();
    }
}
