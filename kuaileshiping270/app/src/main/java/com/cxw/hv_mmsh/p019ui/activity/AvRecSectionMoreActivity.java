package com.cxw.hv_mmsh.p019ui.activity;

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
import com.cxw.hv_mmsh.R$layout;
import com.cxw.hv_mmsh.adapter.VideosAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity */
/* loaded from: classes5.dex */
public final class AvRecSectionMoreActivity extends BaseActivity<MmSpViewModel, BaseTitleRvLayoutBinding> {
    public int OooO0oO;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(R$layout.mmsp_item_section_content_layout);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2925OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2925OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                AvRecSectionMoreActivity.this.OooO0oO = ((Video) C1832rt.OooOOo0(videosEntity.getVideo())).getVideoId();
                SmartRefreshLayout smartRefreshLayout = AvRecSectionMoreActivity.OooOO0O(AvRecSectionMoreActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOOOo = AvRecSectionMoreActivity.this.OooOOOo();
                    List<Video> video = videosEntity.getVideo();
                    ArrayList arrayList = new ArrayList();
                    for (T t : video) {
                        if (!((Video) t).isAd()) {
                            arrayList.add(t);
                        }
                    }
                    OooOOOo.OoooOoo(arrayList);
                } else if (videosEntity.getVideo().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOOOo2 = AvRecSectionMoreActivity.this.OooOOOo();
                    List<Video> video2 = videosEntity.getVideo();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : video2) {
                        if (!((Video) t2).isAd()) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOOOo2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            AvRecSectionMoreActivity avRecSectionMoreActivity = AvRecSectionMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(avRecSectionMoreActivity, v0Var, new C2925OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AvRecSectionMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO0OO */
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
                AvRecSectionMoreActivity avRecSectionMoreActivity = AvRecSectionMoreActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((Video) item).getVideoId()))};
                Intent intent = new Intent(avRecSectionMoreActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                avRecSectionMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1439gr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AvRecSectionMoreActivity.this.OooO0oO = 0;
            AvRecSectionMoreActivity.this.OooO0o0().OooO0oo(AvRecSectionMoreActivity.this.OooOOo0(), AvRecSectionMoreActivity.this.OooO0oO);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AvRecSectionMoreActivity.this.OooO0o0().OooO0oo(AvRecSectionMoreActivity.this.OooOOo0(), AvRecSectionMoreActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(AvRecSectionMoreActivity.this.getIntent(), "SectionId", null, 2, null);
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

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(AvRecSectionMoreActivity avRecSectionMoreActivity) {
        return avRecSectionMoreActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOoo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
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
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "SectionName", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.ui.activity.AvRecSectionMoreActivity$initView$1$1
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
            }
        });
        OooO0Oo.OooO0o.Oooo0O0(new OooO0o());
    }

    public final VideosAdapter OooOOOo() {
        return (VideosAdapter) this.OooO0oo.getValue();
    }

    public final int OooOOo0() {
        return ((Number) this.OooO.getValue()).intValue();
    }
}
