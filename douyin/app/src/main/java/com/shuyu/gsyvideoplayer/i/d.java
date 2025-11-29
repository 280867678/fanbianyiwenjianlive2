package com.shuyu.gsyvideoplayer.i;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.h.a;
import com.shuyu.gsyvideoplayer.h.c;
import java.util.List;
import tv.danmaku.ijk.media.player.b;

/* compiled from: SystemPlayerManager.java */
/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    private b f9474a;

    /* renamed from: b  reason: collision with root package name */
    private Surface f9475b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9476c;

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int a() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Context context, Message message, List<c> list, com.shuyu.gsyvideoplayer.f.b bVar) {
        this.f9474a = new b();
        this.f9474a.a(3);
        this.f9476c = false;
        a aVar = (a) message.obj;
        try {
            if (!aVar.e() || bVar == null) {
                this.f9474a.a(context, Uri.parse(aVar.d()), aVar.b());
            } else {
                bVar.a(context, this.f9474a, aVar.d(), aVar.b(), aVar.a());
            }
            this.f9474a.c(aVar.f());
            if (aVar.c() != 1.0f && aVar.c() > 0.0f) {
                a(aVar.c());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void b(float f, boolean z) {
        a(f);
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int d() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.d();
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
        Surface surface = this.f9475b;
        if (surface != null) {
            surface.release();
            this.f9475b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getCurrentPosition() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getDuration() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarDen() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarNum() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public tv.danmaku.ijk.media.player.d h() {
        return this.f9474a;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public boolean isPlaying() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void pause() {
        b bVar = this.f9474a;
        if (bVar != null) {
            bVar.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void release() {
        b bVar = this.f9474a;
        if (bVar != null) {
            this.f9476c = true;
            bVar.release();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void seekTo(long j) {
        b bVar = this.f9474a;
        if (bVar != null) {
            bVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void start() {
        b bVar = this.f9474a;
        if (bVar != null) {
            bVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void stop() {
        b bVar = this.f9474a;
        if (bVar != null) {
            bVar.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int b() {
        b bVar = this.f9474a;
        if (bVar != null) {
            return bVar.b();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Message message) {
        b bVar;
        if (message.obj != null || (bVar = this.f9474a) == null || this.f9476c) {
            Object obj = message.obj;
            if (obj != null) {
                Surface surface = (Surface) obj;
                this.f9475b = surface;
                if (this.f9474a != null && surface.isValid() && !this.f9476c) {
                    this.f9474a.a(surface);
                    return;
                }
                return;
            }
            return;
        }
        bVar.a((Surface) null);
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(boolean z) {
        try {
            if (this.f9474a != null && !this.f9476c) {
                if (z) {
                    this.f9474a.setVolume(0.0f, 0.0f);
                } else {
                    this.f9474a.setVolume(1.0f, 1.0f);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(float f) {
        b bVar;
        if (!this.f9476c && (bVar = this.f9474a) != null && bVar.o() != null && this.f9474a.g()) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    PlaybackParams playbackParams = new PlaybackParams();
                    playbackParams.setSpeed(f);
                    this.f9474a.o().setPlaybackParams(playbackParams);
                } else {
                    com.shuyu.gsyvideoplayer.k.c.a(" not support setSpeed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
