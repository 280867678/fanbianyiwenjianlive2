package com.cxw.hv_dxj.p009ui;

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
import com.cxw.hv_dxj.adapter.BaseAdapter;
import com.cxw.hv_dxj.bean.VideosEntity;
import com.cxw.hv_dxj.net.DxjViewModel;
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
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_dxj.ui.VodChildFragment */
/* loaded from: classes3.dex */
public final class VodChildFragment extends BaseFragment<DxjViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooO;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0O = 1;
    public final Map<String, Object> OooOO0o = new LinkedHashMap();

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<BaseAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseAdapter invoke() {
            return new BaseAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final VodChildFragment OooO00o(int i) {
            VodChildFragment vodChildFragment = new VodChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("NavId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            vodChildFragment.setArguments(bundle);
            return vodChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes3.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = VodChildFragment.OooOOo0(VodChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VodChildFragment.this.OooOo0o().OoooOoo(videosEntity);
                } else if (videosEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VodChildFragment.this.OooOo0o().OooO0Oo(videosEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2809OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2809OooO0O0 OooO0Oo = new C2809OooO0O0();

            public C2809OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            VodChildFragment vodChildFragment = VodChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(vodChildFragment, v0Var, new OooO00o(), C2809OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VodChildFragment.this.OooOO0O = 1;
            VodChildFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VodChildFragment.this.OooOO0O++;
            VodChildFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.VodChildFragment$OooOO0 */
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
                VideosEntity.VideosItem videosItem = (VideosEntity.VideosItem) item;
                if (VodChildFragment.this.OooO == 11) {
                    VodChildFragment vodChildFragment = VodChildFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("PicId", Integer.valueOf(videosItem.getId()))};
                    FragmentActivity activity = vodChildFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ReadPictureActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                VodChildFragment vodChildFragment2 = VodChildFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", Integer.valueOf(videosItem.getId()))};
                FragmentActivity activity2 = vodChildFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_dxj.bean.VideosEntity.VideosItem");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(VodChildFragment vodChildFragment) {
        return vodChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_dxj.ui.VodChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(3);
                } else {
                    rect.left = C1257bp.OooO0O0(3);
                }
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
        OooOo0o().OooooOo(new OooOO0());
    }

    public final void OooOo() {
        this.OooOO0o.clear();
        if (this.OooO != 11) {
            this.OooOO0o.put("action", "getvideos");
            this.OooOO0o.put("tags", "全部");
        } else {
            this.OooOO0o.put("action", "getphotos");
        }
        this.OooOO0o.put("vtype", Integer.valueOf(this.OooO));
        this.OooOO0o.put("pageindex", Integer.valueOf(this.OooOO0O));
        this.OooOO0o.put("pagesize", 20);
        OooO().OooO0O0(this.OooOO0o);
    }

    public final BaseAdapter OooOo0o() {
        return (BaseAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("NavId") : 0;
    }
}
