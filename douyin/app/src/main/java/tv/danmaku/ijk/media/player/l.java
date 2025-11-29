package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.d;

/* compiled from: MediaPlayerProxy.java */
/* loaded from: classes2.dex */
public class l implements tv.danmaku.ijk.media.player.d {
    protected final tv.danmaku.ijk.media.player.d o0;

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class a implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e f10693a;

        a(d.e eVar) {
            this.f10693a = eVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.e
        public void c(tv.danmaku.ijk.media.player.d dVar) {
            this.f10693a.c(l.this);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.b f10695a;

        b(d.b bVar) {
            this.f10695a = bVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.b
        public void a(tv.danmaku.ijk.media.player.d dVar) {
            this.f10695a.a(l.this);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class c implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.a f10697a;

        c(d.a aVar) {
            this.f10697a = aVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.a
        public void a(tv.danmaku.ijk.media.player.d dVar, int i) {
            this.f10697a.a(l.this, i);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class d implements d.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.f f10699a;

        d(d.f fVar) {
            this.f10699a = fVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.f
        public void b(tv.danmaku.ijk.media.player.d dVar) {
            this.f10699a.b(l.this);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class e implements d.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.h f10701a;

        e(d.h hVar) {
            this.f10701a = hVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.h
        public void a(tv.danmaku.ijk.media.player.d dVar, int i, int i2, int i3, int i4) {
            this.f10701a.a(l.this, i, i2, i3, i4);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class f implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.c f10703a;

        f(d.c cVar) {
            this.f10703a = cVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.c
        public boolean b(tv.danmaku.ijk.media.player.d dVar, int i, int i2) {
            return this.f10703a.b(l.this, i, i2);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class g implements d.AbstractC0402d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.AbstractC0402d f10705a;

        g(d.AbstractC0402d dVar) {
            this.f10705a = dVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.AbstractC0402d
        public boolean a(tv.danmaku.ijk.media.player.d dVar, int i, int i2) {
            return this.f10705a.a(l.this, i, i2);
        }
    }

    /* compiled from: MediaPlayerProxy.java */
    /* loaded from: classes2.dex */
    class h implements d.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.g f10707a;

        h(d.g gVar) {
            this.f10707a = gVar;
        }

        @Override // tv.danmaku.ijk.media.player.d.g
        public void a(tv.danmaku.ijk.media.player.d dVar, j jVar) {
            this.f10707a.a(l.this, jVar);
        }
    }

    public l(tv.danmaku.ijk.media.player.d dVar) {
        this.o0 = dVar;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(SurfaceHolder surfaceHolder) {
        this.o0.a(surfaceHolder);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int b() {
        return this.o0.b();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public String c() {
        return this.o0.c();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int d() {
        return this.o0.d();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void f(boolean z) {
        this.o0.f(z);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean g() {
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getAudioSessionId() {
        return this.o0.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getCurrentPosition() {
        return this.o0.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getDuration() {
        return this.o0.getDuration();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarDen() {
        return this.o0.getVideoSarDen();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarNum() {
        return this.o0.getVideoSarNum();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public tv.danmaku.ijk.media.player.n.f[] h() {
        return this.o0.h();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean i() {
        return this.o0.i();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean isPlaying() {
        return this.o0.isPlaying();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void j() throws IllegalStateException {
        this.o0.j();
    }

    public tv.danmaku.ijk.media.player.d k() {
        return this.o0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void pause() throws IllegalStateException {
        this.o0.pause();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void release() {
        this.o0.release();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void seekTo(long j) throws IllegalStateException {
        this.o0.seekTo(j);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void setVolume(float f2, float f3) {
        this.o0.setVolume(f2, f3);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void start() throws IllegalStateException {
        this.o0.start();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void stop() throws IllegalStateException {
        this.o0.stop();
    }

    @Override // tv.danmaku.ijk.media.player.d
    @TargetApi(14)
    public void a(Surface surface) {
        this.o0.a(surface);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void c(boolean z) {
        this.o0.c(z);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void d(boolean z) {
        this.o0.d(z);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public k f() {
        return this.o0.f();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.o0.a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.d
    @TargetApi(14)
    public void a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.o0.a(context, uri, map);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        this.o0.a(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.o0.a(str);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(tv.danmaku.ijk.media.player.n.d dVar) {
        this.o0.a(dVar);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a() {
        this.o0.a();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.e eVar) {
        if (eVar != null) {
            this.o0.a(new a(eVar));
        } else {
            this.o0.a((d.e) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.b bVar) {
        if (bVar != null) {
            this.o0.a(new b(bVar));
        } else {
            this.o0.a((d.b) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.a aVar) {
        if (aVar != null) {
            this.o0.a(new c(aVar));
        } else {
            this.o0.a((d.a) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.f fVar) {
        if (fVar != null) {
            this.o0.a(new d(fVar));
        } else {
            this.o0.a((d.f) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.h hVar) {
        if (hVar != null) {
            this.o0.a(new e(hVar));
        } else {
            this.o0.a((d.h) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.c cVar) {
        if (cVar != null) {
            this.o0.a(new f(cVar));
        } else {
            this.o0.a((d.c) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.AbstractC0402d dVar) {
        if (dVar != null) {
            this.o0.a(new g(dVar));
        } else {
            this.o0.a((d.AbstractC0402d) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(d.g gVar) {
        if (gVar != null) {
            this.o0.a(new h(gVar));
        } else {
            this.o0.a((d.g) null);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(int i) {
        this.o0.a(i);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, int i) {
        this.o0.a(context, i);
    }
}
