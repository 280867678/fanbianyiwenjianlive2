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
import com.cxw.hv_mmsh.adapter.VideoThumbAdapter;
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

/* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity */
/* loaded from: classes5.dex */
public final class AuthorVideosActivity extends BaseActivity<MmSpViewModel, BaseTitleRvLayoutBinding> {
    public int OooO0oO = 1;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooOO0());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideoThumbAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoThumbAdapter invoke() {
            return new VideoThumbAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2924OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2924OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = AuthorVideosActivity.OooOO0O(AuthorVideosActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideoThumbAdapter OooOOOo = AuthorVideosActivity.this.OooOOOo();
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
                    VideoThumbAdapter OooOOOo2 = AuthorVideosActivity.this.OooOOOo();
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
            AuthorVideosActivity authorVideosActivity = AuthorVideosActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(authorVideosActivity, v0Var, new C2924OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            AuthorVideosActivity authorVideosActivity = AuthorVideosActivity.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("Videos", authorVideosActivity.OooOOOo().OooOOoo()), C1976vs.OooO00o("PageIndex", Integer.valueOf(i))};
            Intent intent = new Intent(authorVideosActivity, TikTokActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
            authorVideosActivity.startActivity(intent);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AuthorVideosActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1439gr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AuthorVideosActivity.this.OooO0oO = 1;
            AuthorVideosActivity.this.OooO0o0().OooO0Oo(AuthorVideosActivity.this.OooOOo0(), AuthorVideosActivity.this.OooO0oO);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AuthorVideosActivity.this.OooO0oO++;
            AuthorVideosActivity.this.OooO0o0().OooO0o(AuthorVideosActivity.this.OooOOo0(), AuthorVideosActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(AuthorVideosActivity.this.getIntent(), "UserId", null, 2, null);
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

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(AuthorVideosActivity authorVideosActivity) {
        return authorVideosActivity.OooO0Oo();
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
        OooOOOo().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "AuthorName", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 3), OooOOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.ui.activity.AuthorVideosActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(2);
                rect.right = C1257bp.OooO0O0(1);
                rect.left = C1257bp.OooO0O0(1);
            }
        });
        OooO0Oo.OooO0o.Oooo0O0(new OooO0o());
    }

    public final VideoThumbAdapter OooOOOo() {
        return (VideoThumbAdapter) this.OooO.getValue();
    }

    public final int OooOOo0() {
        return ((Number) this.OooO0oo.getValue()).intValue();
    }
}
