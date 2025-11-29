package e.s.a.h;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.RawDataSourceProvider;
import e.s.a.g.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: IjkPlayerManager.java */
/* loaded from: classes2.dex */
public class b implements e.s.a.h.a {

    /* renamed from: d  reason: collision with root package name */
    public static int f11700d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static IjkLibLoader f11701e;

    /* renamed from: a  reason: collision with root package name */
    public IjkMediaPlayer f11702a;

    /* renamed from: b  reason: collision with root package name */
    public List<c> f11703b;

    /* renamed from: c  reason: collision with root package name */
    public Surface f11704c;

    /* compiled from: IjkPlayerManager.java */
    /* loaded from: classes2.dex */
    public class a implements IjkMediaPlayer.OnNativeInvokeListener {
        public a(b bVar) {
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i2, Bundle bundle) {
            return true;
        }
    }

    public final void a(IjkMediaPlayer ijkMediaPlayer, List<c> list) {
        if (list != null && list.size() > 0) {
            for (c cVar : list) {
                if (cVar.e() == 0) {
                    ijkMediaPlayer.setOption(cVar.a(), cVar.b(), cVar.c());
                } else {
                    ijkMediaPlayer.setOption(cVar.a(), cVar.b(), cVar.d());
                }
            }
        }
    }

    @Override // e.s.a.h.a
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // e.s.a.h.a
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // e.s.a.h.a
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // e.s.a.h.a
    public IMediaPlayer getMediaPlayer() {
        return this.f11702a;
    }

    @Override // e.s.a.h.a
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // e.s.a.h.a
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // e.s.a.h.a
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // e.s.a.h.a
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // e.s.a.h.a
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // e.s.a.h.a
    public void initVideoPlayer(Context context, Message message, List<c> list, e.s.a.e.b bVar) {
        IjkLibLoader ijkLibLoader = f11701e;
        this.f11702a = ijkLibLoader == null ? new IjkMediaPlayer() : new IjkMediaPlayer(ijkLibLoader);
        this.f11702a.setAudioStreamType(3);
        this.f11702a.setOnNativeInvokeListener(new a(this));
        e.s.a.g.a aVar = (e.s.a.g.a) message.obj;
        String e2 = aVar.e();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f11702a.setOption(4, "mediacodec", 1L);
                this.f11702a.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f11702a.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar.f() && bVar != null) {
                bVar.doCacheLogic(context, this.f11702a, e2, aVar.b(), aVar.a());
            } else if (!TextUtils.isEmpty(e2)) {
                Uri parse = Uri.parse(e2);
                if (parse.getScheme().equals("android.resource")) {
                    this.f11702a.setDataSource(RawDataSourceProvider.create(context, parse));
                } else {
                    this.f11702a.setDataSource(e2, aVar.b());
                }
            } else {
                this.f11702a.setDataSource(e2, aVar.b());
            }
            this.f11702a.setLooping(aVar.g());
            if (aVar.d() != 1.0f && aVar.d() > 0.0f) {
                this.f11702a.setSpeed(aVar.d());
            }
            IjkMediaPlayer.native_setLogLevel(f11700d);
            a(this.f11702a, list);
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    @Override // e.s.a.h.a
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // e.s.a.h.a
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // e.s.a.h.a
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // e.s.a.h.a
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
        }
    }

    @Override // e.s.a.h.a
    public void releaseSurface() {
        Surface surface = this.f11704c;
        if (surface != null) {
            surface.release();
            this.f11704c = null;
        }
    }

    @Override // e.s.a.h.a
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // e.s.a.h.a
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // e.s.a.h.a
    public void setSpeed(float f2, boolean z) {
        if (f2 > 0.0f) {
            try {
                if (this.f11702a != null) {
                    this.f11702a.setSpeed(f2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (z) {
                c cVar = new c(4, "soundtouch", 1);
                List<c> a2 = a();
                if (a2 != null) {
                    a2.add(cVar);
                } else {
                    a2 = new ArrayList<>();
                    a2.add(cVar);
                }
                a(a2);
            }
        }
    }

    @Override // e.s.a.h.a
    public void setSpeedPlaying(float f2, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f2);
            this.f11702a.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // e.s.a.h.a
    public void showDisplay(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f11702a) == null) {
            Surface surface = (Surface) message.obj;
            this.f11704c = surface;
            if (this.f11702a != null && surface.isValid()) {
                this.f11702a.setSurface(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.setSurface(null);
    }

    @Override // e.s.a.h.a
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // e.s.a.h.a
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f11702a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }

    public List<c> a() {
        return this.f11703b;
    }

    public void a(List<c> list) {
        this.f11703b = list;
    }
}
