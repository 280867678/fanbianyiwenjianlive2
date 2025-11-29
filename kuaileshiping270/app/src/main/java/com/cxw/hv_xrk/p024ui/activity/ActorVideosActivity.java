package com.cxw.hv_xrk.p024ui.activity;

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
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_xrk.adapter.ActorVideosAdapter;
import com.cxw.hv_xrk.bean.ActorVideosEntity;
import com.cxw.hv_xrk.net.XrkViewModel;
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

/* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity */
/* loaded from: classes5.dex */
public final class ActorVideosActivity extends BaseActivity<XrkViewModel, BaseTitleRvLayoutBinding> {
    public int OooO0oO = 1;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorVideosActivity.this.OooO0oO = 0;
            ActorVideosActivity.this.OooO0o0().OooO0oo(ActorVideosActivity.this.OooOOOo(), ActorVideosActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(ActorVideosActivity.this.getIntent(), "ActorId", null, 2, null);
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

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ActorVideosEntity>> {

        /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActorVideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActorVideosEntity actorVideosEntity) {
                C1907tw.OooO0o0(actorVideosEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = ActorVideosActivity.OooOO0o(ActorVideosActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActorVideosActivity.this.OooOOo0().OoooOoo(actorVideosEntity.getVideoList().getData());
                } else if (actorVideosEntity.getVideoList().getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActorVideosActivity.this.OooOOo0().OooO0Oo(actorVideosEntity.getVideoList().getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActorVideosEntity actorVideosEntity) {
                OooO0O0(actorVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2966OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public C2966OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                ActorVideosActivity.OooOO0o(ActorVideosActivity.this).OooO0o.OooOO0o();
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
        public final void onChanged(AbstractC1948v0<ActorVideosEntity> v0Var) {
            ActorVideosActivity actorVideosActivity = ActorVideosActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(actorVideosActivity, v0Var, new OooO00o(), new C2966OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActorVideosActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooO0o */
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
                ActorVideosActivity actorVideosActivity = ActorVideosActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((ActorVideosEntity.VideoList.Video) item).getId()))};
                Intent intent = new Intent(actorVideosActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                actorVideosActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xrk.bean.ActorVideosEntity.VideoList.Video");
        }
    }

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorVideosActivity.this.OooO0oO++;
            ActorVideosActivity.this.OooO0o0().OooO0oo(ActorVideosActivity.this.OooOOOo(), ActorVideosActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ActorVideosAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorVideosAdapter invoke() {
            return new ActorVideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0o(ActorVideosActivity actorVideosActivity) {
        return actorVideosActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        OooOOo0().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "ActorName", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOo0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_xrk.ui.activity.ActorVideosActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(4);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooO());
        OooO0Oo.OooO0o.Oooo00o(new OooOO0());
    }

    public final int OooOOOo() {
        return ((Number) this.OooO0oo.getValue()).intValue();
    }

    public final ActorVideosAdapter OooOOo0() {
        return (ActorVideosAdapter) this.OooO.getValue();
    }
}
