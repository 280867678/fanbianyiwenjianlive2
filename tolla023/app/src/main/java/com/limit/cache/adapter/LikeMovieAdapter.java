package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.Movies;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5676o;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p348ui.widget.CoverVideoPlayer;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p363m.C6580b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p397d.p398a.AbstractC7252g;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class LikeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {

    /* renamed from: a */
    public static final C5374a f22900a = new C5374a(null);

    /* renamed from: b */
    private boolean f22901b;

    /* renamed from: c */
    private StandardGSYVideoPlayer f22902c;

    /* renamed from: d */
    private StandardGSYVideoPlayer f22903d;

    /* renamed from: e */
    private OrientationUtils f22904e;

    /* renamed from: f */
    private boolean f22905f;

    /* renamed from: g */
    private AbstractC5464b0 f22906g;

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5374a {
        private C5374a() {
        }

        public /* synthetic */ C5374a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5375b extends AbstractC5583c<Map<String, ? extends String>> {

        /* renamed from: d */
        final /* synthetic */ CoverVideoPlayer f22907d;

        /* renamed from: e */
        final /* synthetic */ LikeMovieAdapter f22908e;

        /* renamed from: f */
        final /* synthetic */ Movies f22909f;

        /* renamed from: g */
        final /* synthetic */ BaseViewHolder f22910g;

        /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b$a */
        /* loaded from: classes.dex */
        public static final class C5376a extends C6580b {

            /* renamed from: a */
            final /* synthetic */ CoverVideoPlayer f22911a;

            /* renamed from: b */
            final /* synthetic */ Movies f22912b;

            /* renamed from: c */
            final /* synthetic */ BaseViewHolder f22913c;

            /* renamed from: d */
            final /* synthetic */ LikeMovieAdapter f22914d;

            C5376a(CoverVideoPlayer coverVideoPlayer, Movies movies, BaseViewHolder baseViewHolder, LikeMovieAdapter likeMovieAdapter) {
                this.f22911a = coverVideoPlayer;
                this.f22912b = movies;
                this.f22913c = baseViewHolder;
                this.f22914d = likeMovieAdapter;
            }

            @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
            /* renamed from: M */
            public void mo5124M(String str, Object... objArr) {
                C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7603l.m1980e(objArr, "objects");
                super.mo5124M(str, Arrays.copyOf(objArr, objArr.length));
                this.f22911a.setTag(this.f22912b.getId());
                this.f22913c.setGone(R.id.tvType, false);
                boolean isIfCurrentIsFullscreen = this.f22911a.getCurrentPlayer().isIfCurrentIsFullscreen();
                if (!this.f22911a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6565c.m5147r().m5152m(true);
                }
                if (this.f22911a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6565c.m5147r().setLastListener(this.f22911a);
                }
                this.f22914d.f22902c = (StandardGSYVideoPlayer) objArr[1];
                this.f22914d.f22903d = this.f22911a;
                this.f22914d.f22905f = true;
                if (this.f22914d.m8675t()) {
                    this.f22914d.m8674u(this.f22911a, isIfCurrentIsFullscreen);
                    this.f22914d.m8699G();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
            /* renamed from: P */
            public void mo5123P(String str, Object... objArr) {
                C7603l.m1980e(objArr, "objects");
                super.mo5123P(str, Arrays.copyOf(objArr, objArr.length));
                C6565c.m5147r().m5152m(false);
                this.f22914d.f22901b = true;
                this.f22911a.getCurrentPlayer().getTitleTextView().setText((String) objArr[0]);
            }

            @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
            /* renamed from: l */
            public void mo5109l(String str, Object... objArr) {
                C7603l.m1980e(objArr, "objects");
                super.mo5109l(str, Arrays.copyOf(objArr, objArr.length));
                this.f22914d.f22902c = null;
                this.f22914d.f22903d = null;
                this.f22914d.f22905f = false;
                this.f22914d.f22901b = false;
                if (this.f22914d.m8675t()) {
                    this.f22914d.m8702D();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
            /* renamed from: r */
            public void mo5106r(String str, Object... objArr) {
                C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7603l.m1980e(objArr, "objects");
                super.mo5106r(str, Arrays.copyOf(objArr, objArr.length));
                C1467b0.m21713e(((BaseQuickAdapter) this.f22914d).mContext, ((BaseQuickAdapter) this.f22914d).mContext.getString(R.string.video_play_error));
            }

            @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
            /* renamed from: v */
            public void mo5104v(String str, Object... objArr) {
                C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7603l.m1980e(objArr, "objects");
                super.mo5104v(str, Arrays.copyOf(objArr, objArr.length));
                this.f22914d.f22901b = false;
                C6565c.m5147r().m5152m(true);
                if (this.f22914d.m8675t()) {
                    this.f22914d.m8698H();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5375b(CoverVideoPlayer coverVideoPlayer, LikeMovieAdapter likeMovieAdapter, Movies movies, BaseViewHolder baseViewHolder, Context context) {
            super((Activity) context, false);
            this.f22907d = coverVideoPlayer;
            this.f22908e = likeMovieAdapter;
            this.f22909f = movies;
            this.f22910g = baseViewHolder;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Map<String, String> map) {
            String m1974k = C7603l.m1974k(map == null ? null : map.get("re_today_view_times"), "");
            C8162c.m177c().m168l(new WatchCountChangesEvent());
            if (C7603l.m1984a("0", m1974k)) {
                this.f22907d.release();
                C5484n.m8218q(((BaseQuickAdapter) this.f22908e).mContext);
                return;
            }
            this.f22907d.startPlayLogic();
            CoverVideoPlayer coverVideoPlayer = this.f22907d;
            coverVideoPlayer.setVideoAllCallBack(new C5376a(coverVideoPlayer, this.f22909f, this.f22910g, this.f22908e));
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$c */
    /* loaded from: classes.dex */
    public static final class C5377c implements AbstractC5363d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f22916b;

        C5377c(BaseViewHolder baseViewHolder) {
            this.f22916b = baseViewHolder;
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: e */
        public void mo7155e(LikeButton likeButton) {
            C7603l.m1980e(likeButton, "likeButton");
            if (LikeMovieAdapter.this.f22906g != null) {
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    AbstractC5464b0 abstractC5464b0 = LikeMovieAdapter.this.f22906g;
                    C7603l.m1982c(abstractC5464b0);
                    abstractC5464b0.mo5608G(likeButton, this.f22916b.getLayoutPosition());
                    return;
                }
                Context context = ((BaseQuickAdapter) LikeMovieAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            }
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: k */
        public void mo7153k(LikeButton likeButton) {
            C7603l.m1980e(likeButton, "likeButton");
            C1467b0.m21713e(((BaseQuickAdapter) LikeMovieAdapter.this).mContext, ((BaseQuickAdapter) LikeMovieAdapter.this).mContext.getString(R.string.already_liked));
            likeButton.setLiked(Boolean.TRUE);
        }
    }

    public LikeMovieAdapter() {
        super((int) R.layout.item_discover);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final void m8698H() {
        OrientationUtils orientationUtils = this.f22904e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.backToProtVideo();
    }

    /* renamed from: I */
    private final void m8697I() {
        OrientationUtils orientationUtils;
        if (!m8675t() || (orientationUtils = this.f22904e) == null || orientationUtils == null) {
            return;
        }
        orientationUtils.resolveByClick();
    }

    /* renamed from: J */
    private final void m8696J(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        if (m8675t() && this.f22904e != null) {
            m8697I();
        }
        standardGSYVideoPlayer.startWindowFullscreen(this.mContext, false, true);
    }

    /* renamed from: i */
    private final void m8686i(String str, CoverVideoPlayer coverVideoPlayer, final Movies movies, BaseViewHolder baseViewHolder) {
        int type = movies.getType();
        View view = baseViewHolder.getView(R.id.otherView);
        view.findViewById(R.id.tv_back).setVisibility(8);
        view.findViewById(R.id.iv_back).setVisibility(8);
        View findViewById = view.findViewById(R.id.rl_pay_view);
        View findViewById2 = view.findViewById(R.id.rl_fail_view);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_blur_view);
        TextView textView = (TextView) view.findViewById(R.id.tv_tips);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_charge);
        ((TextView) view.findViewById(R.id.tv_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LikeMovieAdapter.m8685j(LikeMovieAdapter.this, view2);
            }
        });
        if (type != 2) {
            if (type != 3) {
                view.setVisibility(8);
            } else if (!ApplicationC5437b.f23061h.m15537i()) {
                view.setVisibility(0);
                findViewById.setVisibility(0);
                findViewById2.setVisibility(8);
                textView.setText(R.string.video_vip_tips);
                textView2.setText(R.string.open_now);
                C1457d.C1458a c1458a = C1457d.f6844a;
                Context context = this.mContext;
                String cover = movies.getCover();
                C7603l.m1981d(imageView, "blurView");
                c1458a.m21750a(context, cover, imageView, 1, 3);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LikeMovieAdapter.m8683l(LikeMovieAdapter.this, view2);
                    }
                });
                return;
            }
        } else if (movies.getIs_buy() != 1 && !ApplicationC5437b.f23061h.m15536j()) {
            view.setVisibility(0);
            findViewById.setVisibility(0);
            findViewById2.setVisibility(8);
            textView.setText(R.string.video_pay_tips);
            textView2.setText((char) 165 + ((Object) movies.getPrice()) + ' ' + this.mContext.getString(R.string.buy_now));
            C1457d.C1458a c1458a2 = C1457d.f6844a;
            Context context2 = this.mContext;
            String cover2 = movies.getCover();
            C7603l.m1981d(imageView, "blurView");
            c1458a2.m21750a(context2, cover2, imageView, 1, 3);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LikeMovieAdapter.m8684k(LikeMovieAdapter.this, movies, view2);
                }
            });
            return;
        }
        baseViewHolder.setGone(R.id.iv_start, false);
        coverVideoPlayer.setVisibility(0);
        if (coverVideoPlayer.getTag() == null || !C7603l.m1984a(coverVideoPlayer.getTag().toString(), movies.getId())) {
            AbstractC7252g<BaseEntity<Map<String, String>>> m7919b = C5594i.m7839b().m7919b(str);
            Context context3 = this.mContext;
            Objects.requireNonNull(context3, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
            m7919b.m2583k(C1493w.m21634f((RxAppCompatActivity) context3)).mo2505d(new C5375b(coverVideoPlayer, this, movies, baseViewHolder, this.mContext));
            return;
        }
        int currentState = coverVideoPlayer.getCurrentState();
        if (currentState == 2) {
            coverVideoPlayer.onVideoPause();
        } else if (currentState != 5) {
            coverVideoPlayer.startPlayLogic();
        } else {
            coverVideoPlayer.onVideoResume(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static final void m8685j(LikeMovieAdapter likeMovieAdapter, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C5477j.m8318Y(likeMovieAdapter.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static final void m8684k(LikeMovieAdapter likeMovieAdapter, Movies movies, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C7603l.m1980e(movies, "$movies");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8339D(likeMovieAdapter.mContext);
            return;
        }
        ToastUtils.m15411t("请到详情页中购买观看", new Object[0]);
        MoviesDetailActivity.f24428A.m6491a(likeMovieAdapter.mContext, movies.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static final void m8683l(LikeMovieAdapter likeMovieAdapter, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        if (!ApplicationC5437b.f23061h.m15537i()) {
            C5477j.m8330M(likeMovieAdapter.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final void m8681n(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C7603l.m1980e(movies, "$item");
        C7603l.m1980e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7603l.m1981d(id, "item.id");
        C7603l.m1981d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m8686i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final void m8680o(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C7603l.m1980e(movies, "$item");
        C7603l.m1980e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7603l.m1981d(id, "item.id");
        C7603l.m1981d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m8686i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final void m8679p(LikeMovieAdapter likeMovieAdapter, CoverVideoPlayer coverVideoPlayer, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C7603l.m1981d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m8696J(coverVideoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final void m8678q(LikeMovieAdapter likeMovieAdapter, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        Context context = likeMovieAdapter.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5477j.m8322U((Activity) context, MySheetFolderActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static final void m8677r(LikeMovieAdapter likeMovieAdapter, LikeButton likeButton, Movies movies, BaseViewHolder baseViewHolder, View view) {
        C7603l.m1980e(likeMovieAdapter, "this$0");
        C7603l.m1980e(movies, "$item");
        C7603l.m1980e(baseViewHolder, "$helper");
        if (likeMovieAdapter.f22906g != null) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                Context context = likeMovieAdapter.mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            } else if (movies.getIs_like() == 1) {
                Context context2 = likeMovieAdapter.mContext;
                C1467b0.m21713e(context2, context2.getString(R.string.already_liked));
            } else {
                AbstractC5464b0 abstractC5464b0 = likeMovieAdapter.f22906g;
                C7603l.m1982c(abstractC5464b0);
                abstractC5464b0.mo5608G(likeButton, baseViewHolder.getLayoutPosition());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final void m8674u(StandardGSYVideoPlayer standardGSYVideoPlayer, boolean z) {
        OrientationUtils orientationUtils = new OrientationUtils((Activity) this.mContext, standardGSYVideoPlayer);
        this.f22904e = orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(false);
        }
        OrientationUtils orientationUtils2 = this.f22904e;
        if (orientationUtils2 == null) {
            return;
        }
        orientationUtils2.setIsLand(z ? 1 : 0);
    }

    /* renamed from: D */
    public final void m8702D() {
        OrientationUtils orientationUtils = this.f22904e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.setEnable(false);
            }
            OrientationUtils orientationUtils2 = this.f22904e;
            if (orientationUtils2 != null) {
                orientationUtils2.releaseListener();
            }
            this.f22904e = null;
        }
        this.f22905f = false;
    }

    /* renamed from: E */
    public final void m8701E(Activity activity, Configuration configuration) {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        OrientationUtils orientationUtils;
        if (!this.f22905f || (standardGSYVideoPlayer = this.f22903d) == null || (orientationUtils = this.f22904e) == null || standardGSYVideoPlayer == null) {
            return;
        }
        standardGSYVideoPlayer.onConfigurationChanged(activity, configuration, orientationUtils, false, true);
    }

    /* renamed from: F */
    public final void m8700F() {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        GSYBaseVideoPlayer currentPlayer;
        if (this.f22905f && (standardGSYVideoPlayer = this.f22902c) != null && standardGSYVideoPlayer != null && (currentPlayer = standardGSYVideoPlayer.getCurrentPlayer()) != null) {
            currentPlayer.release();
        }
        OrientationUtils orientationUtils = this.f22904e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.releaseListener();
            }
            this.f22904e = null;
        }
    }

    /* renamed from: G */
    public final void m8699G() {
        OrientationUtils orientationUtils = this.f22904e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.setEnable(true);
    }

    /* renamed from: K */
    public final void m8695K(AbstractC5464b0 abstractC5464b0) {
        this.f22906g = abstractC5464b0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(final BaseViewHolder baseViewHolder, final Movies movies) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(movies, "item");
        final CoverVideoPlayer coverVideoPlayer = (CoverVideoPlayer) baseViewHolder.getView(R.id.videoPlayer);
        coverVideoPlayer.getTvNum().setText(movies.getDuration());
        coverVideoPlayer.getTvNum().setVisibility(0);
        coverVideoPlayer.getBackButton().setVisibility(8);
        coverVideoPlayer.setPlayTag("LikeMovieAdapter");
        coverVideoPlayer.setSeekRatio(20.0f);
        coverVideoPlayer.setPlayPosition(baseViewHolder.getLayoutPosition());
        if (!coverVideoPlayer.getCurrentPlayer().isInPlayingState()) {
            coverVideoPlayer.setUpLazy(movies.getUrl(), true, null, C5677p.m7639g(), "");
        }
        coverVideoPlayer.setAutoFullWithSize(true);
        coverVideoPlayer.setReleaseWhenLossAudio(false);
        coverVideoPlayer.setShowFullAnimation(false);
        final LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_zan);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_favor);
        C5676o c5676o = C5676o.f23539a;
        String id = movies.getId();
        C7603l.m1981d(id, "item.id");
        c5676o.m7646b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
        coverVideoPlayer.getCoverImage().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m8681n(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        coverVideoPlayer.getStartButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m8680o(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        baseViewHolder.setText(R.id.tv_title, movies.getTitle());
        baseViewHolder.setText(R.id.tv_like_num, C1465a0.m21727d(movies.getUp_num()));
        coverVideoPlayer.setRotateViewAuto(!m8675t());
        coverVideoPlayer.setLockLand(!m8675t());
        coverVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m8679p(LikeMovieAdapter.this, coverVideoPlayer, view);
            }
        });
        baseViewHolder.setGone(R.id.rl_pay_view, false);
        if (movies.getIs_folder() == 1) {
            imageView.setSelected(true);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LikeMovieAdapter.m8678q(LikeMovieAdapter.this, view);
                }
            });
        } else {
            imageView.setSelected(false);
        }
        likeButton.setLiked(Boolean.valueOf(movies.getIs_like() == 1));
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        String price = movies.getPrice();
        C7603l.m1981d(price, "item.price");
        C5484n.m8222m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        baseViewHolder.getView(R.id.ll_like).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m8677r(LikeMovieAdapter.this, likeButton, movies, baseViewHolder, view);
            }
        });
        likeButton.setOnLikeListener(new C5377c(baseViewHolder));
        C1457d.f6844a.m21747d(coverVideoPlayer.getCoverImage(), movies.getCover(), new C3852i());
        baseViewHolder.addOnClickListener(R.id.iv_favor);
        baseViewHolder.addOnClickListener(R.id.iv_cache);
        baseViewHolder.addOnClickListener(R.id.tv_down);
        baseViewHolder.addOnClickListener(R.id.iv_shares);
        baseViewHolder.addOnClickListener(R.id.ll_collect);
        baseViewHolder.addOnClickListener(R.id.ll_share);
        baseViewHolder.addOnClickListener(R.id.cl_content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: s */
    public void convertPayloads(BaseViewHolder baseViewHolder, Movies movies, List<? extends Object> list) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(movies, "item");
        C7603l.m1980e(list, "payloads");
        super.convertPayloads(baseViewHolder, movies, list);
        if (!C7603l.m1984a(list.get(0).toString(), "down")) {
            if (!C7603l.m1984a(list.get(0).toString(), "like")) {
                return;
            }
            baseViewHolder.setText(R.id.tv_like_num, C1465a0.m21727d(movies.getUp_num()));
            return;
        }
        C5676o c5676o = C5676o.f23539a;
        String id = movies.getId();
        C7603l.m1981d(id, "item.id");
        c5676o.m7646b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
    }

    /* renamed from: t */
    public final boolean m8675t() {
        return true;
    }
}
