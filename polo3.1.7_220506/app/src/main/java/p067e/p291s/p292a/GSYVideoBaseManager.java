package p067e.p291s.p292a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import p067e.p291s.p292a.p294e.CacheFactory;
import p067e.p291s.p292a.p294e.ICacheManager;
import p067e.p291s.p292a.p295f.GSYMediaPlayerListener;
import p067e.p291s.p292a.p296g.GSYModel;
import p067e.p291s.p292a.p296g.VideoOptionModel;
import p067e.p291s.p292a.p297h.IPlayerManager;
import p067e.p291s.p292a.p297h.PlayerFactory;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: e.s.a.b */
/* loaded from: classes.dex */
public abstract class GSYVideoBaseManager implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, ICacheManager.AbstractC4777a, GSYVideoViewBridge {

    /* renamed from: a */
    public Context f17415a;

    /* renamed from: b */
    public HandlerC4776i f17416b;

    /* renamed from: c */
    public Handler f17417c;

    /* renamed from: d */
    public WeakReference<GSYMediaPlayerListener> f17418d;

    /* renamed from: e */
    public WeakReference<GSYMediaPlayerListener> f17419e;

    /* renamed from: f */
    public List<VideoOptionModel> f17420f;

    /* renamed from: h */
    public IPlayerManager f17422h;

    /* renamed from: i */
    public ICacheManager f17423i;

    /* renamed from: l */
    public int f17426l;

    /* renamed from: n */
    public int f17428n;

    /* renamed from: q */
    public boolean f17431q;

    /* renamed from: g */
    public String f17421g = "";

    /* renamed from: j */
    public int f17424j = 0;

    /* renamed from: k */
    public int f17425k = 0;

    /* renamed from: m */
    public int f17427m = -22;

    /* renamed from: o */
    public int f17429o = 8000;

    /* renamed from: p */
    public boolean f17430p = false;

    /* renamed from: r */
    public Runnable f17432r = new RunnableC4775h();

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$a */
    /* loaded from: classes.dex */
    public class RunnableC4768a implements Runnable {
        public RunnableC4768a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoBaseManager.this.m4701a();
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onPrepared();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$b */
    /* loaded from: classes.dex */
    public class RunnableC4769b implements Runnable {
        public RunnableC4769b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoBaseManager.this.m4701a();
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onAutoCompletion();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$c */
    /* loaded from: classes.dex */
    public class RunnableC4770c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f17435b;

