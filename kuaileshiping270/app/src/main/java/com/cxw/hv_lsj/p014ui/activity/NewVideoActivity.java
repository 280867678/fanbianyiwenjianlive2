package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.adapter.NewVideoTAdapter;
import com.cxw.hv_lsj.bean.NewVideoBean;
import com.cxw.hv_lsj.bean.NewVideoT;
import com.cxw.hv_lsj.databinding.LsjActivityNewVideoBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.source.dash.manifest.UrlTemplate;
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
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity */
/* loaded from: classes4.dex */
public final class NewVideoActivity extends BaseActivity<LsjViewModel, LsjActivityNewVideoBinding> {
    public List<NewVideoT> OooO0oO = new ArrayList();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<NewVideoTAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final NewVideoTAdapter invoke() {
            return new NewVideoTAdapter(R$layout.lsj_item_base_section_title_layout, R$layout.lsj_item_base_section_content_layout, NewVideoActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends NewVideoBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2856OooO00o extends AbstractC1943uw implements AbstractC2015wv<NewVideoBean, C2122zs> {
            public C2856OooO00o() {
                super(1);
            }

            public final void OooO0O0(NewVideoBean newVideoBean) {
                C1907tw.OooO0o0(newVideoBean, "s");
                for (NewVideoBean.Data data : newVideoBean.getData()) {
                    NewVideoActivity.this.OooO0oO.add(new NewVideoT(data.getRecommendDate(), 0, null, null, 14, null));
                    for (NewVideoBean.Data.Video video : data.getVideos()) {
                        NewVideoActivity.this.OooO0oO.add(new NewVideoT(null, video.getVideoId(), video.getCoverImg().get(0), video.getTitle(), 1, null));
                    }
                    SmartRefreshLayout smartRefreshLayout = NewVideoActivity.OooOO0O(NewVideoActivity.this).OooO0o0;
                    if (smartRefreshLayout.OooOoO()) {
                        smartRefreshLayout.OooOOo0();
                    }
                    NewVideoActivity.this.OooOOO().OoooOoo(NewVideoActivity.this.OooO0oO);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NewVideoBean newVideoBean) {
                OooO0O0(newVideoBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<NewVideoBean> v0Var) {
            NewVideoActivity newVideoActivity = NewVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(newVideoActivity, v0Var, new C2856OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                NewVideoT newVideoT = (NewVideoT) item;
                if (newVideoT.isHeader()) {
                    NewVideoActivity newVideoActivity = NewVideoActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o(UrlTemplate.TIME, newVideoT.getTime()), C1976vs.OooO00o("title", ((String) C1801qy.OoooO0(newVideoT.getTime(), new String[]{"T"}, false, 0, 6, null).get(0)) + "更新"), C1976vs.OooO00o("NewVideoMoreRequest", Boolean.TRUE)};
                    Intent intent = new Intent(newVideoActivity, StationMoreActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    newVideoActivity.startActivity(intent);
                    return;
                }
                NewVideoActivity newVideoActivity2 = NewVideoActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", Integer.valueOf(newVideoT.getVodId()))};
                Intent intent2 = new Intent(newVideoActivity2, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                newVideoActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.NewVideoT");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NewVideoActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.NewVideoActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NewVideoActivity.this.OooO0oO.clear();
            NewVideoActivity.this.OooO0o0().OooOo0();
        }
    }

    public static final /* synthetic */ LsjActivityNewVideoBinding OooOO0O(NewVideoActivity newVideoActivity) {
        return newVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().Oooo00O().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOO().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LsjActivityNewVideoBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 3), OooOOO(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(animationInterpolatorC1650mr.OooO0OO(2.0f), 0.0f, 0.0f, 0.0f));
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
    }

    public final NewVideoTAdapter OooOOO() {
        return (NewVideoTAdapter) this.OooO0oo.getValue();
    }
}
