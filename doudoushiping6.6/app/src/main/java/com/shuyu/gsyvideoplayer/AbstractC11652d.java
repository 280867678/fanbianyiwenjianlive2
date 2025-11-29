package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.p323b.C11636a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11644a;
import com.shuyu.gsyvideoplayer.p325d.C11662a;
import com.shuyu.gsyvideoplayer.p325d.C11664c;
import com.shuyu.gsyvideoplayer.p326e.AbstractC11667b;
import com.shuyu.gsyvideoplayer.p326e.C11670d;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.d */
/* loaded from: classes4.dex */
public abstract class AbstractC11652d implements AbstractC11638c.AbstractC11639a, GSYVideoViewBridge, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnPreparedListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: d */
    public static String f39759d = "GSYVideoBaseManager";

    /* renamed from: e */
    protected static final int f39760e = 0;

    /* renamed from: f */
    protected static final int f39761f = 1;

    /* renamed from: g */
    protected static final int f39762g = 2;

    /* renamed from: h */
    protected static final int f39763h = 3;

    /* renamed from: i */
    protected static final int f39764i = -192;

    /* renamed from: A */
    protected boolean f39765A;

    /* renamed from: j */
    protected Context f39768j;

    /* renamed from: k */
    protected HandlerC11661a f39769k;

    /* renamed from: l */
    protected Handler f39770l;

    /* renamed from: m */
    protected WeakReference<AbstractC11644a> f39771m;

    /* renamed from: n */
    protected WeakReference<AbstractC11644a> f39772n;

    /* renamed from: o */
    protected List<C11664c> f39773o;

    /* renamed from: q */
    protected AbstractC11667b f39775q;

    /* renamed from: r */
    protected AbstractC11638c f39776r;

    /* renamed from: u */
    protected int f39779u;

    /* renamed from: w */
    protected int f39781w;

    /* renamed from: p */
    protected String f39774p = "";

    /* renamed from: s */
    protected int f39777s = 0;

    /* renamed from: t */
    protected int f39778t = 0;

    /* renamed from: v */
    protected int f39780v = -22;

    /* renamed from: x */
    protected int f39782x = 8000;

    /* renamed from: y */
    protected int f39783y = 0;

    /* renamed from: z */
    protected boolean f39784z = false;

    /* renamed from: a */
    private int f39766a = -7;

    /* renamed from: b */
    private Runnable f39767b = new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.8
        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC11652d.this.f39771m != null) {
                Debuger.printfError("time out for error listener");
                AbstractC11652d.this.listener().onError(AbstractC11652d.f39764i, AbstractC11652d.f39764i);
            }
        }
    };

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentPlayPostion() {
        return this.f39766a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentPlayPostion(int i) {
        this.f39766a = i;
    }

    /* renamed from: b */
    public void m33071b(Context context) {
        m33077a(context, (File) null, (String) null);
    }

    /* renamed from: a */
    public void m33077a(Context context, @AbstractC0209ag File file, @AbstractC0209ag String str) {
        AbstractC11638c cVar = this.f39776r;
        if (cVar != null) {
            cVar.mo33125a(context, file, str);
        } else {
            m33072b(this.f39783y).mo33125a(context, file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m33063e() {
        HandlerThread handlerThread = new HandlerThread(f39759d);
        handlerThread.start();
        this.f39769k = new HandlerC11661a(handlerThread.getLooper());
        this.f39770l = new Handler();
    }

    /* renamed from: a */
    protected AbstractC11667b m33080a(int i) {
        return C11670d.m33015a(i);
    }

    /* renamed from: b */
    protected AbstractC11638c m33072b(int i) {
        return C11636a.m33130a(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC11644a listener() {
        WeakReference<AbstractC11644a> weakReference = this.f39771m;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC11644a lastListener() {
        WeakReference<AbstractC11644a> weakReference = this.f39772n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(AbstractC11644a aVar) {
        if (aVar == null) {
            this.f39771m = null;
        } else {
            this.f39771m = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(AbstractC11644a aVar) {
        if (aVar == null) {
            this.f39772n = null;
        } else {
            this.f39772n = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33012a(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void prepare(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new C11662a(str, map, z, f, z2, file);
            m33076a(message);
            if (this.f39765A) {
                m33062f();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        m33076a(message);
        this.f39774p = "";
        this.f39780v = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m33064d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m33076a(message);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC11652d.this.m33061g();
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onPrepared();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC11652d.this.m33061g();
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onAutoCompletion();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, final int i) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC11652d.this.listener() == null) {
                    return;
                }
                if (i > AbstractC11652d.this.f39781w) {
                    AbstractC11652d.this.listener().onBufferingUpdate(i);
                } else {
                    AbstractC11652d.this.listener().onBufferingUpdate(AbstractC11652d.this.f39781w);
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.4
            @Override // java.lang.Runnable
            public void run() {
                AbstractC11652d.this.m33061g();
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onSeekComplete();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, final int i, final int i2) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.5
            @Override // java.lang.Runnable
            public void run() {
                AbstractC11652d.this.m33061g();
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onError(i, i2);
                }
            }
        });
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, final int i, final int i2) {
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.6
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC11652d.this.f39765A) {
                    int i3 = i;
                    if (i3 == 701) {
                        AbstractC11652d.this.m33062f();
                    } else if (i3 == 702) {
                        AbstractC11652d.this.m33061g();
                    }
                }
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onInfo(i, i2);
                }
            }
        });
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f39777s = iMediaPlayer.getVideoWidth();
        this.f39778t = iMediaPlayer.getVideoHeight();
        this.f39770l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.d.7
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC11652d.this.listener() != null) {
                    AbstractC11652d.this.listener().onVideoSizeChanged();
                }
            }
        });
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c.AbstractC11639a
    /* renamed from: a */
    public void mo33074a(File file, String str, int i) {
        this.f39781w = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f39779u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f39779u = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f39777s;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f39778t;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f39778t = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f39777s = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f39774p;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f39774p = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f39780v;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f39780v = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        AbstractC11638c cVar = this.f39776r;
        return cVar != null && cVar.mo33115d();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        return m33072b(this.f39783y).mo33117b(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo33002e();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        m33077a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo33003d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33005b(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC11667b getPlayer() {
        return this.f39775q;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33001f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33000g();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo32999h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32998i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32997j();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32996k();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33011a(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32995l();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32994m();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32993n();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32992o();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            return bVar.mo32991p();
        }
        return false;
    }

    /* renamed from: a */
    protected void m33076a(Message message) {
        this.f39769k.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shuyu.gsyvideoplayer.d$a */
    /* loaded from: classes4.dex */
    public class HandlerC11661a extends Handler {
        HandlerC11661a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                AbstractC11652d.this.m33070b(message);
            } else if (i == 1) {
            } else {
                if (i == 2) {
                    if (AbstractC11652d.this.f39775q != null) {
                        AbstractC11652d.this.f39775q.mo33004c();
                    }
                    if (AbstractC11652d.this.f39776r != null) {
                        AbstractC11652d.this.f39776r.mo33116c();
                    }
                    AbstractC11652d dVar = AbstractC11652d.this;
                    dVar.f39781w = 0;
                    dVar.m33061g();
                } else if (i == 3) {
                    AbstractC11652d.this.m33066c(message);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m33070b(Message message) {
        try {
            this.f39777s = 0;
            this.f39778t = 0;
            if (this.f39775q != null) {
                this.f39775q.mo33004c();
            }
            this.f39775q = m33080a(this.f39783y);
            this.f39776r = m33072b(this.f39783y);
            if (this.f39776r != null) {
                this.f39776r.mo33122a(this);
            }
            this.f39775q.mo33010a(this.f39768j, message, this.f39773o, this.f39776r);
            m33068b(this.f39784z);
            IMediaPlayer a = this.f39775q.mo33014a();
            ((IjkMediaPlayer) a).setOption(1, "allowed_extensions", "ALL");
            if (this.f39773o != null && this.f39773o.size() > 0) {
                for (C11664c cVar : this.f39773o) {
                    ((IjkMediaPlayer) a).setOption(cVar.m33038b(), cVar.m33033d(), cVar.m33035c());
                    Log.i("TCT", "ijkplayer参数配置");
                }
            }
            a.setOnCompletionListener(this);
            a.setOnBufferingUpdateListener(this);
            a.setScreenOnWhilePlaying(true);
            a.setOnPreparedListener(this);
            a.setOnSeekCompleteListener(this);
            a.setOnErrorListener(this);
            a.setOnInfoListener(this);
            a.setOnVideoSizeChangedListener(this);
            a.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    protected void m33062f() {
        Debuger.printfError("startTimeOutBuffer");
        this.f39770l.postDelayed(this.f39767b, this.f39782x);
    }

    /* renamed from: g */
    protected void m33061g() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.f39765A) {
            this.f39770l.removeCallbacks(this.f39767b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m33066c(Message message) {
        AbstractC11667b bVar;
        if (message.obj != null && (bVar = this.f39775q) != null) {
            bVar.mo33006b();
        }
    }

    /* renamed from: d */
    private void m33064d(Message message) {
        AbstractC11667b bVar = this.f39775q;
        if (bVar != null) {
            bVar.mo33009a(message);
        }
    }

    /* renamed from: h */
    public int m33060h() {
        return this.f39783y;
    }

    /* renamed from: a */
    public void m33078a(Context context, int i) {
        this.f39768j = context.getApplicationContext();
        this.f39783y = i;
    }

    /* renamed from: c */
    public void m33067c(Context context) {
        this.f39768j = context.getApplicationContext();
    }

    /* renamed from: d */
    public void m33065d(Context context) {
        this.f39768j = context.getApplicationContext();
    }

    /* renamed from: i */
    public List<C11664c> m33059i() {
        return this.f39773o;
    }

    /* renamed from: a */
    public void m33073a(List<C11664c> list) {
        this.f39773o = list;
    }

    /* renamed from: j */
    public boolean m33058j() {
        return this.f39784z;
    }

    /* renamed from: b */
    public void m33068b(boolean z) {
        this.f39784z = z;
        if (this.f39775q != null) {
            Log.i("TCTT", "是否需要静音,needMute=" + z);
            this.f39775q.mo33007a(z);
        }
    }

    /* renamed from: k */
    public int m33057k() {
        return this.f39782x;
    }

    /* renamed from: l */
    public boolean m33056l() {
        return this.f39765A;
    }

    /* renamed from: a */
    public void m33079a(int i, boolean z) {
        this.f39782x = i;
        this.f39765A = z;
    }

    /* renamed from: m */
    public AbstractC11667b m33055m() {
        return this.f39775q;
    }

    /* renamed from: n */
    public AbstractC11638c m33054n() {
        return this.f39776r;
    }
}
