package com.limit.cache.p342ui.fragment.like;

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
import com.basics.frame.widget.C3341f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.VideoAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.PlayRecord;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.bean.VideoShare;
import com.limit.cache.dialog.CommentDialog;
import com.limit.cache.p335c.C5356d;
import com.limit.cache.p335c.C5357e;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.ImmersionFragment;
import com.limit.cache.p342ui.widget.AbstractC6143g;
import com.limit.cache.p342ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p342ui.widget.ViewPagerLayoutManager;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p358m.C6238b;
import com.shuyu.gsyvideoplayer.p360o.C6254e;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment */
/* loaded from: classes.dex */
public final class MyLikeShortPlayVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5403w, Callback.OnReloadListener, AbstractC6203g {

    /* renamed from: d */
    public static final C5691a f23626d = new C5691a(null);

    /* renamed from: e */
    private final List<Movies> f23627e;

    /* renamed from: f */
    private final int f23628f;

    /* renamed from: g */
    private int f23629g;

    /* renamed from: h */
    private View f23630h;

    /* renamed from: i */
    private ViewPagerLayoutManager f23631i;

    /* renamed from: j */
    private VideoAdapter f23632j;

    /* renamed from: k */
    private CommentDialog f23633k;

    /* renamed from: l */
    private int f23634l;

    /* renamed from: m */
    private LoadService<?> f23635m;

    /* renamed from: n */
    private boolean f23636n;

    /* renamed from: o */
    private boolean f23637o;

    /* renamed from: p */
    private Object f23638p = Boolean.FALSE;

