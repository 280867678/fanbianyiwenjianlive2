package com.cxw.hv_m91.p016ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.adapter.VideosAdapter;
import com.cxw.hv_m91.net.M91ViewModel;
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
import com.google.android.exoplayer2.util.C1311d5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1773q4;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity */
/* loaded from: classes4.dex */
public final class ActressVideosActivity extends BaseActivity<M91ViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0O0());
    public String OooO = "";

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            M91ViewModel.OooOOO0(ActressVideosActivity.this.OooO0o0(), ActressVideosActivity.this.OooOOOo(), null, 2, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C1773q4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2883OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1773q4, C2122zs> {
            public C2883OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1773q4 q4Var) {
                C1907tw.OooO0o0(q4Var, ParcelUtils.INNER_BUNDLE_KEY);
                ActressVideosActivity.this.OooO = q4Var.OooO00o();
                SmartRefreshLayout smartRefreshLayout = ActressVideosActivity.OooOO0O(ActressVideosActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOOo0 = ActressVideosActivity.this.OooOOo0();
                    List<C1311d5> OooO0O0 = q4Var.OooO0O0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : OooO0O0) {
                        String OooO0O02 = ((C1311d5) t).OooO0O0();
                        if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    OooOOo0.OoooOoo(arrayList);
                } else if (q4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOOo02 = ActressVideosActivity.this.OooOOo0();
                    List<C1311d5> OooO0O03 = q4Var.OooO0O0();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1311d5) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOOo02.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1773q4 q4Var) {
                OooO0O0(q4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<C1773q4> v0Var) {
            ActressVideosActivity actressVideosActivity = ActressVideosActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(actressVideosActivity, v0Var, new C2883OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(ActressVideosActivity.this.getIntent(), "ActressId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActressVideosActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooO0o */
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
                ActressVideosActivity actressVideosActivity = ActressVideosActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", ((C1311d5) item).OooO0O0())};
                Intent intent = new Intent(actressVideosActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                actressVideosActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.VideosEntity");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressVideosActivity.this.OooO0o0().OooOO0o(ActressVideosActivity.this.OooOOOo(), ActressVideosActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.ActressVideosActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(ActressVideosActivity actressVideosActivity) {
        return actressVideosActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOo0().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Name", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOo0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.ui.activity.ActressVideosActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1257bp.OooO0O0(2);
                } else {
                    rect.right = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooO());
        OooO0Oo.OooO0o.Oooo00o(new OooOO0());
    }

    public final String OooOOOo() {
        return (String) this.OooO0oo.getValue();
    }

    public final VideosAdapter OooOOo0() {
        return (VideosAdapter) this.OooO0oO.getValue();
    }
}
