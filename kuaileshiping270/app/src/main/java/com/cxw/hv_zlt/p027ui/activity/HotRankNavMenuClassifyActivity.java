package com.cxw.hv_zlt.p027ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.adapter.BaseVideosAdapter;
import com.cxw.hv_zlt.bean.PageVideosEntity;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.databinding.ZltActivityHotRankNavMenuClassifyBinding;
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
import com.google.android.exoplayer2.util.oOO;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity */
/* loaded from: classes6.dex */
public final class HotRankNavMenuClassifyActivity extends BaseActivity<ZltViewModel, ZltActivityHotRankNavMenuClassifyBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO0oo = 1;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0O());
    public final Map<String, Object> OooOO0 = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankNavMenuClassifyActivity.this.OooO0oo++;
            HotRankNavMenuClassifyActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PageVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2983OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageVideosEntity, C2122zs> {
            public C2983OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageVideosEntity pageVideosEntity) {
                C1907tw.OooO0o0(pageVideosEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                SmartRefreshLayout smartRefreshLayout = HotRankNavMenuClassifyActivity.OooOO0O(HotRankNavMenuClassifyActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HotRankNavMenuClassifyActivity.this.OooOOOo().OoooOoo(pageVideosEntity.getList());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HotRankNavMenuClassifyActivity.this.OooOOOo().OooO0Oo(pageVideosEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageVideosEntity pageVideosEntity) {
                OooO0O0(pageVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<PageVideosEntity> v0Var) {
            HotRankNavMenuClassifyActivity hotRankNavMenuClassifyActivity = HotRankNavMenuClassifyActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(hotRankNavMenuClassifyActivity, v0Var, new C2983OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HotRankNavMenuClassifyActivity hotRankNavMenuClassifyActivity = HotRankNavMenuClassifyActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", ((Vod) item).getVideo_uuid())};
                Intent intent = new Intent(hotRankNavMenuClassifyActivity, PlayShortVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                hotRankNavMenuClassifyActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            HotRankNavMenuClassifyActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankNavMenuClassifyActivity.this.OooO0oo = 1;
            HotRankNavMenuClassifyActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<BaseVideosAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseVideosAdapter invoke() {
            return new BaseVideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankNavMenuClassifyActivity$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0O() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(HotRankNavMenuClassifyActivity.this.getIntent(), "Sign", null, 2, null);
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

    public static final /* synthetic */ ZltActivityHotRankNavMenuClassifyBinding OooOO0O(HotRankNavMenuClassifyActivity hotRankNavMenuClassifyActivity) {
        return hotRankNavMenuClassifyActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOOo().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.  back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        ZltActivityHotRankNavMenuClassifyBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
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

    public final BaseVideosAdapter OooOOOo() {
        return (BaseVideosAdapter) this.OooO0oO.getValue();
    }

    public final void OooOOo() {
        this.OooOO0.clear();
        this.OooOO0.put("page", Integer.valueOf(this.OooO0oo));
        this.OooOO0.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooOO0.put("typeSign", Integer.valueOf(OooOOo0()));
        OooO0o0().OooOo0o(this.OooOO0);
    }

    public final int OooOOo0() {
        return ((Number) this.OooO.getValue()).intValue();
    }
}
