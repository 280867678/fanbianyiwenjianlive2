package com.shuyu.gsyvideoplayer.p326e;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.p325d.C11662a;
import com.shuyu.gsyvideoplayer.p325d.C11664c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.List;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e.e */
/* loaded from: classes4.dex */
public class C11671e implements AbstractC11667b {

    /* renamed from: a */
    private AndroidMediaPlayer f39825a;

    /* renamed from: b */
    private Surface f39826b;

    /* renamed from: c */
    private boolean f39827c;

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33008a(C11664c cVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33005b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: d */
    public int mo33003d() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: p */
    public boolean mo32991p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public IMediaPlayer mo33014a() {
        return this.f39825a;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33010a(Context context, Message message, List<C11664c> list, AbstractC11638c cVar) {
        this.f39825a = new AndroidMediaPlayer();
        this.f39825a.setAudioStreamType(3);
        this.f39827c = false;
        C11662a aVar = (C11662a) message.obj;
        try {
            if (!aVar.m33043e() || cVar == null) {
                this.f39825a.setDataSource(context, Uri.parse(aVar.m33053a()), aVar.m33047b());
            } else {
                cVar.mo33124a(context, this.f39825a, aVar.m33053a(), aVar.m33047b(), aVar.m33042f());
            }
            this.f39825a.setLooping(aVar.m33045c());
            if (aVar.m33044d() != 1.0f && aVar.m33044d() > 0.0f) {
                m33013a(aVar.m33044d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33009a(Message message) {
        AndroidMediaPlayer androidMediaPlayer;
        if (message.obj == null && (androidMediaPlayer = this.f39825a) != null && !this.f39827c) {
            androidMediaPlayer.setSurface(null);
        } else if (message.obj != null) {
            Surface surface = (Surface) message.obj;
            this.f39826b = surface;
            if (this.f39825a != null && surface.isValid() && !this.f39827c) {
                this.f39825a.setSurface(surface);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33012a(float f, boolean z) {
        m33013a(f);
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33007a(boolean z) {
        try {
            if (this.f39825a != null && !this.f39827c) {
                if (z) {
                    this.f39825a.setVolume(0.0f, 0.0f);
                } else {
                    this.f39825a.setVolume(1.0f, 1.0f);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33006b() {
        Surface surface = this.f39826b;
        if (surface != null) {
            surface.release();
            this.f39826b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: c */
    public void mo33004c() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            this.f39827c = true;
            androidMediaPlayer.release();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: e */
    public long mo33002e() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: f */
    public void mo33001f() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: g */
    public void mo33000g() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: h */
    public void mo32999h() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: i */
    public int mo32998i() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: j */
    public int mo32997j() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: k */
    public boolean mo32996k() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33011a(long j) {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            androidMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: l */
    public long mo32995l() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: m */
    public long mo32994m() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: n */
    public int mo32993n() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: o */
    public int mo32992o() {
        AndroidMediaPlayer androidMediaPlayer = this.f39825a;
        if (androidMediaPlayer != null) {
            return androidMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    /* renamed from: a */
    private void m33013a(float f) {
        AndroidMediaPlayer androidMediaPlayer;
        if (!this.f39827c && (androidMediaPlayer = this.f39825a) != null && androidMediaPlayer.getInternalMediaPlayer() != null && this.f39825a.isPlayable()) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    PlaybackParams playbackParams = new PlaybackParams();
                    playbackParams.setSpeed(f);
                    this.f39825a.getInternalMediaPlayer().setPlaybackParams(playbackParams);
                } else {
                    Debuger.printfError(" not support setSpeed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
