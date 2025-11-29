package com.shuyu.gsyvideoplayer.p360o;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p357l.AbstractC6233b;
import com.shuyu.gsyvideoplayer.p359n.C6246a;
import com.shuyu.gsyvideoplayer.p359n.C6248c;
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
public class C6252d extends AbstractC6249a {

    /* renamed from: a */
    private static int f25310a = 1;

    /* renamed from: b */
    private static IjkLibLoader f25311b;

    /* renamed from: c */
    private IjkMediaPlayer f25312c;

    /* renamed from: d */
    private List<C6248c> f25313d;

    /* renamed from: e */
    private Surface f25314e;

    /* renamed from: com.shuyu.gsyvideoplayer.o.d$a */
    /* loaded from: classes.dex */
    class C6253a implements IjkMediaPlayer.OnNativeInvokeListener {
        C6253a() {
            C6252d.this = r1;
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            return true;
        }
    }

    /* renamed from: b */
    private void m4960b(IjkMediaPlayer ijkMediaPlayer, List<C6248c> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C6248c c6248c : list) {
            if (c6248c.m4964e() == 0) {
                ijkMediaPlayer.setOption(c6248c.m4968a(), c6248c.m4967b(), c6248c.m4966c());
            } else {
                ijkMediaPlayer.setOption(c6248c.m4968a(), c6248c.m4967b(), c6248c.m4965d());
            }
        }
    }

    /* renamed from: a */
    public List<C6248c> m4961a() {
        return this.f25313d;
    }

    /* renamed from: c */
    public void m4959c(List<C6248c> list) {
        this.f25313d = list;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public IMediaPlayer getMediaPlayer() {
        return this.f25312c;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void initVideoPlayer(Context context, Message message, List<C6248c> list, AbstractC6233b abstractC6233b) {
        IjkMediaPlayer ijkMediaPlayer;
        Map<String, String> m4974b;
        IjkMediaPlayer ijkMediaPlayer2 = f25311b == null ? new IjkMediaPlayer() : new IjkMediaPlayer(f25311b);
        this.f25312c = ijkMediaPlayer2;
        ijkMediaPlayer2.setAudioStreamType(3);
        this.f25312c.setOnNativeInvokeListener(new C6253a());
        C6246a c6246a = (C6246a) message.obj;
        String m4971e = c6246a.m4971e();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f25312c.setOption(4, "mediacodec", 1L);
                this.f25312c.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f25312c.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (!c6246a.m4970f() || abstractC6233b == null) {
                if (!TextUtils.isEmpty(m4971e)) {
                    Uri parse = Uri.parse(m4971e);
                    if (parse != null && parse.getScheme() != null && parse.getScheme().equals("android.resource")) {
                        this.f25312c.setDataSource(RawDataSourceProvider.create(context, parse));
                    } else if (parse == null || parse.getScheme() == null || !parse.getScheme().equals("content")) {
                        ijkMediaPlayer = this.f25312c;
                        m4974b = c6246a.m4974b();
                    } else {
                        try {
                            this.f25312c.setDataSource(context.getContentResolver().openFileDescriptor(parse, "r").getFileDescriptor());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    ijkMediaPlayer = this.f25312c;
                    m4974b = c6246a.m4974b();
                }
                ijkMediaPlayer.setDataSource(m4971e, m4974b);
            } else {
                abstractC6233b.doCacheLogic(context, this.f25312c, m4971e, c6246a.m4974b(), c6246a.m4975a());
            }
            this.f25312c.setLooping(c6246a.m4969g());
            if (c6246a.m4972d() != 1.0f && c6246a.m4972d() > 0.0f) {
                this.f25312c.setSpeed(c6246a.m4972d());
            }
            IjkMediaPlayer.native_setLogLevel(f25310a);
            m4960b(this.f25312c, list);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        initSuccess(c6246a);
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
            this.f25312c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void releaseSurface() {
        if (this.f25314e != null) {
            this.f25314e = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            float f = z ? 0.0f : 1.0f;
            ijkMediaPlayer.setVolume(f, f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void setSpeed(float f, boolean z) {
        if (f > 0.0f) {
            try {
                IjkMediaPlayer ijkMediaPlayer = this.f25312c;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!z) {
                return;
            }
            C6248c c6248c = new C6248c(4, "soundtouch", 1);
            List<C6248c> m4961a = m4961a();
            if (m4961a == null) {
                m4961a = new ArrayList<>();
            }
            m4961a.add(c6248c);
            m4959c(m4961a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void setSpeedPlaying(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f25312c.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void showDisplay(Message message) {
        Surface surface;
        IjkMediaPlayer ijkMediaPlayer;
        Object obj = message.obj;
        if (obj != null || (ijkMediaPlayer = this.f25312c) == null) {
            surface = (Surface) obj;
            this.f25314e = surface;
            if (this.f25312c == null || !surface.isValid()) {
                return;
            }
            ijkMediaPlayer = this.f25312c;
        } else {
            surface = null;
        }
        ijkMediaPlayer.setSurface(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p360o.AbstractC6251c
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f25312c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }
}
