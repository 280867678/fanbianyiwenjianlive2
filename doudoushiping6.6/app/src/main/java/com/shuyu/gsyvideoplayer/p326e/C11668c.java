package com.shuyu.gsyvideoplayer.p326e;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.p325d.C11662a;
import com.shuyu.gsyvideoplayer.p325d.C11664c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.RawDataSourceProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e.c */
/* loaded from: classes4.dex */
public class C11668c implements AbstractC11667b {

    /* renamed from: a */
    private static int f39819a = 1;

    /* renamed from: b */
    private static IjkLibLoader f39820b;

    /* renamed from: c */
    private IjkMediaPlayer f39821c;

    /* renamed from: d */
    private List<C11664c> f39822d;

    /* renamed from: e */
    private Surface f39823e;

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: d */
    public int mo33003d() {
        return -1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: p */
    public boolean mo32991p() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public IMediaPlayer mo33014a() {
        return this.f39821c;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33010a(Context context, Message message, List<C11664c> list, AbstractC11638c cVar) {
        IjkLibLoader ijkLibLoader = f39820b;
        this.f39821c = ijkLibLoader == null ? new IjkMediaPlayer() : new IjkMediaPlayer(ijkLibLoader);
        this.f39821c.setAudioStreamType(3);
        this.f39821c.setOnNativeInvokeListener(new IjkMediaPlayer.OnNativeInvokeListener() { // from class: com.shuyu.gsyvideoplayer.e.c.1
            @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
            public boolean onNativeInvoke(int i, Bundle bundle) {
                return true;
            }
        });
        C11662a aVar = (C11662a) message.obj;
        String a = aVar.m33053a();
        try {
            if (GSYVideoType.isMediaCodec()) {
                Debuger.printfLog("enable mediaCodec");
                this.f39821c.setOption(4, "mediacodec", 1L);
                this.f39821c.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f39821c.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            if (aVar.m33043e() && cVar != null) {
                cVar.mo33124a(context, this.f39821c, a, aVar.m33047b(), aVar.m33042f());
            } else if (!TextUtils.isEmpty(a)) {
                Uri parse = Uri.parse(a);
                if (parse.getScheme().equals("android.resource")) {
                    this.f39821c.setDataSource(RawDataSourceProvider.create(context, parse));
                } else {
                    this.f39821c.setDataSource(a, aVar.m33047b());
                }
            } else {
                this.f39821c.setDataSource(a, aVar.m33047b());
            }
            this.f39821c.setLooping(aVar.m33045c());
            if (aVar.m33044d() != 1.0f && aVar.m33044d() > 0.0f) {
                this.f39821c.setSpeed(aVar.m33044d());
            }
            IjkMediaPlayer ijkMediaPlayer = this.f39821c;
            IjkMediaPlayer.native_setLogLevel(f39819a);
            m33019a(this.f39821c, list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33009a(Message message) {
        IjkMediaPlayer ijkMediaPlayer;
        if (message.obj != null || (ijkMediaPlayer = this.f39821c) == null) {
            Surface surface = (Surface) message.obj;
            this.f39823e = surface;
            if (this.f39821c != null && surface.isValid()) {
                this.f39821c.setSurface(surface);
                return;
            }
            return;
        }
        ijkMediaPlayer.setSurface(null);
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33012a(float f, boolean z) {
        if (f > 0.0f) {
            try {
                if (this.f39821c != null) {
                    this.f39821c.setSpeed(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (z) {
                C11664c cVar = new C11664c(4, "soundtouch", 1);
                List<C11664c> q = m33018q();
                if (q != null) {
                    q.add(cVar);
                } else {
                    q = new ArrayList<>();
                    q.add(cVar);
                }
                m33021a(q);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33007a(boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer == null) {
            return;
        }
        if (z) {
            ijkMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            ijkMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33006b() {
        Surface surface = this.f39823e;
        if (surface != null) {
            surface.release();
            this.f39823e = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: c */
    public void mo33004c() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.release();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: e */
    public long mo33002e() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: b */
    public void mo33005b(float f, boolean z) {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSpeed(f);
            this.f39821c.setOption(4, "soundtouch", z ? 1L : 0L);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: f */
    public void mo33001f() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: g */
    public void mo33000g() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: h */
    public void mo32999h() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: i */
    public int mo32998i() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: j */
    public int mo32997j() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: k */
    public boolean mo32996k() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33011a(long j) {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: l */
    public long mo32995l() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: m */
    public long mo32994m() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: n */
    public int mo32993n() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: o */
    public int mo32992o() {
        IjkMediaPlayer ijkMediaPlayer = this.f39821c;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p326e.AbstractC11667b
    /* renamed from: a */
    public void mo33008a(C11664c cVar) {
        this.f39821c.setOption(cVar.m33038b(), cVar.m33033d(), cVar.m33035c());
    }

    /* renamed from: a */
    private void m33019a(IjkMediaPlayer ijkMediaPlayer, List<C11664c> list) {
        if (list != null && list.size() > 0) {
            for (C11664c cVar : list) {
                if (cVar.m33041a() == 0) {
                    ijkMediaPlayer.setOption(cVar.m33038b(), cVar.m33033d(), cVar.m33035c());
                } else {
                    ijkMediaPlayer.setOption(cVar.m33038b(), cVar.m33033d(), cVar.m33032e());
                }
            }
        }
    }

    /* renamed from: q */
    public List<C11664c> m33018q() {
        return this.f39822d;
    }

    /* renamed from: a */
    public void m33021a(List<C11664c> list) {
        this.f39822d = list;
    }

    /* renamed from: r */
    public static IjkLibLoader m33017r() {
        return f39820b;
    }

    /* renamed from: a */
    public static void m33020a(IjkLibLoader ijkLibLoader) {
        f39820b = ijkLibLoader;
    }

    /* renamed from: s */
    public static int m33016s() {
        return f39819a;
    }

    /* renamed from: a */
    public static void m33022a(int i) {
        f39819a = i;
    }
}
