package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

/* compiled from: TextureMediaPlayer.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class m extends l implements d, e {
    private SurfaceTexture p0;
    private f q0;

    public m(d dVar) {
        super(dVar);
    }

    @Override // tv.danmaku.ijk.media.player.l, tv.danmaku.ijk.media.player.d
    public void a() {
        super.a();
        l();
    }

    @Override // tv.danmaku.ijk.media.player.e
    public SurfaceTexture e() {
        return this.p0;
    }

    public void l() {
        SurfaceTexture surfaceTexture = this.p0;
        if (surfaceTexture != null) {
            f fVar = this.q0;
            if (fVar != null) {
                fVar.a(surfaceTexture);
            } else {
                surfaceTexture.release();
            }
            this.p0 = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.l, tv.danmaku.ijk.media.player.d
    public void release() {
        super.release();
        l();
    }

    @Override // tv.danmaku.ijk.media.player.l, tv.danmaku.ijk.media.player.d
    public void a(SurfaceHolder surfaceHolder) {
        if (this.p0 == null) {
            super.a(surfaceHolder);
        }
    }

    @Override // tv.danmaku.ijk.media.player.l, tv.danmaku.ijk.media.player.d
    public void a(Surface surface) {
        if (this.p0 == null) {
            super.a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.e
    public void a(SurfaceTexture surfaceTexture) {
        if (this.p0 != surfaceTexture) {
            l();
            this.p0 = surfaceTexture;
            if (surfaceTexture == null) {
                super.a((Surface) null);
            } else {
                super.a(new Surface(surfaceTexture));
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.e
    public void a(f fVar) {
        this.q0 = fVar;
    }
}
