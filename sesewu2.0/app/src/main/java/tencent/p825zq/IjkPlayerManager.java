package tencent.p825zq;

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
import tencent.p732wq.ICacheManager;
import tencent.p794yq.GSYModel;
import tencent.p794yq.VideoOptionModel;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.zq.d */
/* loaded from: classes.dex */
public class IjkPlayerManager extends BasePlayerManager {

    /* renamed from: a */
    public IjkMediaPlayer f27612a;

    /* renamed from: b */
    public List<VideoOptionModel> f27613b;

    /* renamed from: c */
    public Surface f27614c;

    /* compiled from: IjkPlayerManager.java */
    /* renamed from: tencent.zq.d$a */
    /* loaded from: classes.dex */
    public class C7291a implements IjkMediaPlayer.OnNativeInvokeListener {
        public C7291a(IjkPlayerManager dVar) {
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            return true;
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // tencent.p825zq.IPlayerManager
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // tencent.p825zq.IPlayerManager
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // tencent.p825zq.IPlayerManager
    public IMediaPlayer getMediaPlayer() {
        return this.f27612a;
    }

    @Override // tencent.p825zq.IPlayerManager
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // tencent.p825zq.IPlayerManager
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // tencent.p825zq.IPlayerManager
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // tencent.p825zq.IPlayerManager
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // tencent.p825zq.IPlayerManager
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // tencent.p825zq.IPlayerManager
    public void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager aVar) {
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        this.f27612a = ijkMediaPlayer;
        ijkMediaPlayer.setAudioStreamType(3);
        this.f27612a.setOnNativeInvokeListener(new C7291a(this));
        GSYModel aVar2 = (GSYModel) message.obj;
        String str = aVar2.f26659a;
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f27612a.setOption(4, "mediacodec", 1L);
                this.f27612a.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f27612a.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar2.f26664f && aVar != null) {
                aVar.doCacheLogic(context, this.f27612a, str, aVar2.f26661c, aVar2.f26660b);
            } else if (!TextUtils.isEmpty(str)) {
                Uri parse = Uri.parse(str);
                if (parse != null && parse.getScheme() != null && parse.getScheme().equals("android.resource")) {
                    this.f27612a.setDataSource(RawDataSourceProvider.create(context, parse));
                } else if (parse == null || parse.getScheme() == null || !parse.getScheme().equals("content")) {
                    this.f27612a.setDataSource(str, aVar2.f26661c);
                } else {
                    try {
                        this.f27612a.setDataSource(context.getContentResolver().openFileDescriptor(parse, "r").getFileDescriptor());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                this.f27612a.setDataSource(str, aVar2.f26661c);
            }
            this.f27612a.setLooping(aVar2.f26663e);
            float f = aVar2.f26662d;
            if (f != 1.0f && f > 0.0f) {
                this.f27612a.setSpeed(f);
            }
            IjkMediaPlayer.native_setLogLevel(1);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        initSuccess(aVar2);
    }

    @Override // tencent.p825zq.IPlayerManager
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // tencent.p825zq.IPlayerManager
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // tencent.p825zq.IPlayerManager
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
            this.f27612a = null;
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void releaseSurface() {
        if (this.f27614c != null) {
            this.f27614c = null;
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void setSpeed(float f, boolean z) {
        ArrayList arrayList;
        if (f > 0.0f) {
            try {
                IjkMediaPlayer ijkMediaPlayer = this.f27612a;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (z) {
                VideoOptionModel cVar = new VideoOptionModel(4, "soundtouch", 1);
                List<VideoOptionModel> list = this.f27613b;
                if (list != null) {
                    list.add(cVar);
                    arrayList = list;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(cVar);
                    arrayList = arrayList2;
                }
                this.f27613b = arrayList;
            }
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void setSpeedPlaying(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f27612a.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void showDisplay(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        Object obj = message.obj;
        if (obj != null || (ijkMediaPlayer = this.f27612a) == null) {
            Surface surface = (Surface) obj;
            this.f27614c = surface;
            if (this.f27612a != null && surface.isValid()) {
                this.f27612a.setSurface(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.setSurface(null);
    }

    @Override // tencent.p825zq.IPlayerManager
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // tencent.p825zq.IPlayerManager
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f27612a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }
}
