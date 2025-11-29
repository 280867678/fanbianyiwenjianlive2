package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.video.DummySurface;
import com.shuyu.gsyvideoplayer.h.c;
import com.shuyu.gsyvideoplayer.i.a;
import java.util.List;
import tv.danmaku.ijk.media.player.d;

/* compiled from: Exo2PlayerManager.java */
/* loaded from: classes2.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private f f10656a;

    /* renamed from: b  reason: collision with root package name */
    private Surface f10657b;

    /* renamed from: c  reason: collision with root package name */
    private DummySurface f10658c;

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Context context, Message message, List<c> list, com.shuyu.gsyvideoplayer.f.b bVar) {
        this.f10656a = new f(context);
        this.f10656a.a(3);
        boolean z = false;
        if (this.f10658c == null) {
            this.f10658c = DummySurface.a(context, false);
        }
        com.shuyu.gsyvideoplayer.h.a aVar = (com.shuyu.gsyvideoplayer.h.a) message.obj;
        try {
            this.f10656a.c(aVar.f());
            f fVar = this.f10656a;
            if (aVar.b() != null && aVar.b().size() > 0) {
                z = true;
            }
            fVar.h(z);
            if (!aVar.e() || bVar == null) {
                this.f10656a.g(aVar.e());
                this.f10656a.a(aVar.a());
                this.f10656a.a(context, Uri.parse(aVar.d()), aVar.b());
            } else {
                bVar.a(context, this.f10656a, aVar.d(), aVar.b(), aVar.a());
            }
            if (aVar.c() != 1.0f && aVar.c() > 0.0f) {
                this.f10656a.a(aVar.c(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void b(float f, boolean z) {
        f fVar = this.f10656a;
        if (fVar != null) {
            try {
                fVar.a(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int d() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long e() {
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public boolean f() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void g() {
        Surface surface = this.f10657b;
        if (surface != null) {
            surface.release();
            this.f10657b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getCurrentPosition() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getDuration() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarDen() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarNum() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public d h() {
        return this.f10656a;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public boolean isPlaying() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void pause() {
        f fVar = this.f10656a;
        if (fVar != null) {
            fVar.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void release() {
        f fVar = this.f10656a;
        if (fVar != null) {
            fVar.a((Surface) null);
            this.f10656a.release();
        }
        DummySurface dummySurface = this.f10658c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f10658c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void seekTo(long j) {
        f fVar = this.f10656a;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void start() {
        f fVar = this.f10656a;
        if (fVar != null) {
            fVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void stop() {
        f fVar = this.f10656a;
        if (fVar != null) {
            fVar.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int b() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.b();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Message message) {
        f fVar = this.f10656a;
        if (fVar != null) {
            Object obj = message.obj;
            if (obj == null) {
                fVar.a(this.f10658c);
                return;
            }
            Surface surface = (Surface) obj;
            this.f10657b = surface;
            fVar.a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(boolean z) {
        f fVar = this.f10656a;
        if (fVar == null) {
            return;
        }
        if (z) {
            fVar.setVolume(0.0f, 0.0f);
        } else {
            fVar.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int a() {
        f fVar = this.f10656a;
        if (fVar != null) {
            return fVar.o();
        }
        return 0;
    }
}
