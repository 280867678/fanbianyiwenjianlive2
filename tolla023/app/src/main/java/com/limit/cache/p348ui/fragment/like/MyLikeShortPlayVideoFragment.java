package com.limit.cache.p348ui.fragment.like;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.widget.C3412i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.VideoAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.PlayRecord;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.bean.VideoShare;
import com.limit.cache.dialog.CommentDialog;
import com.limit.cache.p340c.C5449d;
import com.limit.cache.p340c.C5450e;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.ImmersionFragment;
import com.limit.cache.p348ui.widget.AbstractC6485g;
import com.limit.cache.p348ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p348ui.widget.ViewPagerLayoutManager;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p363m.C6580b;
import com.shuyu.gsyvideoplayer.p365o.C6596e;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment */
/* loaded from: classes.dex */
public final class MyLikeShortPlayVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5464b0, Callback.OnReloadListener, AbstractC6545g {

    /* renamed from: d */
    public static final C5897a f24108d = new C5897a(null);

    /* renamed from: e */
    private final List<Movies> f24109e;

    /* renamed from: f */
    private final int f24110f;

    /* renamed from: g */
    private int f24111g;

    /* renamed from: h */
    private View f24112h;

    /* renamed from: i */
    private ViewPagerLayoutManager f24113i;

    /* renamed from: j */
    private VideoAdapter f24114j;

    /* renamed from: k */
    private CommentDialog f24115k;

    /* renamed from: l */
    private int f24116l;

    /* renamed from: m */
    private LoadService<?> f24117m;

    /* renamed from: n */
    private boolean f24118n;

    /* renamed from: o */
    private boolean f24119o;

    /* renamed from: p */
    private Object f24120p = Boolean.FALSE;

