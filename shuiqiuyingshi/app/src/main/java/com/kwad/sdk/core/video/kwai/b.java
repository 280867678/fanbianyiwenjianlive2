package com.kwad.sdk.core.video.kwai;

import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.media.TimedText;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.kwad.sdk.service.ServiceProvider;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.http.HttpHeaderValues;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.core.video.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final MediaPlayer f3442a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3443b;
    private String c;
    private MediaDataSource d;
    private final Object e;
    private boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnTimedTextListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<b> f3444a;

        a(b bVar) {
            this.f3444a = new WeakReference<>(bVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            b bVar = this.f3444a.get();
            if (bVar != null) {
                bVar.a(i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            b bVar = this.f3444a.get();
            if (bVar != null) {
                bVar.c();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            b bVar = this.f3444a.get();
            return bVar != null && bVar.b(i, i2);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            b bVar = this.f3444a.get();
            return bVar != null && bVar.c(i, i2);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            b bVar = this.f3444a.get();
            if (bVar != null) {
                bVar.b();
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public final void onSeekComplete(MediaPlayer mediaPlayer) {
            this.f3444a.get();
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public final void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            this.f3444a.get();
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            b bVar = this.f3444a.get();
            if (bVar != null) {
                bVar.a(i, i2);
            }
        }
    }

    public b() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.e = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f3442a = mediaPlayer;
        }
        mediaPlayer.setAudioStreamType(3);
        this.f3443b = new a(this);
        n();
        a(false);
    }

    private void a(Context context, Uri uri, Map<String, String> map) {
        this.f3442a.setDataSource(context, uri, map);
    }

    private void a(String str) {
        this.c = str;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase("file")) {
            this.f3442a.setDataSource(str);
        } else {
            this.f3442a.setDataSource(parse.getPath());
        }
    }

    private void m() {
        MediaDataSource mediaDataSource = this.d;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.d = null;
        }
    }

    private void n() {
        this.f3442a.setOnPreparedListener(this.f3443b);
        this.f3442a.setOnBufferingUpdateListener(this.f3443b);
        this.f3442a.setOnCompletionListener(this.f3443b);
        this.f3442a.setOnSeekCompleteListener(this.f3443b);
        this.f3442a.setOnVideoSizeChangedListener(this.f3443b);
        this.f3442a.setOnErrorListener(this.f3443b);
        this.f3442a.setOnInfoListener(this.f3443b);
        this.f3442a.setOnTimedTextListener(this.f3443b);
    }

    private void o() {
        this.f3442a.setOnPreparedListener(null);
        this.f3442a.setOnBufferingUpdateListener(null);
        this.f3442a.setOnCompletionListener(null);
        this.f3442a.setOnSeekCompleteListener(null);
        this.f3442a.setOnVideoSizeChangedListener(null);
        this.f3442a.setOnErrorListener(null);
        this.f3442a.setOnInfoListener(null);
        this.f3442a.setOnTimedTextListener(null);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(float f, float f2) {
        this.f3442a.setVolume(f, f2);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3442a.seekTo((int) j, 3);
        } else {
            this.f3442a.seekTo((int) j);
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(Surface surface) {
        this.f3442a.setSurface(surface);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar) {
        if (!bVar.f) {
            a(bVar.f3148b);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "video/mp4");
        hashMap.put("Accept-Ranges", HttpHeaderValues.BYTES);
        hashMap.put("Status", "206");
        hashMap.put("Cache-control", HttpHeaderValues.NO_CACHE);
        a(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a(), Uri.parse(bVar.f3148b), hashMap);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(boolean z) {
        this.f3442a.setLooping(z);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void b(int i) {
        this.f3442a.setAudioStreamType(3);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final boolean d() {
        this.f3442a.prepareAsync();
        return true;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void e() {
        this.f3442a.start();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void f() {
        this.f3442a.pause();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final long g() {
        try {
            return this.f3442a.getCurrentPosition();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final long h() {
        try {
            return this.f3442a.getDuration();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void i() {
        try {
            this.f = true;
            this.f3442a.release();
            m();
            a();
            o();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void j() {
        try {
            this.f3442a.reset();
        } catch (IllegalStateException unused) {
        }
        m();
        a();
        n();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final boolean k() {
        return this.f3442a.isLooping();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final int l() {
        return 1;
    }
}
