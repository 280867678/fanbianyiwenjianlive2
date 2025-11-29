package com.kwad.components.core.video;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.kwad.sdk.core.video.kwai.c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: b */
    private static boolean f2752b;
    private static final AtomicInteger c = new AtomicInteger(0);
    private com.kwad.sdk.core.video.kwai.c e;
    private int f;
    private long g;
    private Runnable h;
    private Context j;
    private DetailVideoView k;
    private int l;
    private int m;
    private com.kwad.sdk.contentalliance.kwai.kwai.b o;

    /* renamed from: a */
    private String f2753a = "MediaPlayerImpl";
    private volatile int d = 0;
    private Handler i = new Handler(Looper.getMainLooper());
    private long n = 0;
    private int p = 0;
    private List<c.d> q = new CopyOnWriteArrayList();
    private final AtomicBoolean r = new AtomicBoolean(false);
    private boolean s = false;
    private volatile List<g> t = new CopyOnWriteArrayList();
    private volatile List<c.e> u = new CopyOnWriteArrayList();
    private c.e v = new c.e() { // from class: com.kwad.components.core.video.b.1
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.e
        public final void a(com.kwad.sdk.core.video.kwai.c cVar) {
            String str = b.this.f2753a;
            com.kwad.sdk.core.d.b.c(str, "onPrepared:" + b.b(b.this.d) + "->STATE_PREPARED");
            b.this.d = 2;
            b bVar = b.this;
            bVar.a(bVar.d);
            for (c.e eVar : b.this.u) {
                eVar.a(b.this.e);
            }
        }
    };
    private c.h w = new c.h() { // from class: com.kwad.components.core.video.b.3
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.h
        public final void a(int i, int i2) {
            if (b.this.k != null) {
                b.this.k.a(i, i2);
            }
            String str = b.this.f2753a;
            com.kwad.sdk.core.d.b.c(str, "onVideoSizeChanged ——> width：" + i + "， height：" + i2);
        }
    };
    private c.b x = new c.b() { // from class: com.kwad.components.core.video.b.4
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.b
        public final void a() {
            b.this.d = 9;
            b bVar = b.this;
            bVar.a(bVar.d);
            com.kwad.sdk.core.d.b.c(b.this.f2753a, "onCompletion ——> STATE_COMPLETED");
        }
    };
    private c.AbstractC0318c y = new c.AbstractC0318c() { // from class: com.kwad.components.core.video.b.5
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.AbstractC0318c
        public final boolean a(int i, int i2) {
            if (i != -38) {
                b.this.d = -1;
                b.this.l = i;
                b.this.m = i2;
                b bVar = b.this;
                bVar.a(bVar.d);
                String str = b.this.f2753a;
                com.kwad.sdk.core.d.b.c(str, "onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
                return true;
            }
            return true;
        }
    };
    private c.d z = new c.d() { // from class: com.kwad.components.core.video.b.6
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.d
        public final boolean a(int i, int i2) {
            String str;
            StringBuilder sb;
            String str2;
            String str3;
            String str4;
            if (i != 3) {
                if (i == 701) {
                    if (b.this.d == 5 || b.this.d == 7) {
                        b.this.d = 7;
                        str3 = b.this.f2753a;
                        str4 = "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED";
                    } else {
                        b.this.d = 6;
                        str3 = b.this.f2753a;
                        str4 = "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING";
                    }
                    com.kwad.sdk.core.d.b.c(str3, str4);
                    b bVar = b.this;
                    bVar.a(bVar.d);
                } else if (i == 702) {
                    if (b.this.d == 6) {
                        b.this.d = 4;
                        b bVar2 = b.this;
                        bVar2.a(bVar2.d);
                        com.kwad.sdk.core.d.b.c(b.this.f2753a, "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (b.this.d == 7) {
                        b.this.d = 5;
                        b bVar3 = b.this;
                        bVar3.a(bVar3.d);
                        str = b.this.f2753a;
                        str2 = "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED";
                        com.kwad.sdk.core.d.b.c(str, str2);
                    }
                } else if (i != 10001) {
                    if (i == 801) {
                        str = b.this.f2753a;
                        str2 = "视频不能seekTo，为直播视频";
                        com.kwad.sdk.core.d.b.c(str, str2);
                    } else {
                        str = b.this.f2753a;
                        sb = new StringBuilder("onInfo ——> what：");
                        sb.append(i);
                    }
                }
                b bVar4 = b.this;
                bVar4.a(bVar4.e, i, i2);
                return true;
            }
            b.this.d = 4;
            b bVar5 = b.this;
            bVar5.a(bVar5.d);
            str = b.this.f2753a;
            sb = new StringBuilder("onInfo ——> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING, TIME ELAPSED: ");
            sb.append(System.currentTimeMillis() - b.this.n);
            str2 = sb.toString();
            com.kwad.sdk.core.d.b.c(str, str2);
            b bVar42 = b.this;
            bVar42.a(bVar42.e, i, i2);
            return true;
        }
    };
    private c.a A = new c.a() { // from class: com.kwad.components.core.video.b.7
        {
            b.this = this;
        }

        @Override // com.kwad.sdk.core.video.kwai.c.a
        public final void a(int i) {
            b.this.f = i;
        }
    };

    /* loaded from: classes6.dex */
    public interface a {
    }

    public b(DetailVideoView detailVideoView) {
        this.k = detailVideoView;
        if (detailVideoView != null) {
            this.j = detailVideoView.getContext().getApplicationContext();
        }
    }

    private void a(a aVar) {
        a((a) null, true);
    }

    private void a(final a aVar, boolean z) {
        if (this.e == null) {
            return;
        }
        b(false);
        this.i.removeCallbacksAndMessages(null);
        r();
        m();
        this.k = null;
        final com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            if (z) {
                com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.video.b.10
                    {
                        b.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar = b.this;
                        b.a(cVar, aVar);
                    }
                });
            } else {
                a(cVar, aVar);
            }
            this.e = null;
        }
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "release:" + b(this.d) + "->STATE_IDLE");
        this.d = 0;
        this.p = 0;
    }

    private void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar, boolean z, DetailVideoView detailVideoView, com.kwad.sdk.core.video.kwai.c cVar) {
        com.kwad.sdk.core.d.b.c(this.f2753a, "initMediaPlayer");
        if (bVar == null || detailVideoView == null || cVar == null) {
            return;
        }
        if (this.j == null) {
            this.j = detailVideoView.getContext().getApplicationContext();
        }
        this.s = z;
        this.o = bVar;
        DetailVideoView detailVideoView2 = this.k;
        if (detailVideoView2 != detailVideoView) {
            com.kwad.sdk.core.d.b.c(this.f2753a, "initMediaPlayer videoView changed");
            if (detailVideoView2 != null) {
                detailVideoView2.setMediaPlayer(null);
                detailVideoView.setKeepScreenOn(detailVideoView2.getKeepScreenOn());
                detailVideoView2.setKeepScreenOn(false);
            }
            this.k = detailVideoView;
        }
        detailVideoView.setMediaPlayer(this);
        if (this.e != cVar) {
            com.kwad.sdk.core.d.b.c(this.f2753a, "initMediaPlayer mediaPlayer changed");
            com.kwad.sdk.core.video.kwai.c cVar2 = this.e;
            if (cVar2 != null) {
                cVar.a(cVar2.k());
                m();
                this.e.i();
            }
            this.e = cVar;
            o();
            l();
            cVar.b(3);
        } else {
            com.kwad.sdk.core.d.b.c(this.f2753a, "initMediaPlayer mediaPlayer not changed");
            o();
            m();
            l();
        }
        this.e.a(detailVideoView.f2743b);
    }

    public static void a(com.kwad.sdk.core.video.kwai.c cVar, a aVar) {
        if (cVar == null) {
            return;
        }
        try {
            cVar.i();
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    public static String b(int i) {
        switch (i) {
            case -1:
                return "STATE_ERROR";
            case 0:
                return "STATE_IDLE";
            case 1:
                return "STATE_PREPARING";
            case 2:
                return "STATE_PREPARED";
            case 3:
                return "STATE_STARTED";
            case 4:
                return "STATE_PLAYING";
            case 5:
                return "STATE_PAUSED";
            case 6:
                return "STATE_BUFFERING_PLAYING";
            case 7:
                return "STATE_BUFFERING_PAUSED";
            case 8:
                return "PLAYER_STATE_STOPPED";
            case 9:
                return "STATE_COMPLETED";
            default:
                return "STATE_UNKNOWN";
        }
    }

    private void b(boolean z) {
        DetailVideoView detailVideoView = this.k;
        if (detailVideoView != null) {
            detailVideoView.setKeepScreenOn(z);
        }
    }

    private void c(int i) {
        com.kwad.sdk.contentalliance.kwai.kwai.b bVar = this.o;
        if (bVar == null || bVar.d == null) {
            return;
        }
        this.o.d.mVideoPlayerType = i;
    }

    private void l() {
        this.e.a(this.v);
        this.e.a(this.w);
        this.e.a(this.x);
        this.e.a(this.y);
        this.e.a(this.z);
        this.e.a(this.A);
    }

    private void m() {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar == null) {
            return;
        }
        cVar.a((c.AbstractC0318c) null);
        this.e.a((c.b) null);
        this.e.a((c.e) null);
        this.e.a((c.h) null);
        this.e.a((c.d) null);
        this.e.a((c.f) null);
        this.e.a((c.a) null);
    }

    private void n() {
        if (this.e == null) {
            com.kwad.sdk.core.d.b.d("resetAndPlay", "mMediaPlayer is null");
        } else if (this.d == 2 || this.d == 3 || this.d == 4 || this.d == 5) {
            com.kwad.sdk.core.d.b.d("resetAndPlay", "can not resetAndPlay in sate:" + this.d);
        } else {
            o();
            m();
            l();
            c();
        }
    }

    private void o() {
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "reset:" + b(this.d) + "->STATE_IDLE");
        this.e.j();
        this.d = 0;
    }

    private long p() {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            return cVar.h();
        }
        return 0L;
    }

    private void q() {
        r();
        if (this.h == null) {
            this.h = new Runnable() { // from class: com.kwad.components.core.video.b.2
                {
                    b.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.s();
                    if (b.this.h != null) {
                        b.this.i.postDelayed(b.this.h, 500L);
                    }
                }
            };
        }
        this.i.post(this.h);
    }

    private void r() {
        Runnable runnable = this.h;
        if (runnable != null) {
            this.i.removeCallbacks(runnable);
            this.h = null;
        }
    }

    public void s() {
        long j = j();
        long p = p();
        if (this.t != null) {
            for (g gVar : this.t) {
                gVar.a(p, j);
            }
        }
    }

    public final com.kwad.sdk.core.video.kwai.c a() {
        return this.e;
    }

    public final void a(float f, float f2) {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar == null) {
            return;
        }
        cVar.a(f, f2);
    }

    public final void a(int i) {
        if (this.t == null) {
            return;
        }
        for (g gVar : this.t) {
            if (gVar != null) {
                switch (i) {
                    case -1:
                        b(false);
                        r();
                        gVar.a(this.l, this.m);
                        continue;
                    case 1:
                        gVar.h();
                        continue;
                    case 2:
                        gVar.e();
                        continue;
                    case 3:
                        b(true);
                        gVar.c();
                        continue;
                    case 4:
                        b(true);
                        gVar.b();
                        continue;
                    case 5:
                        b(false);
                        gVar.a();
                        continue;
                    case 6:
                        gVar.g();
                        continue;
                    case 7:
                        gVar.f();
                        continue;
                    case 9:
                        try {
                            com.kwad.sdk.core.video.kwai.c cVar = this.e;
                            if (cVar != null && !cVar.k()) {
                                b(false);
                                r();
                            }
                            gVar.d();
                            continue;
                        } catch (Exception e) {
                            com.kwad.sdk.core.d.b.b(e);
                            break;
                        }
                        break;
                }
            }
        }
    }

    public final void a(Surface surface) {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            cVar.a(surface);
        }
    }

    public final void a(g gVar) {
        this.t.add(gVar);
    }

    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.a aVar) {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar instanceof com.kwad.sdk.core.video.kwai.d) {
            ((com.kwad.sdk.core.video.kwai.d) cVar).a(aVar);
        }
    }

    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar) {
        try {
            if (TextUtils.isEmpty(bVar.f3148b)) {
                com.kwad.sdk.core.d.b.e(this.f2753a, "videoUrl is null");
                return;
            }
            String str = this.f2753a;
            com.kwad.sdk.core.d.b.e(str, "videoUrl=" + bVar.f3148b);
            this.e.a(bVar);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar, DetailVideoView detailVideoView) {
        a(bVar, true, false, detailVideoView);
    }

    public final void a(com.kwad.sdk.contentalliance.kwai.kwai.b bVar, boolean z, boolean z2, DetailVideoView detailVideoView) {
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "initMediaPlayer enablePreLoad:true");
        if (bVar == null || detailVideoView == null) {
            return;
        }
        com.kwad.sdk.core.video.kwai.c a2 = com.kwad.sdk.core.video.kwai.e.a(this.j, true, com.kwad.sdk.core.config.d.e(), com.kwad.sdk.core.config.d.p());
        a2.a(false);
        a(bVar, z2, detailVideoView, a2);
    }

    public final void a(c.e eVar) {
        this.u.add(eVar);
    }

    public final void a(com.kwad.sdk.core.video.kwai.c cVar, int i, int i2) {
        Iterator<c.d> it = this.q.iterator();
        while (it.hasNext()) {
            c.d next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.a(i, i2);
            }
        }
    }

    public final void a(boolean z) {
        a(0.0f, 0.0f);
    }

    public final int b() {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            return cVar.l();
        }
        return 0;
    }

    public final void b(g gVar) {
        this.t.remove(gVar);
    }

    public final void c() {
        if (this.s) {
            if (!this.r.compareAndSet(false, true)) {
                return;
            }
            com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.video.b.8
                {
                    b.this = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x00c7 A[Catch: all -> 0x00d2, TRY_ENTER, TryCatch #4 {Exception -> 0x00d5, blocks: (B:16:0x00c0, B:17:0x00c6, B:18:0x00c7, B:19:0x00d0), top: B:15:0x00c0 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    boolean d;
                    String str = b.this.f2753a;
                    com.kwad.sdk.core.d.b.c(str, "prepareAsync now:" + b.b(b.this.d));
                    if (b.this.e == null) {
                        return;
                    }
                    try {
                        synchronized (b.this.e) {
                            b bVar = b.this;
                            bVar.a(bVar.o);
                            d = b.this.e.d();
                            String str2 = b.this.f2753a;
                            com.kwad.sdk.core.d.b.c(str2, "prepareAsync:" + b.b(b.this.d) + "->STATE_PREPARING, success: " + d);
                            b.this.d = 1;
                        }
                        if (d) {
                            b.this.i.post(new Runnable() { // from class: com.kwad.components.core.video.b.8.1
                                {
                                    AnonymousClass8.this = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    b.this.a(b.this.d);
                                }
                            });
                        } else {
                            com.kwad.sdk.core.d.b.e(b.this.f2753a, "prepareAsync failed");
                        }
                    } finally {
                        try {
                            synchronized (b.this.r) {
                            }
                        } finally {
                        }
                    }
                    try {
                        synchronized (b.this.r) {
                            b.this.r.notifyAll();
                        }
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.b.a(e);
                    }
                }
            });
            return;
        }
        try {
            a(this.o);
            if (!this.e.d()) {
                com.kwad.sdk.core.d.b.e(this.f2753a, "prepareAsync failed");
                return;
            }
            String str = this.f2753a;
            com.kwad.sdk.core.d.b.c(str, "prepareAsync:" + b(this.d) + "->STATE_PREPARING");
            this.d = 1;
            a(this.d);
        } catch (Throwable th) {
            if (b() != 2) {
                int i = this.p;
                this.p = i + 1;
                if (i <= 4) {
                    n();
                }
            }
            String str2 = this.f2753a;
            com.kwad.sdk.core.d.b.c(str2, "prepareAsync Exception:" + b(this.d));
            com.kwad.sdk.core.d.b.a(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
        if (r7.d == 9) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "start mCurrentState: " + b(this.d));
        if (this.d == 0) {
            com.kwad.sdk.core.d.b.c(this.f2753a, "start, still not prepared well, prepare again");
            c();
            if (b() != 2) {
                return;
            }
            if (!this.s || !this.r.get()) {
                this.e.e();
            } else {
                com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.video.b.9
                    {
                        b.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (b.this.r.get()) {
                            try {
                                synchronized (b.this.r) {
                                    b.this.r.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                                }
                            } catch (InterruptedException e) {
                                com.kwad.sdk.core.d.b.a(e);
                            }
                        }
                        if (b.this.b() == 2) {
                            b.this.e.e();
                        }
                    }
                });
            }
        } else if (this.d != 2 && this.d != 9) {
        } else {
            this.n = System.currentTimeMillis();
            this.e.e();
            long j = this.g;
            if (j != 0) {
                this.e.a((int) j);
            }
            String str2 = this.f2753a;
            com.kwad.sdk.core.d.b.c(str2, "start:" + b(this.d) + "->STATE_STARTED");
            com.kwad.sdk.contentalliance.kwai.kwai.b bVar = this.o;
            if (bVar != null && bVar.d != null) {
                if (this.d == 2) {
                    if (this.o.d.mVideoPlayerType == 0) {
                        c(1);
                    }
                    c(3);
                }
            }
            this.d = 3;
            a(this.d);
            q();
        }
    }

    public final void e() {
        if (this.e == null) {
            com.kwad.sdk.core.d.b.e(this.f2753a, "resume but mMediaPlayer is null");
            return;
        }
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "resume mCurrentState: " + b(this.d));
        if (this.d == 2 || this.d == 0) {
            String str2 = this.f2753a;
            com.kwad.sdk.core.d.b.c(str2, "resume:" + b(this.d) + "->start()");
            d();
        } else if (this.d == 5) {
            this.e.e();
            String str3 = this.f2753a;
            com.kwad.sdk.core.d.b.c(str3, "resume:" + b(this.d) + "->STATE_PLAYING");
            this.d = 4;
            a(this.d);
            c(2);
        } else if (this.d != 7) {
            String str4 = this.f2753a;
            com.kwad.sdk.core.d.b.e(str4, "resume: " + b(this.d) + " 此时不能调用resume()方法.");
        } else {
            this.e.e();
            String str5 = this.f2753a;
            com.kwad.sdk.core.d.b.c(str5, "resume:" + b(this.d) + "->STATE_BUFFERING_PLAYING");
            this.d = 6;
            a(this.d);
        }
    }

    public final boolean f() {
        boolean z;
        String str = this.f2753a;
        com.kwad.sdk.core.d.b.c(str, "pause mCurrentState: " + b(this.d));
        if (this.d == 4) {
            this.e.f();
            com.kwad.sdk.core.d.b.c(this.f2753a, "pause STATE_PLAYING->STATE_PAUSED");
            this.d = 5;
            a(this.d);
            z = true;
        } else {
            z = false;
        }
        if (this.d == 6) {
            this.e.f();
            com.kwad.sdk.core.d.b.c(this.f2753a, "pause STATE_BUFFERING_PLAYING->STATE_PAUSED");
            this.d = 7;
            a(this.d);
            z = true;
        }
        if (this.d == 3) {
            this.e.f();
            com.kwad.sdk.core.d.b.c(this.f2753a, "pause STATE_STARTED->STATE_PAUSED");
            this.d = 5;
            a(this.d);
            z = true;
        }
        if (this.d != 9 || !this.e.k()) {
            return z;
        }
        this.e.f();
        String str2 = this.f2753a;
        com.kwad.sdk.core.d.b.c(str2, "pause " + b(this.d) + "->STATE_PAUSED");
        this.d = 5;
        a(this.d);
        return true;
    }

    public final void g() {
        a((a) null);
    }

    public final void h() {
        a((a) null, false);
    }

    public final long i() {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            return cVar.g();
        }
        return 0L;
    }

    public final long j() {
        com.kwad.sdk.core.video.kwai.c cVar = this.e;
        if (cVar != null) {
            return cVar.g();
        }
        return 0L;
    }

    public final void k() {
        this.t.clear();
    }
}
