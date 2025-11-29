package com.shuyu.gsyvideoplayer.player;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.cache.ICacheManager;
import com.shuyu.gsyvideoplayer.model.GSYModel;
import com.shuyu.gsyvideoplayer.model.VideoOptionModel;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.List;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes2.dex */
public class SystemPlayerManager extends BasePlayerManager {

    /* renamed from: a */
    public Context f32970a;

    /* renamed from: b */
    public AndroidMediaPlayer f32971b;

    /* renamed from: c */
    public Surface f32972c;

    /* renamed from: d */
    public boolean f32973d;

    /* renamed from: e */
    public long f32974e = 0;

    /* renamed from: f */
    public long f32975f = 0;

    /* renamed from: g */
    public boolean f32976g = false;

    /* renamed from: a */
    public final void m8402a(float f) {
        AndroidMediaPlayer androidMediaPlayer;
        if (!this.f32973d && (androidMediaPlayer = this.f32971b) != null && androidMediaPlayer.getInternalMediaPlayer() != null && this.f32971b.isPlayable()) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    PlaybackParams playbackParams = new PlaybackParams();
                    playbackParams.setSpeed(f);
                    this.f32971b.getInternalMediaPlayer().setPlaybackParams(playbackParams);
                } else {
                    Debuger.printfError(" not support setSpeed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public long getCurrentPosition() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public long getDuration() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public IMediaPlayer getMediaPlayer() {
        return this.f32971b;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public long getNetSpeed() {
        if (this.f32971b != null) {
            return getNetSpeed(this.f32970a);
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public int getVideoHeight() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public int getVideoSarDen() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public int getVideoSarNum() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public int getVideoWidth() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager iCacheManager) {
        this.f32970a = context.getApplicationContext();
        this.f32971b = new AndroidMediaPlayer();
        this.f32971b.setAudioStreamType(3);
        this.f32973d = false;
        GSYModel gSYModel = (GSYModel) message.obj;
        try {
            if (!gSYModel.m8415f() || iCacheManager == null) {
                this.f32971b.setDataSource(context, Uri.parse(gSYModel.m8416e()), gSYModel.m8419b());
            } else {
                iCacheManager.doCacheLogic(context, this.f32971b, gSYModel.m8416e(), gSYModel.m8419b(), gSYModel.m8420a());
            }
            this.f32971b.setLooping(gSYModel.m8414g());
            if (gSYModel.m8417d() != 1.0f && gSYModel.m8417d() > 0.0f) {
                m8402a(gSYModel.m8417d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        initSuccess(gSYModel);
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public boolean isPlaying() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public boolean isSurfaceSupportLockCanvas() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void pause() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.pause();
            this.f32976g = false;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void release() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            this.f32973d = true;
            androidMediaPlayer.release();
            this.f32971b = null;
        }
        this.f32974e = 0L;
        this.f32975f = 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void releaseSurface() {
        if (this.f32972c != null) {
            this.f32972c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void seekTo(long j) {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void setNeedMute(boolean z) {
        try {
            if (this.f32971b != null && !this.f32973d) {
                if (z) {
                    this.f32971b.setVolume(0.0f, 0.0f);
                } else {
                    this.f32971b.setVolume(1.0f, 1.0f);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void setSpeed(float f, boolean z) {
        m8402a(f);
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void setSpeedPlaying(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void showDisplay(Message message) {
        AndroidMediaPlayer androidMediaPlayer;
        if (message.obj != null || (androidMediaPlayer = this.f32971b) == null || this.f32973d) {
            Object obj = message.obj;
            if (obj != null) {
                Surface surface = (Surface) obj;
                this.f32972c = surface;
                if (this.f32971b != null && surface.isValid() && !this.f32973d) {
                    this.f32971b.setSurface(surface);
                }
                if (!this.f32976g) {
                    pause();
                    return;
                }
                return;
            }
            return;
        }
        androidMediaPlayer.setSurface(null);
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void start() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.start();
            this.f32976g = true;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.player.IPlayerManager
    public void stop() {
        AndroidMediaPlayer androidMediaPlayer = this.f32971b;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.stop();
            this.f32976g = false;
        }
    }

    public final long getNetSpeed(Context context) {
        if (context == null) {
            return 0L;
        }
        long totalRxBytes = TrafficStats.getUidRxBytes(context.getApplicationInfo().uid) == -1 ? 0L : TrafficStats.getTotalRxBytes() / 1024;
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f32975f;
        if (j == 0) {
            return j;
        }
        long j2 = ((totalRxBytes - this.f32974e) * 1000) / j;
        this.f32975f = currentTimeMillis;
        this.f32974e = totalRxBytes;
        return j2;
    }
}
