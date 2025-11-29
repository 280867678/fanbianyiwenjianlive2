package com.niming.weipa.p271c;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.video.DummySurface;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import com.shuyu.gsyvideoplayer.p294d.GSYModel;
import com.shuyu.gsyvideoplayer.p294d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p295e.IPlayerManager;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.niming.weipa.c.c */
/* loaded from: classes2.dex */
public class MyExo2PlayerManager implements IPlayerManager {

    /* renamed from: a */
    private MyIjkExo2MediaPlayer f26950a;

    /* renamed from: b */
    private Surface f26951b;

    /* renamed from: c */
    private DummySurface f26952c;

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo392b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: p */
    public boolean mo378p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public IMediaPlayer mo399a() {
        return this.f26950a;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.f26950a = new MyIjkExo2MediaPlayer(context);
        this.f26950a.mo136c(3);
        boolean z = false;
        if (this.f26952c == null) {
            this.f26952c = DummySurface.m20103a(context, false);
        }
        GSYModel aVar = (GSYModel) message.obj;
        Map<String, String> b = aVar.m5651b();
        b.put("referer", "http://www.qq.com");
        aVar.m5653a(b);
        try {
            this.f26950a.mo133d(aVar.m5649c());
            MyIjkExo2MediaPlayer fVar = this.f26950a;
            if (aVar.m5651b() != null && aVar.m5651b().size() > 0) {
                z = true;
            }
            fVar.m9048g(z);
            if (!aVar.m5647e() || bVar == null) {
                this.f26950a.m9047h(aVar.m5647e());
                this.f26950a.m9050a(aVar.m5646f());
                this.f26950a.mo150a(context, Uri.parse(aVar.m5657a()), aVar.m5651b());
            } else {
                bVar.mo374a(context, this.f26950a, aVar.m5657a(), aVar.m5651b(), aVar.m5646f());
            }
            if (aVar.m5648d() != 1.0f && aVar.m5648d() > 0.0f) {
                this.f26950a.m9052a(aVar.m5648d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        if (this.f26950a != null) {
            if (message.obj == null) {
                this.f26950a.mo109a(this.f26952c);
                return;
            }
            Surface surface = (Surface) message.obj;
            this.f26951b = surface;
            this.f26950a.mo109a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            try {
                fVar.m9052a(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar == null) {
            return;
        }
        if (z) {
            fVar.setVolume(0.0f, 0.0f);
        } else {
            fVar.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo393b() {
        Surface surface = this.f26951b;
        if (surface != null) {
            surface.release();
            this.f26951b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            fVar.mo109a((Surface) null);
            this.f26950a.mo105p();
        }
        DummySurface dummySurface = this.f26952c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f26952c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.m9039x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            fVar.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            fVar.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            fVar.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        MyIjkExo2MediaPlayer fVar = this.f26950a;
        if (fVar != null) {
            return fVar.mo124k();
        }
        return 1;
    }
}
