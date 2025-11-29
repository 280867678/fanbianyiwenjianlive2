package com.cxw.hv_sg.p021ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_sg.R$layout;
import com.cxw.hv_sg.adapter.ActorAdapter;
import com.cxw.hv_sg.bean.ActorEntity;
import com.cxw.hv_sg.bean.ActorSection;
import com.cxw.hv_sg.net.SgViewModel;
import com.cxw.hv_sg.p021ui.activity.ActorVideosActivity;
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
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment */
/* loaded from: classes5.dex */
public final class ActorFragment extends BaseFragment<SgViewModel, BaseRefreshRvLayoutBinding> {
    public ArrayList<ActorSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ActorEntity>> {

        /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2946OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActorEntity, C2122zs> {
            public C2946OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActorEntity actorEntity) {
                C1907tw.OooO0o0(actorEntity, ParcelUtils.INNER_BUNDLE_KEY);
                ActorFragment.OooOOo(ActorFragment.this).OooO0OO.OooOOo0();
                ActorFragment.this.OooO.add(new ActorSection("人气女优", 0, null, null, 14, null));
                for (ActorEntity.HotArtist hotArtist : actorEntity.getHotArtist()) {
                    ActorFragment.this.OooO.add(new ActorSection(null, hotArtist.getId(), hotArtist.getImagebase64().getUrl(), hotArtist.getArtist(), 1, null));
                }
                for (ActorEntity.AllArtist allArtist : actorEntity.getAllArtist()) {
                    ActorFragment.this.OooO.add(new ActorSection(allArtist.getLetter(), 0, null, null, 14, null));
                    for (ActorEntity.AllArtist.C1021T t : allArtist.getList()) {
                        ActorFragment.this.OooO.add(new ActorSection(null, t.getId(), t.getImagebase64().getUrl(), t.getArtist(), 1, null));
                    }
                }
                ActorFragment.this.OooOo00().OoooOoo(ActorFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActorEntity actorEntity) {
                OooO0O0(actorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                ActorFragment.OooOOo(ActorFragment.this).OooO0OO.OooOOo0();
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
        public final void onChanged(AbstractC1948v0<ActorEntity> v0Var) {
            ActorFragment actorFragment = ActorFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(actorFragment, v0Var, new C2946OooO00o(), new OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorFragment.this.OooO().OooO0oO();
        }
    }

    /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<ActorAdapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorAdapter invoke() {
            return new ActorAdapter(R$layout.sg_item_title_layout, R$layout.sg_item_content_layout, ActorFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_sg.ui.fragment.ActorFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActorSection actorSection = (ActorSection) item;
                ActorFragment actorFragment = ActorFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(actorSection.getId())), C1976vs.OooO00o("ActorName", actorSection.getName())};
                FragmentActivity activity = actorFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActorVideosActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sg.bean.ActorSection");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(ActorFragment actorFragment) {
        return actorFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 5), OooOo00(), false, 4, null);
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

    public final ActorAdapter OooOo00() {
        return (ActorAdapter) this.OooOO0.getValue();
    }
}
