package com.cxw.hv_fulao2.p010ui.fragment;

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
import com.cxw.hv_fulao2.adapter.VideosAdapter;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.bean.VideosEntity;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.cxw.hv_fulao2.p010ui.activity.PlayVideoActivity;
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
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment */
/* loaded from: classes4.dex */
public final class VideoCategoryDetailFragment extends BaseFragment<Fl2ViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooO;
    public int OooOO0;
    public int OooOO0O;
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final Map<String, Object> OooOOO0 = new LinkedHashMap();

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final VideoCategoryDetailFragment OooO00o(int i, int i2) {
            VideoCategoryDetailFragment videoCategoryDetailFragment = new VideoCategoryDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i2);
            bundle.putInt("CategoryId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            videoCategoryDetailFragment.setArguments(bundle);
            return videoCategoryDetailFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = VideoCategoryDetailFragment.OooOOo0(VideoCategoryDetailFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideoCategoryDetailFragment.this.OooOo0O().OoooOoo(videosEntity.getVideos());
                } else if (videosEntity.getVideos().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideoCategoryDetailFragment.this.OooOo0O().OooO0Oo(videosEntity.getVideos());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2819OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2819OooO0O0 OooO0Oo = new C2819OooO0O0();

            public C2819OooO0O0() {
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
            VideoCategoryDetailFragment videoCategoryDetailFragment = VideoCategoryDetailFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(videoCategoryDetailFragment, v0Var, new OooO00o(), C2819OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideoCategoryDetailFragment.this.OooOO0 = 1;
            VideoCategoryDetailFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideoCategoryDetailFragment.this.OooOO0++;
            VideoCategoryDetailFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                VideoCategoryDetailFragment videoCategoryDetailFragment = VideoCategoryDetailFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", ((Video) item).getVideo_id())};
                FragmentActivity activity = videoCategoryDetailFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.Video");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(VideoCategoryDetailFragment videoCategoryDetailFragment) {
        return videoCategoryDetailFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().Oooo00O().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_fulao2.ui.fragment.VideoCategoryDetailFragment$initView$1$1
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
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final VideosAdapter OooOo0O() {
        return (VideosAdapter) this.OooOO0o.getValue();
    }

    public final void OooOo0o() {
        this.OooOOO0.clear();
        this.OooOOO0.put("category", Integer.valueOf(this.OooOO0O));
        this.OooOOO0.put("video_type", "long");
        this.OooOOO0.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        this.OooOOO0.put("type", this.OooO == 0 ? "uncover" : "cover");
        this.OooOOO0.put("page", Integer.valueOf(this.OooOO0));
        this.OooOOO0.put("path", "v1/videos/menu/0");
        this.OooOOO0.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOo00(0, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOOO0)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 0;
        this.OooOO0O = arguments != null ? arguments.getInt("CategoryId") : 0;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("PageIndex");
        }
        this.OooO = i;
    }
}
