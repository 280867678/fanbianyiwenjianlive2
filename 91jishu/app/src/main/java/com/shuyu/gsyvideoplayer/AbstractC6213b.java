package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.just.agentweb.WebIndicator;
import com.shuyu.gsyvideoplayer.p357l.AbstractC6233b;
import com.shuyu.gsyvideoplayer.p357l.C6232a;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6237a;
import com.shuyu.gsyvideoplayer.p359n.C6246a;
import com.shuyu.gsyvideoplayer.p359n.C6248c;
import com.shuyu.gsyvideoplayer.p360o.AbstractC6249a;
import com.shuyu.gsyvideoplayer.p360o.AbstractC6250b;
import com.shuyu.gsyvideoplayer.p360o.AbstractC6251c;
import com.shuyu.gsyvideoplayer.p360o.C6254e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes.dex */
public abstract class AbstractC6213b implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, AbstractC6233b.AbstractC6234a, GSYVideoViewBridge {

    /* renamed from: a */
    protected Context f25140a;

    /* renamed from: b */
    protected HandlerC6222i f25141b;

    /* renamed from: c */
    protected Handler f25142c;

    /* renamed from: d */
    protected WeakReference<AbstractC6237a> f25143d;

    /* renamed from: e */
    protected WeakReference<AbstractC6237a> f25144e;

    /* renamed from: f */
    protected AbstractC6250b f25145f;

    /* renamed from: g */
    protected List<C6248c> f25146g;

    /* renamed from: i */
    protected AbstractC6251c f25148i;

    /* renamed from: j */
    protected AbstractC6233b f25149j;

    /* renamed from: m */
    protected int f25152m;

    /* renamed from: o */
    protected int f25154o;

    /* renamed from: r */
    protected boolean f25157r;

    /* renamed from: h */
    protected String f25147h = "";

    /* renamed from: k */
    protected int f25150k = 0;

    /* renamed from: l */
    protected int f25151l = 0;

    /* renamed from: n */
    protected int f25153n = -22;

    /* renamed from: p */
    protected int f25155p = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

    /* renamed from: q */
    protected boolean f25156q = false;

    /* renamed from: s */
    private Runnable f25158s = new RunnableC6221h();