        public RunnableC4770c(int i) {
            this.f17435b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.listener() != null) {
                int i = this.f17435b;
                GSYVideoBaseManager bVar = GSYVideoBaseManager.this;
                if (i > bVar.f17428n) {
                    bVar.listener().onBufferingUpdate(this.f17435b);
                } else {
                    bVar.listener().onBufferingUpdate(GSYVideoBaseManager.this.f17428n);
                }
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$d */
    /* loaded from: classes.dex */
    public class RunnableC4771d implements Runnable {
        public RunnableC4771d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoBaseManager.this.m4701a();
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onSeekComplete();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$e */
    /* loaded from: classes.dex */
    public class RunnableC4772e implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f17438b;

        /* renamed from: c */
        public final /* synthetic */ int f17439c;

        public RunnableC4772e(int i, int i2) {
            this.f17438b = i;
            this.f17439c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoBaseManager.this.m4701a();
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onError(this.f17438b, this.f17439c);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$f */
    /* loaded from: classes.dex */
    public class RunnableC4773f implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f17441b;

        /* renamed from: c */
        public final /* synthetic */ int f17442c;

        public RunnableC4773f(int i, int i2) {
            this.f17441b = i;
            this.f17442c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoBaseManager bVar = GSYVideoBaseManager.this;
            if (bVar.f17431q) {
                int i = this.f17441b;
                if (i == 701) {
                    bVar.m4688e();
                } else if (i == 702) {
                    bVar.m4701a();
                }
            }
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onInfo(this.f17441b, this.f17442c);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$g */
    /* loaded from: classes.dex */
    public class RunnableC4774g implements Runnable {
        public RunnableC4774g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$h */
    /* loaded from: classes.dex */
    public class RunnableC4775h implements Runnable {
        public RunnableC4775h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.f17418d != null) {
                Debuger.printfError("time out for error listener");
                GSYVideoBaseManager.this.listener().onError(-192, -192);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$i */
    /* loaded from: classes.dex */
    public class HandlerC4776i extends Handler {
        public HandlerC4776i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                GSYVideoBaseManager.this.m4698a(message);
            } else if (i == 1) {
            } else {
                if (i == 2) {
                    IPlayerManager aVar = GSYVideoBaseManager.this.f17422h;
                    if (aVar != null) {
                        aVar.release();
                    }
                    ICacheManager bVar = GSYVideoBaseManager.this.f17423i;
                    if (bVar != null) {
                        bVar.release();
                    }
                    GSYVideoBaseManager bVar2 = GSYVideoBaseManager.this;
                    bVar2.f17428n = 0;
                    bVar2.m4696a(false);
                    GSYVideoBaseManager.this.m4701a();
                } else if (i == 3) {
                    GSYVideoBaseManager.this.m4694b(message);
                }
            }
        }
    }

    /* renamed from: c */
    public IPlayerManager m4692c() {
        return PlayerFactory.m4633a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (m4695b() != null) {
            return m4695b().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        m4699a(context, file, str);
    }

    /* renamed from: d */
    public void m4690d() {
        this.f17416b = new HandlerC4776i(Looper.getMainLooper());
        this.f17417c = new Handler();
    }

    /* renamed from: e */
    public void m4688e() {
        Debuger.printfError("startTimeOutBuffer");
        this.f17417c.postDelayed(this.f17432r, this.f17429o);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f17425k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f17424j;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f17426l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f17427m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f17421g;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public IPlayerManager getPlayer() {
        return this.f17422h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        ICacheManager bVar = this.f17423i;
        return bVar != null && bVar.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            return aVar.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public GSYMediaPlayerListener lastListener() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f17419e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public GSYMediaPlayerListener listener() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f17418d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        this.f17417c.post(new RunnableC4770c(i));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f17417c.post(new RunnableC4769b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f17417c.post(new RunnableC4772e(i, i2));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f17417c.post(new RunnableC4773f(i, i2));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f17417c.post(new RunnableC4768a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f17417c.post(new RunnableC4771d());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f17424j = iMediaPlayer.getVideoWidth();
        this.f17425k = iMediaPlayer.getVideoHeight();
        this.f17417c.post(new RunnableC4774g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        prepare(str, map, z, f, z2, file, null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        m4691c(message);
        this.f17421g = "";
        this.f17427m = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m4691c(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f17425k = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f17424j = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m4689d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f17419e = null;
        } else {
            this.f17419e = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f17426l = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f17418d = null;
        } else {
            this.f17418d = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f17427m = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f17421g = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.setSpeed(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.setSpeedPlaying(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.stop();
        }
    }

    /* renamed from: a */
    public void m4699a(Context context, @Nullable File file, @Nullable String str) {
        ICacheManager bVar = this.f17423i;
        if (bVar != null) {
            bVar.clearCache(context, file, str);
        } else if (m4695b() != null) {
            m4695b().clearCache(context, file, str);
        }
    }

    /* renamed from: b */
    public ICacheManager m4695b() {
        return CacheFactory.m4684a();
    }

    /* renamed from: c */
    public void m4691c(Message message) {
        this.f17416b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new GSYModel(str, map, z, f, z2, file, str2);
            m4691c(message);
            if (this.f17431q) {
                m4688e();
            }
        }
    }

    /* renamed from: b */
    public final void m4694b(Message message) {
        IPlayerManager aVar;
        if (message.obj != null && (aVar = this.f17422h) != null) {
            aVar.releaseSurface();
        }
    }

    /* renamed from: d */
    public final void m4689d(Message message) {
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.showDisplay(message);
        }
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager.AbstractC4777a
    /* renamed from: a */
    public void mo4682a(File file, String str, int i) {
        this.f17428n = i;
    }

    /* renamed from: a */
    public final void m4698a(Message message) {
        try {
            this.f17424j = 0;
            this.f17425k = 0;
            if (this.f17422h != null) {
                this.f17422h.release();
            }
            this.f17422h = m4692c();
            this.f17423i = m4695b();
            if (this.f17423i != null) {
                this.f17423i.setCacheAvailableListener(this);
            }
            this.f17422h.initVideoPlayer(this.f17415a, message, this.f17420f, this.f17423i);
            m4696a(this.f17430p);
            IMediaPlayer mediaPlayer = this.f17422h.getMediaPlayer();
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

    /* renamed from: a */
    public void m4701a() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.f17431q) {
            this.f17417c.removeCallbacks(this.f17432r);
        }
    }

    /* renamed from: a */
    public void m4700a(Context context) {
        this.f17415a = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m4696a(boolean z) {
        this.f17430p = z;
        IPlayerManager aVar = this.f17422h;
        if (aVar != null) {
            aVar.setNeedMute(z);
        }
    }
}
