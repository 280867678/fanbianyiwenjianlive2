package com.cxw.hv_mmsh.p019ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmsh.adapter.VideosAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment */
/* loaded from: classes5.dex */
public final class AvChildFragment extends BaseFragment<MmSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0o = new OooO00o(null);
    public int OooO;
    public int OooOO0;
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO0o.OooO0Oo);

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AvChildFragment avChildFragment = AvChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((Video) item).getVideoId()))};
                FragmentActivity activity = avChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AvChildFragment OooO00o(int i) {
            AvChildFragment avChildFragment = new AvChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("NavId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            avChildFragment.setArguments(bundle);
            return avChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                AvChildFragment.this.OooOO0 = ((Video) C1832rt.OooOOo0(videosEntity.getVideo())).getVideoId();
                SmartRefreshLayout smartRefreshLayout = AvChildFragment.OooOOo0(AvChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOo0O = AvChildFragment.this.OooOo0O();
                    List<Video> video = videosEntity.getVideo();
                    ArrayList arrayList = new ArrayList();
                    for (T t : video) {
                        if (!((Video) t).isAd()) {
                            arrayList.add(t);
                        }
                    }
                    OooOo0O.OoooOoo(arrayList);
                } else if (videosEntity.getVideo().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOo0O2 = AvChildFragment.this.OooOo0O();
                    List<Video> video2 = videosEntity.getVideo();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : video2) {
                        if (!((Video) t2).isAd()) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo0O2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            AvChildFragment avChildFragment = AvChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(avChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1439gr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AvChildFragment.this.OooOO0 = 0;
            AvChildFragment.this.OooO().OooO0o(AvChildFragment.this.OooO, AvChildFragment.this.OooOO0);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            AvChildFragment.this.OooO().OooO0o(AvChildFragment.this.OooO, AvChildFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(AvChildFragment avChildFragment) {
        return avChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOoo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0O0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooO());
    }

    public final VideosAdapter OooOo0O() {
        return (VideosAdapter) this.OooOO0O.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("NavId") : 0;
    }
}
