package com.shuyu.gsyvideoplayer.p295e;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import com.shuyu.gsyvideoplayer.p294d.GSYModel;
import com.shuyu.gsyvideoplayer.p294d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p296f.RawDataSourceProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e.b */
/* loaded from: classes2.dex */
public class IjkPlayerManager implements IPlayerManager {

    /* renamed from: a */
    private static int f30098a = 1;

    /* renamed from: b */
    private static IjkLibLoader f30099b;

    /* renamed from: c */
    private IjkMediaPlayer f30100c;

    /* renamed from: d */
    private List<VideoOptionModel> f30101d;

    /* renamed from: e */
    private Surface f30102e;

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: p */
    public boolean mo378p() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public IMediaPlayer mo399a() {
        return this.f30100c;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        IjkLibLoader gVar = f30099b;
        this.f30100c = gVar == null ? new IjkMediaPlayer() : new IjkMediaPlayer(gVar);
        this.f30100c.mo136c(3);
        this.f30100c.m263a(new IjkMediaPlayer.AbstractC6581e() { // from class: com.shuyu.gsyvideoplayer.e.b.1
            @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.AbstractC6581e
            /* renamed from: a */
            public boolean mo232a(int i, Bundle bundle) {
                return true;
            }
        });
        GSYModel aVar = (GSYModel) message.obj;
        String a = aVar.m5657a();
        try {
            if (GSYVideoType.m5470e()) {
                Debuger.m5578a("enable mediaCodec");
                this.f30100c.m272a(4, "mediacodec", 1L);
                this.f30100c.m272a(4, "mediacodec-auto-rotate", 1L);
                this.f30100c.m272a(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar.m5647e() && bVar != null) {
                bVar.mo374a(context, this.f30100c, a, aVar.m5651b(), aVar.m5646f());
            } else if (!TextUtils.isEmpty(a)) {
                Uri parse = Uri.parse(a);
                if (parse.getScheme().equals("android.resource")) {
                    this.f30100c.mo147a(RawDataSourceProvider.m5298a(context, parse));
                } else {
                    this.f30100c.m266a(a, aVar.m5651b());
                }
            } else {
                this.f30100c.m266a(a, aVar.m5651b());
            }
            this.f30100c.mo133d(aVar.m5649c());
            if (aVar.m5648d() != 1.0f && aVar.m5648d() > 0.0f) {
                this.f30100c.m274a(aVar.m5648d());
            }
            IjkMediaPlayer ijkMediaPlayer = this.f30100c;
            IjkMediaPlayer.native_setLogLevel(f30098a);
            m5629a(this.f30100c, list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f30100c) == null) {
            Surface surface = (Surface) message.obj;
            this.f30102e = surface;
            if (this.f30100c != null && surface.isValid()) {
                this.f30100c.mo109a(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.mo109a((Surface) null);
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        if (f > 0.0f) {
            try {
                if (this.f30100c != null) {
                    this.f30100c.m274a(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (z) {
                VideoOptionModel cVar = new VideoOptionModel(4, "soundtouch", 1);
                List<VideoOptionModel> q = m5627q();
                if (q != null) {
                    q.add(cVar);
                } else {
                    q = new ArrayList<>();
                    q.add(cVar);
                }
                m5630a(q);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo393b() {
        Surface surface = this.f30102e;
        if (surface != null) {
            surface.release();
            this.f30102e = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.mo105p();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.m283N();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: b */
    public void mo392b(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.m274a(f);
            this.f30100c.m272a(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p295e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        IjkMediaPlayer ijkMediaPlayer = this.f30100c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.mo124k();
        }
        return 1;
    }

    /* renamed from: a */
    private void m5629a(IjkMediaPlayer ijkMediaPlayer, List<VideoOptionModel> list) {
        if (list != null && list.size() > 0) {
            for (VideoOptionModel cVar : list) {
                if (cVar.m5641a() == 0) {
                    ijkMediaPlayer.m272a(cVar.m5638b(), cVar.m5633d(), cVar.m5635c());
                } else {
                    ijkMediaPlayer.m271a(cVar.m5638b(), cVar.m5633d(), cVar.m5632e());
                }
            }
        }
    }

    /* renamed from: q */
    public List<VideoOptionModel> m5627q() {
        return this.f30101d;
    }

    /* renamed from: a */
    public void m5630a(List<VideoOptionModel> list) {
        this.f30101d = list;
    }

    /* renamed from: r */
    public static IjkLibLoader m5626r() {
        return f30099b;
    }

    /* renamed from: a */
    public static void m5628a(IjkLibLoader gVar) {
        f30099b = gVar;
    }

    /* renamed from: s */
    public static int m5625s() {
        return f30098a;
    }

    /* renamed from: a */
    public static void m5631a(int i) {
        f30098a = i;
    }
}
