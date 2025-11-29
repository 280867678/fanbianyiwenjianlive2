package tencent.p670uq;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import tencent.p732wq.ICacheManager;
import tencent.p732wq.ProxyCacheManager;
import tencent.p763xq.GSYMediaPlayerListener;
import tencent.p794yq.GSYModel;
import tencent.p825zq.IPlayerManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tencent.uq.b */
/* loaded from: classes.dex */
public abstract class GSYVideoBaseManager implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, ICacheManager.AbstractC6303a, GSYVideoViewBridge {

    /* renamed from: a */
    public Context f21549a;

    /* renamed from: b */
    public HandlerC5658i f21550b;

    /* renamed from: c */
    public Handler f21551c;

    /* renamed from: d */
    public WeakReference<GSYMediaPlayerListener> f21552d;

    /* renamed from: e */
    public WeakReference<GSYMediaPlayerListener> f21553e;

    /* renamed from: g */
    public IPlayerManager f21555g;

    /* renamed from: h */
    public ICacheManager f21556h;

    /* renamed from: k */
    public int f21559k;

    /* renamed from: m */
    public int f21561m;

    /* renamed from: f */
    public String f21554f = "";

    /* renamed from: i */
    public int f21557i = 0;

    /* renamed from: j */
    public int f21558j = 0;

    /* renamed from: l */
    public int f21560l = -22;

    /* renamed from: n */
    public boolean f21562n = false;

    /* renamed from: o */
    public Runnable f21563o = new RunnableC5657h();

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$a */
    /* loaded from: classes.dex */
    public class RunnableC5650a implements Runnable {
        public RunnableC5650a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(GSYVideoBaseManager.this);
            Debuger.printfError("cancelTimeOutBuffer");
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onPrepared();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$b */
    /* loaded from: classes.dex */
    public class RunnableC5651b implements Runnable {
        public RunnableC5651b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(GSYVideoBaseManager.this);
            Debuger.printfError("cancelTimeOutBuffer");
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onAutoCompletion();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$c */
    /* loaded from: classes.dex */
    public class RunnableC5652c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f21564a;

