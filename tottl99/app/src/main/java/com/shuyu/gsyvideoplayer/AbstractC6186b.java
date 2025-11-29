package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.just.agentweb.WebIndicator;
import com.shuyu.gsyvideoplayer.p358l.AbstractC6206b;
import com.shuyu.gsyvideoplayer.p358l.C6205a;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6210a;
import com.shuyu.gsyvideoplayer.p360n.C6219a;
import com.shuyu.gsyvideoplayer.p360n.C6221c;
import com.shuyu.gsyvideoplayer.p361o.AbstractC6222a;
import com.shuyu.gsyvideoplayer.p361o.AbstractC6223b;
import com.shuyu.gsyvideoplayer.p361o.AbstractC6224c;
import com.shuyu.gsyvideoplayer.p361o.C6227e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes.dex */
public abstract class AbstractC6186b implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, AbstractC6206b.AbstractC6207a, GSYVideoViewBridge {

    /* renamed from: a */
    protected Context f22988a;

    /* renamed from: b */
    protected HandlerC6195i f22989b;

    /* renamed from: c */
    protected Handler f22990c;

    /* renamed from: d */
    protected WeakReference<AbstractC6210a> f22991d;

    /* renamed from: e */
    protected WeakReference<AbstractC6210a> f22992e;

    /* renamed from: f */
    protected AbstractC6223b f22993f;

    /* renamed from: g */
    protected List<C6221c> f22994g;

    /* renamed from: i */
    protected AbstractC6224c f22996i;

    /* renamed from: j */
    protected AbstractC6206b f22997j;

    /* renamed from: m */
    protected int f23000m;

    /* renamed from: o */
    protected int f23002o;

    /* renamed from: r */
    protected boolean f23005r;

    /* renamed from: h */
    protected String f22995h = "";

    /* renamed from: k */
    protected int f22998k = 0;

    /* renamed from: l */
    protected int f22999l = 0;

    /* renamed from: n */
    protected int f23001n = -22;

    /* renamed from: p */
    protected int f23003p = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

    /* renamed from: q */
    protected boolean f23004q = false;

    /* renamed from: s */
    private Runnable f23006s = new RunnableC6194h();

