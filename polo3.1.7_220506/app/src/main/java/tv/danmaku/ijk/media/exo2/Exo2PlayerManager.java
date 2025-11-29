package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.video.DummySurface;
import java.util.List;
import p067e.p291s.p292a.p294e.ICacheManager;
import p067e.p291s.p292a.p296g.GSYModel;
import p067e.p291s.p292a.p296g.VideoOptionModel;
import p067e.p291s.p292a.p297h.IPlayerManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes.dex */
public class Exo2PlayerManager implements IPlayerManager {
    public DummySurface dummySurface;
    public IjkExo2MediaPlayer mediaPlayer;
    public Surface surface;

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getBufferedPercentage() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getBufferedPercentage();
        }
        return 0;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getCurrentPosition() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getDuration() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public IMediaPlayer getMediaPlayer() {
        return this.mediaPlayer;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public long getNetSpeed() {
        return 0L;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoHeight() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoSarDen() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoSarNum() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public int getVideoWidth() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.mediaPlayer = new IjkExo2MediaPlayer(context);
        this.mediaPlayer.setAudioStreamType(3);
        boolean z = false;
        if (this.dummySurface == null) {
            this.dummySurface = DummySurface.m18862a(context, false);
        }
        GSYModel aVar = (GSYModel) message.obj;
        try {
            this.mediaPlayer.setLooping(aVar.m4642g());
            IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
            if (aVar.m4647b() != null && aVar.m4647b().size() > 0) {
                z = true;
            }
            ijkExo2MediaPlayer.setPreview(z);
            if (!aVar.m4643f() || bVar == null) {
                this.mediaPlayer.setCache(aVar.m4643f());
                this.mediaPlayer.setCacheDir(aVar.m4648a());
                this.mediaPlayer.setOverrideExtension(aVar.m4646c());
                this.mediaPlayer.setDataSource(context, Uri.parse(aVar.m4644e()), aVar.m4647b());
            } else {
                bVar.doCacheLogic(context, this.mediaPlayer, aVar.m4644e(), aVar.m4647b(), aVar.m4648a());
            }
            if (aVar.m4645d() != 1.0f && aVar.m4645d() > 0.0f) {
                this.mediaPlayer.setSpeed(aVar.m4645d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public boolean isPlaying() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public boolean isSurfaceSupportLockCanvas() {
        return false;
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void pause() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.pause();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void release() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.setSurface(null);
            this.mediaPlayer.release();
        }
        DummySurface dummySurface = this.dummySurface;
        if (dummySurface != null) {
            dummySurface.release();
            this.dummySurface = null;
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void releaseSurface() {
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
            this.surface = null;
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void seekTo(long j) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.seekTo(j);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setNeedMute(boolean z) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer == null) {
            return;
        }
        if (z) {
            ijkExo2MediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkExo2MediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setSpeed(float f, boolean z) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            try {
                ijkExo2MediaPlayer.setSpeed(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void setSpeedPlaying(float f, boolean z) {
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void showDisplay(Message message) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            Object obj = message.obj;
            if (obj == null) {
                ijkExo2MediaPlayer.setSurface(this.dummySurface);
                return;
            }
            Surface surface = (Surface) obj;
            this.surface = surface;
            ijkExo2MediaPlayer.setSurface(surface);
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void start() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.start();
        }
    }

    @Override // p067e.p291s.p292a.p297h.IPlayerManager
    public void stop() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.mediaPlayer;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.stop();
        }
    }
}
