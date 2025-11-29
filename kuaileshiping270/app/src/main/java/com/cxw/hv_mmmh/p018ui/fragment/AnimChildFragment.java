package com.cxw.hv_mmmh.p018ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.adapter.AnimSectionAdapter;
import com.cxw.hv_mmmh.bean.Anim;
import com.cxw.hv_mmmh.bean.AnimEntity;
import com.cxw.hv_mmmh.bean.AnimSection;
import com.cxw.hv_mmmh.databinding.MmmhFragmentAnimChildBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.activity.BaseClassifyActivity;
import com.cxw.hv_mmmh.p018ui.activity.PlayAnimActivity;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment */
/* loaded from: classes5.dex */
public final class AnimChildFragment extends BaseFragment<MmMhViewModel, MmmhFragmentAnimChildBinding> {
    public static final OooO00o OooOO0o = new OooO00o(null);
    public int OooO;
    public final ArrayList<AnimSection> OooOO0 = new ArrayList<>();
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOO0O());

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends AnimEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AnimEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AnimEntity animEntity) {
                C1907tw.OooO0o0(animEntity, ParcelUtils.INNER_BUNDLE_KEY);
                AnimChildFragment.this.OooOO0.clear();
                AnimChildFragment.OooOOo(AnimChildFragment.this).OooO0OO.OooOOo0();
                AnimChildFragment.this.OooOo0O();
                if (AnimChildFragment.this.OooO != 0) {
                    AnimChildFragment.this.OooOO0.add(new AnimSection(AnimChildFragment.this.OooO == 1 ? "最新日系动画" : "最新3D动画", null, null, null, null, null, 62, null));
                    for (Anim anim : animEntity.getSuccess().getNew().getData()) {
                        AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim.getAvkey(), anim.getName(), anim.getDuration(), "https://b.aisxdz.cn" + anim.getCoverpath(), "https://b.aisxdz.cn" + anim.getThumbpath(), 1, null));
                    }
                    AnimChildFragment.this.OooOO0.add(new AnimSection("推荐动画", null, null, null, null, null, 62, null));
                    for (Anim anim2 : animEntity.getSuccess().getRecommend().getData()) {
                        AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim2.getAvkey(), anim2.getName(), anim2.getDuration(), "https://b.aisxdz.cn" + anim2.getCoverpath(), "https://b.aisxdz.cn" + anim2.getThumbpath(), 1, null));
                    }
                    for (AnimEntity.Success.Base base : animEntity.getSuccess().getCategory()) {
                        if (!base.getData().isEmpty()) {
                            AnimChildFragment.this.OooOO0.add(new AnimSection(base.getInfo().getName(), null, null, null, null, null, 62, null));
                            for (Anim anim3 : base.getData()) {
                                AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim3.getAvkey(), anim3.getName(), anim3.getDuration(), "https://b.aisxdz.cn" + anim3.getCoverpath(), "https://b.aisxdz.cn" + anim3.getThumbpath(), 1, null));
                            }
                        }
                    }
                } else {
                    AnimChildFragment.this.OooOO0.add(new AnimSection("最新动画", null, null, null, null, null, 62, null));
                    for (Anim anim4 : animEntity.getSuccess().getNew().getData()) {
                        AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim4.getAvkey(), anim4.getName(), anim4.getDuration(), "https://b.aisxdz.cn" + anim4.getCoverpath(), "https://b.aisxdz.cn" + anim4.getThumbpath(), 1, null));
                    }
                    AnimChildFragment.this.OooOO0.add(new AnimSection("精选系列", null, null, null, null, null, 62, null));
                    for (Anim anim5 : animEntity.getSuccess().getSeries()) {
                        AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim5.getAvkey(), anim5.getName(), anim5.getDuration(), "https://b.aisxdz.cn" + anim5.getCoverpath(), "https://b.aisxdz.cn" + anim5.getThumbpath(), 1, null));
                    }
                    for (AnimEntity.Success.Base base2 : animEntity.getSuccess().getType()) {
                        if (!base2.getData().isEmpty()) {
                            AnimChildFragment.this.OooOO0.add(new AnimSection(base2.getInfo().getName(), null, null, null, null, null, 62, null));
                            for (Anim anim6 : base2.getData()) {
                                AnimChildFragment.this.OooOO0.add(new AnimSection(null, anim6.getAvkey(), anim6.getName(), anim6.getDuration(), "https://b.aisxdz.cn" + anim6.getCoverpath(), "https://b.aisxdz.cn" + anim6.getThumbpath(), 1, null));
                            }
                        }
                    }
                }
                AnimChildFragment.this.OooOo0o().OoooOoo(AnimChildFragment.this.OooOO0);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AnimEntity animEntity) {
                OooO0O0(animEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO$OooO0O0 */
        /* loaded from: classes5.dex */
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

        public OooO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<AnimEntity> v0Var) {
            AnimChildFragment animChildFragment = AnimChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(animChildFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AnimChildFragment OooO00o(int i) {
            AnimChildFragment animChildFragment = new AnimChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            animChildFragment.setArguments(bundle);
            return animChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AnimChildFragment animChildFragment = AnimChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 2), C1976vs.OooO00o("paramIndex", 0), C1976vs.OooO00o("ClassifyName", "最新动画")};
            FragmentActivity activity = animChildFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AnimChildFragment animChildFragment = AnimChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 2), C1976vs.OooO00o("paramIndex", 2), C1976vs.OooO00o("ClassifyName", "推荐动画")};
            FragmentActivity activity = animChildFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AnimChildFragment animChildFragment = AnimChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 2), C1976vs.OooO00o("paramIndex", 1), C1976vs.OooO00o("ClassifyName", "动画排行")};
            FragmentActivity activity = animChildFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AnimChildFragment.this.OooOO0.clear();
            AnimChildFragment.this.OooO().OooOO0(AnimChildFragment.this.OooO == 0 ? null : Integer.valueOf(AnimChildFragment.this.OooO));
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<AnimSectionAdapter> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AnimSectionAdapter invoke() {
            return new AnimSectionAdapter(R$layout.mmmh_item_base_section_title_layout, R$layout.mmmh_item_anim_section_content_layout, AnimChildFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.AnimChildFragment$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AnimSection animSection = (AnimSection) item;
                if (!animSection.isHeader()) {
                    AnimChildFragment animChildFragment = AnimChildFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("avKey", animSection.getAvkey()), C1976vs.OooO00o("VideoCover", animSection.getCover())};
                    FragmentActivity activity = animChildFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, PlayAnimActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.AnimSection");
        }
    }

    public static final /* synthetic */ MmmhFragmentAnimChildBinding OooOOo(AnimChildFragment animChildFragment) {
        return animChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MmmhFragmentAnimChildBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooOO0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooOOO0());
    }

    public final void OooOo0O() {
        if (OooOo0o().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.mmmh_comic_header_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                AnimSectionAdapter OooOo0o = OooOo0o();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OoooOoO(OooOo0o, inflate, 0, 0, 6, null);
                View findViewById = inflate.findViewById(R$id.newest);
                C1907tw.OooO0Oo(findViewById, "header.findViewById<TextView>(R.id.newest)");
                C1768q.OooO0O0(findViewById, 0L, new OooO0O0(), 1, null);
                View findViewById2 = inflate.findViewById(R$id.rec);
                C1907tw.OooO0Oo(findViewById2, "header.findViewById<TextView>(R.id.rec)");
                C1768q.OooO0O0(findViewById2, 0L, new OooO0OO(), 1, null);
                View findViewById3 = inflate.findViewById(R$id.rank);
                C1907tw.OooO0Oo(findViewById3, "header.findViewById<TextView>(R.id.rank)");
                C1768q.OooO0O0(findViewById3, 0L, new OooO0o(), 1, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final AnimSectionAdapter OooOo0o() {
        return (AnimSectionAdapter) this.OooOO0O.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
