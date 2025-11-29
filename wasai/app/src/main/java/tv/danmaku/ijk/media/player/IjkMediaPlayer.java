package tv.danmaku.ijk.media.player;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;
import tv.danmaku.ijk.media.player.p472a.DebugLog;

/* loaded from: classes2.dex */
public final class IjkMediaPlayer extends AbstractMediaPlayer {

    /* renamed from: a */
    private static final String f26480a = "tv.danmaku.ijk.media.player.IjkMediaPlayer";

    /* renamed from: l */
    private static final IjkLibLoader f26481l = new IjkLibLoader() { // from class: tv.danmaku.ijk.media.player.IjkMediaPlayer.1
        @Override // tv.danmaku.ijk.media.player.IjkLibLoader
        /* renamed from: a */
        public void mo0a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    };

    /* renamed from: m */
    private static volatile boolean f26482m = false;

    /* renamed from: n */
    private static volatile boolean f26483n = false;

    /* renamed from: b */
    private long f26484b;

    /* renamed from: c */
    private SurfaceHolder f26485c;

    /* renamed from: d */
    private HandlerC7446a f26486d;

    /* renamed from: e */
    private PowerManager.WakeLock f26487e;

    /* renamed from: f */
    private boolean f26488f;

    /* renamed from: g */
    private boolean f26489g;

    /* renamed from: h */
    private int f26490h;

    /* renamed from: i */
    private int f26491i;

    /* renamed from: j */
    private int f26492j;

    /* renamed from: k */
    private int f26493k;

    private native void native_finalize();

    private static native void native_init();

    private native void native_setup(Object obj);

    public native long getDuration();

    /* renamed from: a */
    public static void m32a(IjkLibLoader cVar) {
        synchronized (IjkMediaPlayer.class) {
            if (!f26482m) {
                if (cVar == null) {
                    cVar = f26481l;
                }
                cVar.mo0a("ijkffmpeg");
                cVar.mo0a("ijksdl");
                cVar.mo0a("ijkplayer");
                f26482m = true;
            }
        }
    }

    /* renamed from: e */
    private static void m22e() {
        synchronized (IjkMediaPlayer.class) {
            if (!f26483n) {
                native_init();
                f26483n = true;
            }
        }
    }

    public IjkMediaPlayer() {
        this(f26481l);
    }

    public IjkMediaPlayer(IjkLibLoader cVar) {
        this.f26487e = null;
        m28b(cVar);
    }

    /* renamed from: b */
    private void m28b(IjkLibLoader cVar) {
        m32a(cVar);
        m22e();
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.f26486d = new HandlerC7446a(this, myLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.f26486d = new HandlerC7446a(this, mainLooper);
            } else {
                this.f26486d = null;
            }
        }
        native_setup(new WeakReference(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Wakelock"})
    /* renamed from: a */
    public void m31a(boolean z) {
        PowerManager.WakeLock wakeLock = this.f26487e;
        if (wakeLock != null) {
            if (z && !wakeLock.isHeld()) {
                this.f26487e.acquire();
            } else if (!z && this.f26487e.isHeld()) {
                this.f26487e.release();
            }
        }
        this.f26489g = z;
        m20f();
    }

    /* renamed from: f */
    private void m20f() {
        SurfaceHolder surfaceHolder = this.f26485c;
        if (surfaceHolder != null) {
            surfaceHolder.setKeepScreenOn(this.f26488f && this.f26489g);
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        native_finalize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$a */
    /* loaded from: classes2.dex */
    public static class HandlerC7446a extends Handler {

        /* renamed from: a */
        private final WeakReference<IjkMediaPlayer> f26494a;

        public HandlerC7446a(IjkMediaPlayer ijkMediaPlayer, Looper looper) {
            super(looper);
            this.f26494a = new WeakReference<>(ijkMediaPlayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            IjkMediaPlayer ijkMediaPlayer = this.f26494a.get();
            if (ijkMediaPlayer != null) {
                long j = 0;
                if (ijkMediaPlayer.f26484b != 0) {
                    int i = message.what;
                    if (i == 200) {
                        if (message.arg1 == 3) {
                            DebugLog.m10b(IjkMediaPlayer.f26480a, "Info: MEDIA_INFO_VIDEO_RENDERING_START\n");
                        }
                        ijkMediaPlayer.m13b(message.arg1, message.arg2);
                        return;
                    } else if (i != 10001) {
                        switch (i) {
                            case 0:
                                return;
                            case 1:
                                ijkMediaPlayer.m19a();
                                return;
                            case 2:
                                ijkMediaPlayer.m31a(false);
                                ijkMediaPlayer.m14b();
                                return;
                            case 3:
                                long j2 = message.arg1;
                                if (j2 < 0) {
                                    j2 = 0;
                                }
                                long duration = ijkMediaPlayer.getDuration();
                                if (duration > 0) {
                                    j = (j2 * 100) / duration;
                                }
                                if (j >= 100) {
                                    j = 100;
                                }
                                ijkMediaPlayer.m18a((int) j);
                                return;
                            case 4:
                                ijkMediaPlayer.m12c();
                                return;
                            case 5:
                                ijkMediaPlayer.f26490h = message.arg1;
                                ijkMediaPlayer.f26491i = message.arg2;
                                ijkMediaPlayer.m16a(ijkMediaPlayer.f26490h, ijkMediaPlayer.f26491i, ijkMediaPlayer.f26492j, ijkMediaPlayer.f26493k);
                                return;
                            default:
                                switch (i) {
                                    case 99:
                                        if (message.obj == null) {
                                            ijkMediaPlayer.m15a((IjkTimedText) null);
                                            return;
                                        } else {
                                            ijkMediaPlayer.m15a(new IjkTimedText(new Rect(0, 0, 1, 1), (String) message.obj));
                                            return;
                                        }
                                    case 100:
                                        DebugLog.m11a(IjkMediaPlayer.f26480a, "Error (" + message.arg1 + "," + message.arg2 + ")");
                                        if (!ijkMediaPlayer.m17a(message.arg1, message.arg2)) {
                                            ijkMediaPlayer.m14b();
                                        }
                                        ijkMediaPlayer.m31a(false);
                                        return;
                                    default:
                                        DebugLog.m11a(IjkMediaPlayer.f26480a, "Unknown message type " + message.what);
                                        return;
                                }
                        }
                    } else {
                        ijkMediaPlayer.f26492j = message.arg1;
                        ijkMediaPlayer.f26493k = message.arg2;
                        ijkMediaPlayer.m16a(ijkMediaPlayer.f26490h, ijkMediaPlayer.f26491i, ijkMediaPlayer.f26492j, ijkMediaPlayer.f26493k);
                        return;
                    }
                }
            }
            DebugLog.m9c(IjkMediaPlayer.f26480a, "IjkMediaPlayer went away with unhandled events");
        }
    }
}
