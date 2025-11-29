package com.limit.cache.p342ui.widget;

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
import com.basics.frame.widget.C3341f;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.bean.Quality;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p340h.C5540q;
import com.limit.cache.p342ui.widget.C6144h;
import com.limit.cache.p342ui.widget.SmartPickVideo;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6237a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6547d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1452a0;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.widget.SmartPickVideo */
/* loaded from: classes.dex */
public final class SmartPickVideo extends NormalGSYVideoPlayer {

    /* renamed from: a */
    private AdMsgEvent f24587a;

    /* renamed from: b */
    private ImageView f24588b;

    /* renamed from: c */
    private String f24589c;

    /* renamed from: d */
    private TextView f24590d;

    /* renamed from: f */
    private int f24592f;

    /* renamed from: g */
    private int f24593g;

    /* renamed from: h */
    private int f24594h;

    /* renamed from: j */
    private C6223c f24596j;

    /* renamed from: k */
    private MarqueeView f24597k;

    /* renamed from: l */
    private boolean f24598l;

    /* renamed from: m */
    private int f24599m;

    /* renamed from: n */
    private AbstractC6134a f24600n;

    /* renamed from: e */
    private List<Quality> f24591e = new ArrayList();

    /* renamed from: i */
    private String f24595i = "标清";

    /* renamed from: o */
    private final AbstractC6237a f24601o = new C6135b();

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$a */
    /* loaded from: classes.dex */
    public interface AbstractC6134a {
        void onCompletion();
    }

    /* renamed from: com.limit.cache.ui.widget.SmartPickVideo$b */
    /* loaded from: classes.dex */
    public static final class C6135b implements AbstractC6237a {
        C6135b() {
            SmartPickVideo.this = r1;
        }

