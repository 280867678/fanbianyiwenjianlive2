package com.limit.cache.p348ui.page.shortVideo;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.widget.C3412i;
import com.chad.library.adapter.base.BaseQuickAdapter;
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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment */
/* loaded from: classes.dex */
public final class VideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5464b0, Callback.OnReloadListener, AbstractC6545g {

    /* renamed from: d */
    public static final C6380a f25045d = new C6380a(null);

    /* renamed from: e */
    private View f25046e;

    /* renamed from: f */
    private ViewPagerLayoutManager f25047f;

    /* renamed from: g */
    private VideoAdapter f25048g;

    /* renamed from: h */
    private CommentDialog f25049h;

    /* renamed from: i */
    private int f25050i;

    /* renamed from: j */
    private LoadService<?> f25051j;

    /* renamed from: k */
    private Boolean f25052k = Boolean.FALSE;

    /* renamed from: l */
    private boolean f25053l;

    /* renamed from: m */
    private IjkExo2MediaPlayer f25054m;

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6380a {
        private C6380a() {
        }

        public /* synthetic */ C6380a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6381b extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f25055d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f25056e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6381b(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f25055d = videoBean;
            this.f25056e = likeButton;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            VideoBean videoBean;
            C7603l.m1980e(th, "e");
            this.f25056e.setLiked(Boolean.TRUE);
            VideoBean videoBean2 = this.f25055d;
            Integer num = null;
            if (!C1465a0.m21719l(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f25055d) == null) {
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
            VideoBean videoBean = this.f25055d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(0);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C6382c extends AbstractC5583c<ListEntity<VideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6382c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            VideoFragment.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            List<VideoBean> data;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            boolean z = false;
            VideoFragment.this.f25053l = false;
            View view = VideoFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            VideoAdapter videoAdapter = VideoFragment.this.f25048g;
            if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = VideoFragment.this.f25051j) == null) {
                return;
            }
            loadService.showCallback(C5449d.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<VideoBean> listEntity) {
            List<VideoBean> list;
            List<VideoBean> data;
            VideoFragment.this.m5583m0(listEntity);
            LoadService loadService = VideoFragment.this.f25051j;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = false;
            VideoFragment.this.f25053l = false;
            if ((listEntity == null || (list = listEntity.getList()) == null || !(list.isEmpty() ^ true)) ? false : true) {
                VideoAdapter videoAdapter = VideoFragment.this.f25048g;
                if (videoAdapter == null) {
                    return;
                }
                videoAdapter.addData((Collection) listEntity.getList());
                return;
            }
            VideoAdapter videoAdapter2 = VideoFragment.this.f25048g;
            if (videoAdapter2 != null && (data = videoAdapter2.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z) {
                return;
            }
            VideoFragment.this.f25053l = true;
            LoadService loadService2 = VideoFragment.this.f25051j;
            if (loadService2 == null) {
                return;
            }
            loadService2.showCallback(C5449d.class);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C6383d extends AbstractC5583c<VideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6383d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            VideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(VideoShare videoShare) {
            C1465a0.m21729b(videoShare == null ? null : videoShare.getShare_desc(), VideoFragment.this.f13691b);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C6384e implements AbstractC6485g {
        C6384e() {
            VideoFragment.this = r1;
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: a */
        public void mo5311a(boolean z, int i) {
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21702c("VideoFragment", "释放位置:" + i + " 下一页:" + z);
            VideoFragment.this.m5581o0(!z ? 1 : 0);
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: b */
        public void mo5310b() {
            C1474g.f6864a.m21702c("VideoFragment", "onInitComplete");
            if (C7603l.m1984a(VideoFragment.this.f25052k, Boolean.TRUE)) {
                VideoFragment.this.m5587j0(0);
            }
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: c */
        public void mo5309c(int i, boolean z, boolean z2) {
            IjkExo2MediaPlayer ijkExo2MediaPlayer;
            VideoBean item;
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21702c("VideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            VideoAdapter videoAdapter = VideoFragment.this.f25048g;
            String str = null;
            if (videoAdapter != null && (item = videoAdapter.getItem(i)) != null) {
                str = item.getVideo_id();
            }
            C5479l.m8263O(str);
            if (C7603l.m1984a(VideoFragment.this.f25052k, Boolean.TRUE)) {
                VideoFragment.this.m5587j0(i);
            }
            if (VideoFragment.this.f25054m != null && (ijkExo2MediaPlayer = VideoFragment.this.f25054m) != null) {
                ijkExo2MediaPlayer.release();
            }
            VideoAdapter videoAdapter2 = VideoFragment.this.f25048g;
            if (i == (videoAdapter2 == null ? 0 : videoAdapter2.getItemCount() - 20) && !VideoFragment.this.f25053l) {
                c1475a.m21702c("VideoFragment", "加载下一页");
            } else if (!z || VideoFragment.this.f25053l) {
                return;
            } else {
                VideoFragment.this.f25053l = true;
            }
            VideoFragment.this.m5595b0();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C6385f extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f25060d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f25061e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6385f(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f25060d = videoBean;
            this.f25061e = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            VideoBean videoBean;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            this.f25061e.setLiked(Boolean.FALSE);
            VideoBean videoBean2 = this.f25060d;
            Integer num = null;
            if (!C1465a0.m21719l(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f25060d) == null) {
                return;
            }
            if (videoBean != null) {
                num = Integer.valueOf(videoBean.getLike_total() - 1);
            }
            videoBean.setLike_num(String.valueOf(num));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            VideoBean videoBean = this.f25060d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(1);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$g */
    /* loaded from: classes.dex */
    public static final class C6386g extends AbstractC5583c<ListEntity<VideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6386g(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            VideoFragment.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            List<VideoBean> data;
            LoadService loadService;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            View view = VideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            VideoAdapter videoAdapter = VideoFragment.this.f25048g;
            boolean z = true;
            if (videoAdapter == null || (data = videoAdapter.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = VideoFragment.this.f25051j) == null) {
                return;
            }
            loadService.showCallback(C5449d.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<VideoBean> listEntity) {
            List<VideoBean> list;
            List<VideoBean> data;
            LoadService loadService;
            VideoFragment.this.m5583m0(listEntity);
            LoadService loadService2 = VideoFragment.this.f25051j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            View view = VideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            boolean z = true;
            if ((listEntity == null || (list = listEntity.getList()) == null || !(list.isEmpty() ^ true)) ? false : true) {
                VideoAdapter videoAdapter = VideoFragment.this.f25048g;
                if (videoAdapter == null) {
                    return;
                }
                videoAdapter.setNewData(listEntity.getList());
                return;
            }
            VideoAdapter videoAdapter2 = VideoFragment.this.f25048g;
            if (videoAdapter2 == null || (data = videoAdapter2.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = VideoFragment.this.f25051j) == null) {
                return;
            }
            loadService.showCallback(C5449d.class);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C6387h extends C6580b {

        /* renamed from: b */
        final /* synthetic */ int f25064b;

        C6387h(int i) {
            VideoFragment.this = r1;
            this.f25064b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: M */
        public void mo5124M(String str, Object... objArr) {
            VideoBean item;
            VideoBean item2;
            List<VideoBean> data;
            C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(objArr, "objects");
            VideoAdapter videoAdapter = VideoFragment.this.f25048g;
            String str2 = null;
            C5479l.m8263O((videoAdapter == null || (item = videoAdapter.getItem(this.f25064b)) == null) ? null : item.getVideo_id());
            int i = this.f25064b;
            VideoAdapter videoAdapter2 = VideoFragment.this.f25048g;
            int i2 = 0;
            if (videoAdapter2 != null && (data = videoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                VideoFragment videoFragment = VideoFragment.this;
                VideoAdapter videoAdapter3 = videoFragment.f25048g;
                if (videoAdapter3 != null && (item2 = videoAdapter3.getItem(this.f25064b + 1)) != null) {
                    str2 = item2.getVideo_m3u8();
                }
                videoFragment.m5586k0(str2);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.VideoFragment$i */
    /* loaded from: classes.dex */
    public static final class C6388i extends AbstractC5583c<PlayRecord> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f25065d;

        /* renamed from: e */
        final /* synthetic */ VideoFragment f25066e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6388i(CustomGSYVideoPlayer customGSYVideoPlayer, VideoFragment videoFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f25065d = customGSYVideoPlayer;
            this.f25066e = videoFragment;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PlayRecord playRecord) {
            boolean z = true;
            if (playRecord == null || playRecord.is_login() != 1) {
                z = false;
            }
            if (z) {
                this.f25065d.release();
                this.f25065d.setVideoEnable(false);
                C5484n.m8218q(this.f25066e.f13691b);
            }
        }
    }

    /* renamed from: a0 */
    private final void m5596a0(VideoBean videoBean, LikeButton likeButton) {
        C5594i.m7839b().m7887l1(videoBean == null ? null : videoBean.getVideo_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C6381b(videoBean, likeButton, getActivity()));
    }

    /* renamed from: b0 */
    public final C7487r m5595b0() {
        C5594i.m7839b().m7962G(C5479l.f23177a.m8253i(), 1, 30).m2583k(C1493w.m21633g(this)).mo2505d(new C6382c(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: c0 */
    private final C7487r m5594c0() {
        C5594i.m7839b().m7944P(1, 30).m2583k(C1493w.m21633g(this)).mo2505d(new C6386g(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: d0 */
    private final void m5593d0(String str) {
        C5594i.m7839b().m7922a(str).m2583k(C1493w.m21633g(this)).mo2505d(new C6383d(getActivity()));
    }

    /* renamed from: e0 */
    private final void m5592e0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f25047f;
        if (viewPagerLayoutManager == null) {
            return;
        }
        viewPagerLayoutManager.m5318b3(new C6384e());
    }

    /* renamed from: f0 */
    private final void m5591f0() {
        this.f25047f = new ViewPagerLayoutManager(this.f13691b, 1);
        this.f25048g = new VideoAdapter();
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.f25047f);
        }
        VideoAdapter videoAdapter = this.f25048g;
        if (videoAdapter != null) {
            View view3 = getView();
            videoAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
            videoAdapter.setOnItemChildClickListener(this);
            videoAdapter.m8579f(this);
        }
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.mRefresh);
        }
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5264N(this);
        }
        C6596e.m5084b(Exo2PlayerManager.class);
        C8162c.m177c().m164p(this);
    }

    /* renamed from: i0 */
    private final void m5588i0(VideoBean videoBean, LikeButton likeButton) {
        C5594i.m7839b().m7935T0(videoBean == null ? null : videoBean.getVideo_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C6385f(videoBean, likeButton, getActivity()));
    }

    /* renamed from: j0 */
    public final void m5587j0(int i) {
        View view = getView();
        String str = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
        CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
        C7603l.m1982c(customGSYVideoPlayer);
        if (!customGSYVideoPlayer.isInPlayingState()) {
            if (!customGSYVideoPlayer.m5411b() && !ApplicationC5437b.f23061h.m15537i()) {
                customGSYVideoPlayer.release();
                C5484n.m8218q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            VideoAdapter videoAdapter = this.f25048g;
            VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(i);
            m5580p0(customGSYVideoPlayer, String.valueOf(item == null ? null : item.getVideo_id()));
            customGSYVideoPlayer.setVideoAllCallBack(new C6387h(i));
            String video_m3u8 = item == null ? null : item.getVideo_m3u8();
            String video_name = item == null ? null : item.getVideo_name();
            if (item != null) {
                str = item.getVideo_id();
            }
            C1498z.m21611j("video_short", video_m3u8, video_name, str);
        }
    }

    /* renamed from: k0 */
    public final void m5586k0(String str) {
        ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
        IjkExo2MediaPlayer ijkExo2MediaPlayer = new IjkExo2MediaPlayer(this.f13691b);
        this.f25054m = ijkExo2MediaPlayer;
        exoPlayerCacheManager.doCacheLogic(this.f13691b, ijkExo2MediaPlayer, str, new HashMap(), null);
        IjkExo2MediaPlayer ijkExo2MediaPlayer2 = this.f25054m;
        if (ijkExo2MediaPlayer2 != null) {
            ijkExo2MediaPlayer2.prepareAsync();
        }
        IjkExo2MediaPlayer ijkExo2MediaPlayer3 = this.f25054m;
        if (ijkExo2MediaPlayer3 == null) {
            return;
        }
        ijkExo2MediaPlayer3.setOnInfoListener(C6404h0.f25086a);
    }

    /* renamed from: l0 */
    public static final boolean m5585l0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1474g.C1475a c1475a;
        Integer valueOf;
        String str;
        if (i == 701) {
            c1475a = C1474g.f6864a;
            valueOf = Integer.valueOf(i2);
            str = "开始缓存:";
        } else if (i != 702) {
            return false;
        } else {
            c1475a = C1474g.f6864a;
            valueOf = Integer.valueOf(i2);
            str = "缓存结束:";
        }
        c1475a.m21702c("VideoFragment", C7603l.m1974k(str, valueOf));
        return false;
    }

    /* renamed from: m0 */
    public final void m5583m0(final ListEntity<VideoBean> listEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.page.shortVideo.g0
            @Override // java.lang.Runnable
            public final void run() {
                VideoFragment.m5582n0(listEntity, this);
            }
        }).start();
    }

    /* renamed from: n0 */
    public static final void m5582n0(ListEntity listEntity, VideoFragment videoFragment) {
        C7603l.m1980e(videoFragment, "this$0");
        if (listEntity == null || listEntity.getList() == null || listEntity.getList().size() <= 0) {
            return;
        }
        for (VideoBean videoBean : listEntity.getList()) {
            String str = null;
            if (!TextUtils.isEmpty(videoBean == null ? null : videoBean.getCover_img())) {
                C1457d.C1458a c1458a = C1457d.f6844a;
                Context context = videoFragment.getContext();
                if (videoBean != null) {
                    str = videoBean.getCover_img();
                }
                c1458a.m21737n(context, str);
            }
        }
    }

    /* renamed from: o0 */
    public final void m5581o0(int i) {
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

    /* renamed from: p0 */
    private final void m5580p0(CustomGSYVideoPlayer customGSYVideoPlayer, String str) {
        C5594i.m7839b().m7939R0(str).m2583k(C1493w.m21633g(this)).mo2505d(new C6388i(customGSYVideoPlayer, this, getActivity()));
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: E */
    public void mo5609E(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f25048g;
        m5596a0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: G */
    public void mo5608G(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f25048g;
        m5588i0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: m */
    public void mo5584m() {
        super.mo5584m();
        this.f25052k = Boolean.TRUE;
        C8162c.m177c().m168l(new VideoPauseEvent(0));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f25046e = layoutInflater.inflate(R.layout.fragment_video, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f25046e, this);
        this.f25051j = register;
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
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        String video_m3u8;
        String video_name;
        String str;
        CommentDialog commentDialog;
        C7603l.m1980e(view, "view");
        VideoAdapter videoAdapter = this.f25048g;
        String str2 = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(i);
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.iv_share) {
            if (!ApplicationC5437b.f23061h.m15534l()) {
                m5593d0(item == null ? null : item.getVideo_id());
                video_m3u8 = item == null ? null : item.getVideo_m3u8();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_share";
                C1498z.m21611j(str, video_m3u8, video_name, str2);
                return;
            }
            C5477j.m8341B(this.f13691b);
        } else if (id != R.id.ll_comment) {
        } else {
            if (!ApplicationC5437b.f23061h.m15534l()) {
                if (this.f25050i != i) {
                    this.f25049h = null;
                }
                if (this.f25049h == null) {
                    this.f25049h = new CommentDialog(item == null ? null : item.getVideo_id(), item == null ? null : item.getComment_num());
                }
                CommentDialog commentDialog2 = this.f25049h;
                Boolean valueOf = commentDialog2 == null ? null : Boolean.valueOf(commentDialog2.isAdded());
                C7603l.m1982c(valueOf);
                if (!valueOf.booleanValue() && (commentDialog = this.f25049h) != null) {
                    commentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f25050i = i;
                video_m3u8 = item == null ? null : item.getVideo_m3u8();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_comment";
                C1498z.m21611j(str, video_m3u8, video_name, str2);
                return;
            }
            C5477j.m8341B(this.f13691b);
        }
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6565c.m5145t();
        this.f25052k = Boolean.FALSE;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m5594c0();
    }

    @AbstractC8178m
    public final void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        VideoAdapter videoAdapter = this.f25048g;
        String str = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(this.f25050i);
        if (C1465a0.m21719l(item == null ? null : item.getComment_num()) && item != null) {
            String comment_num = item.getComment_num();
            item.setComment_num(String.valueOf(comment_num == null ? null : Integer.valueOf(Integer.parseInt(comment_num) + 1)));
        }
        View view = getView();
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        RecyclerView.AbstractC0675d0 m24784b0 = recyclerView == null ? null : recyclerView.m24784b0(this.f25050i);
        if (m24784b0 != null) {
            View view2 = m24784b0.itemView;
            C7603l.m1981d(view2, "holder.itemView");
            TextView textView = (TextView) view2.findViewById(R.id.tv_comment);
            if (item != null) {
                str = item.getComment_num();
            }
            textView.setText(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m5591f0();
        m5592e0();
        LoadService<?> loadService = this.f25051j;
        if (loadService != null) {
            loadService.showCallback(C5450e.class);
        }
        if (TextUtils.isEmpty(C5479l.f23177a.m8253i())) {
            m5594c0();
        } else {
            m5595b0();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        m5594c0();
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: q */
    public void mo5579q() {
        super.mo5579q();
        this.f25052k = Boolean.FALSE;
        C6565c.m5145t();
        C8162c.m177c().m168l(new VideoPauseEvent(1));
    }
}
