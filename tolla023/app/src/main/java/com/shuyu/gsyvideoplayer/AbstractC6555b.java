package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.just.agentweb.WebIndicator;
import com.shuyu.gsyvideoplayer.p362l.AbstractC6575b;
import com.shuyu.gsyvideoplayer.p362l.C6574a;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6579a;
import com.shuyu.gsyvideoplayer.p364n.C6588a;
import com.shuyu.gsyvideoplayer.p364n.C6590c;
import com.shuyu.gsyvideoplayer.p365o.AbstractC6591a;
import com.shuyu.gsyvideoplayer.p365o.AbstractC6592b;
import com.shuyu.gsyvideoplayer.p365o.AbstractC6593c;
import com.shuyu.gsyvideoplayer.p365o.C6596e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes.dex */
public abstract class AbstractC6555b implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, AbstractC6575b.AbstractC6576a, GSYVideoViewBridge {

    /* renamed from: a */
    protected Context f25898a;

    /* renamed from: b */
    protected HandlerC6564i f25899b;

    /* renamed from: c */
    protected Handler f25900c;

    /* renamed from: d */
    protected WeakReference<AbstractC6579a> f25901d;

    /* renamed from: e */
    protected WeakReference<AbstractC6579a> f25902e;

    /* renamed from: f */
    protected AbstractC6592b f25903f;

    /* renamed from: g */
    protected List<C6590c> f25904g;

    /* renamed from: i */
    protected AbstractC6593c f25906i;

    /* renamed from: j */
    protected AbstractC6575b f25907j;

    /* renamed from: m */
    protected int f25910m;

    /* renamed from: o */
    protected int f25912o;

    /* renamed from: r */
    protected boolean f25915r;

    /* renamed from: h */
    protected String f25905h = "";

    /* renamed from: k */
    protected int f25908k = 0;

    /* renamed from: l */
    protected int f25909l = 0;

    /* renamed from: n */
    protected int f25911n = -22;

    /* renamed from: p */
    protected int f25913p = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

    /* renamed from: q */
    protected boolean f25914q = false;

    /* renamed from: s */
    private Runnable f25916s = new RunnableC6563h();

