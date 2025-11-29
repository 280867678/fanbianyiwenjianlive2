package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.media.TimedText;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import tv.danmaku.ijk.media.player.n.d;
import tv.danmaku.ijk.media.player.n.f;

/* compiled from: AndroidMediaPlayer.java */
/* loaded from: classes2.dex */
public class b extends tv.danmaku.ijk.media.player.a {
    private static k C0;
    private final Object A0 = new Object();
    private boolean B0;
    private final MediaPlayer w0;
    private final a x0;
    private String y0;
    private MediaDataSource z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidMediaPlayer.java */
    /* loaded from: classes2.dex */
    public class a implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnTimedTextListener {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<b> f10669a;

        public a(b bVar) {
            this.f10669a = new WeakReference<>(bVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            if (this.f10669a.get() != null) {
                b.this.c(i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (this.f10669a.get() != null) {
                b.this.k();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f10669a.get() != null && b.this.a(i, i2);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f10669a.get() != null && b.this.b(i, i2);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (this.f10669a.get() != null) {
                b.this.l();
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (this.f10669a.get() != null) {
                b.this.m();
            }
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            if (this.f10669a.get() != null) {
                j jVar = null;
                if (timedText != null) {
                    jVar = new j(timedText.getBounds(), timedText.getText());
                }
                b.this.a(jVar);
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            if (this.f10669a.get() != null) {
                b.this.a(i, i2, 1, 1);
            }
        }
    }

    /* compiled from: AndroidMediaPlayer.java */
    @TargetApi(23)
    /* renamed from: tv.danmaku.ijk.media.player.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static class C0401b extends MediaDataSource {
        private final d o0;

        public C0401b(d dVar) {
            this.o0 = dVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.o0.close();
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return this.o0.a();
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            return this.o0.a(j, bArr, i, i2);
        }
    }

    public b() {
        synchronized (this.A0) {
            this.w0 = new MediaPlayer();
        }
        this.w0.setAudioStreamType(3);
        this.x0 = new a(this);
        p();
    }

    private void p() {
        this.w0.setOnPreparedListener(this.x0);
        this.w0.setOnBufferingUpdateListener(this.x0);
        this.w0.setOnCompletionListener(this.x0);
        this.w0.setOnSeekCompleteListener(this.x0);
        this.w0.setOnVideoSizeChangedListener(this.x0);
        this.w0.setOnErrorListener(this.x0);
        this.w0.setOnInfoListener(this.x0);
        this.w0.setOnTimedTextListener(this.x0);
    }

    private void q() {
        MediaDataSource mediaDataSource = this.z0;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.z0 = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(SurfaceHolder surfaceHolder) {
        synchronized (this.A0) {
            if (!this.B0) {
                this.w0.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int b() {
        return this.w0.getVideoWidth();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public String c() {
        return this.y0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int d() {
        return this.w0.getVideoHeight();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void d(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void f(boolean z) {
        this.w0.setScreenOnWhilePlaying(z);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean g() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getAudioSessionId() {
        return this.w0.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getCurrentPosition() {
        try {
            return this.w0.getCurrentPosition();
        } catch (IllegalStateException e) {
            tv.danmaku.ijk.media.player.o.a.b(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getDuration() {
        try {
            return this.w0.getDuration();
        } catch (IllegalStateException e) {
            tv.danmaku.ijk.media.player.o.a.b(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarDen() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarNum() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public f[] h() {
        return tv.danmaku.ijk.media.player.n.b.a(this.w0);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean i() {
        return this.w0.isLooping();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean isPlaying() {
        try {
            return this.w0.isPlaying();
        } catch (IllegalStateException e) {
            tv.danmaku.ijk.media.player.o.a.b(e);
            return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void j() throws IllegalStateException {
        this.w0.prepareAsync();
    }

    public MediaPlayer o() {
        return this.w0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void pause() throws IllegalStateException {
        this.w0.pause();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void release() {
        this.B0 = true;
        this.w0.release();
        q();
        n();
        p();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void seekTo(long j) throws IllegalStateException {
        this.w0.seekTo((int) j);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void setVolume(float f, float f2) {
        this.w0.setVolume(f, f2);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void start() throws IllegalStateException {
        this.w0.start();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void stop() throws IllegalStateException {
        this.w0.stop();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void c(boolean z) {
        this.w0.setLooping(z);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public k f() {
        if (C0 == null) {
            k kVar = new k();
            kVar.f10690b = "android";
            kVar.f10691c = "HW";
            kVar.f10692d = "android";
            kVar.e = "HW";
            C0 = kVar;
        }
        return C0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    @TargetApi(14)
    public void a(Surface surface) {
        this.w0.setSurface(surface);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.w0.setDataSource(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.d
    @TargetApi(14)
    public void a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.w0.setDataSource(context, uri, map);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        this.w0.setDataSource(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.y0 = str;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase("file")) {
            this.w0.setDataSource(str);
        } else {
            this.w0.setDataSource(parse.getPath());
        }
    }

    @Override // tv.danmaku.ijk.media.player.a, tv.danmaku.ijk.media.player.d
    @TargetApi(23)
    public void a(d dVar) {
        q();
        this.z0 = new C0401b(dVar);
        this.w0.setDataSource(this.z0);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a() {
        try {
            this.w0.reset();
        } catch (IllegalStateException e) {
            tv.danmaku.ijk.media.player.o.a.b(e);
        }
        q();
        n();
        p();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, int i) {
        this.w0.setWakeMode(context, i);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(int i) {
        this.w0.setAudioStreamType(i);
    }
}
