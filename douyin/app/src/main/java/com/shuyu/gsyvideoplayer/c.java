package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.f.b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.d;

/* compiled from: GSYVideoBaseManager.java */
/* loaded from: classes2.dex */
public abstract class c implements d.e, d.b, d.a, d.f, d.c, d.h, d.AbstractC0402d, b.a, com.shuyu.gsyvideoplayer.video.base.a {
    public static String s = "GSYVideoBaseManager";
    protected static final int t = 0;
    protected static final int u = 1;
    protected static final int v = 2;
    protected static final int w = 3;
    protected static final int x = -192;

    /* renamed from: a  reason: collision with root package name */
    protected Context f9448a;

    /* renamed from: b  reason: collision with root package name */
    protected i f9449b;

    /* renamed from: c  reason: collision with root package name */
    protected Handler f9450c;

    /* renamed from: d  reason: collision with root package name */
    protected WeakReference<com.shuyu.gsyvideoplayer.g.a> f9451d;
    protected WeakReference<com.shuyu.gsyvideoplayer.g.a> e;
    protected List<com.shuyu.gsyvideoplayer.h.c> f;
    protected com.shuyu.gsyvideoplayer.i.a h;
    protected com.shuyu.gsyvideoplayer.f.b i;
    protected int l;
    protected int n;
    protected boolean q;
    protected String g = "";
    protected int j = 0;
    protected int k = 0;
    protected int m = -22;
    protected int o = 8000;
    protected boolean p = false;
    private Runnable r = new h();

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.o();
            if (c.this.i() != null) {
                c.this.i().a();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.o();
            if (c.this.i() != null) {
                c.this.i().g();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: com.shuyu.gsyvideoplayer.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0355c implements Runnable {
        final /* synthetic */ int o0;

        RunnableC0355c(int i) {
            this.o0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.i() != null) {
                int i = this.o0;
                c cVar = c.this;
                if (i > cVar.n) {
                    cVar.i().a(this.o0);
                } else {
                    cVar.i().a(c.this.n);
                }
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.o();
            if (c.this.i() != null) {
                c.this.i().c();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ int p0;

        e(int i, int i2) {
            this.o0 = i;
            this.p0 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.o();
            if (c.this.i() != null) {
                c.this.i().b(this.o0, this.p0);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class f implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ int p0;

        f(int i, int i2) {
            this.o0 = i;
            this.p0 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            if (cVar.q) {
                int i = this.o0;
                if (i == 701) {
                    cVar.y();
                } else if (i == 702) {
                    cVar.o();
                }
            }
            if (c.this.i() != null) {
                c.this.i().a(this.o0, this.p0);
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.i() != null) {
                c.this.i().h();
            }
        }
    }

    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f9451d != null) {
                com.shuyu.gsyvideoplayer.k.c.a("time out for error listener");
                c.this.i().b(c.x, c.x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GSYVideoBaseManager.java */
    /* loaded from: classes2.dex */
    public class i extends Handler {
        i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                c.this.b(message);
            } else if (i == 1) {
            } else {
                if (i == 2) {
                    com.shuyu.gsyvideoplayer.i.a aVar = c.this.h;
                    if (aVar != null) {
                        aVar.release();
                    }
                    com.shuyu.gsyvideoplayer.f.b bVar = c.this.i;
                    if (bVar != null) {
                        bVar.release();
                    }
                    c cVar = c.this;
                    cVar.n = 0;
                    cVar.a(false);
                    c.this.o();
                } else if (i == 3) {
                    c.this.c(message);
                }
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int c() {
        return 10001;
    }

    public void c(Context context, @Nullable File file, @Nullable String str) {
        com.shuyu.gsyvideoplayer.f.b bVar = this.i;
        if (bVar != null) {
            bVar.a(context, file, str);
        } else if (p() != null) {
            p().a(context, file, str);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void d(int i2) {
        this.l = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public long e() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.e();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public boolean f() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.f();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public com.shuyu.gsyvideoplayer.i.a g() {
        return this.h;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public long getCurrentPosition() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int getCurrentVideoHeight() {
        return this.k;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int getCurrentVideoWidth() {
        return this.j;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public long getDuration() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int getVideoSarDen() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int getVideoSarNum() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int h() {
        return this.l;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public com.shuyu.gsyvideoplayer.g.a i() {
        WeakReference<com.shuyu.gsyvideoplayer.g.a> weakReference = this.f9451d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public boolean isPlaying() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void j() {
        Message message = new Message();
        message.what = 2;
        a(message);
        this.g = "";
        this.m = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public boolean k() {
        com.shuyu.gsyvideoplayer.f.b bVar = this.i;
        return bVar != null && bVar.a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int l() {
        return this.m;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public String m() {
        return this.g;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public com.shuyu.gsyvideoplayer.g.a n() {
        WeakReference<com.shuyu.gsyvideoplayer.g.a> weakReference = this.e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    protected void o() {
        com.shuyu.gsyvideoplayer.k.c.a("cancelTimeOutBuffer");
        if (this.q) {
            this.f9450c.removeCallbacks(this.r);
        }
    }

    protected com.shuyu.gsyvideoplayer.f.b p() {
        return com.shuyu.gsyvideoplayer.f.a.a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void pause() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.pause();
        }
    }

    public com.shuyu.gsyvideoplayer.f.b q() {
        return this.i;
    }

    public com.shuyu.gsyvideoplayer.i.a r() {
        return this.h;
    }

    public List<com.shuyu.gsyvideoplayer.h.c> s() {
        return this.f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void seekTo(long j) {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void start() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void stop() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.stop();
        }
    }

    protected com.shuyu.gsyvideoplayer.i.a t() {
        return com.shuyu.gsyvideoplayer.i.c.a();
    }

    public int u() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        HandlerThread handlerThread = new HandlerThread(s);
        handlerThread.start();
        this.f9449b = new i(handlerThread.getLooper());
        this.f9450c = new Handler();
    }

    public boolean w() {
        return this.p;
    }

    public boolean x() {
        return this.q;
    }

    protected void y() {
        com.shuyu.gsyvideoplayer.k.c.a("startTimeOutBuffer");
        this.f9450c.postDelayed(this.r, this.o);
    }

    public void a(Context context) {
        c(context, null, null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void b(com.shuyu.gsyvideoplayer.g.a aVar) {
        if (aVar == null) {
            this.f9451d = null;
        } else {
            this.f9451d = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int d() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(com.shuyu.gsyvideoplayer.g.a aVar) {
        if (aVar == null) {
            this.e = null;
        } else {
            this.e = new WeakReference<>(aVar);
        }
    }

    private void d(Message message) {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.a(message);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void b(float f2, boolean z) {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.b(f2, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(String str, Map<String, String> map, boolean z, float f2, boolean z2, File file) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new com.shuyu.gsyvideoplayer.h.a(str, map, z, f2, z2, file);
            a(message);
            if (this.q) {
                y();
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.d.e
    public void c(tv.danmaku.ijk.media.player.d dVar) {
        this.f9450c.post(new a());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void b(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        a(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void c(int i2) {
        this.j = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        com.shuyu.gsyvideoplayer.i.a aVar;
        if (message.obj != null && (aVar = this.h) != null) {
            aVar.g();
        }
    }

    @Override // tv.danmaku.ijk.media.player.d.f
    public void b(tv.danmaku.ijk.media.player.d dVar) {
        this.f9450c.post(new d());
    }

    public void c(Context context) {
        this.f9448a = context.getApplicationContext();
    }

    @Override // tv.danmaku.ijk.media.player.d.c
    public boolean b(tv.danmaku.ijk.media.player.d dVar, int i2, int i3) {
        this.f9450c.post(new e(i2, i3));
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void b(int i2) {
        this.m = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public boolean b(Context context, File file, String str) {
        if (p() != null) {
            return p().b(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int b() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        try {
            this.j = 0;
            this.k = 0;
            if (this.h != null) {
                this.h.release();
            }
            this.h = t();
            this.i = p();
            if (this.i != null) {
                this.i.a(this);
            }
            this.h.a(this.f9448a, message, this.f, this.i);
            a(this.p);
            tv.danmaku.ijk.media.player.d h2 = this.h.h();
            h2.a((d.b) this);
            h2.a((d.a) this);
            h2.f(true);
            h2.a((d.e) this);
            h2.a((d.f) this);
            h2.a((d.c) this);
            h2.a((d.AbstractC0402d) this);
            h2.a((d.h) this);
            h2.j();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // tv.danmaku.ijk.media.player.d.b
    public void a(tv.danmaku.ijk.media.player.d dVar) {
        this.f9450c.post(new b());
    }

    @Override // tv.danmaku.ijk.media.player.d.a
    public void a(tv.danmaku.ijk.media.player.d dVar, int i2) {
        this.f9450c.post(new RunnableC0355c(i2));
    }

    @Override // tv.danmaku.ijk.media.player.d.AbstractC0402d
    public boolean a(tv.danmaku.ijk.media.player.d dVar, int i2, int i3) {
        this.f9450c.post(new f(i2, i3));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.d.h
    public void a(tv.danmaku.ijk.media.player.d dVar, int i2, int i3, int i4, int i5) {
        this.j = dVar.b();
        this.k = dVar.d();
        this.f9450c.post(new g());
    }

    @Override // com.shuyu.gsyvideoplayer.f.b.a
    public void a(File file, String str, int i2) {
        this.n = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(int i2) {
        this.k = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(String str) {
        this.g = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(Context context, File file, String str) {
        c(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public int a() {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.a
    public void a(float f2, boolean z) {
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.a(f2, z);
        }
    }

    protected void a(Message message) {
        this.f9449b.sendMessage(message);
    }

    public void a(List<com.shuyu.gsyvideoplayer.h.c> list) {
        this.f = list;
    }

    public void a(boolean z) {
        this.p = z;
        com.shuyu.gsyvideoplayer.i.a aVar = this.h;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    public void a(int i2, boolean z) {
        this.o = i2;
        this.q = z;
    }

    public void b(Context context) {
        this.f9448a = context.getApplicationContext();
    }
}
