package com.cxw.hv_khsp.p012ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.adapter.ChoiceAdapter;
import com.cxw.hv_khsp.bean.ChoiceEntity;
import com.cxw.hv_khsp.databinding.KhspItemChoiceHeaderLayoutBinding;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.cxw.hv_khsp.p012ui.activity.ActorActivity;
import com.cxw.hv_khsp.p012ui.activity.BoutiqueRecActivity;
import com.cxw.hv_khsp.p012ui.activity.ChannelActivity;
import com.cxw.hv_khsp.p012ui.activity.ZoneActivity;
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
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.Arrays;

/* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment */
/* loaded from: classes4.dex */
public final class ChoiceFragment extends BaseFragment<KhSpViewModel, BaseRefreshRvLayoutBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends ChoiceEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChoiceEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChoiceEntity choiceEntity) {
                C1907tw.OooO0o0(choiceEntity, "c");
                ChoiceFragment.OooOOo(ChoiceFragment.this).OooO0OO.OooOOo0();
                ChoiceFragment.this.OooOo00();
                ChoiceFragment.this.OooOo0().OoooOoo(choiceEntity);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChoiceEntity choiceEntity) {
                OooO0O0(choiceEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO$OooO0O0 */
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

        public OooO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ChoiceEntity> v0Var) {
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(choiceFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ChoiceFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ZoneActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ChoiceFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ChannelActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ChoiceFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ActorActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ChoiceFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BoutiqueRecActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChoiceFragment.this.OooO().OooO0oo();
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ChoiceFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ChoiceAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChoiceAdapter invoke() {
            return new ChoiceAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(ChoiceFragment choiceFragment) {
        return choiceFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0(), false, 4, null);
        OooO0oO.OooO0OO.OooOooO(false);
        OooO0oO.OooO0OO.Oooo0(new OooOO0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final ChoiceAdapter OooOo0() {
        return (ChoiceAdapter) this.OooO.getValue();
    }

    public final void OooOo00() {
        if (OooOo0().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.khsp_item_choice_header_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                ChoiceAdapter OooOo0 = OooOo0();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OooO0o(OooOo0, inflate, 0, 0, 6, null);
                KhspItemChoiceHeaderLayoutBinding bind = KhspItemChoiceHeaderLayoutBinding.bind(inflate);
                LinearLayout linearLayout = bind.OooO0o0;
                C1907tw.OooO0Oo(linearLayout, "zone");
                C1768q.OooO0O0(linearLayout, 0L, new OooO00o(), 1, null);
                LinearLayout linearLayout2 = bind.OooO0OO;
                C1907tw.OooO0Oo(linearLayout2, "channel");
                C1768q.OooO0O0(linearLayout2, 0L, new OooO0O0(), 1, null);
                LinearLayout linearLayout3 = bind.OooO0Oo;
                C1907tw.OooO0Oo(linearLayout3, "figure");
                C1768q.OooO0O0(linearLayout3, 0L, new OooO0OO(), 1, null);
                LinearLayout linearLayout4 = bind.OooO0O0;
                C1907tw.OooO0Oo(linearLayout4, "boutique");
                C1768q.OooO0O0(linearLayout4, 0L, new OooO0o(), 1, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }
}