    /* renamed from: q */
    private final List<VideoBean> f24121q = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5897a {
        private C5897a() {
        }

        public /* synthetic */ C5897a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5898b extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f24122d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f24123e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5898b(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f24122d = videoBean;
            this.f24123e = likeButton;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            VideoBean videoBean;
            C7603l.m1980e(th, "e");
            this.f24123e.setLiked(Boolean.TRUE);
            VideoBean videoBean2 = this.f24122d;
            Integer num = null;
            if (!C1465a0.m21719l(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f24122d) == null) {
                return;
            }
            if (videoBean != null) {
                num = Integer.valueOf(videoBean.getLike_total() + 1);
            }
            videoBean.setLike_num(String.valueOf(num));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            VideoBean videoBean = this.f24122d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(0);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5899c extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5899c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            LoadService loadService;
            List<VideoBean> data;
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f24118n = false;
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f24114j;
            if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f24117m) == null) {
                return;
            }
            loadService.showCallback(C5449d.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            LoadService loadService;
            List<VideoBean> data;
            MyLikeShortPlayVideoFragment.this.m6918r0(listEntity);
            View view = MyLikeShortPlayVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = MyLikeShortPlayVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            List<Movies> list = listEntity == null ? null : listEntity.getList();
            MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.basics.frame.bean.Movies>");
            myLikeShortPlayVideoFragment.m6922n0(list);
            LoadService loadService2 = MyLikeShortPlayVideoFragment.this.f24117m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f24118n = false;
            if (!(!MyLikeShortPlayVideoFragment.this.f24121q.isEmpty())) {
                VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f24114j;
                if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f24117m) == null) {
                    return;
                }
                loadService.showCallback(C5449d.class);
                return;
            }
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f24114j;
            if (videoAdapter2 != null) {
                videoAdapter2.addData((Collection) MyLikeShortPlayVideoFragment.this.f24121q);
            }
            View view4 = MyLikeShortPlayVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.recyclerView);
            }
            RecyclerView recyclerView = (RecyclerView) view2;
            if (recyclerView == null) {
                return;
            }
            recyclerView.m24750m1(MyLikeShortPlayVideoFragment.this.f24110f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5900d extends AbstractC5583c<VideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5900d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(VideoShare videoShare) {
            C1465a0.m21729b(videoShare == null ? null : videoShare.getShare_desc(), MyLikeShortPlayVideoFragment.this.f13691b);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C5901e implements AbstractC6485g {
        C5901e() {
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: a */
        public void mo5311a(boolean z, int i) {
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21702c("MyLikePlayVideoFragment", "释放位置:" + i + " 下一页:" + z);
            MyLikeShortPlayVideoFragment.this.m6916t0(!z ? 1 : 0);
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: b */
        public void mo5310b() {
            C1474g.f6864a.m21702c("MyLikePlayVideoFragment", "onInitComplete");
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f24120p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m6921o0(0);
            }
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: c */
        public void mo5309c(int i, boolean z, boolean z2) {
            VideoBean item;
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21702c("MyLikePlayVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f24114j;
            String str = null;
            if (videoAdapter != null && (item = videoAdapter.getItem(i)) != null) {
                str = item.getVideo_id();
            }
            C5479l.m8263O(str);
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f24120p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m6921o0(i);
            }
            if (!z || MyLikeShortPlayVideoFragment.this.f24118n) {
                return;
            }
            MyLikeShortPlayVideoFragment.this.f24118n = true;
            MyLikeShortPlayVideoFragment.this.m6931e0();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C5902f extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f24127d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f24128e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5902f(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f24127d = videoBean;
            this.f24128e = likeButton;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            VideoBean videoBean;
            C7603l.m1980e(th, "e");
            this.f24128e.setLiked(Boolean.FALSE);
            VideoBean videoBean2 = this.f24127d;
            Integer num = null;
            if (!C1465a0.m21719l(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f24127d) == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            VideoBean videoBean3 = this.f24127d;
            if (videoBean3 != null) {
                num = Integer.valueOf(videoBean3.getLike_total() - 1);
            }
            sb.append(num);
            sb.append("");
            videoBean.setLike_num(sb.toString());
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            VideoBean videoBean = this.f24127d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(1);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$g */
    /* loaded from: classes.dex */
    public static final class C5903g extends C6580b {

        /* renamed from: b */
        final /* synthetic */ int f24130b;

        C5903g(int i) {
            MyLikeShortPlayVideoFragment.this = r1;
            this.f24130b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: M */
        public void mo5124M(String str, Object... objArr) {
            VideoBean item;
            VideoBean item2;
            List<VideoBean> data;
            C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(objArr, "objects");
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f24114j;
            String str2 = null;
            C5479l.m8263O((videoAdapter == null || (item = videoAdapter.getItem(this.f24130b)) == null) ? null : item.getVideo_id());
            int i = this.f24130b;
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f24114j;
            int i2 = 0;
            if (videoAdapter2 != null && (data = videoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
                VideoAdapter videoAdapter3 = myLikeShortPlayVideoFragment.f24114j;
                if (videoAdapter3 != null && (item2 = videoAdapter3.getItem(this.f24130b + 1)) != null) {
                    str2 = item2.getVideo_m3u8();
                }
                myLikeShortPlayVideoFragment.m6920p0(str2);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C5904h extends AbstractC5583c<PlayRecord> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f24131d;

        /* renamed from: e */
        final /* synthetic */ MyLikeShortPlayVideoFragment f24132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5904h(CustomGSYVideoPlayer customGSYVideoPlayer, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f24131d = customGSYVideoPlayer;
            this.f24132e = myLikeShortPlayVideoFragment;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PlayRecord playRecord) {
            boolean z = true;
            if (playRecord == null || playRecord.is_login() != 1) {
                z = false;
            }
            if (z) {
                this.f24131d.release();
                this.f24131d.setVideoEnable(false);
                this.f24132e.f24119o = false;
                C5484n.m8218q(this.f24132e.f13691b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MyLikeShortPlayVideoFragment(List<? extends Movies> list, int i, int i2) {
        this.f24109e = list;
        this.f24110f = i;
        this.f24111g = i2;
    }

    /* renamed from: d0 */
    private final void m6932d0(VideoBean videoBean, LikeButton likeButton) {
        C5594i.m7839b().m7887l1(videoBean == null ? null : videoBean.getVideo_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C5898b(videoBean, likeButton, getActivity()));
    }

    /* renamed from: e0 */
    public final C7487r m6931e0() {
        C5594i.m7839b().m7856y0(this.f24111g, 16).m2583k(C1493w.m21633g(this)).mo2505d(new C5899c(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: f0 */
    private final void m6930f0(String str) {
        C5594i.m7839b().m7922a(str).m2583k(C1493w.m21633g(this)).mo2505d(new C5900d(getActivity()));
    }

    /* renamed from: g0 */
    private final void m6929g0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f24113i;
        if (viewPagerLayoutManager == null) {
            return;
        }
        viewPagerLayoutManager.m5318b3(new C5901e());
    }

    /* renamed from: h0 */
    private final void m6928h0() {
        View view = getView();
        View view2 = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.my_like_fragment_video_back))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.like.c
            {
                MyLikeShortPlayVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MyLikeShortPlayVideoFragment.m6927i0(MyLikeShortPlayVideoFragment.this, view3);
            }
        });
        this.f24113i = new ViewPagerLayoutManager(this.f13691b, 1);
        this.f24114j = new VideoAdapter();
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(this.f24113i);
        VideoAdapter videoAdapter = this.f24114j;
        if (videoAdapter != null) {
            View view4 = getView();
            videoAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        VideoAdapter videoAdapter2 = this.f24114j;
        if (videoAdapter2 != null) {
            videoAdapter2.setOnItemChildClickListener(this);
        }
        VideoAdapter videoAdapter3 = this.f24114j;
        if (videoAdapter3 != null) {
            videoAdapter3.m8579f(this);
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5264N(this);
        C6596e.m5084b(Exo2PlayerManager.class);
        C8162c.m177c().m164p(this);
    }

    /* renamed from: i0 */
    public static final void m6927i0(MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, View view) {
        C7603l.m1980e(myLikeShortPlayVideoFragment, "this$0");
        myLikeShortPlayVideoFragment.f13691b.finish();
    }

    /* renamed from: m0 */
    private final void m6923m0(VideoBean videoBean, LikeButton likeButton) {
        C5594i.m7839b().m7935T0(videoBean == null ? null : videoBean.getVideo_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C5902f(videoBean, likeButton, getActivity()));
    }

    /* renamed from: n0 */
    public final void m6922n0(List<? extends Movies> list) {
        if (list != null) {
            for (Movies movies : list) {
                VideoBean videoBean = new VideoBean();
                videoBean.setCover_img(movies.getCover());
                videoBean.setVideo_m3u8(movies.getUrl());
                videoBean.setVideo_id(movies.getId());
                videoBean.setSelf_like(movies.getIs_like());
                videoBean.setLike_num(movies.getUp_num() + "");
                videoBean.setComment_num(movies.getComment_num() + "");
                videoBean.setSelf_like(1);
                videoBean.setLike_total(movies.getUp_num());
                this.f24121q.add(videoBean);
            }
        }
    }

    /* renamed from: o0 */
    public final void m6921o0(int i) {
        View view = getView();
        VideoBean videoBean = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
        CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
        Boolean valueOf = customGSYVideoPlayer == null ? null : Boolean.valueOf(customGSYVideoPlayer.isInPlayingState());
        C7603l.m1982c(valueOf);
        if (!valueOf.booleanValue()) {
            if (!customGSYVideoPlayer.m5411b()) {
                customGSYVideoPlayer.release();
                this.f24119o = false;
                C5484n.m8218q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            VideoAdapter videoAdapter = this.f24114j;
            if (videoAdapter != null) {
                videoBean = videoAdapter.getItem(i);
            }
            Objects.requireNonNull(videoBean);
            m6915u0(customGSYVideoPlayer, videoBean.getVideo_id());
            customGSYVideoPlayer.setVideoAllCallBack(new C5903g(i));
        }
    }

    /* renamed from: p0 */
    public final void m6920p0(String str) {
        ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
        IjkExo2MediaPlayer ijkExo2MediaPlayer = new IjkExo2MediaPlayer(this.f13691b);
        exoPlayerCacheManager.doCacheLogic(this.f13691b, ijkExo2MediaPlayer, str, new HashMap(), null);
        ijkExo2MediaPlayer.prepareAsync();
        ijkExo2MediaPlayer.setOnInfoListener(C5906b.f24134a);
    }

    /* renamed from: q0 */
    public static final boolean m6919q0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1474g.C1475a c1475a;
        String str;
        if (i != 701) {
            if (i == 702) {
                c1475a = C1474g.f6864a;
                str = "缓存结束";
            }
            C1474g.f6864a.m21702c("MyLikePlayVideoFragment", C7603l.m1974k("缓存:", Integer.valueOf(i2)));
            return false;
        }
        c1475a = C1474g.f6864a;
        str = "开始缓存";
        c1475a.m21702c("MyLikePlayVideoFragment", str);
        C1474g.f6864a.m21702c("MyLikePlayVideoFragment", C7603l.m1974k("缓存:", Integer.valueOf(i2)));
        return false;
    }

    /* renamed from: r0 */
    public final void m6918r0(final ListEntity<Movies> listEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.fragment.like.d
            @Override // java.lang.Runnable
            public final void run() {
                MyLikeShortPlayVideoFragment.m6917s0(listEntity, this);
            }
        }).start();
    }

    /* renamed from: s0 */
    public static final void m6917s0(ListEntity listEntity, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment) {
        C7603l.m1980e(myLikeShortPlayVideoFragment, "this$0");
        if (listEntity == null || listEntity.getList() == null || listEntity.getList().size() <= 0) {
            return;
        }
        for (Movies movies : listEntity.getList()) {
            String str = null;
            if (!TextUtils.isEmpty(movies == null ? null : movies.getCover())) {
                C1457d.C1458a c1458a = C1457d.f6844a;
                Context context = myLikeShortPlayVideoFragment.getContext();
                if (movies != null) {
                    str = movies.getCover();
                }
                c1458a.m21737n(context, str);
            }
        }
    }

    /* renamed from: t0 */
    public final void m6916t0(int i) {
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            view2 = recyclerView.getChildAt(i);
        }
        if (view2 != null) {
            View findViewById = view2.findViewById(R.id.video_player);
            C7603l.m1981d(findViewById, "itemView.findViewById(R.id.video_player)");
            ((CustomGSYVideoPlayer) findViewById).release();
        }
    }

    /* renamed from: u0 */
    private final void m6915u0(CustomGSYVideoPlayer customGSYVideoPlayer, String str) {
        C5594i.m7839b().m7939R0(str).m2583k(C1493w.m21633g(this)).mo2505d(new C5904h(customGSYVideoPlayer, this, getActivity()));
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: E */
    public void mo5609E(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f24114j;
        m6932d0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: G */
    public void mo5608G(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f24114j;
        m6923m0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: m */
    public void mo5584m() {
        super.mo5584m();
        this.f24120p = Boolean.TRUE;
        C8162c.m177c().m168l(new VideoPauseEvent(0));
        C5160h.m9297s0(this).m9315j0(true).m9345O(R.color.black).m9343Q(false).m9355E();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f24112h = layoutInflater.inflate(R.layout.my_like_fragment_video, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f24112h, this);
        this.f24117m = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6565c.m5143v();
        C8162c.m177c().m162r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        CommentDialog commentDialog;
        C7603l.m1980e(view, "view");
        VideoAdapter videoAdapter = this.f24114j;
        String str = null;
        Boolean bool = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(i);
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.iv_share) {
            if (id != R.id.ll_comment) {
                return;
            }
            if (!ApplicationC5437b.f23061h.m15534l()) {
                if (this.f24116l != i) {
                    this.f24115k = null;
                }
                if (this.f24115k == null) {
                    this.f24115k = new CommentDialog(item == null ? null : item.getVideo_id(), item == null ? null : item.getComment_num());
                }
                CommentDialog commentDialog2 = this.f24115k;
                if (commentDialog2 != null) {
                    bool = Boolean.valueOf(commentDialog2.isAdded());
                }
                C7603l.m1982c(bool);
                if (!bool.booleanValue() && (commentDialog = this.f24115k) != null) {
                    commentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f24116l = i;
                return;
            }
        } else if (!ApplicationC5437b.f23061h.m15534l()) {
            if (item != null) {
                str = item.getVideo_id();
            }
            m6930f0(str);
            return;
        }
        C5477j.m8341B(this.f13691b);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6565c.m5145t();
        this.f24120p = Boolean.FALSE;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f24111g++;
        m6931e0();
    }

    @AbstractC8178m
    public final void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        String comment_num;
        VideoAdapter videoAdapter = this.f24114j;
        RecyclerView.AbstractC0675d0 abstractC0675d0 = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(this.f24116l);
        if (C1465a0.m21719l(item == null ? null : item.getComment_num()) && item != null) {
            String comment_num2 = item.getComment_num();
            item.setComment_num(String.valueOf(comment_num2 == null ? null : Integer.valueOf(Integer.parseInt(comment_num2) + 1)));
        }
        View view = getView();
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            abstractC0675d0 = recyclerView.m24784b0(this.f24116l);
        }
        if (abstractC0675d0 != null) {
            View view2 = abstractC0675d0.itemView;
            C7603l.m1981d(view2, "holder.itemView");
            TextView textView = (TextView) view2.findViewById(R.id.tv_comment);
            String str = "";
            if (item != null && (comment_num = item.getComment_num()) != null) {
                str = comment_num;
            }
            textView.setText(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m6928h0();
        m6929g0();
        LoadService<?> loadService = this.f24117m;
        if (loadService != null) {
            loadService.showCallback(C5450e.class);
        }
        m6922n0(this.f24109e);
        m6931e0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24111g = 1;
        m6931e0();
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: q */
    public void mo5579q() {
        super.mo5579q();
        this.f24120p = Boolean.FALSE;
        C6565c.m5145t();
        C8162c.m177c().m168l(new VideoPauseEvent(1));
        C5160h.m9297s0(this).m9315j0(true).m9356D(EnumC5152b.FLAG_SHOW_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f24119o = true;
        m6931e0();
    }
}
