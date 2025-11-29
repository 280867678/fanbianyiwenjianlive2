package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.video.DummySurface;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import com.shuyu.gsyvideoplayer.p323d.GSYModel;
import com.shuyu.gsyvideoplayer.p323d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p324e.IPlayerManager;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tv.danmaku.ijk.media.exo2.b */
/* loaded from: classes2.dex */
public class Exo2PlayerManager implements IPlayerManager {

    /* renamed from: a */
    private IjkExo2MediaPlayer f37667a;

    /* renamed from: b */
    private Surface f37668b;

    /* renamed from: c */
    private DummySurface f37669c;

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: b */
    public void mo392b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: p */
    public boolean mo378p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public IMediaPlayer mo399a() {
        return this.f37667a;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.f37667a = new IjkExo2MediaPlayer(context);
        this.f37667a.mo136c(3);
        boolean z = false;
        if (this.f37669c == null) {
            this.f37669c = DummySurface.m22688a(context, false);
        }
        GSYModel aVar = (GSYModel) message.obj;
        try {
            this.f37667a.mo133d(aVar.m5570c());
            IjkExo2MediaPlayer fVar = this.f37667a;
            if (aVar.m5572b() != null && aVar.m5572b().size() > 0) {
                z = true;
            }
            fVar.m304g(z);
            if (!aVar.m5568e() || bVar == null) {
                this.f37667a.m302h(aVar.m5568e());
                this.f37667a.m326a(aVar.m5567f());
                this.f37667a.mo150a(context, Uri.parse(aVar.m5578a()), aVar.m5572b());
            } else {
                bVar.mo374a(context, this.f37667a, aVar.m5578a(), aVar.m5572b(), aVar.m5567f());
            }
            if (aVar.m5569d() != 1.0f && aVar.m5569d() > 0.0f) {
                this.f37667a.m353a(aVar.m5569d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        if (this.f37667a != null) {
            if (message.obj == null) {
                this.f37667a.mo109a(this.f37669c);
                return;
            }
            Surface surface = (Surface) message.obj;
            this.f37668b = surface;
            this.f37667a.mo109a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            try {
                fVar.m353a(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar == null) {
            return;
        }
        if (z) {
            fVar.setVolume(0.0f, 0.0f);
        } else {
            fVar.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: b */
    public void mo393b() {
        Surface surface = this.f37668b;
        if (surface != null) {
            surface.release();
            this.f37668b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            fVar.mo109a((Surface) null);
            this.f37667a.mo105p();
        }
        DummySurface dummySurface = this.f37669c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f37669c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.m294x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            fVar.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            fVar.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            fVar.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        IjkExo2MediaPlayer fVar = this.f37667a;
        if (fVar != null) {
            return fVar.mo124k();
        }
        return 1;
    }
}