    /* renamed from: com.shuyu.gsyvideoplayer.b$a */
    /* loaded from: classes.dex */
    class RunnableC6187a implements Runnable {
        RunnableC6187a() {
            AbstractC6186b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6186b.this.mo22465d();
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onPrepared();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$b */
    /* loaded from: classes.dex */
    class RunnableC6188b implements Runnable {
        RunnableC6188b() {
            AbstractC6186b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6186b.this.mo22465d();
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onAutoCompletion();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$c */
    /* loaded from: classes.dex */
    class RunnableC6189c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f23009a;

        RunnableC6189c(int i) {
            AbstractC6186b.this = r1;
            this.f23009a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6210a listener;
            int i;
            if (AbstractC6186b.this.listener() != null) {
                int i2 = this.f23009a;
                AbstractC6186b abstractC6186b = AbstractC6186b.this;
                if (i2 > abstractC6186b.f23002o) {
                    listener = abstractC6186b.listener();
                    i = this.f23009a;
                } else {
                    listener = abstractC6186b.listener();
                    i = AbstractC6186b.this.f23002o;
                }
                listener.onBufferingUpdate(i);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$d */
    /* loaded from: classes.dex */
    class RunnableC6190d implements Runnable {
        RunnableC6190d() {
            AbstractC6186b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6186b.this.mo22465d();
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onSeekComplete();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$e */
    /* loaded from: classes.dex */
    class RunnableC6191e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f23012a;

        /* renamed from: b */
        final /* synthetic */ int f23013b;

        RunnableC6191e(int i, int i2) {
            AbstractC6186b.this = r1;
            this.f23012a = i;
            this.f23013b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6186b.this.mo22465d();
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onError(this.f23012a, this.f23013b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$f */
    /* loaded from: classes.dex */
    class RunnableC6192f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f23015a;

        /* renamed from: b */
        final /* synthetic */ int f23016b;

        RunnableC6192f(int i, int i2) {
            AbstractC6186b.this = r1;
            this.f23015a = i;
            this.f23016b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6186b abstractC6186b = AbstractC6186b.this;
            if (abstractC6186b.f23005r) {
                int i = this.f23015a;
                if (i == 701) {
                    abstractC6186b.mo22493o();
                } else if (i == 702) {
                    abstractC6186b.mo22465d();
                }
            }
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onInfo(this.f23015a, this.f23016b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$g */
    /* loaded from: classes.dex */
    class RunnableC6193g implements Runnable {
        RunnableC6193g() {
            AbstractC6186b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6186b.this.listener() != null) {
                AbstractC6186b.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.b$h */
    /* loaded from: classes.dex */
    public class RunnableC6194h implements Runnable {
        RunnableC6194h() {
            AbstractC6186b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6186b.this.f22991d != null) {
                Debuger.printfError("time out for error listener");
                AbstractC6186b.this.listener().onError(-192, -192);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$i */
    /* loaded from: classes.dex */
    public class HandlerC6195i extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        HandlerC6195i(Looper looper) {
            super(looper);
            AbstractC6186b.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                AbstractC6186b.this.m26980j(message);
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                AbstractC6186b.this.m26981k(message);
            } else {
                AbstractC6224c abstractC6224c = AbstractC6186b.this.f22996i;
                if (abstractC6224c != null) {
                    abstractC6224c.release();
                }
                AbstractC6206b abstractC6206b = AbstractC6186b.this.f22997j;
                if (abstractC6206b != null) {
                    abstractC6206b.release();
                }
                AbstractC6186b abstractC6186b = AbstractC6186b.this;
                abstractC6186b.f23002o = 0;
                abstractC6186b.mo22492m(false);
                AbstractC6186b.this.mo22465d();
            }
        }
    }

    /* renamed from: j */
    public void m26980j(Message message) {
        try {
            this.f22998k = 0;
            this.f22999l = 0;
            AbstractC6224c abstractC6224c = this.f22996i;
            if (abstractC6224c != null) {
                abstractC6224c.release();
            }
            this.f22996i = mo22468g();
            AbstractC6206b mo22467f = mo22467f();
            this.f22997j = mo22467f;
            if (mo22467f != null) {
                mo22467f.setCacheAvailableListener(this);
            }
            AbstractC6224c abstractC6224c2 = this.f22996i;
            if (abstractC6224c2 instanceof AbstractC6222a) {
                ((AbstractC6222a) abstractC6224c2).setPlayerInitSuccessListener(this.f22993f);
            }
            this.f22996i.initVideoPlayer(this.f22988a, message, this.f22994g, this.f22997j);
            mo22492m(this.f23004q);
            IMediaPlayer mediaPlayer = this.f22996i.getMediaPlayer();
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
    public void m26981k(Message message) {
        AbstractC6224c abstractC6224c;
        if (message.obj == null || (abstractC6224c = this.f22996i) == null) {
            return;
        }
        abstractC6224c.releaseSurface();
    }

    /* renamed from: n */
    private void m26982n(Message message) {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.showDisplay(message);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b.AbstractC6207a
    /* renamed from: a */
    public void mo22462a(File file, String str, int i) {
        this.f23002o = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (mo22467f() != null) {
            return mo22467f().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        mo22466e(context, file, str);
    }

    /* renamed from: d */
    protected void mo22465d() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.f23005r) {
            this.f22990c.removeCallbacks(this.f23006s);
        }
    }

    /* renamed from: e */
    public void mo22466e(Context context, File file, String str) {
        AbstractC6206b abstractC6206b = this.f22997j;
        if (abstractC6206b == null) {
            if (mo22467f() == null) {
                return;
            }
            abstractC6206b = mo22467f();
        }
        abstractC6206b.clearCache(context, file, str);
    }

    /* renamed from: f */
    protected AbstractC6206b mo22467f() {
        return C6205a.m27001a();
    }

    /* renamed from: g */
    protected AbstractC6224c mo22468g() {
        return C6227e.m27078a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f22999l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f22998k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f23000m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f23001n;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f22995h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6224c getPlayer() {
        return this.f22996i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.getVideoWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public void mo22484h() {
        this.f22989b = new HandlerC6195i(Looper.getMainLooper());
        this.f22990c = new Handler();
    }

    /* renamed from: i */
    public void mo22485i(Context context) {
        this.f22988a = context.getApplicationContext();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        AbstractC6206b abstractC6206b = this.f22997j;
        return abstractC6206b != null && abstractC6206b.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            return abstractC6224c.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    /* renamed from: l */
    protected void mo22489l(Message message) {
        this.f22989b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6210a lastListener() {
        WeakReference<AbstractC6210a> weakReference = this.f22992e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6210a listener() {
        WeakReference<AbstractC6210a> weakReference = this.f22991d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: m */
    public void mo22492m(boolean z) {
        this.f23004q = z;
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.setNeedMute(z);
        }
    }

    /* renamed from: o */
    protected void mo22493o() {
        Debuger.printfError("startTimeOutBuffer");
        this.f22990c.postDelayed(this.f23006s, this.f23003p);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        this.f22990c.post(new RunnableC6189c(i));
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f22990c.post(new RunnableC6188b());
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f22990c.post(new RunnableC6191e(i, i2));
        return true;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f22990c.post(new RunnableC6192f(i, i2));
        return false;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f22990c.post(new RunnableC6187a());
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f22990c.post(new RunnableC6190d());
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f22998k = iMediaPlayer.getVideoWidth();
        this.f22999l = iMediaPlayer.getVideoHeight();
        this.f22990c.post(new RunnableC6193g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.pause();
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
        message.obj = new C6219a(str, map, z, f, z2, file, str2);
        mo22489l(message);
        if (!this.f23005r) {
            return;
        }
        mo22493o();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        mo22489l(message);
        this.f22995h = "";
        this.f23001n = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        mo22489l(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f22999l = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f22998k = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m26982n(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(AbstractC6210a abstractC6210a) {
        if (abstractC6210a == null) {
            this.f22992e = null;
        } else {
            this.f22992e = new WeakReference<>(abstractC6210a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f23000m = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(AbstractC6210a abstractC6210a) {
        if (abstractC6210a == null) {
            this.f22991d = null;
        } else {
            this.f22991d = new WeakReference<>(abstractC6210a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f23001n = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f22995h = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.setSpeed(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.setSpeedPlaying(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        AbstractC6224c abstractC6224c = this.f22996i;
        if (abstractC6224c != null) {
            abstractC6224c.stop();
        }
    }
}
