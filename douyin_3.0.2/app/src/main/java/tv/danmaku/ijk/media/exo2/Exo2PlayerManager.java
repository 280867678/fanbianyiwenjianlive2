package tv.danmaku.ijk.media.exo2;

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
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tv.danmaku.ijk.media.exo2.b */
/* loaded from: classes2.dex */
public class Exo2PlayerManager implements IPlayerManager {

    /* renamed from: a */
    private IjkExo2MediaPlayer f34149a;

    /* renamed from: b */
    private Surface f34150b;

    /* renamed from: c */
    private DummySurface f34151c;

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
        return this.f34149a;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.f34149a = new IjkExo2MediaPlayer(context);
        this.f34149a.mo136c(3);
        boolean z = false;
        if (this.f34151c == null) {
            this.f34151c = DummySurface.m20103a(context, false);
        }
        GSYModel aVar = (GSYModel) message.obj;
        try {
            this.f34149a.mo133d(aVar.m5649c());
            IjkExo2MediaPlayer fVar = this.f34149a;
            if (aVar.m5651b() != null && aVar.m5651b().size() > 0) {
                z = true;
            }
            fVar.m304g(z);
            if (!aVar.m5647e() || bVar == null) {
                this.f34149a.m302h(aVar.m5647e());
                this.f34149a.m326a(aVar.m5646f());
                this.f34149a.mo150a(context, Uri.parse(aVar.m5657a()), aVar.m5651b());
            } else {
                bVar.mo374a(context, this.f34149a, aVar.m5657a(), aVar.m5651b(), aVar.m5646f());
            }
            if (aVar.m5648d() != 1.0f && aVar.m5648d() > 0.0f) {
                this.f34149a.m353a(aVar.m5648d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        if (this.f34149a != null) {
            if (message.obj == null) {
                this.f34149a.mo109a(this.f34151c);
                return;
            }
            Surface surface = (Surface) message.obj;
            this.f34150b = surface;
            this.f34149a.mo109a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            try {
                fVar.m353a(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        IjkExo2MediaPlayer fVar = this.f34149a;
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
        Surface surface = this.f34150b;
        if (surface != null) {
            surface.release();
            this.f34150b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            fVar.mo109a((Surface) null);
            this.f34149a.mo105p();
        }
        DummySurface dummySurface = this.f34151c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f34151c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.m294x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            fVar.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            fVar.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            fVar.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        IjkExo2MediaPlayer fVar = this.f34149a;
        if (fVar != null) {
            return fVar.mo124k();
        }
        return 1;
    }
}
