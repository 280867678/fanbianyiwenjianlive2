package com.kwad.sdk.core.video.kwai;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import android.view.Surface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.video.ksvodplayerkit.IKSVodPlayer;
import com.kwai.video.ksvodplayerkit.KSVodPlayerCoreInitConfig;
import com.kwai.video.ksvodplayerkit.KSVodPlayerWrapper;
import com.kwai.video.ksvodplayerkit.KSVodVideoContext;
import com.kwai.video.ksvodplayerkit.Logger.KSVodPlayerLogUploader;
import com.kwai.video.player.IKwaiMediaPlayer;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes6.dex */
public final class d extends com.kwad.sdk.core.video.kwai.a {
    private static volatile boolean k;
    private static final Queue<d> l = new ConcurrentLinkedQueue();

    /* renamed from: a  reason: collision with root package name */
    private final KSVodPlayerWrapper f3445a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3446b;
    private String c;
    private MediaDataSource d;
    private final Object e;
    private boolean f;
    private boolean g;
    private int h;
    private int i;
    private boolean j = false;
    private boolean m = true;
    private com.kwad.sdk.contentalliance.kwai.kwai.b n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a implements IKSVodPlayer.OnBufferingUpdateListener, IKSVodPlayer.OnErrorListener, IKSVodPlayer.OnEventListener, IKSVodPlayer.OnPreparedListener, IKSVodPlayer.OnVideoSizeChangedListener, IKSVodPlayer.OnVodPlayerReleaseListener {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<d> f3448a;

        a(d dVar) {
            this.f3448a = new WeakReference<>(dVar);
        }

        private d a() {
            return this.f3448a.get();
        }

        public final void onBufferingUpdate(int i) {
            d a2 = a();
            if (a2 != null) {
                a2.a(i);
            }
        }

        public final void onError(int i, int i2) {
            d a2 = a();
            if (a2 != null) {
                a2.j = false;
                a2.b(i, i2);
            }
        }

        public final void onEvent(int i, int i2) {
            com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "onEvent, what: " + i);
            d a2 = a();
            if (a2 == null || i == 10100) {
                return;
            }
            if (i == 10101) {
                a2.c();
                return;
            }
            if (i == 10209) {
                a2.q();
            }
            a2.c(i, i2);
        }