    /* renamed from: q */
    private final List<VideoBean> f23639q = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5691a {
        private C5691a() {
        }

        public /* synthetic */ C5691a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5692b extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f23640d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f23641e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5692b(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f23640d = videoBean;
            this.f23641e = likeButton;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            VideoBean videoBean;
            C7261l.m1863e(th, "e");
            this.f23641e.setLiked(Boolean.TRUE);
            VideoBean videoBean2 = this.f23640d;
            Integer num = null;
            if (!C1482y.m20587k(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f23640d) == null) {
                return;
            }
            if (videoBean != null) {
                num = Integer.valueOf(videoBean.getLike_total() + 1);
            }
            videoBean.setLike_num(String.valueOf(num));
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            VideoBean videoBean = this.f23640d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(0);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5693c extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5693c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            LoadService loadService;
            List<VideoBean> data;
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f23636n = false;
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f23632j;
            if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f23635m) == null) {
                return;
            }
            loadService.showCallback(C5356d.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            LoadService loadService;
            List<VideoBean> data;
            MyLikeShortPlayVideoFragment.this.m6430m0(listEntity);
            View view = MyLikeShortPlayVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = MyLikeShortPlayVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            List<Movies> list = listEntity == null ? null : listEntity.getList();
            MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.basics.frame.bean.Movies>");
            myLikeShortPlayVideoFragment.m6434i0(list);
            LoadService loadService2 = MyLikeShortPlayVideoFragment.this.f23635m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f23636n = false;
            if (!(!MyLikeShortPlayVideoFragment.this.f23639q.isEmpty())) {
                VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f23632j;
                if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f23635m) == null) {
                    return;
                }
                loadService.showCallback(C5356d.class);
                return;
            }
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f23632j;
            if (videoAdapter2 != null) {
                videoAdapter2.addData((Collection) MyLikeShortPlayVideoFragment.this.f23639q);
            }
            View view4 = MyLikeShortPlayVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.recyclerView);
            }
            RecyclerView recyclerView = (RecyclerView) view2;
            if (recyclerView == null) {
                return;
            }
            recyclerView.m23719l1(MyLikeShortPlayVideoFragment.this.f23628f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5694d extends AbstractC5471c<VideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5694d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(VideoShare videoShare) {
            C1482y.m20596b(videoShare == null ? null : videoShare.getShare_desc(), MyLikeShortPlayVideoFragment.this.f13549b);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C5695e implements AbstractC6143g {
        C5695e() {
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: a */
        public void mo5183a(boolean z, int i) {
            C1459g.C1460a c1460a = C1459g.f6860a;
            c1460a.m20681c("MyLikePlayVideoFragment", "释放位置:" + i + " 下一页:" + z);
            MyLikeShortPlayVideoFragment.this.m6428o0(!z ? 1 : 0);
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: b */
        public void mo5182b() {
            C1459g.f6860a.m20681c("MyLikePlayVideoFragment", "onInitComplete");
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f23638p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m6433j0(0);
            }
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: c */
        public void mo5181c(int i, boolean z, boolean z2) {
            VideoBean item;
            C1459g.C1460a c1460a = C1459g.f6860a;
            c1460a.m20681c("MyLikePlayVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f23632j;
            String str = null;
            if (videoAdapter != null && (item = videoAdapter.getItem(i)) != null) {
                str = item.getVideo_id();
            }
            C5379k.m7471H(str);
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f23638p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m6433j0(i);
            }
            if (!z || MyLikeShortPlayVideoFragment.this.f23636n) {
                return;
            }
            MyLikeShortPlayVideoFragment.this.f23636n = true;
            MyLikeShortPlayVideoFragment.this.m6443Z();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C5696f extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f23645d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f23646e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5696f(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f23645d = videoBean;
            this.f23646e = likeButton;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            VideoBean videoBean;
            C7261l.m1863e(th, "e");
            this.f23646e.setLiked(Boolean.FALSE);
            VideoBean videoBean2 = this.f23645d;
            Integer num = null;
            if (!C1482y.m20587k(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f23645d) == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            VideoBean videoBean3 = this.f23645d;
            if (videoBean3 != null) {
                num = Integer.valueOf(videoBean3.getLike_total() - 1);
            }
            sb.append(num);
            sb.append("");
            videoBean.setLike_num(sb.toString());
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            VideoBean videoBean = this.f23645d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(1);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$g */
    /* loaded from: classes.dex */
    public static final class C5697g extends C6238b {

        /* renamed from: b */
        final /* synthetic */ int f23648b;

        C5697g(int i) {
            MyLikeShortPlayVideoFragment.this = r1;
            this.f23648b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: F */
        public void mo4997F(String str, Object... objArr) {
            VideoBean item;
            VideoBean item2;
            List<VideoBean> data;
            C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7261l.m1863e(objArr, "objects");
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f23632j;
            String str2 = null;
            C5379k.m7471H((videoAdapter == null || (item = videoAdapter.getItem(this.f23648b)) == null) ? null : item.getVideo_id());
            int i = this.f23648b;
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f23632j;
            int i2 = 0;
            if (videoAdapter2 != null && (data = videoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
                VideoAdapter videoAdapter3 = myLikeShortPlayVideoFragment.f23632j;
                if (videoAdapter3 != null && (item2 = videoAdapter3.getItem(this.f23648b + 1)) != null) {
                    str2 = item2.getVideo_m3u8();
                }
                myLikeShortPlayVideoFragment.m6432k0(str2);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C5698h extends AbstractC5471c<PlayRecord> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f23649d;

        /* renamed from: e */
        final /* synthetic */ MyLikeShortPlayVideoFragment f23650e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5698h(CustomGSYVideoPlayer customGSYVideoPlayer, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f23649d = customGSYVideoPlayer;
            this.f23650e = myLikeShortPlayVideoFragment;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PlayRecord playRecord) {
            boolean z = true;
            if (playRecord == null || playRecord.is_login() != 1) {
                z = false;
            }
            if (z) {
                this.f23649d.release();
                this.f23649d.setVideoEnable(false);
                this.f23650e.f23637o = false;
                C5383m.m7426q(this.f23650e.f13549b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MyLikeShortPlayVideoFragment(List<? extends Movies> list, int i, int i2) {
        this.f23627e = list;
        this.f23628f = i;
        this.f23629g = i2;
    }

    /* renamed from: Y */
    private final void m6444Y(VideoBean videoBean, LikeButton likeButton) {
        C5482i.m7101b().m7184O0(videoBean == null ? null : videoBean.getVideo_id()).m2454k(C1477v.m20620g(this)).mo2376d(new C5692b(videoBean, likeButton, getActivity()));
    }

    /* renamed from: Z */
    public final C7145r m6443Z() {
        C5482i.m7101b().m7148j0(this.f23629g, 16).m2454k(C1477v.m20620g(this)).mo2376d(new C5693c(getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: a0 */
    private final void m6442a0(String str) {
        C5482i.m7101b().m7167a(str).m2454k(C1477v.m20620g(this)).mo2376d(new C5694d(getActivity()));
    }

    /* renamed from: b0 */
    private final void m6441b0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f23631i;
        if (viewPagerLayoutManager == null) {
            return;
        }
        viewPagerLayoutManager.m5189b3(new C5695e());
    }

    /* renamed from: c0 */
    private final void m6440c0() {
        View view = getView();
        View view2 = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.my_like_fragment_video_back))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.like.c
            {
                MyLikeShortPlayVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MyLikeShortPlayVideoFragment.m6439d0(MyLikeShortPlayVideoFragment.this, view3);
            }
        });
        this.f23631i = new ViewPagerLayoutManager(this.f13549b, 1);
        this.f23632j = new VideoAdapter();
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(this.f23631i);
        VideoAdapter videoAdapter = this.f23632j;
        if (videoAdapter != null) {
            View view4 = getView();
            videoAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        VideoAdapter videoAdapter2 = this.f23632j;
        if (videoAdapter2 != null) {
            videoAdapter2.setOnItemChildClickListener(this);
        }
        VideoAdapter videoAdapter3 = this.f23632j;
        if (videoAdapter3 != null) {
            videoAdapter3.m7712f(this);
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5137N(this);
        C6254e.m4957b(Exo2PlayerManager.class);
        C7786c.m177c().m164p(this);
    }

    /* renamed from: d0 */
    public static final void m6439d0(MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, View view) {
        C7261l.m1863e(myLikeShortPlayVideoFragment, "this$0");
        myLikeShortPlayVideoFragment.f13549b.finish();
    }

    /* renamed from: h0 */
    private final void m6435h0(VideoBean videoBean, LikeButton likeButton) {
        C5482i.m7101b().m7116z0(videoBean == null ? null : videoBean.getVideo_id()).m2454k(C1477v.m20620g(this)).mo2376d(new C5696f(videoBean, likeButton, getActivity()));
    }

    /* renamed from: i0 */
    public final void m6434i0(List<? extends Movies> list) {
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
                this.f23639q.add(videoBean);
            }
        }
    }

    /* renamed from: j0 */
    public final void m6433j0(int i) {
        View view = getView();
        VideoBean videoBean = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
        CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
        Boolean valueOf = customGSYVideoPlayer == null ? null : Boolean.valueOf(customGSYVideoPlayer.isInPlayingState());
        C7261l.m1865c(valueOf);
        if (!valueOf.booleanValue()) {
            if (!customGSYVideoPlayer.m5281b()) {
                customGSYVideoPlayer.release();
                this.f23637o = false;
                C5383m.m7426q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            VideoAdapter videoAdapter = this.f23632j;
            if (videoAdapter != null) {
                videoBean = videoAdapter.getItem(i);
            }
            Objects.requireNonNull(videoBean);
            m6427p0(customGSYVideoPlayer, videoBean.getVideo_id());
            customGSYVideoPlayer.setVideoAllCallBack(new C5697g(i));
        }
    }

    /* renamed from: k0 */
    public final void m6432k0(String str) {
        ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
        IjkExo2MediaPlayer ijkExo2MediaPlayer = new IjkExo2MediaPlayer(this.f13549b);
        exoPlayerCacheManager.doCacheLogic(this.f13549b, ijkExo2MediaPlayer, str, new HashMap(), null);
        ijkExo2MediaPlayer.prepareAsync();
        ijkExo2MediaPlayer.setOnInfoListener(C5700b.f23652a);
    }

    /* renamed from: l0 */
    public static final boolean m6431l0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1459g.C1460a c1460a;
        String str;
        if (i != 701) {
            if (i == 702) {
                c1460a = C1459g.f6860a;
                str = "缓存结束";
            }
            C1459g.f6860a.m20681c("MyLikePlayVideoFragment", C7261l.m1857k("缓存:", Integer.valueOf(i2)));
            return false;
        }
        c1460a = C1459g.f6860a;
        str = "开始缓存";
        c1460a.m20681c("MyLikePlayVideoFragment", str);
        C1459g.f6860a.m20681c("MyLikePlayVideoFragment", C7261l.m1857k("缓存:", Integer.valueOf(i2)));
        return false;
    }

    /* renamed from: m0 */
    public final void m6430m0(final ListEntity<Movies> listEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.fragment.like.d
            @Override // java.lang.Runnable
            public final void run() {
                MyLikeShortPlayVideoFragment.m6429n0(listEntity, this);
            }
        }).start();
    }

    /* renamed from: n0 */
    public static final void m6429n0(ListEntity listEntity, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment) {
        C7261l.m1863e(myLikeShortPlayVideoFragment, "this$0");
        if (listEntity == null || listEntity.getList() == null || listEntity.getList().size() <= 0) {
            return;
        }
        for (Movies movies : listEntity.getList()) {
            String str = null;
            if (!TextUtils.isEmpty(movies == null ? null : movies.getCover())) {
                C1445c.C1446a c1446a = C1445c.f6845a;
                Context context = myLikeShortPlayVideoFragment.getContext();
                if (movies != null) {
                    str = movies.getCover();
                }
                c1446a.m20696l(context, str);
            }
        }
    }

    /* renamed from: o0 */
    public final void m6428o0(int i) {
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            view2 = recyclerView.getChildAt(i);
        }
        if (view2 != null) {
            View findViewById = view2.findViewById(R.id.video_player);
            C7261l.m1864d(findViewById, "itemView.findViewById(R.id.video_player)");
            ((CustomGSYVideoPlayer) findViewById).release();
        }
    }

    /* renamed from: p0 */
    private final void m6427p0(CustomGSYVideoPlayer customGSYVideoPlayer, String str) {
        C5482i.m7101b().m7120x0(str).m2454k(C1477v.m20620g(this)).mo2376d(new C5698h(customGSYVideoPlayer, this, getActivity()));
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: C */
    public void mo5537C(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f23632j;
        m6444Y(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: D */
    public void mo5535D(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f23632j;
        m6435h0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23629g = 1;
        m6443Z();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23630h = layoutInflater.inflate(R.layout.my_like_fragment_video, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23630h, this);
        this.f23635m = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6223c.m5016v();
        C7786c.m177c().m162r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        CommentDialog commentDialog;
        C7261l.m1863e(view, "view");
        VideoAdapter videoAdapter = this.f23632j;
        String str = null;
        Boolean bool = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(i);
        if (!C3341f.m14558a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.iv_share) {
            if (id != R.id.ll_comment) {
                return;
            }
            if (!ApplicationC5344b.f22811h.m14597l()) {
                if (this.f23634l != i) {
                    this.f23633k = null;
                }
                if (this.f23633k == null) {
                    this.f23633k = new CommentDialog(item == null ? null : item.getVideo_id(), item == null ? null : item.getComment_num());
                }
                CommentDialog commentDialog2 = this.f23633k;
                if (commentDialog2 != null) {
                    bool = Boolean.valueOf(commentDialog2.isAdded());
                }
                C7261l.m1865c(bool);
                if (!bool.booleanValue() && (commentDialog = this.f23633k) != null) {
                    commentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f23634l = i;
                return;
            }
        } else if (!ApplicationC5344b.f22811h.m14597l()) {
            if (item != null) {
                str = item.getVideo_id();
            }
            m6442a0(str);
            return;
        }
        C5377i.m7491w(this.f13549b);
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6223c.m5018t();
        this.f23638p = Boolean.FALSE;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23629g++;
        m6443Z();
    }

    @AbstractC7802m
    public final void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        String comment_num;
        VideoAdapter videoAdapter = this.f23632j;
        RecyclerView.AbstractC0675d0 abstractC0675d0 = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(this.f23634l);
        if (C1482y.m20587k(item == null ? null : item.getComment_num()) && item != null) {
            String comment_num2 = item.getComment_num();
            item.setComment_num(String.valueOf(comment_num2 == null ? null : Integer.valueOf(Integer.parseInt(comment_num2) + 1)));
        }
        View view = getView();
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            abstractC0675d0 = recyclerView.m23750b0(this.f23634l);
        }
        if (abstractC0675d0 != null) {
            View view2 = abstractC0675d0.itemView;
            C7261l.m1864d(view2, "holder.itemView");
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
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6440c0();
        m6441b0();
        LoadService<?> loadService = this.f23635m;
        if (loadService != null) {
            loadService.showCallback(C5357e.class);
        }
        m6434i0(this.f23627e);
        m6443Z();
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.limit.cache.p336d.AbstractC5399s
    /* renamed from: q */
    public void mo5497q() {
        super.mo5497q();
        this.f23638p = Boolean.TRUE;
        C7786c.m177c().m168l(new VideoPauseEvent(0));
        C5087h.m8387s0(this).m8405j0(true).m8435O(R.color.black).m8433Q(false).m8445E();
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.limit.cache.p336d.AbstractC5399s
    /* renamed from: r */
    public void mo5495r() {
        super.mo5495r();
        this.f23638p = Boolean.FALSE;
        C6223c.m5018t();
        C7786c.m177c().m168l(new VideoPauseEvent(1));
        C5087h.m8387s0(this).m8405j0(true).m8446D(EnumC5079b.FLAG_SHOW_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f23637o = true;
        m6443Z();
    }
}
