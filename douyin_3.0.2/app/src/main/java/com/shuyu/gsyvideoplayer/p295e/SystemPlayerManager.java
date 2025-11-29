package com.shuyu.gsyvideoplayer.p295e;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import com.shuyu.gsyvideoplayer.p294d.GSYModel;
import com.shuyu.gsyvideoplayer.p294d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import java.util.List;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e.d */
/* loaded from: classes2.dex */
public class SystemPlayerManager implements IPlayerManager {

    /* renamed from: a */
    private AndroidMediaPlayer f30105a;

    /* renamed from: b */
    private Surface f30106b;

    /* renamed from: c */
    private boolean f30107c;

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo392b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: p */
    public boolean mo378p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public IMediaPlayer mo399a() {
        return this.f30105a;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.f30105a = new AndroidMediaPlayer();
        this.f30105a.mo136c(3);
        this.f30107c = false;
        GSYModel aVar = (GSYModel) message.obj;
        try {
            if (!aVar.m5647e() || bVar == null) {
                this.f30105a.mo150a(context, Uri.parse(aVar.m5657a()), aVar.m5651b());
            } else {
                bVar.mo374a(context, this.f30105a, aVar.m5657a(), aVar.m5651b(), aVar.m5646f());
            }
            this.f30105a.mo133d(aVar.m5649c());
            if (aVar.m5648d() != 1.0f && aVar.m5648d() > 0.0f) {
                m5622a(aVar.m5648d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        AndroidMediaPlayer bVar;
        if (message.obj == null && (bVar = this.f30105a) != null && !this.f30107c) {
            bVar.mo109a((Surface) null);
        } else if (message.obj != null) {
            Surface surface = (Surface) message.obj;
            this.f30106b = surface;
            if (this.f30105a != null && surface.isValid() && !this.f30107c) {
                this.f30105a.mo109a(surface);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        m5622a(f);
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        try {
            if (this.f30105a != null && !this.f30107c) {
                if (z) {
                    this.f30105a.setVolume(0.0f, 0.0f);
                } else {
                    this.f30105a.setVolume(1.0f, 1.0f);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo393b() {
        Surface surface = this.f30106b;
        if (surface != null) {
            surface.release();
            this.f30106b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            this.f30107c = true;
            bVar.mo105p();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        AndroidMediaPlayer bVar = this.f30105a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            bVar.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            bVar.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            bVar.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            bVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        AndroidMediaPlayer bVar = this.f30105a;
        if (bVar != null) {
            return bVar.mo124k();
        }
        return 1;
    }

    /* renamed from: a */
    private void m5622a(float f) {
        AndroidMediaPlayer bVar;
        if (!this.f30107c && (bVar = this.f30105a) != null && bVar.m202a() != null && this.f30105a.mo121o()) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    PlaybackParams playbackParams = new PlaybackParams();
                    playbackParams.setSpeed(f);
                    this.f30105a.m202a().setPlaybackParams(playbackParams);
                } else {
                    Debuger.m5571c(" not support setSpeed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