    /* renamed from: com.shuyu.gsyvideoplayer.b$a */
    /* loaded from: classes.dex */
    class RunnableC6556a implements Runnable {
        RunnableC6556a() {
            AbstractC6555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6555b.this.m5161d();
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onPrepared();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$b */
    /* loaded from: classes.dex */
    class RunnableC6557b implements Runnable {
        RunnableC6557b() {
            AbstractC6555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6555b.this.m5161d();
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onAutoCompletion();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$c */
    /* loaded from: classes.dex */
    class RunnableC6558c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25919a;

        RunnableC6558c(int i) {
            AbstractC6555b.this = r1;
            this.f25919a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6579a listener;
            int i;
            if (AbstractC6555b.this.listener() != null) {
                int i2 = this.f25919a;
                AbstractC6555b abstractC6555b = AbstractC6555b.this;
                if (i2 > abstractC6555b.f25912o) {
                    listener = abstractC6555b.listener();
                    i = this.f25919a;
                } else {
                    listener = abstractC6555b.listener();
                    i = AbstractC6555b.this.f25912o;
                }
                listener.onBufferingUpdate(i);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$d */
    /* loaded from: classes.dex */
    class RunnableC6559d implements Runnable {
        RunnableC6559d() {
            AbstractC6555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6555b.this.m5161d();
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onSeekComplete();
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$e */
    /* loaded from: classes.dex */
    class RunnableC6560e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25922a;

        /* renamed from: b */
        final /* synthetic */ int f25923b;

        RunnableC6560e(int i, int i2) {
            AbstractC6555b.this = r1;
            this.f25922a = i;
            this.f25923b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6555b.this.m5161d();
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onError(this.f25922a, this.f25923b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$f */
    /* loaded from: classes.dex */
    class RunnableC6561f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f25925a;

        /* renamed from: b */
        final /* synthetic */ int f25926b;

        RunnableC6561f(int i, int i2) {
            AbstractC6555b.this = r1;
            this.f25925a = i;
            this.f25926b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6555b abstractC6555b = AbstractC6555b.this;
            if (abstractC6555b.f25915r) {
                int i = this.f25925a;
                if (i == 701) {
                    abstractC6555b.m5150o();
                } else if (i == 702) {
                    abstractC6555b.m5161d();
                }
            }
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onInfo(this.f25925a, this.f25926b);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$g */
    /* loaded from: classes.dex */
    class RunnableC6562g implements Runnable {
        RunnableC6562g() {
            AbstractC6555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6555b.this.listener() != null) {
                AbstractC6555b.this.listener().onVideoSizeChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.b$h */
    /* loaded from: classes.dex */
    public class RunnableC6563h implements Runnable {
        RunnableC6563h() {
            AbstractC6555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6555b.this.f25901d != null) {
                Debuger.printfError("time out for error listener");
                AbstractC6555b.this.listener().onError(-192, -192);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.b$i */
    /* loaded from: classes.dex */
    public class HandlerC6564i extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        HandlerC6564i(Looper looper) {
            super(looper);
            AbstractC6555b.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                AbstractC6555b.this.m5155j(message);
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                AbstractC6555b.this.m5154k(message);
            } else {
                AbstractC6593c abstractC6593c = AbstractC6555b.this.f25906i;
                if (abstractC6593c != null) {
                    abstractC6593c.release();
                }
                AbstractC6575b abstractC6575b = AbstractC6555b.this.f25907j;
                if (abstractC6575b != null) {
                    abstractC6575b.release();
                }
                AbstractC6555b abstractC6555b = AbstractC6555b.this;
                abstractC6555b.f25912o = 0;
                abstractC6555b.m5152m(false);
                AbstractC6555b.this.m5161d();
            }
        }
    }

    /* renamed from: j */
    public void m5155j(Message message) {
        try {
            this.f25908k = 0;
            this.f25909l = 0;
            AbstractC6593c abstractC6593c = this.f25906i;
            if (abstractC6593c != null) {
                abstractC6593c.release();
            }
            this.f25906i = m5158g();
            AbstractC6575b m5159f = m5159f();
            this.f25907j = m5159f;
            if (m5159f != null) {
                m5159f.setCacheAvailableListener(this);
            }
            AbstractC6593c abstractC6593c2 = this.f25906i;
            if (abstractC6593c2 instanceof AbstractC6591a) {
                ((AbstractC6591a) abstractC6593c2).setPlayerInitSuccessListener(this.f25903f);
            }
            this.f25906i.initVideoPlayer(this.f25898a, message, this.f25904g, this.f25907j);
            m5152m(this.f25914q);
            IMediaPlayer mediaPlayer = this.f25906i.getMediaPlayer();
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
    public void m5154k(Message message) {
        AbstractC6593c abstractC6593c;
        if (message.obj == null || (abstractC6593c = this.f25906i) == null) {
            return;
        }
        abstractC6593c.releaseSurface();
    }

    /* renamed from: n */
    private void m5151n(Message message) {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.showDisplay(message);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b.AbstractC6576a
    /* renamed from: a */
    public void mo5137a(File file, String str, int i) {
        this.f25912o = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean cachePreview(Context context, File file, String str) {
        if (m5159f() != null) {
            return m5159f().cachePreview(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void clearCache(Context context, File file, String str) {
        m5160e(context, file, str);
    }

    /* renamed from: d */
    protected void m5161d() {
        Debuger.printfError("cancelTimeOutBuffer");
        if (this.f25915r) {
            this.f25900c.removeCallbacks(this.f25916s);
        }
    }

    /* renamed from: e */
    public void m5160e(Context context, File file, String str) {
        AbstractC6575b abstractC6575b = this.f25907j;
        if (abstractC6575b == null) {
            if (m5159f() == null) {
                return;
            }
            abstractC6575b = m5159f();
        }
        abstractC6575b.clearCache(context, file, str);
    }

    /* renamed from: f */
    protected AbstractC6575b m5159f() {
        return C6574a.m5139a();
    }

    /* renamed from: g */
    protected AbstractC6593c m5158g() {
        return C6596e.m5085a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getBufferedPercentage() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getCurrentPosition() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoHeight() {
        return this.f25909l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getCurrentVideoWidth() {
        return this.f25908k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getDuration() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getLastState() {
        return this.f25910m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public long getNetSpeed() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getNetSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getPlayPosition() {
        return this.f25911n;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public String getPlayTag() {
        return this.f25905h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6593c getPlayer() {
        return this.f25906i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getRotateInfoFlag() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoHeight() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarDen() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoSarNum() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public int getVideoWidth() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.getVideoWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public void m5157h() {
        this.f25899b = new HandlerC6564i(Looper.getMainLooper());
        this.f25900c = new Handler();
    }

    /* renamed from: i */
    public void m5156i(Context context) {
        this.f25898a = context.getApplicationContext();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isCacheFile() {
        AbstractC6575b abstractC6575b = this.f25907j;
        return abstractC6575b != null && abstractC6575b.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isPlaying() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public boolean isSurfaceSupportLockCanvas() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            return abstractC6593c.isSurfaceSupportLockCanvas();
        }
        return false;
    }

    /* renamed from: l */
    protected void m5153l(Message message) {
        this.f25899b.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6579a lastListener() {
        WeakReference<AbstractC6579a> weakReference = this.f25902e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public AbstractC6579a listener() {
        WeakReference<AbstractC6579a> weakReference = this.f25901d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: m */
    public void m5152m(boolean z) {
        this.f25914q = z;
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.setNeedMute(z);
        }
    }

    /* renamed from: o */
    protected void m5150o() {
        Debuger.printfError("startTimeOutBuffer");
        this.f25900c.postDelayed(this.f25916s, this.f25913p);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        this.f25900c.post(new RunnableC6558c(i));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        this.f25900c.post(new RunnableC6557b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f25900c.post(new RunnableC6560e(i, i2));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
        this.f25900c.post(new RunnableC6561f(i, i2));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        this.f25900c.post(new RunnableC6556a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        this.f25900c.post(new RunnableC6559d());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
        this.f25908k = iMediaPlayer.getVideoWidth();
        this.f25909l = iMediaPlayer.getVideoHeight();
        this.f25900c.post(new RunnableC6562g());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void pause() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.pause();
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
        message.obj = new C6588a(str, map, z, f, z2, file, str2);
        m5153l(message);
        if (!this.f25915r) {
            return;
        }
        m5150o();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseMediaPlayer() {
        Message message = new Message();
        message.what = 2;
        m5153l(message);
        this.f25905h = "";
        this.f25911n = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void releaseSurface(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m5153l(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void seekTo(long j) {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoHeight(int i) {
        this.f25909l = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setCurrentVideoWidth(int i) {
        this.f25908k = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setDisplay(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m5151n(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastListener(AbstractC6579a abstractC6579a) {
        if (abstractC6579a == null) {
            this.f25902e = null;
        } else {
            this.f25902e = new WeakReference<>(abstractC6579a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setLastState(int i) {
        this.f25910m = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setListener(AbstractC6579a abstractC6579a) {
        if (abstractC6579a == null) {
            this.f25901d = null;
        } else {
            this.f25901d = new WeakReference<>(abstractC6579a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayPosition(int i) {
        this.f25911n = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setPlayTag(String str) {
        this.f25905h = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeed(float f, boolean z) {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.setSpeed(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void setSpeedPlaying(float f, boolean z) {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.setSpeedPlaying(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void start() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    public void stop() {
        AbstractC6593c abstractC6593c = this.f25906i;
        if (abstractC6593c != null) {
            abstractC6593c.stop();
        }
    }
}
