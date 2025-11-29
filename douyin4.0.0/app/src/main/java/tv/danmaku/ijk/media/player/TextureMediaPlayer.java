package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

@TargetApi(14)
/* renamed from: tv.danmaku.ijk.media.player.m */
/* loaded from: classes2.dex */
public class TextureMediaPlayer extends MediaPlayerProxy implements IMediaPlayer, ISurfaceTextureHolder {

    /* renamed from: b */
    private SurfaceTexture f38062b;

    /* renamed from: c */
    private ISurfaceTextureHost f38063c;

    public TextureMediaPlayer(IMediaPlayer dVar) {
        super(dVar);
    }

    /* renamed from: q */
    public void m104q() {
        SurfaceTexture surfaceTexture = this.f38062b;
        if (surfaceTexture != null) {
            ISurfaceTextureHost fVar = this.f38063c;
            if (fVar != null) {
                fVar.m182a(surfaceTexture);
            } else {
                surfaceTexture.release();
            }
            this.f38062b = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        super.mo106l();
        m104q();
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        super.mo105p();
        m104q();
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        if (this.f38062b == null) {
            super.mo108a(surfaceHolder);
        }
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo109a(Surface surface) {
        if (this.f38062b == null) {
            super.mo109a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    /* renamed from: a */
    public void mo110a(SurfaceTexture surfaceTexture) {
        if (this.f38062b != surfaceTexture) {
            m104q();
            this.f38062b = surfaceTexture;
            if (surfaceTexture == null) {
                super.mo109a((Surface) null);
            } else {
                super.mo109a(new Surface(surfaceTexture));
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    /* renamed from: a */
    public SurfaceTexture mo111a() {
        return this.f38062b;
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    /* renamed from: a */
    public void mo107a(ISurfaceTextureHost fVar) {
        this.f38063c = fVar;
    }
}
