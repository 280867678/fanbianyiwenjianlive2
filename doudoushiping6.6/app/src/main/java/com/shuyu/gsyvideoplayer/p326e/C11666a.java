package com.shuyu.gsyvideoplayer.p326e;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.video.DummySurface;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.p325d.C11662a;
import com.shuyu.gsyvideoplayer.p325d.C11664c;
import java.util.List;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e.a */
/* loaded from: classes4.dex */
public class C11666a implements AbstractC11667b {

    /* renamed from: a */
    private IjkExo2MediaPlayer f39816a;

    /* renamed from: b */
    private Surface f39817b;

    /* renamed from: c */
    private DummySurface f39818c;

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33008a(C11664c cVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33005b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: p */
    public boolean mo32991p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public IMediaPlayer mo33014a() {
        return this.f39816a;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33010a(Context context, Message message, List<C11664c> list, AbstractC11638c cVar) {
        this.f39816a = new IjkExo2MediaPlayer(context);
        this.f39816a.setAudioStreamType(3);
        boolean z = false;
        if (this.f39818c == null) {
            this.f39818c = DummySurface.m47521a(context, false);
        }
        C11662a aVar = (C11662a) message.obj;
        try {
            this.f39816a.setLooping(aVar.m33045c());
            IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
            if (aVar.m33047b() != null && aVar.m33047b().size() > 0) {
                z = true;
            }
            ijkExo2MediaPlayer.setPreview(z);
            if (!aVar.m33043e() || cVar == null) {
                this.f39816a.setCache(aVar.m33043e());
                this.f39816a.setCacheDir(aVar.m33042f());
                this.f39816a.setDataSource(context, Uri.parse(aVar.m33053a()), aVar.m33047b());
            } else {
                cVar.mo33124a(context, this.f39816a, aVar.m33053a(), aVar.m33047b(), aVar.m33042f());
            }
            if (aVar.m33044d() != 1.0f && aVar.m33044d() > 0.0f) {
                this.f39816a.setSpeed(aVar.m33044d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33009a(Message message) {
        if (this.f39816a != null) {
            if (message.obj == null) {
                this.f39816a.setSurface(this.f39818c);
                return;
            }
            Surface surface = (Surface) message.obj;
            this.f39817b = surface;
            this.f39816a.setSurface(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33012a(float f, boolean z) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            try {
                ijkExo2MediaPlayer.setSpeed(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33007a(boolean z) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer == null) {
            return;
        }
        if (z) {
            ijkExo2MediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkExo2MediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33006b() {
        Surface surface = this.f39817b;
        if (surface != null) {
            surface.release();
            this.f39817b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: c */
    public void mo33004c() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.setSurface(null);
            this.f39816a.release();
        }
        DummySurface dummySurface = this.f39818c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f39818c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: d */
    public int mo33003d() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: e */
    public long mo33002e() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: f */
    public void mo33001f() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: g */
    public void mo33000g() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: h */
    public void mo32999h() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: i */
    public int mo32998i() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: j */
    public int mo32997j() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: k */
    public boolean mo32996k() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33011a(long j) {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            ijkExo2MediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: l */
    public long mo32995l() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: m */
    public long mo32994m() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: n */
    public int mo32993n() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: o */
    public int mo32992o() {
        IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f39816a;
        if (ijkExo2MediaPlayer != null) {
            return ijkExo2MediaPlayer.getVideoSarDen();
        }
        return 1;
    }
}
