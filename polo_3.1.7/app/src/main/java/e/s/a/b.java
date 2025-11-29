package e.s.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import e.s.a.e.b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: GSYVideoBaseManager.java */
/* loaded from: classes.dex */
public abstract class b implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, b.a, GSYVideoViewBridge {

    /* renamed from: a  reason: collision with root package name */
    public Context f11657a;

    /* renamed from: b  reason: collision with root package name */
    public i f11658b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f11659c;

    /* renamed from: d  reason: collision with root package name */
    public WeakReference<e.s.a.f.a> f11660d;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference<e.s.a.f.a> f11661e;

    /* renamed from: f  reason: collision with root package name */
    public List<e.s.a.g.c> f11662f;

    /* renamed from: h  reason: collision with root package name */
    public e.s.a.h.a f11664h;

    /* renamed from: i  reason: collision with root package name */
    public e.s.a.e.b f11665i;
    public int l;
    public int n;
    public boolean q;

    /* renamed from: g  reason: collision with root package name */
    public String f11663g = "";
    public int j = 0;
    public int k = 0;
    public int m = -22;
    public int o = 8000;
    public boolean p = false;
    public Runnable r = new h();

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a();
            if (b.this.listener() != null) {
                b.this.listener().onPrepared();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: e.s.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0122b implements Runnable {
        public RunnableC0122b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a();
            if (b.this.listener() != null) {
                b.this.listener().onAutoCompletion();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f11668b;

        public c(int i2) {
            this.f11668b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.listener() != null) {
                int i2 = this.f11668b;
                b bVar = b.this;
                if (i2 > bVar.n) {
                    bVar.listener().onBufferingUpdate(this.f11668b);
                } else {
                    bVar.listener().onBufferingUpdate(b.this.n);
                }
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a();
            if (b.this.listener() != null) {
                b.this.listener().onSeekComplete();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f11671b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f11672c;

        public e(int i2, int i3) {
            this.f11671b = i2;
            this.f11672c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a();
            if (b.this.listener() != null) {
                b.this.listener().onError(this.f11671b, this.f11672c);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f11674b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f11675c;

        public f(int i2, int i3) {
            this.f11674b = i2;
            this.f11675c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            if (bVar.q) {
                int i2 = this.f11674b;
                if (i2 == 701) {
                    bVar.e();
                } else if (i2 == 702) {
                    bVar.a();
                }
            }
            if (b.this.listener() != null) {
                b.this.listener().onInfo(this.f11674b, this.f11675c);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.listener() != null) {
                b.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f11660d != null) {
                Debuger.printfError("time out for error listener");
                b.this.listener().onError(-192, -192);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes.dex */
    public class i extends Handler {
        public i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 0) {
                b.this.a(message);
            } else if (i2 == 1) {
            } else {
                if (i2 == 2) {
                    e.s.a.h.a aVar = b.this.f11664h;
                    if (aVar != null) {
                        aVar.release();
                    }
                    e.s.a.e.b bVar = b.this.f11665i;
                    if (bVar != null) {
                        bVar.release();
                    }
                    b bVar2 = b.this;
                    bVar2.n = 0;
                    bVar2.a(false);
                    b.this.a();
                } else if (i2 == 3) {
                    b.this.b(message);
                }
            }
        }
    }

    public e.s.a.h.a c() {
        return e.s.a.h.c.a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (b() != null) {
            return b().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        a(context, file, str);
    }

    public void d() {
        this.f11658b = new i(Looper.getMainLooper());
        this.f11659c = new Handler();
    }

    public void e() {
        Debuger.printfError("startTimeOutBuffer");
        this.f11659c.postDelayed(this.r, this.o);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.j;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f11663g;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public e.s.a.h.a getPlayer() {
        return this.f11664h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        e.s.a.e.b bVar = this.f11665i;
        return bVar != null && bVar.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            return aVar.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public e.s.a.f.a lastListener() {
        WeakReference<e.s.a.f.a> weakReference = this.f11661e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public e.s.a.f.a listener() {
        WeakReference<e.s.a.f.a> weakReference = this.f11660d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i2) {
        this.f11659c.post(new c(i2));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f11659c.post(new RunnableC0122b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
        this.f11659c.post(new e(i2, i3));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
        this.f11659c.post(new f(i2, i3));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f11659c.post(new a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f11659c.post(new d());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i2, int i3, int i4, int i5) {
        this.j = iMediaPlayer.getVideoWidth();
        this.k = iMediaPlayer.getVideoHeight();
        this.f11659c.post(new g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f2, boolean z2, File file) {
        prepare(str, map, z, f2, z2, file, null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        c(message);
        this.f11663g = "";
        this.m = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        c(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i2) {
        this.k = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i2) {
        this.j = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(e.s.a.f.a aVar) {
        if (aVar == null) {
            this.f11661e = null;
        } else {
            this.f11661e = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i2) {
        this.l = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(e.s.a.f.a aVar) {
        if (aVar == null) {
            this.f11660d = null;
        } else {
            this.f11660d = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i2) {
        this.m = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f11663g = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f2, boolean z) {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.setSpeed(f2, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f2, boolean z) {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.setSpeedPlaying(f2, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.stop();
        }
    }

    public void a(Context context, @Nullable File file, @Nullable String str) {
        e.s.a.e.b bVar = this.f11665i;
        if (bVar != null) {
            bVar.clearCache(context, file, str);
        } else if (b() != null) {
            b().clearCache(context, file, str);
        }
    }

    public e.s.a.e.b b() {
        return e.s.a.e.a.a();
    }

    public void c(Message message) {
        this.f11658b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f2, boolean z2, File file, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new e.s.a.g.a(str, map, z, f2, z2, file, str2);
            c(message);
            if (this.q) {
                e();
            }
        }
    }

    public final void b(Message message) {
        e.s.a.h.a aVar;
        if (message.obj != null && (aVar = this.f11664h) != null) {
            aVar.releaseSurface();
        }
    }

    public final void d(Message message) {
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.showDisplay(message);
        }
    }

    @Override // e.s.a.e.b.a
    public void a(File file, String str, int i2) {
        this.n = i2;
    }

    public final void a(Message message) {
        try {
            this.j = 0;
            this.k = 0;
            if (this.f11664h != null) {
                this.f11664h.release();
            }
            this.f11664h = c();
            this.f11665i = b();
            if (this.f11665i != null) {
                this.f11665i.setCacheAvailableListener(this);
            }
            this.f11664h.initVideoPlayer(this.f11657a, message, this.f11662f, this.f11665i);
            a(this.p);
            IMediaPlayer mediaPlayer = this.f11664h.getMediaPlayer();
            mediaPlayer.setOnCompletionListener(this);
            mediaPlayer.setOnBufferingUpdateListener(this);
            mediaPlayer.setScreenOnWhilePlaying(true);
            mediaPlayer.setOnPreparedListener(this);
            mediaPlayer.setOnSeekCompleteListener(this);
            mediaPlayer.setOnErrorListener(this);
            mediaPlayer.setOnInfoListener(this);
            mediaPlayer.setOnVideoSizeChangedListener(this);
            mediaPlayer.prepareAsync();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.q) {
            this.f11659c.removeCallbacks(this.r);
        }
    }

    public void a(Context context) {
        this.f11657a = context.getApplicationContext();
    }

    public void a(boolean z) {
        this.p = z;
        e.s.a.h.a aVar = this.f11664h;
        if (aVar != null) {
            aVar.setNeedMute(z);
        }
    }
}
