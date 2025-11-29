package com.cxw.hv_mmmh.p018ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmmh.adapter.ComicPageAdapter;
import com.cxw.hv_mmmh.bean.Comic;
import com.cxw.hv_mmmh.bean.ComicPageEntity;
import com.cxw.hv_mmmh.databinding.MmmhFragmentBaseClassifyBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.activity.ReadComicActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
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
import java.util.HashMap;

/* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment */
/* loaded from: classes5.dex */
public final class ComicClassifyFragment extends BaseFragment<MmMhViewModel, MmmhFragmentBaseClassifyBinding> {
    public static final OooO00o OooOOOo = new OooO00o(null);
    public int OooO;
    public int OooOO0;
    public final HashMap<String, Object> OooOO0O = new HashMap<>();
    public int OooOO0o = 1;
    public Integer[] OooOOO0 = {4, 1, 3, 6, 5, 2};
    public final AbstractC1615ls OooOOO = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final String[] OooOOOO = {"new", "ranking", "recommend", "classic"};

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ComicPageAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ComicPageAdapter invoke() {
            return new ComicPageAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ComicClassifyFragment OooO00o(int i, int i2) {
            ComicClassifyFragment comicClassifyFragment = new ComicClassifyFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putInt("ParamIndex", i2);
            C2122zs zsVar = C2122zs.OooO00o;
            comicClassifyFragment.setArguments(bundle);
            return comicClassifyFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ComicPageEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicPageEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicPageEntity comicPageEntity) {
                C1907tw.OooO0o0(comicPageEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = ComicClassifyFragment.OooOOo0(ComicClassifyFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ComicClassifyFragment.this.OooOo0O().OoooOoo(comicPageEntity.getSuccess().getData());
                } else if (ComicClassifyFragment.this.OooOO0o > comicPageEntity.getSuccess().getLastPage()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ComicClassifyFragment.this.OooOo0O().OooO0Oo(comicPageEntity.getSuccess().getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicPageEntity comicPageEntity) {
                OooO0O0(comicPageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2922OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2922OooO0O0 OooO0Oo = new C2922OooO0O0();

            public C2922OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ComicPageEntity> v0Var) {
            ComicClassifyFragment comicClassifyFragment = ComicClassifyFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(comicClassifyFragment, v0Var, new OooO00o(), C2922OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ComicClassifyFragment.this.OooOO0o = 1;
            ComicClassifyFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ComicClassifyFragment.this.OooOO0o++;
            ComicClassifyFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$OooOO0 */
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
                ComicClassifyFragment comicClassifyFragment = ComicClassifyFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ComicId", Integer.valueOf(((Comic) item).getId()))};
                FragmentActivity activity = comicClassifyFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ReadComicActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.Comic");
        }
    }

    public static final /* synthetic */ MmmhFragmentBaseClassifyBinding OooOOo0(ComicClassifyFragment comicClassifyFragment) {
        return comicClassifyFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MmmhFragmentBaseClassifyBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmmh.ui.fragment.ComicClassifyFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(6);
                rect.left = C1257bp.OooO0O0(3);
                rect.right = C1257bp.OooO0O0(3);
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final ComicPageAdapter OooOo0O() {
        return (ComicPageAdapter) this.OooOOO.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0O.clear();
        this.OooOO0O.put("type", this.OooOOO0[this.OooO]);
        this.OooOO0O.put(NotificationCompat.WearableExtender.KEY_PAGES, Integer.valueOf(this.OooOO0o));
        this.OooOO0O.put("counts", 15);
        if (this.OooOO0 == 1) {
            this.OooOO0O.put("range", 3);
        }
        OooO().OooOOOO(this.OooOOOO[this.OooOO0], this.OooOO0O);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.OooO = arguments.getInt("PageIndex");
            this.OooOO0 = arguments.getInt("ParamIndex");
        }
    }
}
