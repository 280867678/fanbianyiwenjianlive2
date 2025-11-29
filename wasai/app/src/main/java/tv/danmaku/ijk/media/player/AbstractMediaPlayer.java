package tv.danmaku.ijk.media.player;

import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tv.danmaku.ijk.media.player.a */
/* loaded from: classes2.dex */
public abstract class AbstractMediaPlayer implements IMediaPlayer {

    /* renamed from: a */
    private IMediaPlayer.AbstractC7451e f26495a;

    /* renamed from: b */
    private IMediaPlayer.AbstractC7448b f26496b;

    /* renamed from: c */
    private IMediaPlayer.AbstractC7447a f26497c;

    /* renamed from: d */
    private IMediaPlayer.AbstractC7452f f26498d;

    /* renamed from: e */
    private IMediaPlayer.AbstractC7454h f26499e;

    /* renamed from: f */
    private IMediaPlayer.AbstractC7449c f26500f;

    /* renamed from: g */
    private IMediaPlayer.AbstractC7450d f26501g;

    /* renamed from: h */
    private IMediaPlayer.AbstractC7453g f26502h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m19a() {
        IMediaPlayer.AbstractC7451e eVar = this.f26495a;
        if (eVar != null) {
            eVar.m4a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m14b() {
        IMediaPlayer.AbstractC7448b bVar = this.f26496b;
        if (bVar != null) {
            bVar.m7a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m18a(int i) {
        IMediaPlayer.AbstractC7447a aVar = this.f26497c;
        if (aVar != null) {
            aVar.m8a(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m12c() {
        IMediaPlayer.AbstractC7452f fVar = this.f26498d;
        if (fVar != null) {
            fVar.m3a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16a(int i, int i2, int i3, int i4) {
        IMediaPlayer.AbstractC7454h hVar = this.f26499e;
        if (hVar != null) {
            hVar.m1a(this, i, i2, i3, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m17a(int i, int i2) {
        IMediaPlayer.AbstractC7449c cVar = this.f26500f;
        return cVar != null && cVar.m6a(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m13b(int i, int i2) {
        IMediaPlayer.AbstractC7450d dVar = this.f26501g;
        return dVar != null && dVar.m5a(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m15a(IjkTimedText dVar) {
        IMediaPlayer.AbstractC7453g gVar = this.f26502h;
        if (gVar != null) {
            gVar.m2a(this, dVar);
        }
    }
}
