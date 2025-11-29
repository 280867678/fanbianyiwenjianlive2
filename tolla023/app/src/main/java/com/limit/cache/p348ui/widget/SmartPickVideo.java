package com.limit.cache.p348ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.C0464b;
import com.basics.frame.widget.C3412i;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.bean.Quality;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p346h.C5683v;
import com.limit.cache.p348ui.widget.C6486h;
import com.limit.cache.p348ui.widget.SmartPickVideo;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6579a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6889d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1469c0;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.widget.SmartPickVideo */
/* loaded from: classes.dex */
public final class SmartPickVideo extends NormalGSYVideoPlayer {

    /* renamed from: a */
    private AdMsgEvent f25333a;

    /* renamed from: b */
    private ImageView f25334b;

    /* renamed from: c */
    private String f25335c;

    /* renamed from: d */
    private TextView f25336d;

    /* renamed from: f */
    private int f25338f;

    /* renamed from: g */
    private int f25339g;

    /* renamed from: h */
    private int f25340h;

    /* renamed from: j */
    private C6565c f25342j;

    /* renamed from: k */
    private MarqueeView f25343k;

    /* renamed from: l */
    private boolean f25344l;

    /* renamed from: m */
    private int f25345m;

    /* renamed from: n */
    private AbstractC6475a f25346n;

    /* renamed from: e */
    private List<Quality> f25337e = new ArrayList();

    /* renamed from: i */
    private String f25341i = "标清";

    /* renamed from: o */
    private final AbstractC6579a f25347o = new C6476b();

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$a */
    /* loaded from: classes.dex */
    public interface AbstractC6475a {
        void onCompletion();
    }

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$b */
    /* loaded from: classes.dex */
    public static final class C6476b implements AbstractC6579a {
        C6476b() {
            SmartPickVideo.this = r1;
        }

