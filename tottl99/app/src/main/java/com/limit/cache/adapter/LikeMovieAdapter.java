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
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5507j;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p343ui.widget.CoverVideoPlayer;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p359m.C6211b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p393d.p394a.AbstractC6883g;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class LikeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {

    /* renamed from: a */
    public static final C5274a f20545a = new C5274a(null);

    /* renamed from: b */
    private boolean f20546b;

    /* renamed from: c */
    private StandardGSYVideoPlayer f20547c;

    /* renamed from: d */
    private StandardGSYVideoPlayer f20548d;

    /* renamed from: e */
    private OrientationUtils f20549e;

    /* renamed from: f */
    private boolean f20550f;

    /* renamed from: g */
    private AbstractC5378w f20551g;

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5274a {
        private C5274a() {
        }

        public /* synthetic */ C5274a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5275b extends AbstractC5445c<Map<String, ? extends String>> {

        /* renamed from: d */
        final /* synthetic */ CoverVideoPlayer f20552d;

        /* renamed from: e */
        final /* synthetic */ LikeMovieAdapter f20553e;

        /* renamed from: f */
        final /* synthetic */ Movies f20554f;

        /* renamed from: g */
        final /* synthetic */ BaseViewHolder f20555g;

        /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$b$a */
        /* loaded from: classes.dex */
        public static final class C5276a extends C6211b {

            /* renamed from: a */
            final /* synthetic */ CoverVideoPlayer f20556a;

            /* renamed from: b */
            final /* synthetic */ Movies f20557b;

            /* renamed from: c */
            final /* synthetic */ BaseViewHolder f20558c;

            /* renamed from: d */
            final /* synthetic */ LikeMovieAdapter f20559d;

            C5276a(CoverVideoPlayer coverVideoPlayer, Movies movies, BaseViewHolder baseViewHolder, LikeMovieAdapter likeMovieAdapter) {
                this.f20556a = coverVideoPlayer;
                this.f20557b = movies;
                this.f20558c = baseViewHolder;
                this.f20559d = likeMovieAdapter;
            }

            @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
            /* renamed from: F */
            public void mo19266F(String str, Object... objArr) {
                C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7234l.m30617e(objArr, "objects");
                super.mo19266F(str, Arrays.copyOf(objArr, objArr.length));
                this.f20556a.setTag(this.f20557b.getId());
                this.f20558c.setGone(R.id.tvType, false);
                boolean isIfCurrentIsFullscreen = this.f20556a.getCurrentPlayer().isIfCurrentIsFullscreen();
                if (!this.f20556a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6196c.m26995r().mo22492m(true);
                }
                if (this.f20556a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C6196c.m26995r().setLastListener(this.f20556a);
                }
                this.f20559d.f20547c = (StandardGSYVideoPlayer) objArr[1];
                this.f20559d.f20548d = this.f20556a;
                this.f20559d.f20550f = true;
                if (this.f20559d.mo19263t()) {
                    this.f20559d.m23441u(this.f20556a, isIfCurrentIsFullscreen);
                    this.f20559d.mo19259G();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
            /* renamed from: G */
            public void mo19267G(String str, Object... objArr) {
                C7234l.m30617e(objArr, "objects");
                super.mo19267G(str, Arrays.copyOf(objArr, objArr.length));
                C6196c.m26995r().mo22492m(false);
                this.f20559d.f20546b = true;
                this.f20556a.getCurrentPlayer().getTitleTextView().setText((String) objArr[0]);
            }

            @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
            /* renamed from: k */
            public void mo19268k(String str, Object... objArr) {
                C7234l.m30617e(objArr, "objects");
                super.mo19268k(str, Arrays.copyOf(objArr, objArr.length));
                this.f20559d.f20547c = null;
                this.f20559d.f20548d = null;
                this.f20559d.f20550f = false;
                this.f20559d.f20546b = false;
                if (this.f20559d.mo19263t()) {
                    this.f20559d.mo19256D();
                }
            }

            @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
            /* renamed from: o */
            public void mo19269o(String str, Object... objArr) {
                C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7234l.m30617e(objArr, "objects");
                super.mo19269o(str, Arrays.copyOf(objArr, objArr.length));
                C1465z.m7463e(((BaseQuickAdapter) this.f20559d).mContext, ((BaseQuickAdapter) this.f20559d).mContext.getString(R.string.video_play_error));
            }

            @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
            /* renamed from: r */
            public void mo19270r(String str, Object... objArr) {
                C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7234l.m30617e(objArr, "objects");
                super.mo19270r(str, Arrays.copyOf(objArr, objArr.length));
                this.f20559d.f20546b = false;
                C6196c.m26995r().mo22492m(true);
                if (this.f20559d.mo19263t()) {
                    this.f20559d.m23421H();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5275b(CoverVideoPlayer coverVideoPlayer, LikeMovieAdapter likeMovieAdapter, Movies movies, BaseViewHolder baseViewHolder, Context context) {
            super((Activity) context, false);
            this.f20552d = coverVideoPlayer;
            this.f20553e = likeMovieAdapter;
            this.f20554f = movies;
            this.f20555g = baseViewHolder;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Map<String, String> map) {
            String m30623k = C7234l.m30623k(map == null ? null : map.get("re_today_view_times"), "");
            C7759c.m32683c().mo26425l(new WatchCountChangesEvent());
            if (C7234l.m30613a("0", m30623k)) {
                this.f20552d.release();
                C5358m.m23908q(((BaseQuickAdapter) this.f20553e).mContext);
                return;
            }
            this.f20552d.startPlayLogic();
            CoverVideoPlayer coverVideoPlayer = this.f20552d;
            coverVideoPlayer.setVideoAllCallBack(new C5276a(coverVideoPlayer, this.f20554f, this.f20555g, this.f20553e));
        }
    }

    /* renamed from: com.limit.cache.adapter.LikeMovieAdapter$c */
    /* loaded from: classes.dex */
    public static final class C5277c implements AbstractC5265d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f20561b;

        C5277c(BaseViewHolder baseViewHolder) {
            this.f20561b = baseViewHolder;
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: e */
        public void mo19218e(LikeButton likeButton) {
            C7234l.m30617e(likeButton, "likeButton");
            if (LikeMovieAdapter.this.f20551g != null) {
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    AbstractC5378w abstractC5378w = LikeMovieAdapter.this.f20551g;
                    C7234l.m30615c(abstractC5378w);
                    abstractC5378w.mo20872D(likeButton, this.f20561b.getLayoutPosition());
                    return;
                }
                Context context = ((BaseQuickAdapter) LikeMovieAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            }
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: o */
        public void mo19219o(LikeButton likeButton) {
            C7234l.m30617e(likeButton, "likeButton");
            C1465z.m7463e(((BaseQuickAdapter) LikeMovieAdapter.this).mContext, ((BaseQuickAdapter) LikeMovieAdapter.this).mContext.getString(R.string.already_liked));
            likeButton.setLiked(Boolean.TRUE);
        }
    }

    public LikeMovieAdapter() {
        super((int) R.layout.item_discover);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final void m23421H() {
        OrientationUtils orientationUtils = this.f20549e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.backToProtVideo();
    }

    /* renamed from: I */
    private final void m23422I() {
        OrientationUtils orientationUtils;
        if (!mo19263t() || (orientationUtils = this.f20549e) == null || orientationUtils == null) {
            return;
        }
        orientationUtils.resolveByClick();
    }

    /* renamed from: J */
    private final void m23423J(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        if (mo19263t() && this.f20549e != null) {
            m23422I();
        }
        standardGSYVideoPlayer.startWindowFullscreen(this.mContext, false, true);
    }

    /* renamed from: i */
    private final void m23432i(String str, CoverVideoPlayer coverVideoPlayer, final Movies movies, BaseViewHolder baseViewHolder) {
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
                LikeMovieAdapter.m23433j(LikeMovieAdapter.this, view2);
            }
        });
        if (type != 2) {
            if (type != 3) {
                view.setVisibility(8);
            } else if (!ApplicationC5319b.f20658h.mo12206i()) {
                view.setVisibility(0);
                findViewById.setVisibility(0);
                findViewById2.setVisibility(8);
                textView.setText(R.string.video_vip_tips);
                textView2.setText(R.string.open_now);
                C1427c.C1428a c1428a = C1427c.f6839a;
                Context context = this.mContext;
                String cover = movies.getCover();
                C7234l.m30616d(imageView, "blurView");
                c1428a.mo6737a(context, cover, imageView, 1, 3);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LikeMovieAdapter.m23435l(LikeMovieAdapter.this, view2);
                    }
                });
                return;
            }
        } else if (movies.getIs_buy() != 1 && !ApplicationC5319b.f20658h.mo12207j()) {
            view.setVisibility(0);
            findViewById.setVisibility(0);
            findViewById2.setVisibility(8);
            textView.setText(R.string.video_pay_tips);
            textView2.setText((char) 165 + ((Object) movies.getPrice()) + ' ' + this.mContext.getString(R.string.buy_now));
            C1427c.C1428a c1428a2 = C1427c.f6839a;
            Context context2 = this.mContext;
            String cover2 = movies.getCover();
            C7234l.m30616d(imageView, "blurView");
            c1428a2.mo6737a(context2, cover2, imageView, 1, 3);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LikeMovieAdapter.m23434k(LikeMovieAdapter.this, movies, view2);
                }
            });
            return;
        }
        baseViewHolder.setGone(R.id.iv_start, false);
        coverVideoPlayer.setVisibility(0);
        if (coverVideoPlayer.getTag() == null || !C7234l.m30613a(coverVideoPlayer.getTag().toString(), movies.getId())) {
            AbstractC6883g<BaseEntity<Map<String, String>>> mo21026b = C5456i.m24297b().mo21026b(str);
            Context context3 = this.mContext;
            Objects.requireNonNull(context3, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
            mo21026b.mo24599k(C1459v.m7424f((RxAppCompatActivity) context3)).mo24598d(new C5275b(coverVideoPlayer, this, movies, baseViewHolder, this.mContext));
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
    public static final void m23433j(LikeMovieAdapter likeMovieAdapter, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C5352i.m23816R(likeMovieAdapter.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static final void m23434k(LikeMovieAdapter likeMovieAdapter, Movies movies, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C7234l.m30617e(movies, "$movies");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23847y(likeMovieAdapter.mContext);
            return;
        }
        ToastUtils.m15311s("请到详情页中购买观看", new Object[0]);
        MoviesDetailActivity.f21659A.mo21475a(likeMovieAdapter.mContext, movies.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static final void m23435l(LikeMovieAdapter likeMovieAdapter, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            C5352i.m23805G(likeMovieAdapter.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final void m23436n(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C7234l.m30617e(movies, "$item");
        C7234l.m30617e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7234l.m30616d(id, "item.id");
        C7234l.m30616d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m23432i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final void m23437o(LikeMovieAdapter likeMovieAdapter, Movies movies, CoverVideoPlayer coverVideoPlayer, BaseViewHolder baseViewHolder, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C7234l.m30617e(movies, "$item");
        C7234l.m30617e(baseViewHolder, "$helper");
        String id = movies.getId();
        C7234l.m30616d(id, "item.id");
        C7234l.m30616d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m23432i(id, coverVideoPlayer, movies, baseViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final void m23438p(LikeMovieAdapter likeMovieAdapter, CoverVideoPlayer coverVideoPlayer, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C7234l.m30616d(coverVideoPlayer, "videoPlayer");
        likeMovieAdapter.m23423J(coverVideoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final void m23439q(LikeMovieAdapter likeMovieAdapter, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        Context context = likeMovieAdapter.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5352i.m23812N((Activity) context, MySheetFolderActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static final void m23440r(LikeMovieAdapter likeMovieAdapter, LikeButton likeButton, Movies movies, BaseViewHolder baseViewHolder, View view) {
        C7234l.m30617e(likeMovieAdapter, "this$0");
        C7234l.m30617e(movies, "$item");
        C7234l.m30617e(baseViewHolder, "$helper");
        if (likeMovieAdapter.f20551g != null) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                Context context = likeMovieAdapter.mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                likeButton.setLiked(Boolean.FALSE);
            } else if (movies.getIs_like() == 1) {
                Context context2 = likeMovieAdapter.mContext;
                C1465z.m7463e(context2, context2.getString(R.string.already_liked));
            } else {
                AbstractC5378w abstractC5378w = likeMovieAdapter.f20551g;
                C7234l.m30615c(abstractC5378w);
                abstractC5378w.mo20872D(likeButton, baseViewHolder.getLayoutPosition());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final void m23441u(StandardGSYVideoPlayer standardGSYVideoPlayer, boolean z) {
        OrientationUtils orientationUtils = new OrientationUtils((Activity) this.mContext, standardGSYVideoPlayer);
        this.f20549e = orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(false);
        }
        OrientationUtils orientationUtils2 = this.f20549e;
        if (orientationUtils2 == null) {
            return;
        }
        orientationUtils2.setIsLand(z ? 1 : 0);
    }

    /* renamed from: D */
    public final void mo19256D() {
        OrientationUtils orientationUtils = this.f20549e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.setEnable(false);
            }
            OrientationUtils orientationUtils2 = this.f20549e;
            if (orientationUtils2 != null) {
                orientationUtils2.releaseListener();
            }
            this.f20549e = null;
        }
        this.f20550f = false;
    }

    /* renamed from: E */
    public final void mo19257E(Activity activity, Configuration configuration) {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        OrientationUtils orientationUtils;
        if (!this.f20550f || (standardGSYVideoPlayer = this.f20548d) == null || (orientationUtils = this.f20549e) == null || standardGSYVideoPlayer == null) {
            return;
        }
        standardGSYVideoPlayer.onConfigurationChanged(activity, configuration, orientationUtils, false, true);
    }

    /* renamed from: F */
    public final void mo19258F() {
        StandardGSYVideoPlayer standardGSYVideoPlayer;
        GSYBaseVideoPlayer currentPlayer;
        if (this.f20550f && (standardGSYVideoPlayer = this.f20547c) != null && standardGSYVideoPlayer != null && (currentPlayer = standardGSYVideoPlayer.getCurrentPlayer()) != null) {
            currentPlayer.release();
        }
        OrientationUtils orientationUtils = this.f20549e;
        if (orientationUtils != null) {
            if (orientationUtils != null) {
                orientationUtils.releaseListener();
            }
            this.f20549e = null;
        }
    }

    /* renamed from: G */
    public final void mo19259G() {
        OrientationUtils orientationUtils = this.f20549e;
        if (orientationUtils == null || orientationUtils == null) {
            return;
        }
        orientationUtils.setEnable(true);
    }

    /* renamed from: K */
    public final void mo19260K(AbstractC5378w abstractC5378w) {
        this.f20551g = abstractC5378w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(final BaseViewHolder baseViewHolder, final Movies movies) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(movies, "item");
        final CoverVideoPlayer coverVideoPlayer = (CoverVideoPlayer) baseViewHolder.getView(R.id.videoPlayer);
        coverVideoPlayer.getBackButton().setVisibility(8);
        coverVideoPlayer.setPlayTag("LikeMovieAdapter");
        coverVideoPlayer.setSeekRatio(20.0f);
        coverVideoPlayer.setPlayPosition(baseViewHolder.getLayoutPosition());
        if (!coverVideoPlayer.getCurrentPlayer().isInPlayingState()) {
            coverVideoPlayer.setUpLazy(movies.getUrl(), true, null, C5508k.m24457g(), "");
        }
        coverVideoPlayer.setAutoFullWithSize(true);
        coverVideoPlayer.setReleaseWhenLossAudio(false);
        coverVideoPlayer.setShowFullAnimation(false);
        final LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_zan);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_favor);
        C5507j c5507j = C5507j.f21042a;
        String id = movies.getId();
        C7234l.m30616d(id, "item.id");
        c5507j.mo21155b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
        coverVideoPlayer.getCoverImage().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m23436n(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        coverVideoPlayer.getStartButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m23437o(LikeMovieAdapter.this, movies, coverVideoPlayer, baseViewHolder, view);
            }
        });
        baseViewHolder.setText(R.id.tv_title, movies.getTitle());
        baseViewHolder.setText(R.id.tv_like_num, C1464y.m7451d(movies.getUp_num()));
        coverVideoPlayer.setRotateViewAuto(!mo19263t());
        coverVideoPlayer.setLockLand(!mo19263t());
        coverVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m23438p(LikeMovieAdapter.this, coverVideoPlayer, view);
            }
        });
        baseViewHolder.setGone(R.id.rl_pay_view, false);
        if (movies.getIs_folder() == 1) {
            imageView.setSelected(true);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LikeMovieAdapter.m23439q(LikeMovieAdapter.this, view);
                }
            });
        } else {
            imageView.setSelected(false);
        }
        likeButton.setLiked(Boolean.valueOf(movies.getIs_like() == 1));
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        String price = movies.getPrice();
        C7234l.m30616d(price, "item.price");
        C5358m.m23905m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        baseViewHolder.getView(R.id.ll_like).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LikeMovieAdapter.m23440r(LikeMovieAdapter.this, likeButton, movies, baseViewHolder, view);
            }
        });
        likeButton.setOnLikeListener(new C5277c(baseViewHolder));
        C1427c.f6839a.mo6740d(coverVideoPlayer.getCoverImage(), movies.getCover(), new C3761i());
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
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(movies, "item");
        C7234l.m30617e(list, "payloads");
        super.convertPayloads(baseViewHolder, movies, list);
        if (!C7234l.m30613a(list.get(0).toString(), "down")) {
            if (!C7234l.m30613a(list.get(0).toString(), "like")) {
                return;
            }
            baseViewHolder.setText(R.id.tv_like_num, C1464y.m7451d(movies.getUp_num()));
            return;
        }
        C5507j c5507j = C5507j.f21042a;
        String id = movies.getId();
        C7234l.m30616d(id, "item.id");
        c5507j.mo21155b(id, movies.getAllow_download(), (ImageView) baseViewHolder.getView(R.id.iv_cache), (TextView) baseViewHolder.getView(R.id.tv_down));
    }

    /* renamed from: t */
    public final boolean mo19263t() {
        return true;
    }
}
