package com.limit.cache.p343ui.fragment.like;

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
import com.basics.frame.widget.C3323f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.VideoAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.PlayRecord;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.bean.VideoShare;
import com.limit.cache.dialog.CommentDialog;
import com.limit.cache.p336c.C5331d;
import com.limit.cache.p336c.C5332e;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.ImmersionFragment;
import com.limit.cache.p343ui.widget.AbstractC6116g;
import com.limit.cache.p343ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p343ui.widget.ViewPagerLayoutManager;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p359m.C6211b;
import com.shuyu.gsyvideoplayer.p361o.C6227e;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import p485tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import p485tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment */
/* loaded from: classes.dex */
public final class MyLikeShortPlayVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5378w, Callback.OnReloadListener, AbstractC6176g {

    /* renamed from: d */
    public static final C5665a f21474d = new C5665a(null);

    /* renamed from: e */
    private final List<Movies> f21475e;

    /* renamed from: f */
    private final int f21476f;

    /* renamed from: g */
    private int f21477g;

    /* renamed from: h */
    private View f21478h;

    /* renamed from: i */
    private ViewPagerLayoutManager f21479i;

    /* renamed from: j */
    private VideoAdapter f21480j;

    /* renamed from: k */
    private CommentDialog f21481k;

    /* renamed from: l */
    private int f21482l;

    /* renamed from: m */
    private LoadService<?> f21483m;

    /* renamed from: n */
    private boolean f21484n;

    /* renamed from: o */
    private boolean f21485o;

    /* renamed from: p */
    private Object f21486p = Boolean.FALSE;