        /* renamed from: b */
        public static final void m5197b(SmartPickVideo smartPickVideo) {
            C7261l.m1863e(smartPickVideo, "this$0");
            smartPickVideo.m5207r();
            Toast.makeText(((GSYVideoView) smartPickVideo).mContext, "change Fail", 1).show();
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onAutoCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onBackFullscreen() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onBufferingUpdate(int i) {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onError(int i, int i2) {
            C6223c c6223c;
            SmartPickVideo smartPickVideo = SmartPickVideo.this;
            smartPickVideo.f24593g = smartPickVideo.f24594h;
            if (SmartPickVideo.this.f24596j != null && (c6223c = SmartPickVideo.this.f24596j) != null) {
                c6223c.releaseMediaPlayer();
            }
            final SmartPickVideo smartPickVideo2 = SmartPickVideo.this;
            smartPickVideo2.post(new Runnable() { // from class: com.limit.cache.ui.widget.f
                @Override // java.lang.Runnable
                public final void run() {
                    SmartPickVideo.C6135b.m5197b(smartPickVideo2);
                }
            });
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onInfo(int i, int i2) {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onPrepared() {
            if (SmartPickVideo.this.f24596j != null) {
                C6223c c6223c = SmartPickVideo.this.f24596j;
                C7261l.m1865c(c6223c);
                c6223c.start();
                C6223c c6223c2 = SmartPickVideo.this.f24596j;
                C7261l.m1865c(c6223c2);
                c6223c2.seekTo(SmartPickVideo.this.getCurrentPositionWhenPlaying());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onSeekComplete() {
            if (SmartPickVideo.this.f24596j != null) {
                C6223c m5020r = C6223c.m5020r();
                C7261l.m1864d(m5020r, "instance()");
                C6223c.m5021q(SmartPickVideo.this.f24596j);
                C6223c c6223c = SmartPickVideo.this.f24596j;
                C7261l.m1865c(c6223c);
                c6223c.setLastListener(m5020r.lastListener());
                C6223c c6223c2 = SmartPickVideo.this.f24596j;
                C7261l.m1865c(c6223c2);
                c6223c2.setListener(m5020r.listener());
                m5020r.setDisplay(null);
                Debuger.printfError(C7261l.m1857k("**** showDisplay onSeekComplete ***** ", ((GSYTextureRenderView) SmartPickVideo.this).mSurface));
                Debuger.printfError(C7261l.m1857k("**** showDisplay onSeekComplete isValid***** ", Boolean.valueOf(((GSYTextureRenderView) SmartPickVideo.this).mSurface.isValid())));
                C6223c c6223c3 = SmartPickVideo.this.f24596j;
                C7261l.m1865c(c6223c3);
                c6223c3.setDisplay(((GSYTextureRenderView) SmartPickVideo.this).mSurface);
                SmartPickVideo.this.changeUiToPlayingClear();
                SmartPickVideo.this.m5207r();
                m5020r.releaseMediaPlayer();
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onVideoPause() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
        public void onVideoResume() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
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
    private final void m5217h() {
    }

    /* renamed from: j */
    private final void m5215j() {
        View findViewById = findViewById(R.id.tv_quality_select);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f24590d = (TextView) findViewById;
        this.f24588b = (ImageView) findViewById(R.id.thumbImage);
        this.f24597k = (MarqueeView) findViewById(R.id.mMarquee);
        setShowPauseCover(true);
        TextView textView = this.f24590d;
        C7261l.m1865c(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.widget.d
            {
                SmartPickVideo.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartPickVideo.m5214k(SmartPickVideo.this, view);
            }
        });
    }

    /* renamed from: k */
    public static final void m5214k(SmartPickVideo smartPickVideo, View view) {
        C7261l.m1863e(smartPickVideo, "this$0");
        if (!smartPickVideo.mHadPlay || smartPickVideo.f24598l) {
            return;
        }
        smartPickVideo.m5200y();
    }

    /* renamed from: p */
    private final void m5209p() {
        C6223c c6223c = this.f24596j;
        if (c6223c != null) {
            C7261l.m1865c(c6223c);
            c6223c.releaseMediaPlayer();
            this.f24596j = null;
        }
    }

    /* renamed from: q */
    private final void m5208q(boolean z, File file, String str) {
        if (this.f24596j != null) {
            this.mCache = z;
            this.mCachePath = file;
            this.mOriginUrl = str;
            this.mUrl = str;
        }
    }

    /* renamed from: r */
    public final void m5207r() {
        this.f24598l = false;
        this.f24596j = null;
        String name = this.f24591e.get(this.f24593g).getName();
        String url = this.f24591e.get(this.f24593g).getUrl();
        this.f24595i = name;
        TextView textView = this.f24590d;
        if (textView != null) {
            textView.setText(name);
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7261l.m1865c(url);
        m5208q(z, file, url);
        m5217h();
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder();
        TextView textView2 = this.f24590d;
        C7261l.m1865c(textView2);
        sb.append((Object) textView2.getText());
        sb.append("切换成功");
        C1483z.m20581e(context, sb.toString());
    }

    /* renamed from: s */
    private final void m5206s(int i) {
        TextView textView;
        String name = this.f24591e.get(i).getName();
        if (this.f24593g == i) {
            C1483z.m20581e(getContext(), C7261l.m1857k("已经是 ", name));
            return;
        }
        int i2 = this.mCurrentState;
        if (i2 != 2 && i2 != 5) {
            return;
        }
        m5202w();
        String url = this.f24591e.get(i).getUrl();
        cancelProgressTimer();
        hideAllWidget();
        String str = this.mTitle;
        if (str != null && (textView = this.mTitleTextView) != null) {
            textView.setText(str);
        }
        this.f24594h = this.f24593g;
        this.f24598l = true;
        this.f24595i = name;
        TextView textView2 = this.f24590d;
        C7261l.m1865c(textView2);
        textView2.setText(name);
        this.f24593g = i;
        C6223c m5015w = C6223c.m5015w(this.f24601o);
        this.f24596j = m5015w;
        if (m5015w != null) {
            m5015w.m5029i(getContext().getApplicationContext());
        }
        boolean z = this.mCache;
        File file = this.mCachePath;
        C7261l.m1865c(url);
        m5208q(z, file, url);
        C6223c c6223c = this.f24596j;
        if (c6223c != null) {
            c6223c.prepare(this.mUrl, this.mMapHeadData, this.mLooping, this.mSpeed, this.mCache, this.mCachePath, null);
        }
        if (this.f24591e.size() <= 1) {
            return;
        }
        changeUiToPlayingBufferingShow();
    }

    /* renamed from: w */
    private final void m5202w() {
        m5217h();
    }

    /* renamed from: y */
    private final void m5200y() {
        if (!this.mHadPlay) {
            return;
        }
        Context context = this.mContext;
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        new C6144h((Activity) context, this.f24591e, this.f24595i, new C6144h.AbstractC6145a() { // from class: com.limit.cache.ui.widget.e
            {
                SmartPickVideo.this = this;
            }

            @Override // com.limit.cache.p342ui.widget.C6144h.AbstractC6145a
            /* renamed from: a */
            public final void mo5177a(int i) {
                SmartPickVideo.m5199z(SmartPickVideo.this, i);
            }
        }).m5178c(this.f24590d);
    }

    /* renamed from: z */
    public static final void m5199z(SmartPickVideo smartPickVideo, int i) {
        C7261l.m1863e(smartPickVideo, "this$0");
        smartPickVideo.m5206s(i);
    }

    /* renamed from: A */
    public final void m5225A() {
        C5540q.f23205a.m6964e();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        m5201x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        C7261l.m1863e(gSYBaseVideoPlayer, "from");
        C7261l.m1863e(gSYBaseVideoPlayer2, "to");
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        SmartPickVideo smartPickVideo = (SmartPickVideo) gSYBaseVideoPlayer;
        SmartPickVideo smartPickVideo2 = (SmartPickVideo) gSYBaseVideoPlayer2;
        smartPickVideo2.f24587a = smartPickVideo.f24587a;
        smartPickVideo2.f24597k = smartPickVideo.f24597k;
        smartPickVideo2.f24600n = smartPickVideo.f24600n;
        smartPickVideo2.m5218g();
    }

    /* renamed from: g */
    public final void m5218g() {
        if (ApplicationC5344b.f22811h.m14600i()) {
            return;
        }
        XBanner xBanner = (XBanner) findViewById(R$id.banner);
        AdData m7469a = C5379k.m7469a();
        C5378j.m7482f(xBanner, m7469a == null ? null : m7469a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public int getFullId() {
        return C6223c.f25174u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.NormalGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_cover;
    }

    public final ImageView getMCoverImage() {
        return this.f24588b;
    }

    public final String getMCoverOriginUrl() {
        return this.f24589c;
    }

    public final AbstractC6134a getMPlayCompletionCallback() {
        return this.f24600n;
    }

    /* renamed from: i */
    public final void m5216i() {
        if (ApplicationC5344b.f22811h.m14600i()) {
            MarqueeView marqueeView = this.f24597k;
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
        MarqueeView marqueeView2 = this.f24597k;
        if (marqueeView2 != null) {
            marqueeView2.setVisibility(0);
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        MarqueeView marqueeView3 = this.f24597k;
        C7261l.m1865c(marqueeView3);
        C5540q.m6963f(marqueeView3, true);
        XBanner xBanner2 = (XBanner) findViewById(i);
        AdData m7469a = C5379k.m7469a();
        C5378j.m7482f(xBanner2, m7469a == null ? null : m7469a.getC_video(), 1);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        C7261l.m1863e(context, C6547d.f26461R);
        super.init(context);
        m5215j();
    }

    /* renamed from: n */
    public final void m5211n(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.f24589c = str;
            this.f24599m = i;
            C1445c.f6845a.m20704d(this.f24588b, str, new C3779i());
        }
    }

    /* renamed from: o */
    public final void m5210o(AdMsgEvent adMsgEvent) {
        this.f24587a = adMsgEvent;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
    public void onAutoCompletion() {
        super.onAutoCompletion();
        C1459g.f6860a.m20683a("---setPlayCompletionCallback---onAutoCompletion");
        m5209p();
        AbstractC6134a abstractC6134a = this.f24600n;
        if (abstractC6134a != null) {
            C7261l.m1865c(abstractC6134a);
            abstractC6134a.onCompletion();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
    public void onCompletion() {
        super.onCompletion();
        C1459g.f6860a.m20683a("---setPlayCompletionCallback--onCompletion");
        m5209p();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        C7261l.m1863e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        m5201x();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c
    public void onSurfaceAvailable(Surface surface) {
        RelativeLayout relativeLayout;
        C7261l.m1863e(surface, "surface");
        super.onSurfaceAvailable(surface);
        if (GSYVideoType.getRenderType() == 0 || (relativeLayout = this.mThumbImageViewLayout) == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.mThumbImageViewLayout.setVisibility(4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c
    public boolean onSurfaceDestroyed(Surface surface) {
        C7261l.m1863e(surface, "surface");
        setDisplay(null);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c
    public void onSurfaceUpdated(Surface surface) {
        C7261l.m1863e(surface, "surface");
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
        C7261l.m1863e(view, C6475am.f26137aE);
        C7261l.m1863e(motionEvent, "event");
        getLocationOnScreen(new int[2]);
        if (this.mIfCurrentIsFullscreen && motionEvent.getAction() == 0 && C3341f.m14558a()) {
            C1452a0 c1452a0 = C1452a0.f6852a;
            MarqueeView marqueeView = this.f24597k;
            C7261l.m1865c(marqueeView);
            if (c1452a0.m20690a(marqueeView, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                MarqueeView marqueeView2 = this.f24597k;
                C7261l.m1865c(marqueeView2);
                if (marqueeView2.f24556p <= motionEvent.getX() && (adMsgEvent = this.f24587a) != null) {
                    C5472d.f23102a.m7111b(this.mContext, adMsgEvent.getId());
                    C5377i.m7503k(this.mContext, adMsgEvent.getUrl(), adMsgEvent.getMsg());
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
        C7261l.m1863e(view, "oldF");
        C7261l.m1863e(viewGroup, "vp");
        super.resolveNormalVideoShow(view, viewGroup, gSYVideoPlayer);
        if (gSYVideoPlayer != null) {
            SmartPickVideo smartPickVideo = (SmartPickVideo) gSYVideoPlayer;
            this.f24593g = smartPickVideo.f24593g;
            this.f24592f = smartPickVideo.f24592f;
            String str = smartPickVideo.f24595i;
            this.f24595i = str;
            TextView textView = this.f24590d;
            if (textView != null) {
                textView.setText(str);
            }
            m5204u(this.f24591e, this.mCache, this.mCachePath, this.mTitle);
        }
    }

    public final void setMCoverImage(ImageView imageView) {
        this.f24588b = imageView;
    }

    public final void setMCoverOriginUrl(String str) {
        this.f24589c = str;
    }

    public final void setMPlayCompletionCallback(AbstractC6134a abstractC6134a) {
        this.f24600n = abstractC6134a;
    }

    public final void setPlayCompletionCallback(AbstractC6134a abstractC6134a) {
        C7261l.m1863e(abstractC6134a, "callback");
        this.f24600n = abstractC6134a;
    }

    public final void setSourcePosition(int i) {
        TextView textView = this.f24590d;
        if (textView != null) {
            textView.setText(this.mContext.getString(R.string.standard_definition));
        }
        this.f24593g = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        C7261l.m1863e(view, "view");
        if (view != this.mThumbImageViewLayout || i == 0) {
            super.setViewShowState(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startPlayLogic() {
        try {
            if (this.mOriginUrl != null && isShowNetConfirm() && !C1443a.f6844i) {
                showWifiDialog();
                C1443a.f6844i = !C1443a.f6844i;
                return;
            }
        } catch (Exception e) {
            C1459g.f6860a.m20683a(e.toString());
        }
        super.startPlayLogic();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        C7261l.m1863e(context, C6547d.f26461R);
        GSYBaseVideoPlayer startWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        Objects.requireNonNull(startWindowFullscreen, "null cannot be cast to non-null type com.limit.cache.ui.widget.SmartPickVideo");
        SmartPickVideo smartPickVideo = (SmartPickVideo) startWindowFullscreen;
        smartPickVideo.m5211n(this.f24589c, this.f24599m);
        smartPickVideo.f24593g = this.f24593g;
        smartPickVideo.mListItemRect = this.mListItemRect;
        smartPickVideo.mListItemSize = this.mListItemSize;
        smartPickVideo.f24592f = this.f24592f;
        smartPickVideo.f24591e = this.f24591e;
        smartPickVideo.f24595i = this.f24595i;
        TextView textView = smartPickVideo.f24590d;
        C7261l.m1865c(textView);
        textView.setText(this.f24595i);
        return smartPickVideo;
    }

    /* renamed from: t */
    public final void m5205t(long j) {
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
    public final boolean m5204u(List<Quality> list, boolean z, File file, String str) {
        C7261l.m1863e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f24591e = list;
        if (this.f24593g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f24593g).getUrl(), z, file, str);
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
    public final boolean m5203v(List<Quality> list, boolean z, File file, Map<String, String> map, String str) {
        C7261l.m1863e(list, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(map, "mapHeadData");
        this.f24591e = list;
        m5218g();
        if (this.f24593g >= list.size()) {
            return false;
        }
        return setUp(list.get(this.f24593g).getUrl(), z, file, map, str);
    }

    /* renamed from: x */
    public final void m5201x() {
        TextView textView;
        int i;
        TextView textView2 = this.f24590d;
        if (textView2 != null) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (this.f24591e.size() > 1) {
                TextView textView3 = this.f24590d;
                if (textView3 != null) {
                    textView3.setClickable(true);
                }
                TextView textView4 = this.f24590d;
                if (textView4 != null) {
                    textView4.setTextColor(C0464b.m24647b(this.mContext, R.color.white));
                }
                textView = this.f24590d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_white8;
            } else {
                TextView textView5 = this.f24590d;
                if (textView5 != null) {
                    textView5.setClickable(false);
                }
                TextView textView6 = this.f24590d;
                if (textView6 != null) {
                    textView6.setTextColor(C0464b.m24647b(this.mContext, R.color.color_a7a8a8));
                }
                textView = this.f24590d;
                if (textView == null) {
                    return;
                }
                i = R.drawable.bg_trans_corner_grey8;
            }
            textView.setBackgroundResource(i);
        }
    }
}
