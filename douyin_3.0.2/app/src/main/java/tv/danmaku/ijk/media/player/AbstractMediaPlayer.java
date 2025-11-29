package tv.danmaku.ijk.media.player;

import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.p332a.IMediaDataSource;

/* renamed from: tv.danmaku.ijk.media.player.a */
/* loaded from: classes2.dex */
public abstract class AbstractMediaPlayer implements IMediaPlayer {

    /* renamed from: a */
    private IMediaPlayer.AbstractC6600e f34289a;

    /* renamed from: b */
    private IMediaPlayer.AbstractC6597b f34290b;

    /* renamed from: c */
    private IMediaPlayer.AbstractC6596a f34291c;

    /* renamed from: d */
    private IMediaPlayer.AbstractC6601f f34292d;

    /* renamed from: e */
    private IMediaPlayer.AbstractC6603h f34293e;

    /* renamed from: f */
    private IMediaPlayer.AbstractC6598c f34294f;

    /* renamed from: g */
    private IMediaPlayer.AbstractC6599d f34295g;

    /* renamed from: h */
    private IMediaPlayer.AbstractC6602g f34296h;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo142a(IMediaPlayer.AbstractC6600e eVar) {
        this.f34289a = eVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo145a(IMediaPlayer.AbstractC6597b bVar) {
        this.f34290b = bVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo146a(IMediaPlayer.AbstractC6596a aVar) {
        this.f34291c = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo141a(IMediaPlayer.AbstractC6601f fVar) {
        this.f34292d = fVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo139a(IMediaPlayer.AbstractC6603h hVar) {
        this.f34293e = hVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo144a(IMediaPlayer.AbstractC6598c cVar) {
        this.f34294f = cVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo143a(IMediaPlayer.AbstractC6599d dVar) {
        this.f34295g = dVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo140a(IMediaPlayer.AbstractC6602g gVar) {
        this.f34296h = gVar;
    }

    /* renamed from: z */
    public void mo223z() {
        this.f34289a = null;
        this.f34291c = null;
        this.f34290b = null;
        this.f34292d = null;
        this.f34293e = null;
        this.f34294f = null;
        this.f34295g = null;
        this.f34296h = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public final void m231A() {
        IMediaPlayer.AbstractC6600e eVar = this.f34289a;
        if (eVar != null) {
            eVar.mo119a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void m230B() {
        IMediaPlayer.AbstractC6597b bVar = this.f34290b;
        if (bVar != null) {
            bVar.mo118b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final void m224d(int i) {
        IMediaPlayer.AbstractC6596a aVar = this.f34291c;
        if (aVar != null) {
            aVar.mo117a(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: C */
    public final void m229C() {
        IMediaPlayer.AbstractC6601f fVar = this.f34292d;
        if (fVar != null) {
            fVar.mo116c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m227a(int i, int i2, int i3, int i4) {
        IMediaPlayer.AbstractC6603h hVar = this.f34293e;
        if (hVar != null) {
            hVar.mo115a(this, i, i2, i3, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m228a(int i, int i2) {
        IMediaPlayer.AbstractC6598c cVar = this.f34294f;
        return cVar != null && cVar.mo114a(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m225b(int i, int i2) {
        IMediaPlayer.AbstractC6599d dVar = this.f34295g;
        return dVar != null && dVar.mo113b(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m226a(IjkTimedText jVar) {
        IMediaPlayer.AbstractC6602g gVar = this.f34296h;
        if (gVar != null) {
            gVar.mo112a(this, jVar);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo147a(IMediaDataSource dVar) {
        throw new UnsupportedOperationException();
    }
}
