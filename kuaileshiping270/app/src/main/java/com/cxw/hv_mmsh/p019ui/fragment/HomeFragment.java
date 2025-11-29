package com.cxw.hv_mmsh.p019ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.adapter.TikTokAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.cxw.hv_mmsh.databinding.MmspTikTokLayoutBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.activity.AuthorVideosActivity;
import com.cxw.hv_mmsh.p019ui.activity.SearchActivity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment */
/* loaded from: classes5.dex */
public final class HomeFragment extends BaseFragment<MmSpViewModel, MmspTikTokLayoutBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public boolean OooOO0;

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements oOO0OoO0 {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Video video = (Video) item;
                HomeFragment homeFragment = HomeFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("UserId", Integer.valueOf(video.getUserId())), C1976vs.OooO00o("AuthorName", video.getNickName())};
                FragmentActivity activity = homeFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, AuthorVideosActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2930OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2930OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = HomeFragment.OooOOo0(HomeFragment.this).OooO0Oo;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    TikTokAdapter OooOo00 = HomeFragment.this.OooOo00();
                    List<Video> video = videosEntity.getVideo();
                    ArrayList arrayList = new ArrayList();
                    for (T t : video) {
                        if (!((Video) t).isAd()) {
                            arrayList.add(t);
                        }
                    }
                    OooOo00.OoooOoo(arrayList);
                } else if (videosEntity.getVideo().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    TikTokAdapter OooOo002 = HomeFragment.this.OooOo00();
                    List<Video> video2 = videosEntity.getVideo();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : video2) {
                        if (!((Video) t2).isAd()) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo002.OooO0Oo(arrayList2);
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
            HomeFragment homeFragment = HomeFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeFragment, v0Var, new C2930OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1732p {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            HomeFragment.this.OooOo0(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = HomeFragment.this.OooOo00().Oooo0O0(i, R$id.tik_tok);
            if (Oooo0O0 != null && (o000o00 = o000O00.CURRENT_JZVD) != null) {
                if (Oooo0O0 != null) {
                    o0000OO0 o0000oo0 = ((TikTokPlayer) Oooo0O0).jzDataSource;
                    o0000OO0 o0000oo02 = o000o00.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0OO() {
            HomeFragment.this.OooOo0(0);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1439gr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeFragment.this.OooO().OooO();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeFragment.this.OooO().OooO();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<TikTokAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final TikTokAdapter invoke() {
            return new TikTokAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.HomeFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOO0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ MmspTikTokLayoutBinding OooOOo0(HomeFragment homeFragment) {
        return homeFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MmspTikTokLayoutBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.o00O0O();
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getContext(), 1);
        viewPagerLayoutManager.OooO0Oo(new OooO0O0());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOo00(), false, 4, null);
        OooO0oO.OooO0Oo.Oooo0O0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0Oo.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().Ooooo0o(new OooO());
        ImageView imageView = OooO0oO().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.search");
        C1768q.OooO0O0(imageView, 0L, new OooOO0(), 1, null);
    }

    public final void OooOo0(int i) {
        View Oooo0O0 = OooOo00().Oooo0O0(i, R$id.tik_tok);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    public final TikTokAdapter OooOo00() {
        return (TikTokAdapter) this.OooO.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.OooOO0 = true;
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.OooOO0) {
            View childAt = OooO0oO().OooO0O0.getChildAt(0);
            C1907tw.OooO0Oo(childAt, "binding.rv.getChildAt(0)");
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams != null) {
                OooOo0(((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
    }
}
