package com.limit.cache.p343ui.widget;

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
import androidx.core.content.C0453b;
import com.basics.frame.widget.C3323f;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.bean.Quality;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p341h.C5514q;
import com.limit.cache.p343ui.widget.C6117h;
import com.limit.cache.p343ui.widget.SmartPickVideo;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6210a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6520d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1434a0;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.widget.SmartPickVideo */
/* loaded from: classes.dex */
public final class SmartPickVideo extends NormalGSYVideoPlayer {

    /* renamed from: a */
    private AdMsgEvent f22435a;

    /* renamed from: b */
    private ImageView f22436b;

    /* renamed from: c */
    private String f22437c;

    /* renamed from: d */
    private TextView f22438d;

    /* renamed from: f */
    private int f22440f;

    /* renamed from: g */
    private int f22441g;

    /* renamed from: h */
    private int f22442h;

    /* renamed from: j */
    private C6196c f22444j;

    /* renamed from: k */
    private MarqueeView f22445k;

    /* renamed from: l */
    private boolean f22446l;

    /* renamed from: m */
    private int f22447m;

    /* renamed from: n */
    private AbstractC6107a f22448n;

    /* renamed from: e */
    private List<Quality> f22439e = new ArrayList();

    /* renamed from: i */
    private String f22443i = "标清";

    /* renamed from: o */
    private final AbstractC6210a f22449o = new C6108b();

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$a */
    /* loaded from: classes.dex */
    public interface AbstractC6107a {
        void onCompletion();
    }

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$b */
    /* loaded from: classes.dex */
    public static final class C6108b implements AbstractC6210a {
        C6108b() {
            SmartPickVideo.this = r1;
        }

