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
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5290d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5533j;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p342ui.widget.CoverVideoPlayer;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p358m.C6238b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p392d.p393a.AbstractC6910g;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class LikeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {

    /* renamed from: a */
    public static final C5299a f22698a = new C5299a(null);

    /* renamed from: b */
    private boolean f22699b;

    /* renamed from: c */
    private StandardGSYVideoPlayer f22700c;

    /* renamed from: d */
    private StandardGSYVideoPlayer f22701d;

    /* renamed from: e */
    private OrientationUtils f22702e;

    /* renamed from: f */
    private boolean f22703f;

    /* renamed from: g */
    private AbstractC5403w f22704g;

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5299a {
        private C5299a() {
        }

        public /* synthetic */ C5299a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5300b extends AbstractC5471c<Map<String, ? extends String>> {

        /* renamed from: d */
        final /* synthetic */ CoverVideoPlayer f22705d;

        /* renamed from: e */
        final /* synthetic */ LikeMovieAdapter f22706e;

        /* renamed from: f */
        final /* synthetic */ Movies f22707f;

        /* renamed from: g */
        final /* synthetic */ BaseViewHolder f22708g;

        /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b$a */
        /* loaded from: classes.dex */
        public static final class C5301a extends C6238b {

            /* renamed from: a */
            final /* synthetic */ CoverVideoPlayer f22709a;

            /* renamed from: b */
            final /* synthetic */ Movies f22710b;

            /* renamed from: c */
            final /* synthetic */ BaseViewHolder f22711c;

            /* renamed from: d */
            final /* synthetic */ LikeMovieAdapter f22712d;

            C5301a(CoverVideoPlayer coverVideoPlayer, Movies movies, BaseViewHolder baseViewHolder, LikeMovieAdapter likeMovieAdapter) {
                this.f22709a = coverVideoPlayer;
                this.f22710b = movies;
                this.f22711c = baseViewHolder;
                this.f22712d = likeMovieAdapter;
            }

            @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
            /* renamed from: F */
            public void mo4997F(String str, Object... objArr) {
                C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7261l.m1863e(objArr, "objects");
                super.mo4997F(str, Arrays.copyOf(objArr, objArr.length));
                this.f22709a.setTag(this.f22710b.getId());
                this.f22711c.setGone(R.id.tvType, false);
                boolean isIfCurrentIsFullscreen = this.f22709a.getCurrentPlayer().isIfCurrentIsFullscreen();
                if (!this.f22709a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6223c.m5020r().m5025m(true);
                }
                if (this.f22709a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6223c.m5020r().setLastListener(this.f22709a);
                }
                this.f22712d.f22700c = (StandardGSYVideoPlayer) objArr[1];
                this.f22712d.f22701d = this.f22709a;
                this.f22712d.f22703f = true;
                if (this.f22712d.m7785t()) {
                    this.f22712d.m7784u(this.f22709a, isIfCurrentIsFullscreen);
                    this.f22712d.m7809G();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
            /* renamed from: G */
            public void mo4996G(String str, Object... objArr) {
                C7261l.m1863e(objArr, "objects");
                super.mo4996G(str, Arrays.copyOf(objArr, objArr.length));
                C6223c.m5020r().m5025m(false);
                this.f22712d.f22699b = true;
                this.f22709a.getCurrentPlayer().getTitleTextView().setText((String) objArr[0]);
            }

            @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
            /* renamed from: k */
            public void mo4982k(String str, Object... objArr) {
                C7261l.m1863e(objArr, "objects");
                super.mo4982k(str, Arrays.copyOf(objArr, objArr.length));
                this.f22712d.f22700c = null;
                this.f22712d.f22701d = null;
                this.f22712d.f22703f = false;
                this.f22712d.f22699b = false;
                if (this.f22712d.m7785t()) {
                    this.f22712d.m7812D();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
            /* renamed from: o */
            public void mo4979o(String str, Object... objArr) {
                C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7261l.m1863e(objArr, "objects");
                super.mo4979o(str, Arrays.copyOf(objArr, objArr.length));
                C1483z.m20581e(((BaseQuickAdapter) this.f22712d).mContext, ((BaseQuickAdapter) this.f22712d).mContext.getString(R.string.video_play_error));
            }

            @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
            /* renamed from: r */
            public void mo4977r(String str, Object... objArr) {
                C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7261l.m1863e(objArr, "objects");
                super.mo4977r(str, Arrays.copyOf(objArr, objArr.length));
                this.f22712d.f22699b = false;
                C6223c.m5020r().m5025m(true);
                if (this.f22712d.m7785t()) {
                    this.f22712d.m7808H();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5300b(CoverVideoPlayer coverVideoPlayer, LikeMovieAdapter likeMovieAdapter, Movies movies, BaseViewHolder baseViewHolder, Context context) {
            super((Activity) context, false);
            this.f22705d = coverVideoPlayer;
            this.f22706e = likeMovieAdapter;
            this.f22707f = movies;
            this.f22708g = baseViewHolder;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Map<String, String> map) {
            String m1857k = C7261l.m1857k(map == null ? null : map.get("re_today_view_times"), "");
            C7786c.m177c().m168l(new WatchCountChangesEvent());
            if (C7261l.m1867a("0", m1857k)) {
                this.f22705d.release();
                C5383m.m7426q(((BaseQuickAdapter) this.f22706e).mContext);
                return;
            }
            this.f22705d.startPlayLogic();
            CoverVideoPlayer coverVideoPlayer = this.f22705d;
            coverVideoPlayer.setVideoAllCallBack(new C5301a(coverVideoPlayer, this.f22707f, this.f22708g, this.f22706e));
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$c */
    /* loaded from: classes.dex */
    public static final class C5302c implements AbstractC5290d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f22714b;

        C5302c(BaseViewHolder baseViewHolder) {
            this.f22714b = baseViewHolder;
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: e */
        public void mo6600e(LikeButton likeButton) {
            C7261l.m1863e(likeButton, "likeButton");
            if (LikeMovieAdapter.this.f22704g != null) {
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    AbstractC5403w abstractC5403w = LikeMovieAdapter.this.f22704g;
                    C7261l.m1865c(abstractC5403w);
                    abstractC5403w.mo5535D(likeButton, this.f22714b.getLayoutPosition());
                    return;
                }
                Context context = ((BaseQuickAdapter) LikeMovieAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            }
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: o */
        public void mo6599o(LikeButton likeButton) {
            C7261l.m1863e(likeButton, "likeButton");
            C1483z.m20581e(((BaseQuickAdapter) LikeMovieAdapter.this).mContext, ((BaseQuickAdapter) LikeMovieAdapter.this).mContext.getString(R.string.already_liked));
            likeButton.setLiked(Boolean.TRUE);
        }
    }

    public LikeMovieAdapter() {
        super((int) R.layout.item_discover);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final void m7808H() {
        OrientationUtils orientationUtils = this.f22702e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.backToProtVideo();
    }

    /* renamed from: I */
    private final void m7807I() {
        OrientationUtils orientationUtils;
        if (!m7785t() || (orientationUtils = this.f22702e) == null || orientationUtils == null) {
            return;
        }
        orientationUtils.resolveByClick();
    }

    /* renamed from: J */
    private final void m7806J(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        if (m7785t() && this.f22702e != null) {
            m7807I();
        }
        standardGSYVideoPlayer.startWindowFullscreen(this.mContext, false, true);
    }

    /* renamed from: i */
    private final void m7796i(String str, CoverVideoPlayer coverVideoPlayer, final Movies movies, BaseViewHolder baseViewHolder) {
        int type = movies.getType();
        View view = baseViewHolder.getView(R.id.otherView);
        view.findViewById(R.id.tv_back).setVisibility(8);
        view.findViewById(R.id.iv_back).setVisibility(8);
        View findViewById = view.findViewById(R.id.rl_pay_view);
        View findViewById2 = view.findViewById(R.id.rl_fail_view);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_blur_view);
        TextView textView = (TextView) view.findViewById(R.id.tv_tips);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_charge);
        ((TextView) view.findViewById(R.id.tv_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LikeMovieAdapter.m7795j(LikeMovieAdapter.this, view2);
            }
        });
        if (type != 2) {
            if (type != 3) {
                view.setVisibility(8);
            } else if (!ApplicationC5344b.f22811h.m14600i()) {
                view.setVisibility(0);
                findViewById.setVisibility(0);
                findViewById2.setVisibility(8);
                textView.setText(R.string.video_vip_tips);
                textView2.setText(R.string.open_now);
                C1445c.C1446a c1446a = C1445c.f6845a;
                Context context = this.mContext;
                String cover = movies.getCover();
                C7261l.m1864d(imageView, "blurView");
                c1446a.m20707a(context, cover, imageView, 1, 3);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LikeMovieAdapter.m7793l(LikeMovieAdapter.this, view2);
                    }
                });
                return;
            }
        } else if (movies.getIs_buy() != 1 && !ApplicationC5344b.f22811h.m14599j()) {
            view.setVisibility(0);
            findViewById.setVisibility(0);
            findViewById2.setVisibility(8);
            textView.setText(R.string.video_pay_tips);
            textView2.setText((char) 165 + ((Object) movies.getPrice()) + ' ' + this.mContext.getString(R.string.buy_now));
            C1445c.C1446a c1446a2 = C1445c.f6845a;
            Context context2 = this.mContext;
            String cover2 = movies.getCover();
            C7261l.m1864d(imageView, "blurView");
            c1446a2.m20707a(context2, cover2, imageView, 1, 3);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LikeMovieAdapter.m7794k(LikeMovieAdapter.this, movies, view2);
                }
            });
            return;
        }
        baseViewHolder.setGone(R.id.iv_start, false);
        coverVideoPlayer.setVisibility(0);
        if (coverVideoPlayer.getTag() == null || !C7261l.m1867a(coverVideoPlayer.getTag().toString(), movies.getId())) {
            AbstractC6910g<BaseEntity<Map<String, String>>> m7165b = C5482i.m7101b().m7165b(str);
            Context context3 = this.mContext;
            Objects.requireNonNull(context3, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
            m7165b.m2454k(C1477v.m20621f((RxAppCompatActivity) context3)).mo2376d(new C5300b(coverVideoPlayer, this, movies, baseViewHolder, this.mContext));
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
    public static final void m7795j(LikeMovieAdapter likeMovieAdapter, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C5377i.m7520R(likeMovieAdapter.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static final void m7794k(LikeMovieAdapter likeMovieAdapter, Movies movies, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C7261l.m1863e(movies, "$movies");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7489y(likeMovieAdapter.mContext);
            return;
        }
        ToastUtils.m14501s("请到详情页中购买观看", new Object[0]);
        MoviesDetailActivity.f23811A.m6184a(likeMovieAdapter.mContext, movies.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static final void m7793l(LikeMovieAdapter likeMovieAdapter, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        if (!ApplicationC5344b.f22811h.m14600i()) {
            C5377i.m7531G(likeMovieAdapter.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final void m7791n(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C7261l.m1863e(movies, "$item");
        C7261l.m1863e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7261l.m1864d(id, "item.id");
        C7261l.m1864d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m7796i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final void m7790o(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C7261l.m1863e(movies, "$item");
        C7261l.m1863e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7261l.m1864d(id, "item.id");
        C7261l.m1864d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m7796i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final void m7789p(LikeMovieAdapter likeMovieAdapter, CoverVideoPlayer coverVideoPlayer, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C7261l.m1864d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m7806J(coverVideoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final void m7788q(LikeMovieAdapter likeMovieAdapter, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        Context context = likeMovieAdapter.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5377i.m7524N((Activity) context, MySheetFolderActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static final void m7787r(LikeMovieAdapter likeMovieAdapter, LikeButton likeButton, Movies movies, BaseViewHolder baseViewHolder, View view) {
        C7261l.m1863e(likeMovieAdapter, "this$0");
        C7261l.m1863e(movies, "$item");
        C7261l.m1863e(baseViewHolder, "$helper");
        if (likeMovieAdapter.f22704g != null) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                Context context = likeMovieAdapter.mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            } else if (movies.getIs_like() == 1) {
                Context context2 = likeMovieAdapter.mContext;
                C1483z.m20581e(context2, context2.getString(R.string.already_liked));
            } else {
                AbstractC5403w abstractC5403w = likeMovieAdapter.f22704g;
                C7261l.m1865c(abstractC5403w);
                abstractC5403w.mo5535D(likeButton, baseViewHolder.getLayoutPosition());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final void m7784u(StandardGSYVideoPlayer standardGSYVideoPlayer, boolean z) {
        OrientationUtils orientationUtils = new OrientationUtils((Activity) this.mContext, standardGSYVideoPlayer);
        this.f22702e = orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(false);
        }
        OrientationUtils orientationUtils2 = this.f22702e;
        if (orientationUtils2 == null) {
            return;
        }
        orientationUtils2.setIsLand(z ? 1 : 0);
    }

    /* renamed from: D */
    public final void m7812D() {
        OrientationUtils orientationUtils = this.f22702e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.setEnable(false);
            }
            OrientationUtils orientationUtils2 = this.f22702e;
            if (orientationUtils2 != null) {
                orientationUtils2.releaseListener();
            }
            this.f22702e = null;
        }
        this.f22703f = false;
    }

    /* renamed from: E */
    public final void m7811E(Activity activity, Configuration configuration) {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        OrientationUtils orientationUtils;
        if (!this.f22703f || (standardGSYVideoPlayer = this.f22701d) == null || (orientationUtils = this.f22702e) == null || standardGSYVideoPlayer == null) {
            return;
        }
        standardGSYVideoPlayer.onConfigurationChanged(activity, configuration, orientationUtils, false, true);
    }

    /* renamed from: F */
    public final void m7810F() {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        GSYBaseVideoPlayer currentPlayer;
        if (this.f22703f && (standardGSYVideoPlayer = this.f22700c) != null && standardGSYVideoPlayer != null && (currentPlayer = standardGSYVideoPlayer.getCurrentPlayer()) != null) {
            currentPlayer.release();
        }
        OrientationUtils orientationUtils = this.f22702e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.releaseListener();
            }
            this.f22702e = null;
        }
    }

    /* renamed from: G */
    public final void m7809G() {
        OrientationUtils orientationUtils = this.f22702e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.setEnable(true);
    }

    /* renamed from: K */
    public final void m7805K(AbstractC5403w abstractC5403w) {
        this.f22704g = abstractC5403w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(final BaseViewHolder baseViewHolder, final Movies movies) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(movies, "item");
        final CoverVideoPlayer coverVideoPlayer = (CoverVideoPlayer) baseViewHolder.getView(R.id.videoPlayer);
        coverVideoPlayer.getBackButton().setVisibility(8);
        coverVideoPlayer.setPlayTag("LikeMovieAdapter");
        coverVideoPlayer.setSeekRatio(20.0f);
        coverVideoPlayer.setPlayPosition(baseViewHolder.getLayoutPosition());
        if (!coverVideoPlayer.getCurrentPlayer().isInPlayingState()) {
            coverVideoPlayer.setUpLazy(movies.getUrl(), true, null, C5534k.m6984g(), "");
        }
        coverVideoPlayer.setAutoFullWithSize(true);
        coverVideoPlayer.setReleaseWhenLossAudio(false);
        coverVideoPlayer.setShowFullAnimation(false);
        final LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_zan);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_favor);
        C5533j c5533j = C5533j.f23194a;
        String id = movies.getId();
        C7261l.m1864d(id, "item.id");
        c5533j.m6991b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
        coverVideoPlayer.getCoverImage().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m7791n(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        coverVideoPlayer.getStartButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m7790o(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        baseViewHolder.setText(R.id.tv_title, movies.getTitle());
        baseViewHolder.setText(R.id.tv_like_num, C1482y.m20594d(movies.getUp_num()));
        coverVideoPlayer.setRotateViewAuto(!m7785t());
        coverVideoPlayer.setLockLand(!m7785t());
        coverVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m7789p(LikeMovieAdapter.this, coverVideoPlayer, view);
            }
        });
        baseViewHolder.setGone(R.id.rl_pay_view, false);
        if (movies.getIs_folder() == 1) {
            imageView.setSelected(true);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LikeMovieAdapter.m7788q(LikeMovieAdapter.this, view);
                }
            });
        } else {
            imageView.setSelected(false);
        }
        likeButton.setLiked(Boolean.valueOf(movies.getIs_like() == 1));
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        String price = movies.getPrice();
        C7261l.m1864d(price, "item.price");
        C5383m.m7430m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        baseViewHolder.getView(R.id.ll_like).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m7787r(LikeMovieAdapter.this, likeButton, movies, baseViewHolder, view);
            }
        });
        likeButton.setOnLikeListener(new C5302c(baseViewHolder));
        C1445c.f6845a.m20704d(coverVideoPlayer.getCoverImage(), movies.getCover(), new C3779i());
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
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(movies, "item");
        C7261l.m1863e(list, "payloads");
        super.convertPayloads(baseViewHolder, movies, list);
        if (!C7261l.m1867a(list.get(0).toString(), "down")) {
            if (!C7261l.m1867a(list.get(0).toString(), "like")) {
                return;
            }
            baseViewHolder.setText(R.id.tv_like_num, C1482y.m20594d(movies.getUp_num()));
            return;
        }
        C5533j c5533j = C5533j.f23194a;
        String id = movies.getId();
        C7261l.m1864d(id, "item.id");
        c5533j.m6991b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
    }

    /* renamed from: t */
    public final boolean m7785t() {
        return true;
    }
}
