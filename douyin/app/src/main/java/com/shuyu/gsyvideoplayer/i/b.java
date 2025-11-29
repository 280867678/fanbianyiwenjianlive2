package com.shuyu.gsyvideoplayer.i;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.h.c;
import com.shuyu.gsyvideoplayer.k.f;
import com.shuyu.gsyvideoplayer.k.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.d;
import tv.danmaku.ijk.media.player.g;

/* compiled from: IjkPlayerManager.java */
/* loaded from: classes2.dex */
public class b implements com.shuyu.gsyvideoplayer.i.a {

    /* renamed from: d  reason: collision with root package name */
    private static int f9469d = 1;
    private static g e;

    /* renamed from: a  reason: collision with root package name */
    private IjkMediaPlayer f9470a;

    /* renamed from: b  reason: collision with root package name */
    private List<c> f9471b;

    /* renamed from: c  reason: collision with root package name */
    private Surface f9472c;

    /* compiled from: IjkPlayerManager.java */
    /* loaded from: classes2.dex */
    class a implements IjkMediaPlayer.f {
        a() {
        }

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.f
        public boolean a(int i, Bundle bundle) {
            return true;
        }
    }

    public static g i() {
        return e;
    }

    public static int j() {
        return f9469d;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int a() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Context context, Message message, List<c> list, com.shuyu.gsyvideoplayer.f.b bVar) {
        g gVar = e;
        this.f9470a = gVar == null ? new IjkMediaPlayer() : new IjkMediaPlayer(gVar);
        this.f9470a.a(3);
        this.f9470a.a(new a());
        com.shuyu.gsyvideoplayer.h.a aVar = (com.shuyu.gsyvideoplayer.h.a) message.obj;
        String d2 = aVar.d();
        try {
            if (f.g()) {
                com.shuyu.gsyvideoplayer.k.c.b("enable mediaCodec");
                this.f9470a.a(4, "mediacodec", 1L);
                this.f9470a.a(4, "mediacodec-auto-rotate", 1L);
                this.f9470a.a(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar.e() && bVar != null) {
                bVar.a(context, this.f9470a, d2, aVar.b(), aVar.a());
            } else if (!TextUtils.isEmpty(d2)) {
                Uri parse = Uri.parse(d2);
                if (parse.getScheme().equals("android.resource")) {
                    this.f9470a.a(o.a(context, parse));
                } else {
                    this.f9470a.a(d2, aVar.b());
                }
            } else {
                this.f9470a.a(d2, aVar.b());
            }
            this.f9470a.c(aVar.f());
            if (aVar.c() != 1.0f && aVar.c() > 0.0f) {
                this.f9470a.b(aVar.c());
            }
            IjkMediaPlayer.native_setLogLevel(f9469d);
            a(this.f9470a, list);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void b(float f, boolean z) {
        if (f > 0.0f) {
            try {
                if (this.f9470a != null) {
                    this.f9470a.b(f);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (z) {
                c cVar = new c(4, "soundtouch", 1);
                List<c> c2 = c();
                if (c2 != null) {
                    c2.add(cVar);
                } else {
                    c2 = new ArrayList<>();
                    c2.add(cVar);
                }
                a(c2);
            }
        }
    }

    public List<c> c() {
        return this.f9471b;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int d() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long e() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.D();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public boolean f() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void g() {
        Surface surface = this.f9472c;
        if (surface != null) {
            surface.release();
            this.f9472c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public d h() {
        return this.f9470a;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void pause() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void release() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void seekTo(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void start() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void stop() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public int b() {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.b();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f9470a) == null) {
            Surface surface = (Surface) message.obj;
            this.f9472c = surface;
            if (this.f9470a != null && surface.isValid()) {
                this.f9470a.a(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.a((Surface) null);
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.i.a
    public void a(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f9470a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.b(f);
            this.f9470a.a(4, "soundtouch", z ? 1L : 0L);
        }
    }

    private void a(IjkMediaPlayer ijkMediaPlayer, List<c> list) {
        if (list != null && list.size() > 0) {
            for (c cVar : list) {
                if (cVar.e() == 0) {
                    ijkMediaPlayer.a(cVar.a(), cVar.b(), cVar.c());
                } else {
                    ijkMediaPlayer.a(cVar.a(), cVar.b(), cVar.d());
                }
            }
        }
    }

    public void a(List<c> list) {
        this.f9471b = list;
    }

    public static void a(g gVar) {
        e = gVar;
    }

    public static void a(int i) {
        f9469d = i;
    }
}