        public final void onPlayerRelease() {
            com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "onPlayerRelease");
        }

        public final void onPrepared() {
            com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "onPrepared");
            d a2 = a();
            if (a2 != null) {
                a2.b();
            }
        }

        public final void onVideoSizeChanged(int i, int i2, int i3, int i4) {
            com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "onVideoSizeChanged width: " + i + ", height: " + i2 + ", sarNum:" + i3 + ", sarDen:" + i4);
            d a2 = a();
            if (a2 != null) {
                a2.a(i, i2);
                a2.h = i3;
                a2.i = i4;
            }
        }
    }

    public d(Context context) {
        Object obj = new Object();
        this.e = obj;
        Context applicationContext = context.getApplicationContext();
        synchronized (obj) {
            this.f3445a = new KSVodPlayerWrapper(applicationContext);
        }
        a(context);
        this.f3446b = new a(this);
        o();
        a(false);
    }

    public static synchronized void a(Context context) {
        synchronized (d.class) {
            com.kwad.sdk.core.d.b.a("KwaiMediaPlayer", "initConfigSync has init =" + k);
            if (!k) {
                KSVodPlayerCoreInitConfig.init(context);
                f fVar = (f) ServiceProvider.a(f.class);
                if (fVar != null && fVar.c()) {
                    KSVodPlayerLogUploader.setLogger(new KSVodPlayerLogUploader.ILogger() { // from class: com.kwad.sdk.core.video.kwai.d.1
                        public final void logTaskEvent(String str, String str2) {
                            com.kwad.sdk.core.video.kwai.kwai.a.a(str, str2);
                        }
                    });
                }
                k = true;
            }
        }
    }

    private void a(String str, Map<String, String> map) {
        this.c = str;
        this.f3445a.setDataSource(str, (Map) null);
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
        if (!this.j) {
            try {
                int prepareAsync = this.f3445a.prepareAsync();
                com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "realPrepare: ret: " + prepareAsync);
            } catch (IllegalStateException e) {
                com.kwad.sdk.core.d.b.a("KwaiMediaPlayer", "realPrepare failed", e);
            }
            this.j = true;
        }
    }

    private void o() {
        this.f3445a.setOnPreparedListener(this.f3446b);
        this.f3445a.setBufferingUpdateListener(this.f3446b);
        this.f3445a.setOnEventListener(this.f3446b);
        this.f3445a.setVideoSizeChangedListener(this.f3446b);
        this.f3445a.setOnErrorListener(this.f3446b);
    }

    private void p() {
        this.f3445a.setOnPreparedListener((IKSVodPlayer.OnPreparedListener) null);
        this.f3445a.setBufferingUpdateListener((IKSVodPlayer.OnBufferingUpdateListener) null);
        this.f3445a.setOnEventListener((IKSVodPlayer.OnEventListener) null);
        this.f3445a.setVideoSizeChangedListener((IKSVodPlayer.OnVideoSizeChangedListener) null);
        this.f3445a.setOnErrorListener((IKSVodPlayer.OnErrorListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        Queue<d> queue;
        Iterator<d> it = l.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = 0;
                break;
            } else if (it.next() == this) {
                break;
            } else {
                i2++;
            }
        }
        com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "preloadNextPlayer next player index: " + i2);
        int i3 = i2 + 1;
        if (i3 < l.size()) {
            com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "----------------preloadNextPlayer prepare next player----------------");
            while (true) {
                queue = l;
                if (i >= i3) {
                    break;
                }
                queue.poll();
                i++;
            }
            d poll = queue.poll();
            queue.clear();
            if (poll != null) {
                poll.d();
            } else {
                com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "----------------preloadNextPlayer prepareAsync next player is null----------------");
            }
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(float f, float f2) {
        this.f3445a.setVolume(f, f2);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(long j) {
        this.f3445a.seekTo((int) j);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(Surface surface) {
        this.f3445a.setSurface(surface);
    }

    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.a aVar) {
        if (this.f3445a == null || aVar == null) {
            return;
        }
        KSVodVideoContext kSVodVideoContext = new KSVodVideoContext();
        kSVodVideoContext.mVideoId = String.valueOf(aVar.f3145a);
        kSVodVideoContext.mClickTime = aVar.f3146b;
        kSVodVideoContext.mExtra = aVar.a();
        this.f3445a.updateVideoContext(kSVodVideoContext);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar) {
        this.n = bVar;
        a(bVar.e);
        f fVar = (f) ServiceProvider.a(f.class);
        a((TextUtils.isEmpty(bVar.c) || fVar == null || !fVar.d()) ? bVar.f3148b : bVar.c, (Map<String, String>) null);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(boolean z) {
        this.g = z;
        this.f3445a.setLooping(z);
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void b(int i) {
    }

    public final void b(boolean z) {
        this.m = z;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final boolean d() {
        if (!this.m) {
            n();
            return true;
        }
        Queue<d> queue = l;
        if (!queue.contains(this)) {
            queue.offer(this);
        }
        if (queue.size() != 1) {
            return false;
        }
        n();
        com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "prepareAsync first");
        return true;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void e() {
        com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", TtmlNode.START);
        n();
        this.f3445a.start();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void f() {
        this.f3445a.pause();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final long g() {
        try {
            return this.f3445a.getCurrentPosition();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final long h() {
        try {
            return this.f3445a.getDuration();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void i() {
        Queue<d> queue = l;
        boolean remove = queue.remove(this);
        com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "release remote player ret: " + remove + ", player list size: " + queue.size());
        this.f = true;
        this.f3445a.releaseAsync(new IKSVodPlayer.OnVodPlayerReleaseListener() { // from class: com.kwad.sdk.core.video.kwai.d.2
            public final void onPlayerRelease() {
                com.kwad.sdk.core.d.b.c("KwaiMediaPlayer", "onPlayerRelease");
            }
        });
        m();
        a();
        p();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void j() {
        this.j = false;
        try {
            IKwaiMediaPlayer kwaiMediaPlayer = this.f3445a.getKwaiMediaPlayer();
            if (kwaiMediaPlayer != null) {
                kwaiMediaPlayer.reset();
            }
        } catch (IllegalStateException unused) {
        }
        m();
        a();
        o();
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final boolean k() {
        return this.g;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final int l() {
        return 2;
    }
}
