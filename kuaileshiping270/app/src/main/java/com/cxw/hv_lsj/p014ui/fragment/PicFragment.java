package com.cxw.hv_lsj.p014ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.adapter.ImageActorAdapter;
import com.cxw.hv_lsj.adapter.ImageAdapter;
import com.cxw.hv_lsj.bean.ImageAuthorEntity;
import com.cxw.hv_lsj.bean.ImageHeaderBean;
import com.cxw.hv_lsj.bean.ImageT;
import com.cxw.hv_lsj.databinding.LsjFragmentPicBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.ImageMoreActivity;
import com.cxw.hv_lsj.p014ui.activity.ReadImageActivity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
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
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment */
/* loaded from: classes4.dex */
public final class PicFragment extends BaseFragment<LsjViewModel, LsjFragmentPicBinding> {
    public List<ImageT> OooO = new ArrayList();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ImageAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ImageAdapter invoke() {
            return new ImageAdapter(R$layout.lsj_item_base_section_title_layout, R$layout.lsj_item_base_section_img_content_layout, PicFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ImageHeaderBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2864OooO00o extends AbstractC1943uw implements AbstractC2015wv<ImageHeaderBean, C2122zs> {
            public C2864OooO00o() {
                super(1);
            }

            public final void OooO0O0(ImageHeaderBean imageHeaderBean) {
                C1907tw.OooO0o0(imageHeaderBean, WebvttCueParser.TAG_ITALIC);
                for (ImageHeaderBean.Data data : imageHeaderBean.getData()) {
                    PicFragment.OooOOo0(PicFragment.this).OooO0Oo.OooOOo0();
                    PicFragment.this.OooO.add(new ImageT(data.getStationId(), data.getStationName(), 0, null, 0, null, 60, null));
                    for (ImageHeaderBean.Data.StationPortray stationPortray : data.getStationPortrayList()) {
                        PicFragment.this.OooO.add(new ImageT(0, null, stationPortray.getPortrayId(), stationPortray.getTitle(), stationPortray.getImgNums(), stationPortray.getCoverImg(), 3, null));
                    }
                }
                PicFragment.this.OooOo0O().OoooOoo(PicFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ImageHeaderBean imageHeaderBean) {
                OooO0O0(imageHeaderBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ImageHeaderBean> v0Var) {
            PicFragment picFragment = PicFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(picFragment, v0Var, new C2864OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ImageAuthorEntity>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ImageAuthorEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ImageAuthorEntity imageAuthorEntity) {
                C1907tw.OooO0o0(imageAuthorEntity, WebvttCueParser.TAG_ITALIC);
                PicFragment.this.OooOo0().OoooOoo(imageAuthorEntity.getData2());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ImageAuthorEntity imageAuthorEntity) {
                OooO0O0(imageAuthorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2865OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2865OooO0O0 OooO0Oo = new C2865OooO0O0();

            public C2865OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ImageAuthorEntity> v0Var) {
            PicFragment picFragment = PicFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(picFragment, v0Var, new OooO00o(), C2865OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PicFragment.this.OooO.clear();
            PicFragment.this.OooO().OooOoOO();
            PicFragment.this.OooO().OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<ImageActorAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ImageActorAdapter invoke() {
            return new ImageActorAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ImageT imageT = (ImageT) item;
                if (imageT.isHeader()) {
                    PicFragment picFragment = PicFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("StationId", Integer.valueOf(imageT.getStationId())), C1976vs.OooO00o("Title", imageT.getTitle())};
                    FragmentActivity activity = picFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ImageMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                PicFragment picFragment2 = PicFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("Name", imageT.getTitle()), C1976vs.OooO00o("PortrayId", Integer.valueOf(imageT.getPortrayId()))};
                FragmentActivity activity2 = picFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, ReadImageActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.ImageT");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.PicFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ImageAuthorEntity.Data data = (ImageAuthorEntity.Data) item;
                PicFragment picFragment = PicFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("UserId", Integer.valueOf(data.getUserId())), C1976vs.OooO00o("Title", data.getNickName())};
                FragmentActivity activity = picFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ImageMoreActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.ImageAuthorEntity.Data");
        }
    }

    public static final /* synthetic */ LsjFragmentPicBinding OooOOo0(PicFragment picFragment) {
        return picFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oo().observe(this, new OooO00o());
        OooO().OooO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        LsjFragmentPicBinding OooO0oO = OooO0oO();
        if (OooO0oO != null) {
            RecyclerView recyclerView = OooO0oO.OooO0OO;
            C1907tw.OooO0Oo(recyclerView, "imageRv");
            final Context context = getContext();
            CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(context, 2, this) { // from class: com.cxw.hv_lsj.ui.fragment.PicFragment$initView$$inlined$let$lambda$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            }, OooOo0O(), false, 4, null);
            recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(animationInterpolatorC1650mr.OooO0OO(2.0f), 0.0f, 0.0f, 0.0f));
            RecyclerView recyclerView2 = OooO0oO.OooO0O0;
            C1907tw.OooO0Oo(recyclerView2, "authorRv");
            final Context context2 = getContext();
            CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(context2, 4, this) { // from class: com.cxw.hv_lsj.ui.fragment.PicFragment$initView$$inlined$let$lambda$2
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            }, OooOo0(), false, 4, null);
            OooO0oO.OooO0Oo.Oooo0(new OooO0OO());
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        SmartRefreshLayout smartRefreshLayout;
        LsjFragmentPicBinding OooO0oO = OooO0oO();
        if (OooO0oO != null && (smartRefreshLayout = OooO0oO.OooO0Oo) != null) {
            smartRefreshLayout.OooOO0();
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
        OooOo0().OooooOo(new OooOO0O());
    }

    public final ImageActorAdapter OooOo0() {
        return (ImageActorAdapter) this.OooOO0.getValue();
    }

    public final ImageAdapter OooOo0O() {
        return (ImageAdapter) this.OooOO0O.getValue();
    }
}