        /* renamed from: b */
        public static final void m26748b(SmartPickVideo smartPickVideo) {
            C7234l.m30617e(smartPickVideo, "this$0");
            smartPickVideo.m26733r();
            Toast.makeText(((GSYVideoView) smartPickVideo).mContext, "change Fail", 1).show();
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onAutoCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onBackFullscreen() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onBufferingUpdate(int i) {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onError(int i, int i2) {
            C6196c c6196c;
            SmartPickVideo smartPickVideo = SmartPickVideo.this;
            smartPickVideo.f22441g = smartPickVideo.f22442h;
            if (SmartPickVideo.this.f22444j != null && (c6196c = SmartPickVideo.this.f22444j) != null) {
                c6196c.releaseMediaPlayer();
            }
            final SmartPickVideo smartPickVideo2 = SmartPickVideo.this;
            smartPickVideo2.post(new Runnable() { // from class: com.limit.cache.ui.widget.f
                @Override // java.lang.Runnable
                public final void run() {
                    SmartPickVideo.C6108b.m26748b(smartPickVideo2);
                }
            });
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onInfo(int i, int i2) {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onPrepared() {
            if (SmartPickVideo.this.f22444j != null) {
                C6196c c6196c = SmartPickVideo.this.f22444j;
                C7234l.m30615c(c6196c);
                c6196c.start();
                C6196c c6196c2 = SmartPickVideo.this.f22444j;
                C7234l.m30615c(c6196c2);
                c6196c2.seekTo(SmartPickVideo.this.getCurrentPositionWhenPlaying());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onSeekComplete() {
            if (SmartPickVideo.this.f22444j != null) {
                C6196c m26995r = C6196c.m26995r();
                C7234l.m30616d(m26995r, "instance()");
                C6196c.m26994q(SmartPickVideo.this.f22444j);
                C6196c c6196c = SmartPickVideo.this.f22444j;
                C7234l.m30615c(c6196c);
                c6196c.setLastListener(m26995r.lastListener());
                C6196c c6196c2 = SmartPickVideo.this.f22444j;
                C7234l.m30615c(c6196c2);
                c6196c2.setListener(m26995r.listener());
                m26995r.setDisplay(null);
                Debuger.printfError(C7234l.m30623k("**** showDisplay onSeekComplete ***** ", ((GSYTextureRenderView) SmartPickVideo.this).mSurface));
                Debuger.printfError(C7234l.m30623k("**** showDisplay onSeekComplete isValid***** ", Boolean.valueOf(((GSYTextureRenderView) SmartPickVideo.this).mSurface.isValid())));
                C6196c c6196c3 = SmartPickVideo.this.f22444j;
                C7234l.m30615c(c6196c3);
                c6196c3.setDisplay(((GSYTextureRenderView) SmartPickVideo.this).mSurface);
                SmartPickVideo.this.changeUiToPlayingClear();
                SmartPickVideo.this.m26733r();
                m26995r.releaseMediaPlayer();
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onVideoPause() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
        public void onVideoResume() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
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
    private final void m26726h() {
    }

    /* renamed from: j */
    private final void m26727j() {
        View findViewById = findViewById(R.id.tv_quality_select);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f22438d = (TextView) findViewById;
        this.f22436b = (ImageView) findViewById(R.id.thumbImage);
        this.f22445k = (MarqueeView) findViewById(R.id.mMarquee);
        setShowPauseCover(true);
        TextView textView = this.f22438d;
        C7234l.m30615c(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.widget.d
            {
                SmartPickVideo.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartPickVideo.m26728k(SmartPickVideo.this, view);
            }
        });
    }

    /* renamed from: k */
    public static final void m26728k(SmartPickVideo smartPickVideo, View view) {
        C7234l.m30617e(smartPickVideo, "this$0");
        if (!smartPickVideo.mHadPlay || smartPickVideo.f22446l) {
            return;
        }
        smartPickVideo.m26736y();
    }

    /* renamed from: p */
    private final void m26731p() {
        C6196c c6196c = this.f22444j;
        if (c6196c != null) {
            C7234l.m30615c(c6196c);
            c6196c.releaseMediaPlayer();
            this.f22444j = null;
        }
    }

    /* renamed from: q */
    private final void m26732q(boolean z, File file, String str) {
        if (this.f22444j != null) {
            this.mCache = z;
            this.mCachePath = file;
            this.mOriginUrl = str;
            this.mUrl = str;
        }
    }

    /* renamed from: r */
    public final void m26733r() {
        this.f22446l = false;
        this.f22444j = null;
        String name = this.f22439e.get(this.f22441g).getName();
        String url = this.f22439e.get(this.f22441g).getUrl();
        this.f22443i = name;
        TextView textView = this.f22438d;
        if (textView != null) {
            textView.setText(name);
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7234l.m30615c(url);
        m26732q(z, file, url);
        m26726h();
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder();
        TextView textView2 = this.f22438d;
        C7234l.m30615c(textView2);
        sb.append((Object) textView2.getText());
        sb.append("切换成功");
        C1465z.m7463e(context, sb.toString());
    }

    /* renamed from: s */
    private final void m26734s(int i) {
        TextView textView;
        String name = this.f22439e.get(i).getName();
        if (this.f22441g == i) {
            C1465z.m7463e(getContext(), C7234l.m30623k("已经是 ", name));
            return;
        }
        int i2 = this.mCurrentState;
        if (i2 != 2 && i2 != 5) {
            return;
        }
        m26735w();
        String url = this.f22439e.get(i).getUrl();
        cancelProgressTimer();
        hideAllWidget();
        String str = this.mTitle;
        if (str != null && (textView = this.mTitleTextView) != null) {
            textView.setText(str);
        }
        this.f22442h = this.f22441g;
        this.f22446l = true;
        this.f22443i = name;
        TextView textView2 = this.f22438d;
        C7234l.m30615c(textView2);
        textView2.setText(name);
        this.f22441g = i;
        C6196c m27000w = C6196c.m27000w(this.f22449o);
        this.f22444j = m27000w;
        if (m27000w != null) {
            m27000w.mo22485i(getContext().getApplicationContext());
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7234l.m30615c(url);
        m26732q(z, file, url);
        C6196c c6196c = this.f22444j;
        if (c6196c != null) {
            c6196c.prepare(this.mUrl, this.mMapHeadData, this.mLooping, this.mSpeed, this.mCache, this.mCachePath, null);
        }
        if (this.f22439e.size() <= 1) {
            return;
        }
        changeUiToPlayingBufferingShow();
    }

    /* renamed from: w */
    private final void m26735w() {
        m26726h();
    }

    /* renamed from: y */
    private final void m26736y() {
        if (!this.mHadPlay) {
            return;
        }
        Context context = this.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        new C6117h((Activity) context, this.f22439e, this.f22443i, new C6117h.AbstractC6118a() { // from class: com.limit.cache.ui.widget.e
            {
                SmartPickVideo.this = this;
            }

            @Override // com.limit.cache.p343ui.widget.C6117h.AbstractC6118a
            /* renamed from: a */
            public final void mo21961a(int i) {
                SmartPickVideo.m26737z(SmartPickVideo.this, i);
            }
        }).mo21964c(this.f22438d);
    }

    /* renamed from: z */
    public static final void m26737z(SmartPickVideo smartPickVideo, int i) {
        C7234l.m30617e(smartPickVideo, "this$0");
        smartPickVideo.m26734s(i);
    }

    /* renamed from: A */
    public final void mo21926A() {
        C5514q.f21053a.mo21164e();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        mo21950x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        C7234l.m30617e(gSYBaseVideoPlayer, "from");
        C7234l.m30617e(gSYBaseVideoPlayer2, "to");
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        SmartPickVideo smartPickVideo = (SmartPickVideo) gSYBaseVideoPlayer;
        SmartPickVideo smartPickVideo2 = (SmartPickVideo) gSYBaseVideoPlayer2;
        smartPickVideo2.f22435a = smartPickVideo.f22435a;
        smartPickVideo2.f22445k = smartPickVideo.f22445k;
        smartPickVideo2.f22448n = smartPickVideo.f22448n;
        smartPickVideo2.mo21927g();
    }

    /* renamed from: g */
    public final void mo21927g() {
        if (ApplicationC5319b.f20658h.mo12206i()) {
            return;
        }
        XBanner xBanner = (XBanner) findViewById(R$id.banner);
        AdData m23863a = C5354k.m23863a();
        C5353j.m23854f(xBanner, m23863a == null ? null : m23863a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public int getFullId() {
        return C6196c.f23022u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_cover;
    }

    public final ImageView getMCoverImage() {
        return this.f22436b;
    }

    public final String getMCoverOriginUrl() {
        return this.f22437c;
    }

    public final AbstractC6107a getMPlayCompletionCallback() {
        return this.f22448n;
    }

    /* renamed from: i */
    public final void mo21931i() {
        if (ApplicationC5319b.f20658h.mo12206i()) {
            MarqueeView marqueeView = this.f22445k;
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
        MarqueeView marqueeView2 = this.f22445k;
        if (marqueeView2 != null) {
            marqueeView2.setVisibility(0);
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        MarqueeView marqueeView3 = this.f22445k;
        C7234l.m30615c(marqueeView3);
        C5514q.m24477f(marqueeView3, true);
        XBanner xBanner2 = (XBanner) findViewById(i);
        AdData m23863a = C5354k.m23863a();
        C5353j.m23854f(xBanner2, m23863a == null ? null : m23863a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        super.init(context);
        m26727j();
    }

    /* renamed from: n */
    public final void mo21932n(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.f22437c = str;
            this.f22447m = i;
            C1427c.f6839a.mo6740d(this.f22436b, str, new C3761i());
        }
    }

    /* renamed from: o */
    public final void mo21933o(AdMsgEvent adMsgEvent) {
        this.f22435a = adMsgEvent;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
    public void onAutoCompletion() {
        super.onAutoCompletion();
        C1441g.f6854a.mo6765a("---setPlayCompletionCallback---onAutoCompletion");
        m26731p();
        AbstractC6107a abstractC6107a = this.f22448n;
        if (abstractC6107a != null) {
            C7234l.m30615c(abstractC6107a);
            abstractC6107a.onCompletion();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
    public void onCompletion() {
        super.onCompletion();
        C1441g.f6854a.mo6765a("---setPlayCompletionCallback--onCompletion");
        m26731p();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        C7234l.m30617e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        mo21950x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
    public void onSurfaceAvailable(Surface surface) {
        RelativeLayout relativeLayout;
        C7234l.m30617e(surface, "surface");
        super.onSurfaceAvailable(surface);
        if (GSYVideoType.getRenderType() == 0 || (relativeLayout = this.mThumbImageViewLayout) == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.mThumbImageViewLayout.setVisibility(4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
    public boolean onSurfaceDestroyed(Surface surface) {
        C7234l.m30617e(surface, "surface");
        setDisplay(null);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
    public void onSurfaceUpdated(Surface surface) {
        C7234l.m30617e(surface, "surface");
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
        C7234l.m30617e(view, C6448am.f23976aE);
        C7234l.m30617e(motionEvent, "event");
        getLocationOnScreen(new int[2]);
        if (this.mIfCurrentIsFullscreen && motionEvent.getAction() == 0 && C3323f.m15249a()) {
            C1434a0 c1434a0 = C1434a0.f6846a;
            MarqueeView marqueeView = this.f22445k;
            C7234l.m30615c(marqueeView);
            if (c1434a0.mo6761a(marqueeView, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                MarqueeView marqueeView2 = this.f22445k;
                C7234l.m30615c(marqueeView2);
                if (marqueeView2.f22404p <= motionEvent.getX() && (adMsgEvent = this.f22435a) != null) {
                    C5446d.f20950a.mo21079b(this.mContext, adMsgEvent.getId());
                    C5352i.m23833k(this.mContext, adMsgEvent.getUrl(), adMsgEvent.getMsg());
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
        C7234l.m30617e(view, "oldF");
        C7234l.m30617e(viewGroup, "vp");
        super.resolveNormalVideoShow(view, viewGroup, gSYVideoPlayer);
        if (gSYVideoPlayer != null) {
            SmartPickVideo smartPickVideo = (SmartPickVideo) gSYVideoPlayer;
            this.f22441g = smartPickVideo.f22441g;
            this.f22440f = smartPickVideo.f22440f;
            String str = smartPickVideo.f22443i;
            this.f22443i = str;
            TextView textView = this.f22438d;
            if (textView != null) {
                textView.setText(str);
            }
            mo21948u(this.f22439e, this.mCache, this.mCachePath, this.mTitle);
        }
    }

    public final void setMCoverImage(ImageView imageView) {
        this.f22436b = imageView;
    }

    public final void setMCoverOriginUrl(String str) {
        this.f22437c = str;
    }

    public final void setMPlayCompletionCallback(AbstractC6107a abstractC6107a) {
        this.f22448n = abstractC6107a;
    }

    public final void setPlayCompletionCallback(AbstractC6107a abstractC6107a) {
        C7234l.m30617e(abstractC6107a, "callback");
        this.f22448n = abstractC6107a;
    }

    public final void setSourcePosition(int i) {
        TextView textView = this.f22438d;
        if (textView != null) {
            textView.setText(this.mContext.getString(R.string.standard_definition));
        }
        this.f22441g = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        C7234l.m30617e(view, "view");
        if (view != this.mThumbImageViewLayout || i == 0) {
            super.setViewShowState(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startPlayLogic() {
        try {
            if (this.mOriginUrl != null && isShowNetConfirm() && !C1425a.f6838i) {
                showWifiDialog();
                C1425a.f6838i = !C1425a.f6838i;
                return;
            }
        } catch (Exception e) {
            C1441g.f6854a.mo6765a(e.toString());
        }
        super.startPlayLogic();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        C7234l.m30617e(context, C6520d.f24300R);
        GSYBaseVideoPlayer startWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        Objects.requireNonNull(startWindowFullscreen, "null cannot be cast to non-null type com.limit.cache.ui.widget.SmartPickVideo");
        SmartPickVideo smartPickVideo = (SmartPickVideo) startWindowFullscreen;
        smartPickVideo.mo21932n(this.f22437c, this.f22447m);
        smartPickVideo.f22441g = this.f22441g;
        smartPickVideo.mListItemRect = this.mListItemRect;
        smartPickVideo.mListItemSize = this.mListItemSize;
        smartPickVideo.f22440f = this.f22440f;
        smartPickVideo.f22439e = this.f22439e;
        smartPickVideo.f22443i = this.f22443i;
        TextView textView = smartPickVideo.f22438d;
        C7234l.m30615c(textView);
        textView.setText(this.f22443i);
        return smartPickVideo;
    }

    /* renamed from: t */
    public final void mo21947t(long j) {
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
    public final boolean mo21948u(List<Quality> list, boolean z, File file, String str) {
        C7234l.m30617e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f22439e = list;
        if (this.f22441g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f22441g).getUrl(), z, file, str);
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
    public final boolean mo21949v(List<Quality> list, boolean z, File file, Map<String, String> map, String str) {
        C7234l.m30617e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(map, "mapHeadData");
        this.f22439e = list;
        mo21927g();
        if (this.f22441g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f22441g).getUrl(), z, file, map, str);
    }

    /* renamed from: x */
    public final void mo21950x() {
        TextView textView;
        int i;
        TextView textView2 = this.f22438d;
        if (textView2 != null) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (this.f22439e.size() > 1) {
                TextView textView3 = this.f22438d;
                if (textView3 != null) {
                    textView3.setClickable(true);
                }
                TextView textView4 = this.f22438d;
                if (textView4 != null) {
                    textView4.setTextColor(C0453b.m2466b(this.mContext, R.color.white));
                }
                textView = this.f22438d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_white8;
            } else {
                TextView textView5 = this.f22438d;
                if (textView5 != null) {
                    textView5.setClickable(false);
                }
                TextView textView6 = this.f22438d;
                if (textView6 != null) {
                    textView6.setTextColor(C0453b.m2466b(this.mContext, R.color.color_a7a8a8));
                }
                textView = this.f22438d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_grey8;
            }
            textView.setBackgroundResource(i);
        }
    }
}
