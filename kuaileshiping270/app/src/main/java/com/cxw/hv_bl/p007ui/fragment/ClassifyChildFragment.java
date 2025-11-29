package com.cxw.hv_bl.p007ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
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
import com.cxw.hv_bl.adapter.VideosAdapter;
import com.cxw.hv_bl.bean.VideosEntity;
import com.cxw.hv_bl.net.BlViewModel;
import com.cxw.hv_bl.p007ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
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
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment */
/* loaded from: classes3.dex */
public final class ClassifyChildFragment extends BaseFragment<BlViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooO;
    public int OooOO0;
    public final Map<String, Object> OooOO0O = new LinkedHashMap();
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ClassifyChildFragment OooO00o(int i) {
            ClassifyChildFragment classifyChildFragment = new ClassifyChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("NavId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            classifyChildFragment.setArguments(bundle);
            return classifyChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes3.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "h");
                SmartRefreshLayout smartRefreshLayout = ClassifyChildFragment.OooOOo0(ClassifyChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ClassifyChildFragment.this.OooOo0O().OoooOoo(videosEntity.getData());
                } else if (videosEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ClassifyChildFragment.this.OooOo0O().OooO0Oo(videosEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2799OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public C2799OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                ClassifyChildFragment.OooOOo0(ClassifyChildFragment.this).OooO0OO.OooOO0o();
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            ClassifyChildFragment classifyChildFragment = ClassifyChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(classifyChildFragment, v0Var, new OooO00o(), new C2799OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ClassifyChildFragment.this.OooOO0 = 1;
            ClassifyChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ClassifyChildFragment.this.OooOO0++;
            ClassifyChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$OooOO0 */
    /* loaded from: classes3.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ClassifyChildFragment classifyChildFragment = ClassifyChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((VideosEntity.Video) item).getId()))};
                FragmentActivity activity = classifyChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_bl.bean.VideosEntity.Video");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ClassifyChildFragment classifyChildFragment) {
        return classifyChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOO0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_bl.ui.fragment.ClassifyChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
                }
                rect.top = C1257bp.OooO0O0(4);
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

    public final VideosAdapter OooOo0O() {
        return (VideosAdapter) this.OooOO0o.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0O.clear();
        this.OooOO0O.put("sortId", Integer.valueOf(this.OooO));
        this.OooOO0O.put("tagId", "");
        int i = this.OooOO0;
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooOO0O));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO().OooO0oO(i, OooO0OO2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("NavId") : 0;
    }
}