        /* renamed from: b */
        public static final void m5326b(SmartPickVideo smartPickVideo) {
            C7603l.m1980e(smartPickVideo, "this$0");
            smartPickVideo.m5336r();
            Toast.makeText(((GSYVideoView) smartPickVideo).mContext, "change Fail", 1).show();
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onAutoCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onBackFullscreen() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onBufferingUpdate(int i) {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onError(int i, int i2) {
            C6565c c6565c;
            SmartPickVideo smartPickVideo = SmartPickVideo.this;
            smartPickVideo.f25339g = smartPickVideo.f25340h;
            if (SmartPickVideo.this.f25342j != null && (c6565c = SmartPickVideo.this.f25342j) != null) {
                c6565c.releaseMediaPlayer();
            }
            final SmartPickVideo smartPickVideo2 = SmartPickVideo.this;
            smartPickVideo2.post(new Runnable() { // from class: com.limit.cache.ui.widget.f
                @Override // java.lang.Runnable
                public final void run() {
                    SmartPickVideo.C6476b.m5326b(smartPickVideo2);
                }
            });
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onInfo(int i, int i2) {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onPrepared() {
            if (SmartPickVideo.this.f25342j != null) {
                C6565c c6565c = SmartPickVideo.this.f25342j;
                C7603l.m1982c(c6565c);
                c6565c.start();
                C6565c c6565c2 = SmartPickVideo.this.f25342j;
                C7603l.m1982c(c6565c2);
                c6565c2.seekTo(SmartPickVideo.this.getCurrentPositionWhenPlaying());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onSeekComplete() {
            if (SmartPickVideo.this.f25342j != null) {
                C6565c m5147r = C6565c.m5147r();
                C7603l.m1981d(m5147r, "instance()");
                C6565c.m5148q(SmartPickVideo.this.f25342j);
                C6565c c6565c = SmartPickVideo.this.f25342j;
                C7603l.m1982c(c6565c);
                c6565c.setLastListener(m5147r.lastListener());
                C6565c c6565c2 = SmartPickVideo.this.f25342j;
                C7603l.m1982c(c6565c2);
                c6565c2.setListener(m5147r.listener());
                m5147r.setDisplay(null);
                Debuger.printfError(C7603l.m1974k("**** showDisplay onSeekComplete ***** ", ((GSYTextureRenderView) SmartPickVideo.this).mSurface));
                Debuger.printfError(C7603l.m1974k("**** showDisplay onSeekComplete isValid***** ", Boolean.valueOf(((GSYTextureRenderView) SmartPickVideo.this).mSurface.isValid())));
                C6565c c6565c3 = SmartPickVideo.this.f25342j;
                C7603l.m1982c(c6565c3);
                c6565c3.setDisplay(((GSYTextureRenderView) SmartPickVideo.this).mSurface);
                SmartPickVideo.this.changeUiToPlayingClear();
                SmartPickVideo.this.m5336r();
                m5147r.releaseMediaPlayer();
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onVideoPause() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onVideoResume() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
        public void onVideoSizeChanged() {
        }
    }

    public SmartPickVideo(Context context) {
        super(context);
    }

    public SmartPickVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SmartPickVideo(Context context, Boolean bool) {
        super(context, bool);
    }

    /* renamed from: h */
    private final void m5346h() {
    }

    /* renamed from: j */
    private final void m5344j() {
        View findViewById = findViewById(R.id.tv_quality_select);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f25336d = (TextView) findViewById;
        this.f25334b = (ImageView) findViewById(R.id.thumbImage);
        this.f25343k = (MarqueeView) findViewById(R.id.mMarquee);
        setShowPauseCover(true);
        TextView textView = this.f25336d;
        C7603l.m1982c(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.widget.d
            {
                SmartPickVideo.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartPickVideo.m5343k(SmartPickVideo.this, view);
            }
        });
    }

    /* renamed from: k */
    public static final void m5343k(SmartPickVideo smartPickVideo, View view) {
        C7603l.m1980e(smartPickVideo, "this$0");
        if (!smartPickVideo.mHadPlay || smartPickVideo.f25344l) {
            return;
        }
        smartPickVideo.m5329y();
    }

    /* renamed from: p */
    private final void m5338p() {
        C6565c c6565c = this.f25342j;
        if (c6565c != null) {
            C7603l.m1982c(c6565c);
            c6565c.releaseMediaPlayer();
            this.f25342j = null;
        }
    }

    /* renamed from: q */
    private final void m5337q(boolean z, File file, String str) {
        if (this.f25342j != null) {
            this.mCache = z;
            this.mCachePath = file;
            this.mOriginUrl = str;
            this.mUrl = str;
        }
    }

    /* renamed from: r */
    public final void m5336r() {
        this.f25344l = false;
        this.f25342j = null;
        String name = this.f25337e.get(this.f25339g).getName();
        String url = this.f25337e.get(this.f25339g).getUrl();
        this.f25341i = name;
        TextView textView = this.f25336d;
        if (textView != null) {
            textView.setText(name);
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7603l.m1982c(url);
        m5337q(z, file, url);
        m5346h();
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder();
        TextView textView2 = this.f25336d;
        C7603l.m1982c(textView2);
        sb.append((Object) textView2.getText());
        sb.append("切换成功");
        C1467b0.m21713e(context, sb.toString());
    }

    /* renamed from: s */
    private final void m5335s(int i) {
        TextView textView;
        String name = this.f25337e.get(i).getName();
        if (this.f25339g == i) {
            C1467b0.m21713e(getContext(), C7603l.m1974k("已经是 ", name));
            return;
        }
        int i2 = this.mCurrentState;
        if (i2 != 2 && i2 != 5) {
            return;
        }
        m5331w();
        String url = this.f25337e.get(i).getUrl();
        cancelProgressTimer();
        hideAllWidget();
        String str = this.mTitle;
        if (str != null && (textView = this.mTitleTextView) != null) {
            textView.setText(str);
        }
        this.f25340h = this.f25339g;
        this.f25344l = true;
        this.f25341i = name;
        TextView textView2 = this.f25336d;
        C7603l.m1982c(textView2);
        textView2.setText(name);
        this.f25339g = i;
        C6565c m5142w = C6565c.m5142w(this.f25347o);
        this.f25342j = m5142w;
        if (m5142w != null) {
            m5142w.m5156i(getContext().getApplicationContext());
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7603l.m1982c(url);
        m5337q(z, file, url);
        C6565c c6565c = this.f25342j;
        if (c6565c != null) {
            c6565c.prepare(this.mUrl, this.mMapHeadData, this.mLooping, this.mSpeed, this.mCache, this.mCachePath, null);
        }
        if (this.f25337e.size() <= 1) {
            return;
        }
        changeUiToPlayingBufferingShow();
    }

    /* renamed from: w */
    private final void m5331w() {
        m5346h();
    }

    /* renamed from: y */
    private final void m5329y() {
        if (!this.mHadPlay) {
            return;
        }
        Context context = this.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        new C6486h((Activity) context, this.f25337e, this.f25341i, new C6486h.AbstractC6487a() { // from class: com.limit.cache.ui.widget.e
            {
                SmartPickVideo.this = this;
            }

            @Override // com.limit.cache.p348ui.widget.C6486h.AbstractC6487a
            /* renamed from: a */
            public final void mo5305a(int i) {
                SmartPickVideo.m5328z(SmartPickVideo.this, i);
            }
        }).m5306c(this.f25336d);
    }

    /* renamed from: z */
    public static final void m5328z(SmartPickVideo smartPickVideo, int i) {
        C7603l.m1980e(smartPickVideo, "this$0");
        smartPickVideo.m5335s(i);
    }

    /* renamed from: A */
    public final void m5354A() {
        C5683v.f23550a.m7619e();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        m5330x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        C7603l.m1980e(gSYBaseVideoPlayer, "from");
        C7603l.m1980e(gSYBaseVideoPlayer2, "to");
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        SmartPickVideo smartPickVideo = (SmartPickVideo) gSYBaseVideoPlayer;
        SmartPickVideo smartPickVideo2 = (SmartPickVideo) gSYBaseVideoPlayer2;
        smartPickVideo2.f25333a = smartPickVideo.f25333a;
        smartPickVideo2.f25343k = smartPickVideo.f25343k;
        smartPickVideo2.f25346n = smartPickVideo.f25346n;
        smartPickVideo2.m5347g();
    }

    /* renamed from: g */
    public final void m5347g() {
        if (ApplicationC5437b.f23061h.m15537i()) {
            return;
        }
        XBanner xBanner = (XBanner) findViewById(R$id.banner);
        AdData m8261a = C5479l.m8261a();
        C5478k.m8281f(xBanner, m8261a == null ? null : m8261a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public int getFullId() {
        return C6565c.f25932u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_cover;
    }

    public final ImageView getMCoverImage() {
        return this.f25334b;
    }

    public final String getMCoverOriginUrl() {
        return this.f25335c;
    }

    public final AbstractC6475a getMPlayCompletionCallback() {
        return this.f25346n;
    }

    /* renamed from: i */
    public final void m5345i() {
        if (ApplicationC5437b.f23061h.m15537i()) {
            MarqueeView marqueeView = this.f25343k;
            if (marqueeView != null) {
                marqueeView.setVisibility(8);
            }
            XBanner xBanner = (XBanner) findViewById(R$id.banner);
            if (xBanner == null) {
                return;
            }
            xBanner.setVisibility(8);
            return;
        }
        MarqueeView marqueeView2 = this.f25343k;
        if (marqueeView2 != null) {
            marqueeView2.setVisibility(0);
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        MarqueeView marqueeView3 = this.f25343k;
        C7603l.m1982c(marqueeView3);
        C5683v.m7618f(marqueeView3, true);
        XBanner xBanner2 = (XBanner) findViewById(i);
        AdData m8261a = C5479l.m8261a();
        C5478k.m8281f(xBanner2, m8261a == null ? null : m8261a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        super.init(context);
        m5344j();
    }

    /* renamed from: n */
    public final void m5340n(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.f25335c = str;
            this.f25345m = i;
            C1457d.f6844a.m21747d(this.f25334b, str, new C3852i());
        }
    }

    /* renamed from: o */
    public final void m5339o(AdMsgEvent adMsgEvent) {
        this.f25333a = adMsgEvent;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
    public void onAutoCompletion() {
        super.onAutoCompletion();
        C1474g.f6864a.m21704a("---setPlayCompletionCallback---onAutoCompletion");
        m5338p();
        AbstractC6475a abstractC6475a = this.f25346n;
        if (abstractC6475a != null) {
            C7603l.m1982c(abstractC6475a);
            abstractC6475a.onCompletion();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p363m.AbstractC6579a
    public void onCompletion() {
        super.onCompletion();
        C1474g.f6864a.m21704a("---setPlayCompletionCallback--onCompletion");
        m5338p();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        C7603l.m1980e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        m5330x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c
    public void onSurfaceAvailable(Surface surface) {
        RelativeLayout relativeLayout;
        C7603l.m1980e(surface, "surface");
        super.onSurfaceAvailable(surface);
        if (GSYVideoType.getRenderType() == 0 || (relativeLayout = this.mThumbImageViewLayout) == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.mThumbImageViewLayout.setVisibility(4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c
    public boolean onSurfaceDestroyed(Surface surface) {
        C7603l.m1980e(surface, "surface");
        setDisplay(null);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c
    public void onSurfaceUpdated(Surface surface) {
        C7603l.m1980e(surface, "surface");
        super.onSurfaceUpdated(surface);
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.mThumbImageViewLayout.setVisibility(4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        AdMsgEvent adMsgEvent;
        C7603l.m1980e(view, C6817am.f26895aE);
        C7603l.m1980e(motionEvent, "event");
        getLocationOnScreen(new int[2]);
        if (this.mIfCurrentIsFullscreen && motionEvent.getAction() == 0 && C3412i.m15482a()) {
            C1469c0 c1469c0 = C1469c0.f6858a;
            MarqueeView marqueeView = this.f25343k;
            C7603l.m1982c(marqueeView);
            if (c1469c0.m21711a(marqueeView, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                MarqueeView marqueeView2 = this.f25343k;
                C7603l.m1982c(marqueeView2);
                if (marqueeView2.f25302p <= motionEvent.getX() && (adMsgEvent = this.f25333a) != null) {
                    C5584d.f23406a.m7849b(this.mContext, adMsgEvent.getId());
                    C5477j.m8298o(this.mContext, adMsgEvent.getUrl(), adMsgEvent.getMsg());
                }
            }
        }
        return super.onTouch(view, motionEvent);
    }

    public final void removeFullWindowViewOnly() {
        View findViewById = CommonUtil.scanForActivity(getContext()).findViewById(16908290);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) findViewById;
        View findViewById2 = viewGroup.findViewById(getFullId());
        if (findViewById2 != null && findViewById2.getParent() != null) {
            ViewParent parent = findViewById2.getParent();
            Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup.removeView((ViewGroup) parent);
        }
        this.mIfCurrentIsFullscreen = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void resolveNormalVideoShow(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        C7603l.m1980e(view, "oldF");
        C7603l.m1980e(viewGroup, "vp");
        super.resolveNormalVideoShow(view, viewGroup, gSYVideoPlayer);
        if (gSYVideoPlayer != null) {
            SmartPickVideo smartPickVideo = (SmartPickVideo) gSYVideoPlayer;
            this.f25339g = smartPickVideo.f25339g;
            this.f25338f = smartPickVideo.f25338f;
            String str = smartPickVideo.f25341i;
            this.f25341i = str;
            TextView textView = this.f25336d;
            if (textView != null) {
                textView.setText(str);
            }
            m5333u(this.f25337e, this.mCache, this.mCachePath, this.mTitle);
        }
    }

    public final void setMCoverImage(ImageView imageView) {
        this.f25334b = imageView;
    }

    public final void setMCoverOriginUrl(String str) {
        this.f25335c = str;
    }

    public final void setMPlayCompletionCallback(AbstractC6475a abstractC6475a) {
        this.f25346n = abstractC6475a;
    }

    public final void setPlayCompletionCallback(AbstractC6475a abstractC6475a) {
        C7603l.m1980e(abstractC6475a, "callback");
        this.f25346n = abstractC6475a;
    }

    public final void setSourcePosition(int i) {
        TextView textView = this.f25336d;
        if (textView != null) {
            textView.setText(this.mContext.getString(R.string.standard_definition));
        }
        this.f25339g = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        C7603l.m1980e(view, "view");
        if (view != this.mThumbImageViewLayout || i == 0) {
            super.setViewShowState(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startPlayLogic() {
        try {
            if (this.mOriginUrl != null && isShowNetConfirm() && !C1452a.f6838j) {
                showWifiDialog();
                C1452a.f6838j = !C1452a.f6838j;
                return;
            }
        } catch (Exception e) {
            C1474g.f6864a.m21704a(e.toString());
        }
        super.startPlayLogic();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        C7603l.m1980e(context, C6889d.f27219R);
        GSYBaseVideoPlayer startWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        Objects.requireNonNull(startWindowFullscreen, "null cannot be cast to non-null type com.limit.cache.ui.widget.SmartPickVideo");
        SmartPickVideo smartPickVideo = (SmartPickVideo) startWindowFullscreen;
        smartPickVideo.m5340n(this.f25335c, this.f25345m);
        smartPickVideo.f25339g = this.f25339g;
        smartPickVideo.mListItemRect = this.mListItemRect;
        smartPickVideo.mListItemSize = this.mListItemSize;
        smartPickVideo.f25338f = this.f25338f;
        smartPickVideo.f25337e = this.f25337e;
        smartPickVideo.f25341i = this.f25341i;
        TextView textView = smartPickVideo.f25336d;
        C7603l.m1982c(textView);
        textView.setText(this.f25341i);
        return smartPickVideo;
    }

    /* renamed from: t */
    public final void m5334t(long j) {
        if (j <= 0) {
            startPlayLogic();
            setSeekOnStart(0L);
            return;
        }
        double d = j * 100;
        this.mProgressBar.setProgress((int) (d / getDuration()));
        this.mBottomProgressBar.setProgress((int) (d / getDuration()));
        seekTo(j);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        super.touchSurfaceMoveFullLogic(f, f2);
        if (!this.mIfCurrentIsFullscreen) {
            this.mChangePosition = false;
            this.mChangeVolume = false;
            this.mBrightness = false;
        }
    }

    /* renamed from: u */
    public final boolean m5333u(List<Quality> list, boolean z, File file, String str) {
        C7603l.m1980e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f25337e = list;
        if (this.f25339g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f25339g).getUrl(), z, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view instanceof ImageView) {
            Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) view;
            if (this.mCurrentState == 2) {
                imageView.setImageResource(R.drawable.video_click_pause_selector);
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            }
        }
    }

    /* renamed from: v */
    public final boolean m5332v(List<Quality> list, boolean z, File file, Map<String, String> map, String str) {
        C7603l.m1980e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(map, "mapHeadData");
        this.f25337e = list;
        m5347g();
        if (this.f25339g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f25339g).getUrl(), z, file, map, str);
    }

    /* renamed from: x */
    public final void m5330x() {
        TextView textView;
        int i;
        TextView textView2 = this.f25336d;
        if (textView2 != null) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (this.f25337e.size() > 1) {
                TextView textView3 = this.f25336d;
                if (textView3 != null) {
                    textView3.setClickable(true);
                }
                TextView textView4 = this.f25336d;
                if (textView4 != null) {
                    textView4.setTextColor(C0464b.m25682b(this.mContext, R.color.white));
                }
                textView = this.f25336d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_white8;
            } else {
                TextView textView5 = this.f25336d;
                if (textView5 != null) {
                    textView5.setClickable(false);
                }
                TextView textView6 = this.f25336d;
                if (textView6 != null) {
                    textView6.setTextColor(C0464b.m25682b(this.mContext, R.color.color_a7a8a8));
                }
                textView = this.f25336d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_grey8;
            }
            textView.setBackgroundResource(i);
        }
    }
}
