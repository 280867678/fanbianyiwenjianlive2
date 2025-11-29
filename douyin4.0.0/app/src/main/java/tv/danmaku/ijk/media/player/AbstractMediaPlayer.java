package tv.danmaku.ijk.media.player;

import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.p359a.IMediaDataSource;

/* renamed from: tv.danmaku.ijk.media.player.a */
/* loaded from: classes2.dex */
public abstract class AbstractMediaPlayer implements IMediaPlayer {

    /* renamed from: a */
    private IMediaPlayer.AbstractC7668e f37807a;

    /* renamed from: b */
    private IMediaPlayer.AbstractC7665b f37808b;

    /* renamed from: c */
    private IMediaPlayer.AbstractC7664a f37809c;

    /* renamed from: d */
    private IMediaPlayer.AbstractC7669f f37810d;

    /* renamed from: e */
    private IMediaPlayer.AbstractC7671h f37811e;

    /* renamed from: f */
    private IMediaPlayer.AbstractC7666c f37812f;

    /* renamed from: g */
    private IMediaPlayer.AbstractC7667d f37813g;

    /* renamed from: h */
    private IMediaPlayer.AbstractC7670g f37814h;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo142a(IMediaPlayer.AbstractC7668e eVar) {
        this.f37807a = eVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo145a(IMediaPlayer.AbstractC7665b bVar) {
        this.f37808b = bVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo146a(IMediaPlayer.AbstractC7664a aVar) {
        this.f37809c = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo141a(IMediaPlayer.AbstractC7669f fVar) {
        this.f37810d = fVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo139a(IMediaPlayer.AbstractC7671h hVar) {
        this.f37811e = hVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo144a(IMediaPlayer.AbstractC7666c cVar) {
        this.f37812f = cVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo143a(IMediaPlayer.AbstractC7667d dVar) {
        this.f37813g = dVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public final void mo140a(IMediaPlayer.AbstractC7670g gVar) {
        this.f37814h = gVar;
    }

    /* renamed from: z */
    public void mo223z() {
        this.f37807a = null;
        this.f37809c = null;
        this.f37808b = null;
        this.f37810d = null;
        this.f37811e = null;
        this.f37812f = null;
        this.f37813g = null;
        this.f37814h = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public final void m231A() {
        IMediaPlayer.AbstractC7668e eVar = this.f37807a;
        if (eVar != null) {
            eVar.mo119a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void m230B() {
        IMediaPlayer.AbstractC7665b bVar = this.f37808b;
        if (bVar != null) {
            bVar.mo118b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final void m224d(int i) {
        IMediaPlayer.AbstractC7664a aVar = this.f37809c;
        if (aVar != null) {
            aVar.mo117a(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: C */
    public final void m229C() {
        IMediaPlayer.AbstractC7669f fVar = this.f37810d;
        if (fVar != null) {
            fVar.mo116c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m227a(int i, int i2, int i3, int i4) {
        IMediaPlayer.AbstractC7671h hVar = this.f37811e;
        if (hVar != null) {
            hVar.mo115a(this, i, i2, i3, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m228a(int i, int i2) {
        IMediaPlayer.AbstractC7666c cVar = this.f37812f;
        return cVar != null && cVar.mo114a(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m225b(int i, int i2) {
        IMediaPlayer.AbstractC7667d dVar = this.f37813g;
        return dVar != null && dVar.mo113b(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m226a(IjkTimedText jVar) {
        IMediaPlayer.AbstractC7670g gVar = this.f37814h;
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
