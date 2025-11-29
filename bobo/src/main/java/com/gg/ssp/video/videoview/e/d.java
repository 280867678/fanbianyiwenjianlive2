package com.gg.ssp.video.videoview.e;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.gg.ssp.video.videoview.b.a;
import com.gg.ssp.video.videoview.b.c;
import java.util.HashMap;

/* compiled from: SysMediaPlayer */
public class d extends a {
    final String a = "SysMediaPlayer";
    MediaPlayer.OnPreparedListener b = new e(this);
    MediaPlayer.OnVideoSizeChangedListener c = new f(this);
    private final int d = 703;
    private MediaPlayer e;
    private int f;
    private long g;
    private a h;
    private int i;
    private int j;
    private MediaPlayer.OnCompletionListener k = new g(this);
    private int l;
    private MediaPlayer.OnInfoListener m = new h(this);
    private MediaPlayer.OnSeekCompleteListener n = new i(this);
    private MediaPlayer.OnErrorListener o = new j(this);
    private MediaPlayer.OnBufferingUpdateListener p = new k(this);

    public d() {
        m();
    }

    private void m() {
        this.e = new MediaPlayer();
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(a aVar) {
        try {
            if (this.e == null) {
                this.e = new MediaPlayer();
            } else {
                k();
                h();
                o();
            }
            this.e.setOnPreparedListener(this.b);
            this.e.setOnVideoSizeChangedListener(this.c);
            this.e.setOnCompletionListener(this.k);
            this.e.setOnErrorListener(this.o);
            this.e.setOnInfoListener(this.m);
            this.e.setOnSeekCompleteListener(this.n);
            this.e.setOnBufferingUpdateListener(this.p);
            b(1);
            this.h = aVar;
            Context a2 = com.gg.ssp.video.videoview.a.a.a();
            String a3 = aVar.a();
            Uri b2 = aVar.b();
            String e2 = aVar.e();
            HashMap<String, String> c2 = aVar.c();
            int h2 = aVar.h();
            if (a3 != null) {
                this.e.setDataSource(a3);
            } else if (b2 != null) {
                if (c2 == null) {
                    this.e.setDataSource(a2, b2);
                } else {
                    this.e.setDataSource(a2, b2, c2);
                }
            } else if (!TextUtils.isEmpty(e2)) {
                AssetFileDescriptor a4 = a.a(a2, aVar.e());
                if (a4 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        this.e.setDataSource(a4);
                    } else {
                        this.e.setDataSource(a4.getFileDescriptor(), a4.getStartOffset(), a4.getLength());
                    }
                }
            } else if (h2 > 0) {
                this.e.setDataSource(a2, a.a(a2.getPackageName(), h2));
            }
            this.e.setAudioStreamType(3);
            this.e.setScreenOnWhilePlaying(true);
            this.e.prepareAsync();
            Bundle a5 = com.gg.ssp.video.videoview.c.a.a();
            a5.putSerializable("serializable_data", aVar);
            a(-99001, a5);
        } catch (Exception e3) {
            e3.printStackTrace();
            b(-1);
            this.f = -1;
        }
    }

    private boolean n() {
        return this.e != null;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(SurfaceHolder surfaceHolder) {
        try {
            if (n()) {
                this.e.setDisplay(surfaceHolder);
                a(-99002, (Bundle) null);
            }
        } catch (Exception e2) {
            a(e2);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(Surface surface) {
        try {
            if (n()) {
                this.e.setSurface(surface);
                a(-99003, (Bundle) null);
            }
        } catch (Exception e2) {
            a(e2);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(float f2, float f3) {
        if (n()) {
            this.e.setVolume(f2, f3);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(float f2) {
        try {
            if (!n() || Build.VERSION.SDK_INT < 23) {
                com.gg.ssp.video.videoview.d.a.c("SysMediaPlayer", "not support play speed setting.");
                return;
            }
            PlaybackParams playbackParams = this.e.getPlaybackParams();
            playbackParams.setSpeed(f2);
            this.e.setPlaybackParams(playbackParams);
            if (f2 <= 0.0f) {
                i();
            } else if (f2 > 0.0f && b() == 4) {
                j();
            }
        } catch (Exception unused) {
            com.gg.ssp.video.videoview.d.a.c("SysMediaPlayer", "IllegalStateException， if the internal player engine has not been initialized or has been released.");
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public boolean c() {
        try {
            if (!n() || b() == -1) {
                return false;
            }
            return this.e.isPlaying();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int d() {
        if (!n()) {
            return 0;
        }
        if (b() == 2 || b() == 3 || b() == 4 || b() == 6) {
            return this.e.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int e() {
        if (!n() || b() == -1 || b() == 1 || b() == 0) {
            return 0;
        }
        return this.e.getDuration();
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int f() {
        if (n()) {
            return this.e.getAudioSessionId();
        }
        return 0;
    }

    public void g() {
        try {
            if (n() && (b() == 2 || b() == 4 || b() == 6)) {
                this.e.start();
                b(3);
                a(-99004, (Bundle) null);
            }
        } catch (Exception e2) {
            a(e2);
        }
        this.f = 3;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(int i2) {
        if (n()) {
            if (i2 > 0) {
                this.l = i2;
            }
            g();
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void i() {
        try {
            int b2 = b();
            if (!(!n() || b2 == -2 || b2 == -1 || b2 == 0 || b2 == 1 || b2 == 4 || b2 == 5)) {
                this.e.pause();
                b(4);
                a(-99005, (Bundle) null);
            }
        } catch (Exception e2) {
            a(e2);
        }
        this.f = 4;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void j() {
        try {
            if (n() && b() == 4) {
                this.e.start();
                b(3);
                a(-99006, (Bundle) null);
            }
        } catch (Exception e2) {
            a(e2);
        }
        this.f = 3;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void k() {
        if (n() && (b() == 2 || b() == 3 || b() == 4 || b() == 6)) {
            this.e.stop();
            b(5);
            a(-99007, (Bundle) null);
        }
        this.f = 5;
    }

    public void h() {
        if (n()) {
            this.e.reset();
            b(0);
            a(-99008, (Bundle) null);
        }
        this.f = 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void l() {
        if (n()) {
            b(-2);
            o();
            this.e.release();
            a(-99009, (Bundle) null);
        }
    }

    private void a(Exception exc) {
        if (exc != null) {
            exc.printStackTrace();
        }
        h();
    }

    private void o() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(null);
            this.e.setOnVideoSizeChangedListener(null);
            this.e.setOnCompletionListener(null);
            this.e.setOnErrorListener(null);
            this.e.setOnInfoListener(null);
            this.e.setOnBufferingUpdateListener(null);
        }
    }

    /* access modifiers changed from: private */
    public void p() {
        c d2 = this.h.d();
        if (d2 != null) {
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.e.addTimedTextSource(d2.a(), d2.b());
                    MediaPlayer.TrackInfo[] trackInfo = this.e.getTrackInfo();
                    if (trackInfo != null && trackInfo.length > 0) {
                        for (int i2 = 0; i2 < trackInfo.length; i2++) {
                            if (trackInfo[i2].getTrackType() == 3) {
                                this.e.selectTrack(i2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                com.gg.ssp.video.videoview.d.a.c("SysMediaPlayer", "not support setting timed text source !");
            } catch (Exception e2) {
                com.gg.ssp.video.videoview.d.a.c("SysMediaPlayer", "addTimedTextSource error !");
                e2.printStackTrace();
            }
        }
    }
}
