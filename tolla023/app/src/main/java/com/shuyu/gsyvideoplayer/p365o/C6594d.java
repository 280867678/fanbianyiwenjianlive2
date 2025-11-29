package com.shuyu.gsyvideoplayer.p365o;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p362l.AbstractC6575b;
import com.shuyu.gsyvideoplayer.p364n.C6588a;
import com.shuyu.gsyvideoplayer.p364n.C6590c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.RawDataSourceProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.o.d */
/* loaded from: classes.dex */
public class C6594d extends AbstractC6591a {

    /* renamed from: a */
    private static int f26068a = 1;

    /* renamed from: b */
    private static IjkLibLoader f26069b;

    /* renamed from: c */
    private IjkMediaPlayer f26070c;

    /* renamed from: d */
    private List<C6590c> f26071d;

    /* renamed from: e */
    private Surface f26072e;

    /* renamed from: com.shuyu.gsyvideoplayer.o.d$a */
    /* loaded from: classes.dex */
    class C6595a implements IjkMediaPlayer.OnNativeInvokeListener {
        C6595a() {
            C6594d.this = r1;
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            return true;
        }
    }

    /* renamed from: b */
    private void m5087b(IjkMediaPlayer ijkMediaPlayer, List<C6590c> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C6590c c6590c : list) {
            if (c6590c.m5091e() == 0) {
                ijkMediaPlayer.setOption(c6590c.m5095a(), c6590c.m5094b(), c6590c.m5093c());
            } else {
                ijkMediaPlayer.setOption(c6590c.m5095a(), c6590c.m5094b(), c6590c.m5092d());
            }
        }
    }

    /* renamed from: a */
    public List<C6590c> m5088a() {
        return this.f26071d;
    }

    /* renamed from: c */
    public void m5086c(List<C6590c> list) {
        this.f26071d = list;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public IMediaPlayer getMediaPlayer() {
        return this.f26070c;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void initVideoPlayer(Context context, Message message, List<C6590c> list, AbstractC6575b abstractC6575b) {
        IjkMediaPlayer ijkMediaPlayer;
        Map<String, String> m5101b;
        IjkMediaPlayer ijkMediaPlayer2 = f26069b == null ? new IjkMediaPlayer() : new IjkMediaPlayer(f26069b);
        this.f26070c = ijkMediaPlayer2;
        ijkMediaPlayer2.setAudioStreamType(3);
        this.f26070c.setOnNativeInvokeListener(new C6595a());
        C6588a c6588a = (C6588a) message.obj;
        String m5098e = c6588a.m5098e();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f26070c.setOption(4, "mediacodec", 1L);
                this.f26070c.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f26070c.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (!c6588a.m5097f() || abstractC6575b == null) {
                if (!TextUtils.isEmpty(m5098e)) {
                    Uri parse = Uri.parse(m5098e);
                    if (parse != null && parse.getScheme() != null && parse.getScheme().equals("android.resource")) {
                        this.f26070c.setDataSource(RawDataSourceProvider.create(context, parse));
                    } else if (parse == null || parse.getScheme() == null || !parse.getScheme().equals("content")) {
                        ijkMediaPlayer = this.f26070c;
                        m5101b = c6588a.m5101b();
                    } else {
                        try {
                            this.f26070c.setDataSource(context.getContentResolver().openFileDescriptor(parse, "r").getFileDescriptor());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    ijkMediaPlayer = this.f26070c;
                    m5101b = c6588a.m5101b();
                }
                ijkMediaPlayer.setDataSource(m5098e, m5101b);
            } else {
                abstractC6575b.doCacheLogic(context, this.f26070c, m5098e, c6588a.m5101b(), c6588a.m5102a());
            }
            this.f26070c.setLooping(c6588a.m5096g());
            if (c6588a.m5099d() != 1.0f && c6588a.m5099d() > 0.0f) {
                this.f26070c.setSpeed(c6588a.m5099d());
            }
            IjkMediaPlayer.native_setLogLevel(f26068a);
            m5087b(this.f26070c, list);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        initSuccess(c6588a);
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
            this.f26070c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void releaseSurface() {
        if (this.f26072e != null) {
            this.f26072e = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            float f = z ? 0.0f : 1.0f;
            ijkMediaPlayer.setVolume(f, f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void setSpeed(float f, boolean z) {
        if (f > 0.0f) {
            try {
                IjkMediaPlayer ijkMediaPlayer = this.f26070c;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!z) {
                return;
            }
            C6590c c6590c = new C6590c(4, "soundtouch", 1);
            List<C6590c> m5088a = m5088a();
            if (m5088a == null) {
                m5088a = new ArrayList<>();
            }
            m5088a.add(c6590c);
            m5086c(m5088a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void setSpeedPlaying(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f26070c.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void showDisplay(Message message) {
        Surface surface;
        IjkMediaPlayer ijkMediaPlayer;
        Object obj = message.obj;
        if (obj != null || (ijkMediaPlayer = this.f26070c) == null) {
            surface = (Surface) obj;
            this.f26072e = surface;
            if (this.f26070c == null || !surface.isValid()) {
                return;
            }
            ijkMediaPlayer = this.f26070c;
        } else {
            surface = null;
        }
        ijkMediaPlayer.setSurface(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p365o.AbstractC6593c
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f26070c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }
}
