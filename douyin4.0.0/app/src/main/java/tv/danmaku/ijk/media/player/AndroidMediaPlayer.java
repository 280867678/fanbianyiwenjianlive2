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
import tv.danmaku.ijk.media.player.p359a.AndroidTrackInfo;
import tv.danmaku.ijk.media.player.p359a.IMediaDataSource;
import tv.danmaku.ijk.media.player.p359a.ITrackInfo;
import tv.danmaku.ijk.media.player.p360b.DebugLog;

/* renamed from: tv.danmaku.ijk.media.player.b */
/* loaded from: classes2.dex */
public class AndroidMediaPlayer extends AbstractMediaPlayer {

    /* renamed from: g */
    private static MediaInfo f37849g;

    /* renamed from: a */
    private final MediaPlayer f37850a;

    /* renamed from: b */
    private final C7661a f37851b;

    /* renamed from: c */
    private String f37852c;

    /* renamed from: d */
    private MediaDataSource f37853d;

    /* renamed from: e */
    private final Object f37854e = new Object();

    /* renamed from: f */
    private boolean f37855f;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo131e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo129f(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: j */
    public int mo125j() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: k */
    public int mo124k() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: o */
    public boolean mo121o() {
        return true;
    }

    public AndroidMediaPlayer() {
        synchronized (this.f37854e) {
            this.f37850a = new MediaPlayer();
        }
        this.f37850a.setAudioStreamType(3);
        this.f37851b = new C7661a(this);
        m200q();
    }

    /* renamed from: a */
    public MediaPlayer m202a() {
        return this.f37850a;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        synchronized (this.f37854e) {
            if (!this.f37855f) {
                this.f37850a.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo109a(Surface surface) {
        this.f37850a.setSurface(surface);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f37850a.setDataSource(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f37850a.setDataSource(context, uri, map);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        this.f37850a.setDataSource(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f37852c = str;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase("file")) {
            this.f37850a.setDataSource(str);
        } else {
            this.f37850a.setDataSource(parse.getPath());
        }
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer, tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(23)
    /* renamed from: a */
    public void mo147a(IMediaDataSource dVar) {
        m201g();
        this.f37853d = new C7662b(dVar);
        this.f37850a.setDataSource(this.f37853d);
    }

    /* compiled from: AndroidMediaPlayer.java */
    @TargetApi(23)
    /* renamed from: tv.danmaku.ijk.media.player.b$b */
    /* loaded from: classes2.dex */
    private static class C7662b extends MediaDataSource {

        /* renamed from: a */
        private final IMediaDataSource f37858a;

        public C7662b(IMediaDataSource dVar) {
            this.f37858a = dVar;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            return this.f37858a.mo215a(j, bArr, i, i2);
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return this.f37858a.mo216a();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f37858a.mo214b();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f37852c;
    }

    /* renamed from: g */
    private void m201g() {
        MediaDataSource mediaDataSource = this.f37853d;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f37853d = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        this.f37850a.prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        this.f37850a.start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        this.f37850a.stop();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        this.f37850a.pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
        this.f37850a.setScreenOnWhilePlaying(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: y */
    public ITrackInfo[] mo120y() {
        return AndroidTrackInfo.m222a(this.f37850a);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f37850a.getVideoWidth();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f37850a.getVideoHeight();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        try {
            return this.f37850a.isPlaying();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        this.f37850a.seekTo((int) j);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        try {
            return this.f37850a.getCurrentPosition();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        try {
            return this.f37850a.getDuration();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        this.f37855f = true;
        this.f37850a.release();
        m201g();
        mo223z();
        m200q();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        try {
            this.f37850a.reset();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
        }
        m201g();
        mo223z();
        m200q();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f37850a.setLooping(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f37850a.isLooping();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        this.f37850a.setVolume(f, f2);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f37850a.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: n */
    public MediaInfo mo122n() {
        if (f37849g == null) {
            MediaInfo kVar = new MediaInfo();
            kVar.f38040b = "android";
            kVar.f38041c = "HW";
            kVar.f38042d = "android";
            kVar.f38043e = "HW";
            f37849g = kVar;
        }
        return f37849g;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo152a(Context context, int i) {
        this.f37850a.setWakeMode(context, i);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
        this.f37850a.setAudioStreamType(i);
    }

    /* renamed from: q */
    private void m200q() {
        this.f37850a.setOnPreparedListener(this.f37851b);
        this.f37850a.setOnBufferingUpdateListener(this.f37851b);
        this.f37850a.setOnCompletionListener(this.f37851b);
        this.f37850a.setOnSeekCompleteListener(this.f37851b);
        this.f37850a.setOnVideoSizeChangedListener(this.f37851b);
        this.f37850a.setOnErrorListener(this.f37851b);
        this.f37850a.setOnInfoListener(this.f37851b);
        this.f37850a.setOnTimedTextListener(this.f37851b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.b$a */
    /* loaded from: classes2.dex */
    public class C7661a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnTimedTextListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: a */
        public final WeakReference<AndroidMediaPlayer> f37856a;

        public C7661a(AndroidMediaPlayer bVar) {
            this.f37856a = new WeakReference<>(bVar);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f37856a.get() != null && AndroidMediaPlayer.this.m225b(i, i2);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f37856a.get() != null && AndroidMediaPlayer.this.m228a(i, i2);
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            if (this.f37856a.get() != null) {
                AndroidMediaPlayer.this.m227a(i, i2, 1, 1);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (this.f37856a.get() != null) {
                AndroidMediaPlayer.this.m229C();
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            if (this.f37856a.get() != null) {
                AndroidMediaPlayer.this.m224d(i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (this.f37856a.get() != null) {
                AndroidMediaPlayer.this.m230B();
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (this.f37856a.get() != null) {
                AndroidMediaPlayer.this.m231A();
            }
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            if (this.f37856a.get() != null) {
                IjkTimedText jVar = null;
                if (timedText != null) {
                    jVar = new IjkTimedText(timedText.getBounds(), timedText.getText());
                }
                AndroidMediaPlayer.this.m226a(jVar);
            }
        }
    }
}
