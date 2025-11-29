package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.adapter.ImageMoreAdapter;
import com.cxw.hv_lsj.bean.ImageMoreBean;
import com.cxw.hv_lsj.databinding.LsjActivityImageMoreBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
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
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity */
/* loaded from: classes4.dex */
public final class ImageMoreActivity extends BaseActivity<LsjViewModel, LsjActivityImageMoreBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public boolean OooO0oo = true;
    public int OooO = 1;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOOO0());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOO0O());

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ImageMoreActivity.this.OooO++;
            ImageMoreActivity.this.OooO0o();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ImageMoreBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2854OooO00o extends AbstractC1943uw implements AbstractC2015wv<ImageMoreBean, C2122zs> {
            public C2854OooO00o() {
                super(1);
            }

            public final void OooO0O0(ImageMoreBean imageMoreBean) {
                C1907tw.OooO0o0(imageMoreBean, WebvttCueParser.TAG_ITALIC);
                SmartRefreshLayout smartRefreshLayout = ImageMoreActivity.OooOO0O(ImageMoreActivity.this).OooO0o0;
                if (imageMoreBean.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ImageMoreActivity.this.OooOOOo().OoooOoo(imageMoreBean.getData());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ImageMoreActivity.this.OooOOOo().OooO0Oo(imageMoreBean.getData());
                } else {
                    ImageMoreActivity.this.OooO0oo = false;
                    ImageMoreActivity.this.OooOOOo().OoooOoo(imageMoreBean.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ImageMoreBean imageMoreBean) {
                OooO0O0(imageMoreBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ImageMoreBean> v0Var) {
            ImageMoreActivity imageMoreActivity = ImageMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(imageMoreActivity, v0Var, new C2854OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ImageMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ImageMoreBean.Data data = (ImageMoreBean.Data) item;
                ImageMoreActivity imageMoreActivity = ImageMoreActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Name", data.getTitle()), C1976vs.OooO00o("PortrayId", Integer.valueOf(data.getPortrayId()))};
                Intent intent = new Intent(imageMoreActivity, ReadImageActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                imageMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.ImageMoreBean.Data");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ImageMoreActivity.this.OooO = 1;
            ImageMoreActivity.this.OooO0o();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ImageMoreAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ImageMoreAdapter invoke() {
            return new ImageMoreAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0O() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(ImageMoreActivity.this.getIntent(), "StationId", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(ImageMoreActivity.this.getIntent(), "UserId", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    public static final /* synthetic */ LsjActivityImageMoreBinding OooOO0O(ImageMoreActivity imageMoreActivity) {
        return imageMoreActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        if (OooOOo() == 0) {
            OooO0o0().OooOoo0(this.OooO, OooOOo0(), this.OooO0oo);
        } else {
            LsjViewModel.OooOOoo(OooO0o0(), this.OooO, OooOOo(), false, 4, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOOo().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LsjActivityImageMoreBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "tagName");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lsj.ui.activity.ImageMoreActivity$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1448h.OooO00o(ImageMoreActivity.this, 2);
                } else {
                    rect.right = C1448h.OooO00o(ImageMoreActivity.this, 2);
                }
            }
        });
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final ImageMoreAdapter OooOOOo() {
        return (ImageMoreAdapter) this.OooO0oO.getValue();
    }

    public final int OooOOo() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final int OooOOo0() {
        return ((Number) this.OooOO0O.getValue()).intValue();
    }
}