    /* renamed from: com.shuyu.gsyvideoplayer.b$a */
    /* loaded from: classes.dex */
    class RunnableC6214a implements Runnable {
        RunnableC6214a() {
            AbstractC6213b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6213b.this.m5034d();
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onPrepared();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$b */
    /* loaded from: classes.dex */
    class RunnableC6215b implements Runnable {
        RunnableC6215b() {
            AbstractC6213b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6213b.this.m5034d();
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onAutoCompletion();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$c */
    /* loaded from: classes.dex */
    class RunnableC6216c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25161a;

        RunnableC6216c(int i) {
            AbstractC6213b.this = r1;
            this.f25161a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6237a listener;
            int i;
            if (AbstractC6213b.this.listener() != null) {
                int i2 = this.f25161a;
                AbstractC6213b abstractC6213b = AbstractC6213b.this;
                if (i2 > abstractC6213b.f25154o) {
                    listener = abstractC6213b.listener();
                    i = this.f25161a;
                } else {
                    listener = abstractC6213b.listener();
                    i = AbstractC6213b.this.f25154o;
                }
                listener.onBufferingUpdate(i);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$d */
    /* loaded from: classes.dex */
    class RunnableC6217d implements Runnable {
        RunnableC6217d() {
            AbstractC6213b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6213b.this.m5034d();
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onSeekComplete();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$e */
    /* loaded from: classes.dex */
    class RunnableC6218e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25164a;

        /* renamed from: b */
        final /* synthetic */ int f25165b;

        RunnableC6218e(int i, int i2) {
            AbstractC6213b.this = r1;
            this.f25164a = i;
            this.f25165b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6213b.this.m5034d();
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onError(this.f25164a, this.f25165b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$f */
    /* loaded from: classes.dex */
    class RunnableC6219f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25167a;

        /* renamed from: b */
        final /* synthetic */ int f25168b;

        RunnableC6219f(int i, int i2) {
            AbstractC6213b.this = r1;
            this.f25167a = i;
            this.f25168b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6213b abstractC6213b = AbstractC6213b.this;
            if (abstractC6213b.f25157r) {
                int i = this.f25167a;
                if (i == 701) {
                    abstractC6213b.m5023o();
                } else if (i == 702) {
                    abstractC6213b.m5034d();
                }
            }
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onInfo(this.f25167a, this.f25168b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$g */
    /* loaded from: classes.dex */
    class RunnableC6220g implements Runnable {
        RunnableC6220g() {
            AbstractC6213b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6213b.this.listener() != null) {
                AbstractC6213b.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.b$h */
    /* loaded from: classes.dex */
    public class RunnableC6221h implements Runnable {
        RunnableC6221h() {
            AbstractC6213b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6213b.this.f25143d != null) {
                Debuger.printfError("time out for error listener");
                AbstractC6213b.this.listener().onError(-192, -192);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$i */
    /* loaded from: classes.dex */
    public class HandlerC6222i extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        HandlerC6222i(Looper looper) {
            super(looper);
            AbstractC6213b.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                AbstractC6213b.this.m5028j(message);
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                AbstractC6213b.this.m5027k(message);
            } else {
                AbstractC6251c abstractC6251c = AbstractC6213b.this.f25148i;
                if (abstractC6251c != null) {
                    abstractC6251c.release();
                }
                AbstractC6233b abstractC6233b = AbstractC6213b.this.f25149j;
                if (abstractC6233b != null) {
                    abstractC6233b.release();
                }
                AbstractC6213b abstractC6213b = AbstractC6213b.this;
                abstractC6213b.f25154o = 0;
                abstractC6213b.m5025m(false);
                AbstractC6213b.this.m5034d();
            }
        }
    }

    /* renamed from: j */
    public void m5028j(Message message) {
        try {
            this.f25150k = 0;
            this.f25151l = 0;
            AbstractC6251c abstractC6251c = this.f25148i;
            if (abstractC6251c != null) {
                abstractC6251c.release();
            }
            this.f25148i = m5031g();
            AbstractC6233b m5032f = m5032f();
            this.f25149j = m5032f;
            if (m5032f != null) {
                m5032f.setCacheAvailableListener(this);
            }
            AbstractC6251c abstractC6251c2 = this.f25148i;
            if (abstractC6251c2 instanceof AbstractC6249a) {
                ((AbstractC6249a) abstractC6251c2).setPlayerInitSuccessListener(this.f25145f);
            }
            this.f25148i.initVideoPlayer(this.f25140a, message, this.f25146g, this.f25149j);
            m5025m(this.f25156q);
            IMediaPlayer mediaPlayer = this.f25148i.getMediaPlayer();
            mediaPlayer.setOnCompletionListener(this);
            mediaPlayer.setOnBufferingUpdateListener(this);
            mediaPlayer.setScreenOnWhilePlaying(true);
            mediaPlayer.setOnPreparedListener(this);
            mediaPlayer.setOnSeekCompleteListener(this);
            mediaPlayer.setOnErrorListener(this);
            mediaPlayer.setOnInfoListener(this);
            mediaPlayer.setOnVideoSizeChangedListener(this);
            mediaPlayer.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    public void m5027k(Message message) {
        AbstractC6251c abstractC6251c;
        if (message.obj == null || (abstractC6251c = this.f25148i) == null) {
            return;
        }
        abstractC6251c.releaseSurface();
    }

    /* renamed from: n */
    private void m5024n(Message message) {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.showDisplay(message);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b.AbstractC6234a
    /* renamed from: a */
    public void mo5010a(File file, String str, int i) {
        this.f25154o = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (m5032f() != null) {
            return m5032f().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        m5033e(context, file, str);
    }

    /* renamed from: d */
    protected void m5034d() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.f25157r) {
            this.f25142c.removeCallbacks(this.f25158s);
        }
    }

    /* renamed from: e */
    public void m5033e(Context context, File file, String str) {
        AbstractC6233b abstractC6233b = this.f25149j;
        if (abstractC6233b == null) {
            if (m5032f() == null) {
                return;
            }
            abstractC6233b = m5032f();
        }
        abstractC6233b.clearCache(context, file, str);
    }

    /* renamed from: f */
    protected AbstractC6233b m5032f() {
        return C6232a.m5012a();
    }

    /* renamed from: g */
    protected AbstractC6251c m5031g() {
        return C6254e.m4958a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f25151l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f25150k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f25152m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f25153n;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f25147h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6251c getPlayer() {
        return this.f25148i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.getVideoWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public void m5030h() {
        this.f25141b = new HandlerC6222i(Looper.getMainLooper());
        this.f25142c = new Handler();
    }

    /* renamed from: i */
    public void m5029i(Context context) {
        this.f25140a = context.getApplicationContext();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        AbstractC6233b abstractC6233b = this.f25149j;
        return abstractC6233b != null && abstractC6233b.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            return abstractC6251c.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    /* renamed from: l */
    protected void m5026l(Message message) {
        this.f25141b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6237a lastListener() {
        WeakReference<AbstractC6237a> weakReference = this.f25144e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6237a listener() {
        WeakReference<AbstractC6237a> weakReference = this.f25143d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: m */
    public void m5025m(boolean z) {
        this.f25156q = z;
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.setNeedMute(z);
        }
    }

    /* renamed from: o */
    protected void m5023o() {
        Debuger.printfError("startTimeOutBuffer");
        this.f25142c.postDelayed(this.f25158s, this.f25155p);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        this.f25142c.post(new RunnableC6216c(i));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f25142c.post(new RunnableC6215b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f25142c.post(new RunnableC6218e(i, i2));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f25142c.post(new RunnableC6219f(i, i2));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f25142c.post(new RunnableC6214a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f25142c.post(new RunnableC6217d());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f25150k = iMediaPlayer.getVideoWidth();
        this.f25151l = iMediaPlayer.getVideoHeight();
        this.f25142c.post(new RunnableC6220g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        prepare(str, map, z, f, z2, file, null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message message = new Message();
        message.what = 0;
        message.obj = new C6246a(str, map, z, f, z2, file, str2);
        m5026l(message);
        if (!this.f25157r) {
            return;
        }
        m5023o();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        m5026l(message);
        this.f25147h = "";
        this.f25153n = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m5026l(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f25151l = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f25150k = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m5024n(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(AbstractC6237a abstractC6237a) {
        if (abstractC6237a == null) {
            this.f25144e = null;
        } else {
            this.f25144e = new WeakReference<>(abstractC6237a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f25152m = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(AbstractC6237a abstractC6237a) {
        if (abstractC6237a == null) {
            this.f25143d = null;
        } else {
            this.f25143d = new WeakReference<>(abstractC6237a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f25153n = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f25147h = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.setSpeed(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.setSpeedPlaying(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        AbstractC6251c abstractC6251c = this.f25148i;
        if (abstractC6251c != null) {
            abstractC6251c.stop();
        }
    }
}
