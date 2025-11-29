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
import tv.danmaku.ijk.media.player.p332a.AndroidTrackInfo;
import tv.danmaku.ijk.media.player.p332a.IMediaDataSource;
import tv.danmaku.ijk.media.player.p332a.ITrackInfo;
import tv.danmaku.ijk.media.player.p333b.DebugLog;

/* renamed from: tv.danmaku.ijk.media.player.b */
/* loaded from: classes2.dex */
public class AndroidMediaPlayer extends AbstractMediaPlayer {

    /* renamed from: g */
    private static MediaInfo f34331g;

    /* renamed from: a */
    private final MediaPlayer f34332a;

    /* renamed from: b */
    private final C6593a f34333b;

    /* renamed from: c */
    private String f34334c;

    /* renamed from: d */
    private MediaDataSource f34335d;

    /* renamed from: e */
    private final Object f34336e = new Object();

    /* renamed from: f */
    private boolean f34337f;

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
        synchronized (this.f34336e) {
            this.f34332a = new MediaPlayer();
        }
        this.f34332a.setAudioStreamType(3);
        this.f34333b = new C6593a(this);
        m200q();
    }

    /* renamed from: a */
    public MediaPlayer m202a() {
        return this.f34332a;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        synchronized (this.f34336e) {
            if (!this.f34337f) {
                this.f34332a.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo109a(Surface surface) {
        this.f34332a.setSurface(surface);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f34332a.setDataSource(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f34332a.setDataSource(context, uri, map);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        this.f34332a.setDataSource(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f34334c = str;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase("file")) {
            this.f34332a.setDataSource(str);
        } else {
            this.f34332a.setDataSource(parse.getPath());
        }
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer, tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(23)
    /* renamed from: a */
    public void mo147a(IMediaDataSource dVar) {
        m201g();
        this.f34335d = new C6594b(dVar);
        this.f34332a.setDataSource(this.f34335d);
    }

    /* compiled from: AndroidMediaPlayer.java */
    @TargetApi(23)
    /* renamed from: tv.danmaku.ijk.media.player.b$b */
    /* loaded from: classes2.dex */
    private static class C6594b extends MediaDataSource {

        /* renamed from: a */
        private final IMediaDataSource f34340a;

        public C6594b(IMediaDataSource dVar) {
            this.f34340a = dVar;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            return this.f34340a.mo215a(j, bArr, i, i2);
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return this.f34340a.mo216a();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f34340a.mo214b();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f34334c;
    }

    /* renamed from: g */
    private void m201g() {
        MediaDataSource mediaDataSource = this.f34335d;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f34335d = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        this.f34332a.prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        this.f34332a.start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        this.f34332a.stop();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        this.f34332a.pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
        this.f34332a.setScreenOnWhilePlaying(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: y */
    public ITrackInfo[] mo120y() {
        return AndroidTrackInfo.m222a(this.f34332a);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f34332a.getVideoWidth();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f34332a.getVideoHeight();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        try {
            return this.f34332a.isPlaying();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        this.f34332a.seekTo((int) j);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        try {
            return this.f34332a.getCurrentPosition();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        try {
            return this.f34332a.getDuration();
        } catch (IllegalStateException e) {
            DebugLog.m196a(e);
            return 0L;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        this.f34337f = true;
        this.f34332a.release();
        m201g();
        mo223z();
        m200q();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        try {
            this.f34332a.reset();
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
        this.f34332a.setLooping(z);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f34332a.isLooping();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        this.f34332a.setVolume(f, f2);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f34332a.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: n */
    public MediaInfo mo122n() {
        if (f34331g == null) {
            MediaInfo kVar = new MediaInfo();
            kVar.f34522b = "android";
            kVar.f34523c = "HW";
            kVar.f34524d = "android";
            kVar.f34525e = "HW";
            f34331g = kVar;
        }
        return f34331g;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo152a(Context context, int i) {
        this.f34332a.setWakeMode(context, i);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
        this.f34332a.setAudioStreamType(i);
    }

    /* renamed from: q */
    private void m200q() {
        this.f34332a.setOnPreparedListener(this.f34333b);
        this.f34332a.setOnBufferingUpdateListener(this.f34333b);
        this.f34332a.setOnCompletionListener(this.f34333b);
        this.f34332a.setOnSeekCompleteListener(this.f34333b);
        this.f34332a.setOnVideoSizeChangedListener(this.f34333b);
        this.f34332a.setOnErrorListener(this.f34333b);
        this.f34332a.setOnInfoListener(this.f34333b);
        this.f34332a.setOnTimedTextListener(this.f34333b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.b$a */
    /* loaded from: classes2.dex */
    public class C6593a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnTimedTextListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: a */
        public final WeakReference<AndroidMediaPlayer> f34338a;

        public C6593a(AndroidMediaPlayer bVar) {
            this.f34338a = new WeakReference<>(bVar);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f34338a.get() != null && AndroidMediaPlayer.this.m225b(i, i2);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return this.f34338a.get() != null && AndroidMediaPlayer.this.m228a(i, i2);
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            if (this.f34338a.get() != null) {
                AndroidMediaPlayer.this.m227a(i, i2, 1, 1);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (this.f34338a.get() != null) {
                AndroidMediaPlayer.this.m229C();
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            if (this.f34338a.get() != null) {
                AndroidMediaPlayer.this.m224d(i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (this.f34338a.get() != null) {
                AndroidMediaPlayer.this.m230B();
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (this.f34338a.get() != null) {
                AndroidMediaPlayer.this.m231A();
            }
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            if (this.f34338a.get() != null) {
                IjkTimedText jVar = null;
                if (timedText != null) {
                    jVar = new IjkTimedText(timedText.getBounds(), timedText.getText());
                }
                AndroidMediaPlayer.this.m226a(jVar);
            }
        }
    }
}
