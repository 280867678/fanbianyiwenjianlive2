package com.cxw.hv_xj.p023ui.activity;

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
import com.cxw.hv_xj.adapter.Grid2ColumnAdapter;
import com.cxw.hv_xj.bean.ChannelSectionMoreEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.databinding.XjActivityBaseTitleAndRvBinding;
import com.cxw.hv_xj.net.XjViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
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
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

/* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity */
/* loaded from: classes5.dex */
public final class ChannelSectionMoreActivity extends BaseActivity<XjViewModel, XjActivityBaseTitleAndRvBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<Grid2ColumnAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Grid2ColumnAdapter invoke() {
            return new Grid2ColumnAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ChannelSectionMoreEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2958OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChannelSectionMoreEntity, C2122zs> {
            public C2958OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChannelSectionMoreEntity channelSectionMoreEntity) {
                C1907tw.OooO0o0(channelSectionMoreEntity, "c");
                ChannelSectionMoreActivity.OooOO0O(ChannelSectionMoreActivity.this).OooO0o0.OooOOo0();
                ChannelSectionMoreActivity.this.OooOOO0().OoooOoo(channelSectionMoreEntity.getVodrows());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChannelSectionMoreEntity channelSectionMoreEntity) {
                OooO0O0(channelSectionMoreEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO00o$OooO0O0 */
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

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ChannelSectionMoreEntity> v0Var) {
            ChannelSectionMoreActivity channelSectionMoreActivity = ChannelSectionMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(channelSectionMoreActivity, v0Var, new C2958OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChannelSectionMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Vod vod = (Vod) item;
                ChannelSectionMoreActivity channelSectionMoreActivity = ChannelSectionMoreActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", vod.getVodid()), C1976vs.OooO00o("Pic", vod.getCoverpic())};
                Intent intent = new Intent(channelSectionMoreActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                channelSectionMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            XjViewModel OooO0o0 = ChannelSectionMoreActivity.this.OooO0o0();
            String str = (String) C2048xr.OooO0O0(ChannelSectionMoreActivity.this.getIntent(), "SpId", null, 2, null);
            if (str == null) {
                str = "";
            }
            OooO0o0.OooO(str);
        }
    }

    public static final /* synthetic */ XjActivityBaseTitleAndRvBinding OooOO0O(ChannelSectionMoreActivity channelSectionMoreActivity) {
        return channelSectionMoreActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOO0().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        XjActivityBaseTitleAndRvBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOO0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_xj.ui.activity.ChannelSectionMoreActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1257bp.OooO0O0(3);
                } else {
                    rect.right = C1257bp.OooO0O0(3);
                }
            }
        });
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
    }

    public final Grid2ColumnAdapter OooOOO0() {
        return (Grid2ColumnAdapter) this.OooO0oO.getValue();
    }
}