    /* renamed from: q */
    private final List<VideoBean> f21487q = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5665a {
        private C5665a() {
        }

        public /* synthetic */ C5665a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5666b extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f21488d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f21489e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5666b(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f21488d = videoBean;
            this.f21489e = likeButton;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            VideoBean videoBean;
            C7234l.m30617e(th, "e");
            this.f21489e.setLiked(Boolean.TRUE);
            VideoBean videoBean2 = this.f21488d;
            Integer num = null;
            if (!C1464y.m7458k(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f21488d) == null) {
                return;
            }
            if (videoBean != null) {
                num = Integer.valueOf(videoBean.getLike_total() + 1);
            }
            videoBean.setLike_num(String.valueOf(num));
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            VideoBean videoBean = this.f21488d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(0);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5667c extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5667c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            LoadService loadService;
            List<VideoBean> data;
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f21484n = false;
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f21480j;
            if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f21483m) == null) {
                return;
            }
            loadService.showCallback(C5331d.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            LoadService loadService;
            List<VideoBean> data;
            MyLikeShortPlayVideoFragment.this.m25209m0(listEntity);
            View view = MyLikeShortPlayVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = MyLikeShortPlayVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            List<Movies> list = listEntity == null ? null : listEntity.getList();
            MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.basics.frame.bean.Movies>");
            myLikeShortPlayVideoFragment.m25205i0(list);
            LoadService loadService2 = MyLikeShortPlayVideoFragment.this.f21483m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = false;
            MyLikeShortPlayVideoFragment.this.f21484n = false;
            if (!(!MyLikeShortPlayVideoFragment.this.f21487q.isEmpty())) {
                VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f21480j;
                if (videoAdapter != null && (data = videoAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = MyLikeShortPlayVideoFragment.this.f21483m) == null) {
                    return;
                }
                loadService.showCallback(C5331d.class);
                return;
            }
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f21480j;
            if (videoAdapter2 != null) {
                videoAdapter2.addData((Collection) MyLikeShortPlayVideoFragment.this.f21487q);
            }
            View view4 = MyLikeShortPlayVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.recyclerView);
            }
            RecyclerView recyclerView = (RecyclerView) view2;
            if (recyclerView == null) {
                return;
            }
            recyclerView.mo3848l1(MyLikeShortPlayVideoFragment.this.f21476f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5668d extends AbstractC5445c<VideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5668d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(VideoShare videoShare) {
            C1464y.m7449b(videoShare == null ? null : videoShare.getShare_desc(), MyLikeShortPlayVideoFragment.this.f13543b);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C5669e implements AbstractC6116g {
        C5669e() {
            MyLikeShortPlayVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: a */
        public void mo21372a(boolean z, int i) {
            C1441g.C1442a c1442a = C1441g.f6854a;
            c1442a.mo6767c("MyLikePlayVideoFragment", "释放位置:" + i + " 下一页:" + z);
            MyLikeShortPlayVideoFragment.this.m25211o0(!z ? 1 : 0);
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: b */
        public void mo21373b() {
            C1441g.f6854a.mo6767c("MyLikePlayVideoFragment", "onInitComplete");
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f21486p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m25206j0(0);
            }
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: c */
        public void mo21374c(int i, boolean z, boolean z2) {
            VideoBean item;
            C1441g.C1442a c1442a = C1441g.f6854a;
            c1442a.mo6767c("MyLikePlayVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f21480j;
            String str = null;
            if (videoAdapter != null && (item = videoAdapter.getItem(i)) != null) {
                str = item.getVideo_id();
            }
            C5354k.m23861H(str);
            if (((Boolean) MyLikeShortPlayVideoFragment.this.f21486p).booleanValue()) {
                MyLikeShortPlayVideoFragment.this.m25206j0(i);
            }
            if (!z || MyLikeShortPlayVideoFragment.this.f21484n) {
                return;
            }
            MyLikeShortPlayVideoFragment.this.f21484n = true;
            MyLikeShortPlayVideoFragment.this.m25196Z();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C5670f extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ VideoBean f21493d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f21494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5670f(VideoBean videoBean, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f21493d = videoBean;
            this.f21494e = likeButton;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            VideoBean videoBean;
            C7234l.m30617e(th, "e");
            this.f21494e.setLiked(Boolean.FALSE);
            VideoBean videoBean2 = this.f21493d;
            Integer num = null;
            if (!C1464y.m7458k(videoBean2 == null ? null : videoBean2.getLike_num()) || (videoBean = this.f21493d) == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            VideoBean videoBean3 = this.f21493d;
            if (videoBean3 != null) {
                num = Integer.valueOf(videoBean3.getLike_total() - 1);
            }
            sb.append(num);
            sb.append("");
            videoBean.setLike_num(sb.toString());
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            VideoBean videoBean = this.f21493d;
            if (videoBean == null) {
                return;
            }
            videoBean.setSelf_like(1);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$g */
    /* loaded from: classes.dex */
    public static final class C5671g extends C6211b {

        /* renamed from: b */
        final /* synthetic */ int f21496b;

        C5671g(int i) {
            MyLikeShortPlayVideoFragment.this = r1;
            this.f21496b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: F */
        public void mo19266F(String str, Object... objArr) {
            VideoBean item;
            VideoBean item2;
            List<VideoBean> data;
            C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7234l.m30617e(objArr, "objects");
            VideoAdapter videoAdapter = MyLikeShortPlayVideoFragment.this.f21480j;
            String str2 = null;
            C5354k.m23861H((videoAdapter == null || (item = videoAdapter.getItem(this.f21496b)) == null) ? null : item.getVideo_id());
            int i = this.f21496b;
            VideoAdapter videoAdapter2 = MyLikeShortPlayVideoFragment.this.f21480j;
            int i2 = 0;
            if (videoAdapter2 != null && (data = videoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = MyLikeShortPlayVideoFragment.this;
                VideoAdapter videoAdapter3 = myLikeShortPlayVideoFragment.f21480j;
                if (videoAdapter3 != null && (item2 = videoAdapter3.getItem(this.f21496b + 1)) != null) {
                    str2 = item2.getVideo_m3u8();
                }
                myLikeShortPlayVideoFragment.m25207k0(str2);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortPlayVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C5672h extends AbstractC5445c<PlayRecord> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f21497d;

        /* renamed from: e */
        final /* synthetic */ MyLikeShortPlayVideoFragment f21498e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5672h(CustomGSYVideoPlayer customGSYVideoPlayer, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f21497d = customGSYVideoPlayer;
            this.f21498e = myLikeShortPlayVideoFragment;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PlayRecord playRecord) {
            boolean z = true;
            if (playRecord == null || playRecord.is_login() != 1) {
                z = false;
            }
            if (z) {
                this.f21497d.release();
                this.f21497d.setVideoEnable(false);
                this.f21498e.f21485o = false;
                C5358m.m23908q(this.f21498e.f13543b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MyLikeShortPlayVideoFragment(List<? extends Movies> list, int i, int i2) {
        this.f21475e = list;
        this.f21476f = i;
        this.f21477g = i2;
    }

    /* renamed from: Y */
    private final void m25195Y(VideoBean videoBean, LikeButton likeButton) {
        C5456i.m24297b().mo21007O0(videoBean == null ? null : videoBean.getVideo_id()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5666b(videoBean, likeButton, getActivity()));
    }

    /* renamed from: Z */
    public final C7118r m25196Z() {
        C5456i.m24297b().mo21043j0(this.f21477g, 16).mo24599k(C1459v.m7425g(this)).mo24598d(new C5667c(getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: a0 */
    private final void m25197a0(String str) {
        C5456i.m24297b().mo21024a(str).mo24599k(C1459v.m7425g(this)).mo24598d(new C5668d(getActivity()));
    }

    /* renamed from: b0 */
    private final void m25198b0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f21479i;
        if (viewPagerLayoutManager == null) {
            return;
        }
        viewPagerLayoutManager.mo21957b3(new C5669e());
    }

    /* renamed from: c0 */
    private final void m25199c0() {
        View view = getView();
        View view2 = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.my_like_fragment_video_back))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.like.c
            {
                MyLikeShortPlayVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MyLikeShortPlayVideoFragment.m25200d0(MyLikeShortPlayVideoFragment.this, view3);
            }
        });
        this.f21479i = new ViewPagerLayoutManager(this.f13543b, 1);
        this.f21480j = new VideoAdapter();
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(this.f21479i);
        VideoAdapter videoAdapter = this.f21480j;
        if (videoAdapter != null) {
            View view4 = getView();
            videoAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        VideoAdapter videoAdapter2 = this.f21480j;
        if (videoAdapter2 != null) {
            videoAdapter2.setOnItemChildClickListener(this);
        }
        VideoAdapter videoAdapter3 = this.f21480j;
        if (videoAdapter3 != null) {
            videoAdapter3.mo19323f(this);
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).mo22355N(this);
        C6227e.m27079b(Exo2PlayerManager.class);
        C7759c.m32683c().mo26426p(this);
    }

    /* renamed from: d0 */
    public static final void m25200d0(MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment, View view) {
        C7234l.m30617e(myLikeShortPlayVideoFragment, "this$0");
        myLikeShortPlayVideoFragment.f13543b.finish();
    }

    /* renamed from: h0 */
    private final void m25204h0(VideoBean videoBean, LikeButton likeButton) {
        C5456i.m24297b().mo21075z0(videoBean == null ? null : videoBean.getVideo_id()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5670f(videoBean, likeButton, getActivity()));
    }

    /* renamed from: i0 */
    public final void m25205i0(List<? extends Movies> list) {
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
                this.f21487q.add(videoBean);
            }
        }
    }

    /* renamed from: j0 */
    public final void m25206j0(int i) {
        View view = getView();
        VideoBean videoBean = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
        CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
        Boolean valueOf = customGSYVideoPlayer == null ? null : Boolean.valueOf(customGSYVideoPlayer.isInPlayingState());
        C7234l.m30615c(valueOf);
        if (!valueOf.booleanValue()) {
            if (!customGSYVideoPlayer.mo21824b()) {
                customGSYVideoPlayer.release();
                this.f21485o = false;
                C5358m.m23908q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            VideoAdapter videoAdapter = this.f21480j;
            if (videoAdapter != null) {
                videoBean = videoAdapter.getItem(i);
            }
            Objects.requireNonNull(videoBean);
            m25212p0(customGSYVideoPlayer, videoBean.getVideo_id());
            customGSYVideoPlayer.setVideoAllCallBack(new C5671g(i));
        }
    }

    /* renamed from: k0 */
    public final void m25207k0(String str) {
        ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
        IjkExo2MediaPlayer ijkExo2MediaPlayer = new IjkExo2MediaPlayer(this.f13543b);
        exoPlayerCacheManager.doCacheLogic(this.f13543b, ijkExo2MediaPlayer, str, new HashMap(), null);
        ijkExo2MediaPlayer.prepareAsync();
        ijkExo2MediaPlayer.setOnInfoListener(C5674b.f21500a);
    }

    /* renamed from: l0 */
    public static final boolean m25208l0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1441g.C1442a c1442a;
        String str;
        if (i != 701) {
            if (i == 702) {
                c1442a = C1441g.f6854a;
                str = "缓存结束";
            }
            C1441g.f6854a.mo6767c("MyLikePlayVideoFragment", C7234l.m30623k("缓存:", Integer.valueOf(i2)));
            return false;
        }
        c1442a = C1441g.f6854a;
        str = "开始缓存";
        c1442a.mo6767c("MyLikePlayVideoFragment", str);
        C1441g.f6854a.mo6767c("MyLikePlayVideoFragment", C7234l.m30623k("缓存:", Integer.valueOf(i2)));
        return false;
    }

    /* renamed from: m0 */
    public final void m25209m0(final ListEntity<Movies> listEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.fragment.like.d
            @Override // java.lang.Runnable
            public final void run() {
                MyLikeShortPlayVideoFragment.m25210n0(listEntity, this);
            }
        }).start();
    }

    /* renamed from: n0 */
    public static final void m25210n0(ListEntity listEntity, MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment) {
        C7234l.m30617e(myLikeShortPlayVideoFragment, "this$0");
        if (listEntity == null || listEntity.getList() == null || listEntity.getList().size() <= 0) {
            return;
        }
        for (Movies movies : listEntity.getList()) {
            String str = null;
            if (!TextUtils.isEmpty(movies == null ? null : movies.getCover())) {
                C1427c.C1428a c1428a = C1427c.f6839a;
                Context context = myLikeShortPlayVideoFragment.getContext();
                if (movies != null) {
                    str = movies.getCover();
                }
                c1428a.mo6746l(context, str);
            }
        }
    }

    /* renamed from: o0 */
    public final void m25211o0(int i) {
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            view2 = recyclerView.getChildAt(i);
        }
        if (view2 != null) {
            View findViewById = view2.findViewById(R.id.video_player);
            C7234l.m30616d(findViewById, "itemView.findViewById(R.id.video_player)");
            ((CustomGSYVideoPlayer) findViewById).release();
        }
    }

    /* renamed from: p0 */
    private final void m25212p0(CustomGSYVideoPlayer customGSYVideoPlayer, String str) {
        C5456i.m24297b().mo21071x0(str).mo24599k(C1459v.m7425g(this)).mo24598d(new C5672h(customGSYVideoPlayer, this, getActivity()));
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: C */
    public void mo20871C(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f21480j;
        m25195Y(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: D */
    public void mo20872D(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        VideoAdapter videoAdapter = this.f21480j;
        m25204h0(videoAdapter == null ? null : videoAdapter.getItem(i), likeButton);
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21477g = 1;
        m25196Z();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21478h = layoutInflater.inflate(R.layout.my_like_fragment_video, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f21478h, this);
        this.f21483m = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6196c.m26999v();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        CommentDialog commentDialog;
        C7234l.m30617e(view, "view");
        VideoAdapter videoAdapter = this.f21480j;
        String str = null;
        Boolean bool = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(i);
        if (!C3323f.m15249a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.iv_share) {
            if (id != R.id.ll_comment) {
                return;
            }
            if (!ApplicationC5319b.f20658h.mo12209l()) {
                if (this.f21482l != i) {
                    this.f21481k = null;
                }
                if (this.f21481k == null) {
                    this.f21481k = new CommentDialog(item == null ? null : item.getVideo_id(), item == null ? null : item.getComment_num());
                }
                CommentDialog commentDialog2 = this.f21481k;
                if (commentDialog2 != null) {
                    bool = Boolean.valueOf(commentDialog2.isAdded());
                }
                C7234l.m30615c(bool);
                if (!bool.booleanValue() && (commentDialog = this.f21481k) != null) {
                    commentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f21482l = i;
                return;
            }
        } else if (!ApplicationC5319b.f20658h.mo12209l()) {
            if (item != null) {
                str = item.getVideo_id();
            }
            m25197a0(str);
            return;
        }
        C5352i.m23845w(this.f13543b);
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6196c.m26997t();
        this.f21486p = Boolean.FALSE;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21477g++;
        m25196Z();
    }

    @AbstractC7775m
    public final void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        String comment_num;
        VideoAdapter videoAdapter = this.f21480j;
        RecyclerView.AbstractC0658d0 abstractC0658d0 = null;
        VideoBean item = videoAdapter == null ? null : videoAdapter.getItem(this.f21482l);
        if (C1464y.m7458k(item == null ? null : item.getComment_num()) && item != null) {
            String comment_num2 = item.getComment_num();
            item.setComment_num(String.valueOf(comment_num2 == null ? null : Integer.valueOf(Integer.parseInt(comment_num2) + 1)));
        }
        View view = getView();
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            abstractC0658d0 = recyclerView.mo3789b0(this.f21482l);
        }
        if (abstractC0658d0 != null) {
            View view2 = abstractC0658d0.itemView;
            C7234l.m30616d(view2, "holder.itemView");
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
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        m25199c0();
        m25198b0();
        LoadService<?> loadService = this.f21483m;
        if (loadService != null) {
            loadService.showCallback(C5332e.class);
        }
        m25205i0(this.f21475e);
        m25196Z();
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.limit.cache.p337d.AbstractC5374s
    /* renamed from: q */
    public void mo20855q() {
        super.mo20855q();
        this.f21486p = Boolean.TRUE;
        C7759c.m32683c().mo26425l(new VideoPauseEvent(0));
        C5062h.m22688s0(this).mo18449j0(true).mo18437O(R.color.black).mo18439Q(false).mo18432E();
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.limit.cache.p337d.AbstractC5374s
    /* renamed from: r */
    public void mo20856r() {
        super.mo20856r();
        this.f21486p = Boolean.FALSE;
        C6196c.m26997t();
        C7759c.m32683c().mo26425l(new VideoPauseEvent(1));
        C5062h.m22688s0(this).mo18449j0(true).mo18431D(EnumC5054b.FLAG_SHOW_BAR).mo18437O(R.color.white).mo18439Q(true).mo18432E();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f21485o = true;
        m25196Z();
    }
}
