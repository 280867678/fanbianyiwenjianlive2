package p067e.p291s.p292a.p297h;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.RawDataSourceProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p067e.p291s.p292a.p294e.ICacheManager;
import p067e.p291s.p292a.p296g.GSYModel;
import p067e.p291s.p292a.p296g.VideoOptionModel;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: e.s.a.h.b */
/* loaded from: classes2.dex */
public class IjkPlayerManager implements IPlayerManager {

    /* renamed from: d */
    public static int f17470d = 1;

    /* renamed from: e */
    public static IjkLibLoader f17471e;

    /* renamed from: a */
    public IjkMediaPlayer f17472a;

    /* renamed from: b */
    public List<VideoOptionModel> f17473b;

    /* renamed from: c */
    public Surface f17474c;

    /* compiled from: IjkPlayerManager.java */
    /* renamed from: e.s.a.h.b$a */
    /* loaded from: classes2.dex */
    public class C4778a implements IjkMediaPlayer.OnNativeInvokeListener {
        public C4778a(IjkPlayerManager bVar) {
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            return true;
        }
    }

    /* renamed from: a */
    public final void m4634a(IjkMediaPlayer ijkMediaPlayer, List<VideoOptionModel> list) {
        if (list != null && list.size() > 0) {
            for (VideoOptionModel cVar : list) {
                if (cVar.m4637e() == 0) {
                    ijkMediaPlayer.setOption(cVar.m4641a(), cVar.m4640b(), cVar.m4639c());
                } else {
                    ijkMediaPlayer.setOption(cVar.m4641a(), cVar.m4640b(), cVar.m4638d());
                }
            }
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public IMediaPlayer getMediaPlayer() {
        return this.f17472a;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        IjkLibLoader ijkLibLoader = f17471e;
        this.f17472a = ijkLibLoader == null ? new IjkMediaPlayer() : new IjkMediaPlayer(ijkLibLoader);
        this.f17472a.setAudioStreamType(3);
        this.f17472a.setOnNativeInvokeListener(new C4778a(this));
        GSYModel aVar = (GSYModel) message.obj;
        String e = aVar.m4644e();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f17472a.setOption(4, "mediacodec", 1L);
                this.f17472a.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f17472a.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar.m4643f() && bVar != null) {
                bVar.doCacheLogic(context, this.f17472a, e, aVar.m4647b(), aVar.m4648a());
            } else if (!TextUtils.isEmpty(e)) {
                Uri parse = Uri.parse(e);
                if (parse.getScheme().equals("android.resource")) {
                    this.f17472a.setDataSource(RawDataSourceProvider.create(context, parse));
                } else {
                    this.f17472a.setDataSource(e, aVar.m4647b());
                }
            } else {
                this.f17472a.setDataSource(e, aVar.m4647b());
            }
            this.f17472a.setLooping(aVar.m4642g());
            if (aVar.m4645d() != 1.0f && aVar.m4645d() > 0.0f) {
                this.f17472a.setSpeed(aVar.m4645d());
            }
            IjkMediaPlayer.native_setLogLevel(f17470d);
            m4634a(this.f17472a, list);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void releaseSurface() {
        Surface surface = this.f17474c;
        if (surface != null) {
            surface.release();
            this.f17474c = null;
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setSpeed(float f, boolean z) {
        if (f > 0.0f) {
            try {
                if (this.f17472a != null) {
                    this.f17472a.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (z) {
                VideoOptionModel cVar = new VideoOptionModel(4, "soundtouch", 1);
                List<VideoOptionModel> a = m4636a();
                if (a != null) {
                    a.add(cVar);
                } else {
                    a = new ArrayList<>();
                    a.add(cVar);
                }
                m4635a(a);
            }
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setSpeedPlaying(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f17472a.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void showDisplay(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f17472a) == null) {
            Surface surface = (Surface) message.obj;
            this.f17474c = surface;
            if (this.f17472a != null && surface.isValid()) {
                this.f17472a.setSurface(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.setSurface(null);
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f17472a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }

    /* renamed from: a */
    public List<VideoOptionModel> m4636a() {
        return this.f17473b;
    }

    /* renamed from: a */
    public void m4635a(List<VideoOptionModel> list) {
        this.f17473b = list;
    }
}
