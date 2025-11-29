package com.cxw.hv_zlt.p027ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.adapter.ActressVideosAdapter;
import com.cxw.hv_zlt.bean.ActressEntity;
import com.cxw.hv_zlt.databinding.ZltActivityActressVideosBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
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
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity */
/* loaded from: classes6.dex */
public final class ActressVideosActivity extends BaseActivity<ZltViewModel, ZltActivityActressVideosBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO = 1;

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressVideosActivity.this.OooO++;
            ActressVideosActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ActressEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2981OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActressEntity, C2122zs> {
            public C2981OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActressEntity actressEntity) {
                C1907tw.OooO0o0(actressEntity, "o");
                SmartRefreshLayout smartRefreshLayout = ActressVideosActivity.OooOO0O(ActressVideosActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActressVideosActivity.this.OooOOOo().OoooOoo(actressEntity.getList());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActressVideosActivity.this.OooOOOo().OooO0Oo(actressEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActressEntity actressEntity) {
                OooO0O0(actressEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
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
        public final void onChanged(AbstractC1948v0<ActressEntity> v0Var) {
            ActressVideosActivity actressVideosActivity = ActressVideosActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(actressVideosActivity, v0Var, new C2981OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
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

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements oOO0OoO0 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "view");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActressEntity.C1035T t = (ActressEntity.C1035T) item;
                int id = view.getId();
                if (id == R$id.head_img) {
                    ActressVideosActivity actressVideosActivity = ActressVideosActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", t.getAuthor_uuid()), C1976vs.OooO00o("AuthorName", t.getAuthor_name()), C1976vs.OooO00o("AuthorImg", t.getAuthor_img())};
                    Intent intent = new Intent(actressVideosActivity, ActressDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    actressVideosActivity.startActivity(intent);
                } else if (id == R$id.left_thumb) {
                    ActressVideosActivity actressVideosActivity2 = ActressVideosActivity.this;
                    C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", t.getVideo().get(0).getVideo_uuid())};
                    Intent intent2 = new Intent(actressVideosActivity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    actressVideosActivity2.startActivity(intent2);
                } else if (id == R$id.right_thumb) {
                    ActressVideosActivity actressVideosActivity3 = ActressVideosActivity.this;
                    C1795qs[] qsVarArr3 = {C1976vs.OooO00o("VodId", t.getVideo().get(1).getVideo_uuid())};
                    Intent intent3 = new Intent(actressVideosActivity3, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent3, (C1795qs[]) Arrays.copyOf(qsVarArr3, 1));
                    actressVideosActivity3.startActivity(intent3);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.ActressEntity.T");
            }
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressVideosActivity.this.OooO = 1;
            ActressVideosActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressVideosActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ActressVideosAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActressVideosAdapter invoke() {
            return new ActressVideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ ZltActivityActressVideosBinding OooOO0O(ActressVideosActivity actressVideosActivity) {
        return actressVideosActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oo().observe(this, new OooO00o());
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
        OooOOOo().Ooooo0o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        ZltActivityActressVideosBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOOo(), false, 4, null);
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final ActressVideosAdapter OooOOOo() {
        return (ActressVideosAdapter) this.OooO0oo.getValue();
    }

    public final void OooOOo0() {
        this.OooO0oO.clear();
        this.OooO0oO.put("page", Integer.valueOf(this.OooO));
        this.OooO0oO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 20);
        OooO0o0().OooOo0O(this.OooO0oO);
    }
}
