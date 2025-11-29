package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.p359a.IMediaDataSource;
import tv.danmaku.ijk.media.player.p359a.ITrackInfo;

/* renamed from: tv.danmaku.ijk.media.player.l */
/* loaded from: classes2.dex */
public class MediaPlayerProxy implements IMediaPlayer {

    /* renamed from: a */
    protected final IMediaPlayer f38045a;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo131e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: o */
    public boolean mo121o() {
        return false;
    }

    public MediaPlayerProxy(IMediaPlayer dVar) {
        this.f38045a = dVar;
    }

    /* renamed from: g */
    public IMediaPlayer m128g() {
        return this.f38045a;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        this.f38045a.mo108a(surfaceHolder);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo109a(Surface surface) {
        this.f38045a.mo109a(surface);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f38045a.mo151a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f38045a.mo150a(context, uri, map);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        this.f38045a.mo149a(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f38045a.mo148a(str);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo147a(IMediaDataSource dVar) {
        this.f38045a.mo147a(dVar);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f38045a.mo138b();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        this.f38045a.mo137c();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        this.f38045a.mo134d();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        this.f38045a.mo132e();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        this.f38045a.mo130f();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
        this.f38045a.mo135c(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f38045a.mo127h();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f38045a.mo126i();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        return this.f38045a.isPlaying();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        this.f38045a.seekTo(j);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        return this.f38045a.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        return this.f38045a.getDuration();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        this.f38045a.mo105p();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        this.f38045a.mo106l();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        this.f38045a.setVolume(f, f2);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f38045a.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: n */
    public MediaInfo mo122n() {
        return this.f38045a.mo122n();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo142a(final IMediaPlayer.AbstractC7668e eVar) {
        if (eVar != null) {
            this.f38045a.mo142a(new IMediaPlayer.AbstractC7668e() { // from class: tv.danmaku.ijk.media.player.l.1
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7668e
                /* renamed from: a */
                public void mo119a(IMediaPlayer dVar) {
                    eVar.mo119a(MediaPlayerProxy.this);
                }
            });
        } else {
            this.f38045a.mo142a((IMediaPlayer.AbstractC7668e) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo145a(final IMediaPlayer.AbstractC7665b bVar) {
        if (bVar != null) {
            this.f38045a.mo145a(new IMediaPlayer.AbstractC7665b() { // from class: tv.danmaku.ijk.media.player.l.2
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7665b
                /* renamed from: b */
                public void mo118b(IMediaPlayer dVar) {
                    bVar.mo118b(MediaPlayerProxy.this);
                }
            });
        } else {
            this.f38045a.mo145a((IMediaPlayer.AbstractC7665b) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo146a(final IMediaPlayer.AbstractC7664a aVar) {
        if (aVar != null) {
            this.f38045a.mo146a(new IMediaPlayer.AbstractC7664a() { // from class: tv.danmaku.ijk.media.player.l.3
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7664a
                /* renamed from: a */
                public void mo117a(IMediaPlayer dVar, int i) {
                    aVar.mo117a(MediaPlayerProxy.this, i);
                }
            });
        } else {
            this.f38045a.mo146a((IMediaPlayer.AbstractC7664a) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo141a(final IMediaPlayer.AbstractC7669f fVar) {
        if (fVar != null) {
            this.f38045a.mo141a(new IMediaPlayer.AbstractC7669f() { // from class: tv.danmaku.ijk.media.player.l.4
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7669f
                /* renamed from: c */
                public void mo116c(IMediaPlayer dVar) {
                    fVar.mo116c(MediaPlayerProxy.this);
                }
            });
        } else {
            this.f38045a.mo141a((IMediaPlayer.AbstractC7669f) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo139a(final IMediaPlayer.AbstractC7671h hVar) {
        if (hVar != null) {
            this.f38045a.mo139a(new IMediaPlayer.AbstractC7671h() { // from class: tv.danmaku.ijk.media.player.l.5
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7671h
                /* renamed from: a */
                public void mo115a(IMediaPlayer dVar, int i, int i2, int i3, int i4) {
                    hVar.mo115a(MediaPlayerProxy.this, i, i2, i3, i4);
                }
            });
        } else {
            this.f38045a.mo139a((IMediaPlayer.AbstractC7671h) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo144a(final IMediaPlayer.AbstractC7666c cVar) {
        if (cVar != null) {
            this.f38045a.mo144a(new IMediaPlayer.AbstractC7666c() { // from class: tv.danmaku.ijk.media.player.l.6
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7666c
                /* renamed from: a */
                public boolean mo114a(IMediaPlayer dVar, int i, int i2) {
                    return cVar.mo114a(MediaPlayerProxy.this, i, i2);
                }
            });
        } else {
            this.f38045a.mo144a((IMediaPlayer.AbstractC7666c) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo143a(final IMediaPlayer.AbstractC7667d dVar) {
        if (dVar != null) {
            this.f38045a.mo143a(new IMediaPlayer.AbstractC7667d() { // from class: tv.danmaku.ijk.media.player.l.7
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7667d
                /* renamed from: b */
                public boolean mo113b(IMediaPlayer dVar2, int i, int i2) {
                    return dVar.mo113b(MediaPlayerProxy.this, i, i2);
                }
            });
        } else {
            this.f38045a.mo143a((IMediaPlayer.AbstractC7667d) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo140a(final IMediaPlayer.AbstractC7670g gVar) {
        if (gVar != null) {
            this.f38045a.mo140a(new IMediaPlayer.AbstractC7670g() { // from class: tv.danmaku.ijk.media.player.l.8
                @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7670g
                /* renamed from: a */
                public void mo112a(IMediaPlayer dVar, IjkTimedText jVar) {
                    gVar.mo112a(MediaPlayerProxy.this, jVar);
                }
            });
        } else {
            this.f38045a.mo140a((IMediaPlayer.AbstractC7670g) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
        this.f38045a.mo136c(i);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo129f(boolean z) {
        this.f38045a.mo129f(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: j */
    public int mo125j() {
        return this.f38045a.mo125j();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: k */
    public int mo124k() {
        return this.f38045a.mo124k();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo152a(Context context, int i) {
        this.f38045a.mo152a(context, i);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: y */
    public ITrackInfo[] mo120y() {
        return this.f38045a.mo120y();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f38045a.mo133d(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f38045a.mo123m();
    }
}
