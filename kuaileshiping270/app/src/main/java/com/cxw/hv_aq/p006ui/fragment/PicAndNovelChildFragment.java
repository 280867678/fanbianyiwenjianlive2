package com.cxw.hv_aq.p006ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_aq.adapter.PicAndNovelsAdapter;
import com.cxw.hv_aq.bean.PicAndNovelListEntity;
import com.cxw.hv_aq.net.AqViewModel;
import com.cxw.hv_aq.p006ui.activity.PicAndNovelDetailsActivity;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment */
/* loaded from: classes3.dex */
public final class PicAndNovelChildFragment extends BaseFragment<AqViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0O = new OooO00o(null);
    public int OooO;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);

    /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PicAndNovelListEntity.C0984T t = (PicAndNovelListEntity.C0984T) item;
                PicAndNovelChildFragment picAndNovelChildFragment = PicAndNovelChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("classifyId", Integer.valueOf(t.getId())), C1976vs.OooO00o("title", t.getClassify_name()), C1976vs.OooO00o("ChannelType", Integer.valueOf(PicAndNovelChildFragment.this.OooO))};
                FragmentActivity activity = picAndNovelChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PicAndNovelDetailsActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_aq.bean.PicAndNovelListEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final PicAndNovelChildFragment OooO00o(int i) {
            PicAndNovelChildFragment picAndNovelChildFragment = new PicAndNovelChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            picAndNovelChildFragment.setArguments(bundle);
            return picAndNovelChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends PicAndNovelListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes3.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<PicAndNovelListEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(PicAndNovelListEntity picAndNovelListEntity) {
                C1907tw.OooO0o0(picAndNovelListEntity, "d");
                PicAndNovelChildFragment.OooOOo0(PicAndNovelChildFragment.this).OooO0OO.OooOOo0();
                PicAndNovelsAdapter OooOo00 = PicAndNovelChildFragment.this.OooOo00();
                ArrayList arrayList = new ArrayList();
                for (PicAndNovelListEntity.C0984T t : picAndNovelListEntity) {
                    boolean z = true;
                    if (t.getType() != PicAndNovelChildFragment.this.OooO + 1) {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(t);
                    }
                }
                OooOo00.OoooOoo(arrayList);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PicAndNovelListEntity picAndNovelListEntity) {
                OooO0O0(picAndNovelListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2794OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2794OooO0O0 OooO0Oo = new C2794OooO0O0();

            public C2794OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<PicAndNovelListEntity> v0Var) {
            PicAndNovelChildFragment picAndNovelChildFragment = PicAndNovelChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(picAndNovelChildFragment, v0Var, new OooO00o(), C2794OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PicAndNovelChildFragment.this.OooO().OooO0oO();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.PicAndNovelChildFragment$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<PicAndNovelsAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final PicAndNovelsAdapter invoke() {
            return new PicAndNovelsAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(PicAndNovelChildFragment picAndNovelChildFragment) {
        return picAndNovelChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOO0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo00(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.OooOooO(false);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO());
    }

    public final PicAndNovelsAdapter OooOo00() {
        return (PicAndNovelsAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