        public RunnableC5652c(int i) {
            this.f21564a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.listener() != null) {
                int i = this.f21564a;
                GSYVideoBaseManager bVar = GSYVideoBaseManager.this;
                if (i > bVar.f21561m) {
                    bVar.listener().onBufferingUpdate(this.f21564a);
                } else {
                    bVar.listener().onBufferingUpdate(GSYVideoBaseManager.this.f21561m);
                }
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$d */
    /* loaded from: classes.dex */
    public class RunnableC5653d implements Runnable {
        public RunnableC5653d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(GSYVideoBaseManager.this);
            Debuger.printfError("cancelTimeOutBuffer");
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onSeekComplete();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$e */
    /* loaded from: classes.dex */
    public class RunnableC5654e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f21565a;

        /* renamed from: b */
        public final /* synthetic */ int f21566b;

        public RunnableC5654e(int i, int i2) {
            this.f21565a = i;
            this.f21566b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(GSYVideoBaseManager.this);
            Debuger.printfError("cancelTimeOutBuffer");
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onError(this.f21565a, this.f21566b);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$f */
    /* loaded from: classes.dex */
    public class RunnableC5655f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f21567a;

        /* renamed from: b */
        public final /* synthetic */ int f21568b;

        public RunnableC5655f(int i, int i2) {
            this.f21567a = i;
            this.f21568b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(GSYVideoBaseManager.this);
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onInfo(this.f21567a, this.f21568b);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$g */
    /* loaded from: classes.dex */
    public class RunnableC5656g implements Runnable {
        public RunnableC5656g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.listener() != null) {
                GSYVideoBaseManager.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$h */
    /* loaded from: classes.dex */
    public class RunnableC5657h implements Runnable {
        public RunnableC5657h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.f21552d != null) {
                Debuger.printfError("time out for error listener");
                GSYVideoBaseManager.this.listener().onError(-192, -192);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: tencent.uq.b$i */
    /* loaded from: classes.dex */
    public class HandlerC5658i extends Handler {
        public HandlerC5658i(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0083 A[Catch: Exception -> 0x00c8, TryCatch #2 {Exception -> 0x00c8, blocks: (B:24:0x0052, B:26:0x005a, B:27:0x005d, B:29:0x0061, B:31:0x0066, B:33:0x0070, B:35:0x0075, B:37:0x0079, B:39:0x0083, B:40:0x0086, B:42:0x008c, B:43:0x0091, B:45:0x00a2, B:46:0x00a5), top: B:51:0x0052, inners: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[Catch: Exception -> 0x00c8, TryCatch #2 {Exception -> 0x00c8, blocks: (B:24:0x0052, B:26:0x005a, B:27:0x005d, B:29:0x0061, B:31:0x0066, B:33:0x0070, B:35:0x0075, B:37:0x0079, B:39:0x0083, B:40:0x0086, B:42:0x008c, B:43:0x0091, B:45:0x00a2, B:46:0x00a5), top: B:51:0x0052, inners: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00a2 A[Catch: Exception -> 0x00c8, TryCatch #2 {Exception -> 0x00c8, blocks: (B:24:0x0052, B:26:0x005a, B:27:0x005d, B:29:0x0061, B:31:0x0066, B:33:0x0070, B:35:0x0075, B:37:0x0079, B:39:0x0083, B:40:0x0086, B:42:0x008c, B:43:0x0091, B:45:0x00a2, B:46:0x00a5), top: B:51:0x0052, inners: #3 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r6) {
            /*
                r5 = this;
                super.handleMessage(r6)
                int r0 = r6.what
                r1 = 0
                if (r0 == 0) goto L4d
                r2 = 2
                if (r0 == r2) goto L22
                r1 = 3
                if (r0 == r1) goto L10
                goto Ld1
            L10:
                tencent.uq.b r0 = tencent.p670uq.GSYVideoBaseManager.this
                java.util.Objects.requireNonNull(r0)
                java.lang.Object r6 = r6.obj
                if (r6 == 0) goto Ld1
                tencent.zq.c r6 = r0.f21555g
                if (r6 == 0) goto Ld1
                r6.releaseSurface()
                goto Ld1
            L22:
                tencent.uq.b r6 = tencent.p670uq.GSYVideoBaseManager.this
                tencent.zq.c r6 = r6.f21555g
                if (r6 == 0) goto L2b
                r6.release()
            L2b:
                tencent.uq.b r6 = tencent.p670uq.GSYVideoBaseManager.this
                tencent.wq.a r6 = r6.f21556h
                if (r6 == 0) goto L34
                r6.release()
            L34:
                tencent.uq.b r6 = tencent.p670uq.GSYVideoBaseManager.this
                r6.f21561m = r1
                r6.f21562n = r1
                tencent.zq.c r6 = r6.f21555g
                if (r6 == 0) goto L41
                r6.setNeedMute(r1)
            L41:
                tencent.uq.b r6 = tencent.p670uq.GSYVideoBaseManager.this
                java.util.Objects.requireNonNull(r6)
                java.lang.String r6 = "cancelTimeOutBuffer"
                com.shuyu.gsyvideoplayer.utils.Debuger.printfError(r6)
                goto Ld1
            L4d:
                tencent.uq.b r0 = tencent.p670uq.GSYVideoBaseManager.this
                java.util.Objects.requireNonNull(r0)
                r0.f21557i = r1     // Catch: java.lang.Exception -> Lc8
                r0.f21558j = r1     // Catch: java.lang.Exception -> Lc8
                tencent.zq.c r1 = r0.f21555g     // Catch: java.lang.Exception -> Lc8
                if (r1 == 0) goto L5d
                r1.release()     // Catch: java.lang.Exception -> Lc8
            L5d:
                java.lang.Class<? extends tencent.zq.c> r1 = tencent.p670uq.C5659d.f21571b     // Catch: java.lang.Exception -> Lc8
                if (r1 != 0) goto L65
                java.lang.Class<tencent.zq.d> r1 = tencent.p825zq.IjkPlayerManager.class
                tencent.p670uq.C5659d.f21571b = r1     // Catch: java.lang.Exception -> Lc8
            L65:
                r1 = 0
                java.lang.Class<? extends tencent.zq.c> r2 = tencent.p670uq.C5659d.f21571b     // Catch: java.lang.IllegalAccessException -> L6f java.lang.InstantiationException -> L74 java.lang.Exception -> Lc8
                java.lang.Object r2 = r2.newInstance()     // Catch: java.lang.IllegalAccessException -> L6f java.lang.InstantiationException -> L74 java.lang.Exception -> Lc8
                tencent.zq.c r2 = (tencent.p825zq.IPlayerManager) r2     // Catch: java.lang.IllegalAccessException -> L6f java.lang.InstantiationException -> L74 java.lang.Exception -> Lc8
                goto L79
            L6f:
                r2 = move-exception
                r2.printStackTrace()     // Catch: java.lang.Exception -> Lc8
                goto L78
            L74:
                r2 = move-exception
                r2.printStackTrace()     // Catch: java.lang.Exception -> Lc8
            L78:
                r2 = r1
            L79:
                r0.f21555g = r2     // Catch: java.lang.Exception -> Lc8
                tencent.wq.a r2 = r0.m3006a()     // Catch: java.lang.Exception -> Lc8
                r0.f21556h = r2     // Catch: java.lang.Exception -> Lc8
                if (r2 == 0) goto L86
                r2.setCacheAvailableListener(r0)     // Catch: java.lang.Exception -> Lc8
            L86:
                tencent.zq.c r2 = r0.f21555g     // Catch: java.lang.Exception -> Lc8
                boolean r3 = r2 instanceof tencent.p825zq.BasePlayerManager     // Catch: java.lang.Exception -> Lc8
                if (r3 == 0) goto L91
                tencent.zq.a r2 = (tencent.p825zq.BasePlayerManager) r2     // Catch: java.lang.Exception -> Lc8
                r2.setPlayerInitSuccessListener(r1)     // Catch: java.lang.Exception -> Lc8
            L91:
                tencent.zq.c r2 = r0.f21555g     // Catch: java.lang.Exception -> Lc8
                android.content.Context r3 = r0.f21549a     // Catch: java.lang.Exception -> Lc8
                tencent.wq.a r4 = r0.f21556h     // Catch: java.lang.Exception -> Lc8
                r2.initVideoPlayer(r3, r6, r1, r4)     // Catch: java.lang.Exception -> Lc8
                boolean r6 = r0.f21562n     // Catch: java.lang.Exception -> Lc8
                r0.f21562n = r6     // Catch: java.lang.Exception -> Lc8
                tencent.zq.c r1 = r0.f21555g     // Catch: java.lang.Exception -> Lc8
                if (r1 == 0) goto La5
                r1.setNeedMute(r6)     // Catch: java.lang.Exception -> Lc8
            La5:
                tencent.zq.c r6 = r0.f21555g     // Catch: java.lang.Exception -> Lc8
                tv.danmaku.ijk.media.player.IMediaPlayer r6 = r6.getMediaPlayer()     // Catch: java.lang.Exception -> Lc8
                r6.setOnCompletionListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.setOnBufferingUpdateListener(r0)     // Catch: java.lang.Exception -> Lc8
                r1 = 1
                r6.setScreenOnWhilePlaying(r1)     // Catch: java.lang.Exception -> Lc8
                r6.setOnPreparedListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.setOnSeekCompleteListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.setOnErrorListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.setOnInfoListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.setOnVideoSizeChangedListener(r0)     // Catch: java.lang.Exception -> Lc8
                r6.prepareAsync()     // Catch: java.lang.Exception -> Lc8
                goto Lcc
            Lc8:
                r6 = move-exception
                r6.printStackTrace()
            Lcc:
                tencent.uq.b r6 = tencent.p670uq.GSYVideoBaseManager.this
                java.util.Objects.requireNonNull(r6)
            Ld1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p670uq.GSYVideoBaseManager.HandlerC5658i.handleMessage(android.os.Message):void");
        }
    }

    /* renamed from: a */
    public ICacheManager m3006a() {
        if (C5659d.f21570a == null) {
            C5659d.f21570a = ProxyCacheManager.class;
        }
        try {
            return C5659d.f21570a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (m3006a() != null) {
            return m3006a().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        ICacheManager aVar = this.f21556h;
        if (aVar != null) {
            aVar.clearCache(context, file, str);
        } else if (m3006a() != null) {
            m3006a().clearCache(context, file, str);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f21558j;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f21557i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f21559k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f21560l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f21554f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public IPlayerManager getPlayer() {
        return this.f21555g;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        ICacheManager aVar = this.f21556h;
        return aVar != null && aVar.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            return cVar.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public GSYMediaPlayerListener lastListener() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f21553e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public GSYMediaPlayerListener listener() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f21552d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        this.f21551c.post(new RunnableC5652c(i));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f21551c.post(new RunnableC5651b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f21551c.post(new RunnableC5654e(i, i2));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f21551c.post(new RunnableC5655f(i, i2));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f21551c.post(new RunnableC5650a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f21551c.post(new RunnableC5653d());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f21557i = iMediaPlayer.getVideoWidth();
        this.f21558j = iMediaPlayer.getVideoHeight();
        this.f21551c.post(new RunnableC5656g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.pause();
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
        this.f21550b.sendMessage(message);
        this.f21554f = "";
        this.f21560l = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        this.f21550b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f21558j = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f21557i = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.showDisplay(message);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f21553e = null;
        } else {
            this.f21553e = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f21559k = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f21552d = null;
        } else {
            this.f21552d = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f21560l = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f21554f = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.setSpeed(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.setSpeedPlaying(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        IPlayerManager cVar = this.f21555g;
        if (cVar != null) {
            cVar.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new GSYModel(str, map, z, f, z2, file, str2);
            this.f21550b.sendMessage(message);
        }
    }
}
