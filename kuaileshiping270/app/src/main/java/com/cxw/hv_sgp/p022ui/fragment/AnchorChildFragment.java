package com.cxw.hv_sgp.p022ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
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
import com.cxw.hv_sgp.adapter.AnchorColumnAdapter;
import com.cxw.hv_sgp.adapter.AnchorVideoAdapter;
import com.cxw.hv_sgp.bean.AnchorColumnEntity;
import com.cxw.hv_sgp.bean.AnchorVideoEntity;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.cxw.hv_sgp.p022ui.activity.AnchorDetailActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment */
/* loaded from: classes5.dex */
public final class AnchorChildFragment extends BaseFragment<SgpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooOO0;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public int OooOO0O = 1;
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AnchorChildFragment.this.OooOO0O++;
            AnchorChildFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AnchorChildFragment OooO00o(int i) {
            AnchorChildFragment anchorChildFragment = new AnchorChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            anchorChildFragment.setArguments(bundle);
            return anchorChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends AnchorVideoEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AnchorVideoEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AnchorVideoEntity anchorVideoEntity) {
                C1907tw.OooO0o0(anchorVideoEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = AnchorChildFragment.OooOOo0(AnchorChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AnchorChildFragment.this.OooOo().OoooOoo(anchorVideoEntity.getList());
                } else if (anchorVideoEntity.getHasNextPage() != 1) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AnchorChildFragment.this.OooOo().OooO0Oo(anchorVideoEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AnchorVideoEntity anchorVideoEntity) {
                OooO0O0(anchorVideoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2954OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2954OooO0O0 OooO0Oo = new C2954OooO0O0();

            public C2954OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<AnchorVideoEntity> v0Var) {
            AnchorChildFragment anchorChildFragment = AnchorChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(anchorChildFragment, v0Var, new OooO00o(), C2954OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends AnchorColumnEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0OO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AnchorColumnEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AnchorColumnEntity anchorColumnEntity) {
                C1907tw.OooO0o0(anchorColumnEntity, "c");
                SmartRefreshLayout smartRefreshLayout = AnchorChildFragment.OooOOo0(AnchorChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AnchorChildFragment.this.OooOo0o().OoooOoo(anchorColumnEntity.getList());
                } else if (anchorColumnEntity.getHasNextPage() != 1) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AnchorChildFragment.this.OooOo0o().OooO0Oo(anchorColumnEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AnchorColumnEntity anchorColumnEntity) {
                OooO0O0(anchorColumnEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<AnchorColumnEntity> v0Var) {
            AnchorChildFragment anchorChildFragment = AnchorChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(anchorChildFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AnchorChildFragment.this.OooOO0O = 1;
            AnchorChildFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<AnchorColumnAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AnchorColumnAdapter invoke() {
            return new AnchorColumnAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<AnchorVideoAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AnchorVideoAdapter invoke() {
            return new AnchorVideoAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOO implements oOO {
        public OooOOO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AnchorColumnEntity.C1024T t = (AnchorColumnEntity.C1024T) item;
                AnchorChildFragment anchorChildFragment = AnchorChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AnchorId", Integer.valueOf(t.getColumnist_id())), C1976vs.OooO00o("AnchorName", t.getColumnist_name())};
                FragmentActivity activity = anchorChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, AnchorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.AnchorColumnEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$OooOOO0 */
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
                AnchorVideoEntity.C1025T t = (AnchorVideoEntity.C1025T) item;
                AnchorChildFragment anchorChildFragment = AnchorChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AnchorId", Integer.valueOf(t.getAnchors_id())), C1976vs.OooO00o("AnchorName", t.getAnchors_name())};
                FragmentActivity activity = anchorChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, AnchorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.AnchorVideoEntity.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(AnchorChildFragment anchorChildFragment) {
        return anchorChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0O0());
        OooO().OooO0O0().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), this.OooOO0 == 0 ? OooOo() : OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_sgp.ui.fragment.AnchorChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) != 0) {
                    rect.top = C1257bp.OooO0O0(4);
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0o());
        OooO0oO.OooO0OO.Oooo00o(new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo().OooooOo(new OooOOO0());
        OooOo0o().OooooOo(new OooOOO());
    }

    public final AnchorVideoAdapter OooOo() {
        return (AnchorVideoAdapter) this.OooOOO0.getValue();
    }

    public final AnchorColumnAdapter OooOo0o() {
        return (AnchorColumnAdapter) this.OooOO0o.getValue();
    }

    public final void OooOoO0() {
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0O));
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        if (this.OooOO0 == 0) {
            OooO().OooOOO0(this.OooO);
        } else {
            OooO().OooOO0O(this.OooO);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0 = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
