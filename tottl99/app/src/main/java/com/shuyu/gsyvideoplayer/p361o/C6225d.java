package com.shuyu.gsyvideoplayer.p361o;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p358l.AbstractC6206b;
import com.shuyu.gsyvideoplayer.p360n.C6219a;
import com.shuyu.gsyvideoplayer.p360n.C6221c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.RawDataSourceProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;
import p485tv.danmaku.ijk.media.player.IjkLibLoader;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.o.d */
/* loaded from: classes.dex */
public class C6225d extends AbstractC6222a {

    /* renamed from: a */
    private static int f23156a = 1;

    /* renamed from: b */
    private static IjkLibLoader f23157b;

    /* renamed from: c */
    private IjkMediaPlayer f23158c;

    /* renamed from: d */
    private List<C6221c> f23159d;

    /* renamed from: e */
    private Surface f23160e;

    /* renamed from: com.shuyu.gsyvideoplayer.o.d$a */
    /* loaded from: classes.dex */
    class C6226a implements IjkMediaPlayer.OnNativeInvokeListener {
        C6226a() {
            C6225d.this = r1;
        }

        @Override // p485tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            return true;
        }
    }

    /* renamed from: b */
    private void m27075b(IjkMediaPlayer ijkMediaPlayer, List<C6221c> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C6221c c6221c : list) {
            if (c6221c.mo22603e() == 0) {
                ijkMediaPlayer.setOption(c6221c.mo22599a(), c6221c.mo22600b(), c6221c.mo22601c());
            } else {
                ijkMediaPlayer.setOption(c6221c.mo22599a(), c6221c.mo22600b(), c6221c.mo22602d());
            }
        }
    }

    /* renamed from: a */
    public List<C6221c> mo22630a() {
        return this.f23159d;
    }

    /* renamed from: c */
    public void mo22631c(List<C6221c> list) {
        this.f23159d = list;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public int getBufferedPercentage() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public IMediaPlayer getMediaPlayer() {
        return this.f23158c;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public long getNetSpeed() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void initVideoPlayer(Context context, Message message, List<C6221c> list, AbstractC6206b abstractC6206b) {
        IjkMediaPlayer ijkMediaPlayer;
        Map<String, String> mo22589b;
        IjkMediaPlayer ijkMediaPlayer2 = f23157b == null ? new IjkMediaPlayer() : new IjkMediaPlayer(f23157b);
        this.f23158c = ijkMediaPlayer2;
        ijkMediaPlayer2.setAudioStreamType(3);
        this.f23158c.setOnNativeInvokeListener(new C6226a());
        C6219a c6219a = (C6219a) message.obj;
        String mo22592e = c6219a.mo22592e();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f23158c.setOption(4, "mediacodec", 1L);
                this.f23158c.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f23158c.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (!c6219a.mo22593f() || abstractC6206b == null) {
                if (!TextUtils.isEmpty(mo22592e)) {
                    Uri parse = Uri.parse(mo22592e);
                    if (parse != null && parse.getScheme() != null && parse.getScheme().equals("android.resource")) {
                        this.f23158c.setDataSource(RawDataSourceProvider.create(context, parse));
                    } else if (parse == null || parse.getScheme() == null || !parse.getScheme().equals("content")) {
                        ijkMediaPlayer = this.f23158c;
                        mo22589b = c6219a.mo22589b();
                    } else {
                        try {
                            this.f23158c.setDataSource(context.getContentResolver().openFileDescriptor(parse, "r").getFileDescriptor());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    ijkMediaPlayer = this.f23158c;
                    mo22589b = c6219a.mo22589b();
                }
                ijkMediaPlayer.setDataSource(mo22592e, mo22589b);
            } else {
                abstractC6206b.doCacheLogic(context, this.f23158c, mo22592e, c6219a.mo22589b(), c6219a.mo22588a());
            }
            this.f23158c.setLooping(c6219a.mo22594g());
            if (c6219a.mo22591d() != 1.0f && c6219a.mo22591d() > 0.0f) {
                this.f23158c.setSpeed(c6219a.mo22591d());
            }
            IjkMediaPlayer.native_setLogLevel(f23156a);
            m27075b(this.f23158c, list);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        initSuccess(c6219a);
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public boolean isSurfaceSupportLockCanvas() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
            this.f23158c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void releaseSurface() {
        if (this.f23160e != null) {
            this.f23160e = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void setNeedMute(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            float f = z ? 0.0f : 1.0f;
            ijkMediaPlayer.setVolume(f, f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void setSpeed(float f, boolean z) {
        if (f > 0.0f) {
            try {
                IjkMediaPlayer ijkMediaPlayer = this.f23158c;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!z) {
                return;
            }
            C6221c c6221c = new C6221c(4, "soundtouch", 1);
            List<C6221c> mo22630a = mo22630a();
            if (mo22630a == null) {
                mo22630a = new ArrayList<>();
            }
            mo22630a.add(c6221c);
            mo22631c(mo22630a);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void setSpeedPlaying(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f23158c.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void showDisplay(Message message) {
        Surface surface;
        IjkMediaPlayer ijkMediaPlayer;
        Object obj = message.obj;
        if (obj != null || (ijkMediaPlayer = this.f23158c) == null) {
            surface = (Surface) obj;
            this.f23160e = surface;
            if (this.f23158c == null || !surface.isValid()) {
                return;
            }
            ijkMediaPlayer = this.f23158c;
        } else {
            surface = null;
        }
        ijkMediaPlayer.setSurface(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p361o.AbstractC6224c
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f23158c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }
}
