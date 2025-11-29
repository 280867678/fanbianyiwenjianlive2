package e.j.a.a.h0;

import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.g0;
import e.j.a.a.h0.c;
import e.j.a.a.i0.k;
import e.j.a.a.i0.l;
import e.j.a.a.k0.i;
import e.j.a.a.o0.d;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.u;
import e.j.a.a.v0.e;
import e.j.a.a.w;
import e.j.a.a.w0.g;
import e.j.a.a.x0.n;
import e.j.a.a.x0.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: AnalyticsCollector.java */
/* loaded from: classes.dex */
public class a implements w.b, d, l, o, a0, e.a, i, n, k {

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArraySet<e.j.a.a.h0.c> f8922b;

    /* renamed from: c  reason: collision with root package name */
    public final g f8923c;

    /* renamed from: d  reason: collision with root package name */
    public final g0.c f8924d;

    /* renamed from: e  reason: collision with root package name */
    public final c f8925e;

    /* renamed from: f  reason: collision with root package name */
    public w f8926f;

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: e.j.a.a.h0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0089a {
        public a a(@Nullable w wVar, g gVar) {
            return new a(wVar, gVar);
        }
    }

    /* compiled from: AnalyticsCollector.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final z.a f8927a;

        /* renamed from: b  reason: collision with root package name */
        public final g0 f8928b;

        /* renamed from: c  reason: collision with root package name */
        public final int f8929c;

        public b(z.a aVar, g0 g0Var, int i2) {
            this.f8927a = aVar;
            this.f8928b = g0Var;
            this.f8929c = i2;
        }
    }

    /* compiled from: AnalyticsCollector.java */
    /* loaded from: classes.dex */
    public static final class c {
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public b f8933d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public b f8934e;

        /* renamed from: g  reason: collision with root package name */
        public boolean f8936g;

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<b> f8930a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        public final HashMap<z.a, b> f8931b = new HashMap<>();

        /* renamed from: c  reason: collision with root package name */
        public final g0.b f8932c = new g0.b();

        /* renamed from: f  reason: collision with root package name */
        public g0 f8935f = g0.f8905a;

        @Nullable
        public b b() {
            if (this.f8930a.isEmpty()) {
                return null;
            }
            ArrayList<b> arrayList = this.f8930a;
            return arrayList.get(arrayList.size() - 1);
        }

        @Nullable
        public b c() {
            if (this.f8930a.isEmpty() || this.f8935f.c() || this.f8936g) {
                return null;
            }
            return this.f8930a.get(0);
        }

        @Nullable
        public b d() {
            return this.f8934e;
        }

        public boolean e() {
            return this.f8936g;
        }

        public void f() {
            this.f8936g = false;
            h();
        }

        public void g() {
            this.f8936g = true;
        }

        public final void h() {
            if (!this.f8930a.isEmpty()) {
                this.f8933d = this.f8930a.get(0);
            }
        }

        @Nullable
        public b a() {
            return this.f8933d;
        }

        @Nullable
        public b a(z.a aVar) {
            return this.f8931b.get(aVar);
        }

        @Nullable
        public b b(int i2) {
            b bVar = null;
            for (int i3 = 0; i3 < this.f8930a.size(); i3++) {
                b bVar2 = this.f8930a.get(i3);
                int a2 = this.f8935f.a(bVar2.f8927a.f10362a);
                if (a2 != -1 && this.f8935f.a(a2, this.f8932c).f8907b == i2) {
                    if (bVar != null) {
                        return null;
                    }
                    bVar = bVar2;
                }
            }
            return bVar;
        }

        public void c(z.a aVar) {
            this.f8934e = this.f8931b.get(aVar);
        }

        public void a(int i2) {
            h();
        }

        public void a(g0 g0Var) {
            for (int i2 = 0; i2 < this.f8930a.size(); i2++) {
                b a2 = a(this.f8930a.get(i2), g0Var);
                this.f8930a.set(i2, a2);
                this.f8931b.put(a2.f8927a, a2);
            }
            b bVar = this.f8934e;
            if (bVar != null) {
                this.f8934e = a(bVar, g0Var);
            }
            this.f8935f = g0Var;
            h();
        }

        public boolean b(z.a aVar) {
            b remove = this.f8931b.remove(aVar);
            if (remove == null) {
                return false;
            }
            this.f8930a.remove(remove);
            b bVar = this.f8934e;
            if (bVar == null || !aVar.equals(bVar.f8927a)) {
                return true;
            }
            this.f8934e = this.f8930a.isEmpty() ? null : this.f8930a.get(0);
            return true;
        }

        public void a(int i2, z.a aVar) {
            b bVar = new b(aVar, this.f8935f.a(aVar.f10362a) != -1 ? this.f8935f : g0.f8905a, i2);
            this.f8930a.add(bVar);
            this.f8931b.put(aVar, bVar);
            if (this.f8930a.size() == 1 && !this.f8935f.c()) {
                h();
            }
        }

        public final b a(b bVar, g0 g0Var) {
            int a2 = g0Var.a(bVar.f8927a.f10362a);
            if (a2 == -1) {
                return bVar;
            }
            return new b(bVar.f8927a, g0Var, g0Var.a(a2, this.f8932c).f8907b);
        }
    }

    public a(@Nullable w wVar, g gVar) {
        if (wVar != null) {
            this.f8926f = wVar;
        }
        e.j.a.a.w0.e.a(gVar);
        this.f8923c = gVar;
        this.f8922b = new CopyOnWriteArraySet<>();
        this.f8925e = new c();
        this.f8924d = new g0.c();
    }

    @Override // e.j.a.a.x0.n
    public final void a() {
    }

    public void a(e.j.a.a.h0.c cVar) {
        this.f8922b.add(cVar);
    }

    @Override // e.j.a.a.k0.i
    public final void b() {
        c.a d2 = d();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().a(d2);
        }
    }

    @Override // e.j.a.a.k0.i
    public final void c() {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().b(g2);
        }
    }

    public final c.a d() {
        return a(this.f8925e.a());
    }

    public final c.a e() {
        return a(this.f8925e.b());
    }

    public final c.a f() {
        return a(this.f8925e.c());
    }

    public final c.a g() {
        return a(this.f8925e.d());
    }

    public final void h() {
        if (!this.f8925e.e()) {
            c.a f2 = f();
            this.f8925e.g();
            Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(f2);
            }
        }
    }

    public final void i() {
        for (b bVar : new ArrayList(this.f8925e.f8930a)) {
            onMediaPeriodReleased(bVar.f8929c, bVar.f8927a);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioDecoderInitialized(String str, long j, long j2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(g2, 1, str, j2);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioDisabled(e.j.a.a.j0.d dVar) {
        c.a d2 = d();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(d2, 1, dVar);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioEnabled(e.j.a.a.j0.d dVar) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(f2, 1, dVar);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioInputFormatChanged(Format format) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(g2, 1, format);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioSessionId(int i2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(g2, i2);
        }
    }

    @Override // e.j.a.a.i0.l
    public final void onAudioSinkUnderrun(int i2, long j, long j2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(g2, i2, j, j2);
        }
    }

    @Override // e.j.a.a.v0.e.a
    public final void onBandwidthSample(int i2, long j, long j2) {
        c.a e2 = e();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onBandwidthEstimate(e2, i2, j, j2);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onDownstreamFormatChanged(int i2, @Nullable z.a aVar, a0.c cVar) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDownstreamFormatChanged(a2, cVar);
        }
    }

    @Override // e.j.a.a.k0.i
    public final void onDrmKeysLoaded() {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(g2);
        }
    }

    @Override // e.j.a.a.k0.i
    public final void onDrmKeysRestored() {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(g2);
        }
    }

    @Override // e.j.a.a.k0.i
    public final void onDrmSessionManagerError(Exception exc) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(g2, exc);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onDroppedFrames(int i2, long j) {
        c.a d2 = d();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(d2, i2, j);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onLoadCanceled(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onLoadCanceled(a2, bVar, cVar);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onLoadCompleted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onLoadCompleted(a2, bVar, cVar);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onLoadError(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar, IOException iOException, boolean z) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(a2, bVar, cVar, iOException, z);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onLoadStarted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onLoadStarted(a2, bVar, cVar);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onLoadingChanged(boolean z) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(f2, z);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onMediaPeriodCreated(int i2, z.a aVar) {
        this.f8925e.a(i2, aVar);
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(a2);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onMediaPeriodReleased(int i2, z.a aVar) {
        c.a a2 = a(i2, aVar);
        if (this.f8925e.b(aVar)) {
            Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
            while (it.hasNext()) {
                it.next().onMediaPeriodReleased(a2);
            }
        }
    }

    @Override // e.j.a.a.o0.d
    public final void onMetadata(Metadata metadata) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(f2, metadata);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onPlaybackParametersChanged(u uVar) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onPlaybackParametersChanged(f2, uVar);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onPlayerError(ExoPlaybackException exoPlaybackException) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(f2, exoPlaybackException);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onPlayerStateChanged(boolean z, int i2) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onPlayerStateChanged(f2, z, i2);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onPositionDiscontinuity(int i2) {
        this.f8925e.a(i2);
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(f2, i2);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onReadingStarted(int i2, z.a aVar) {
        this.f8925e.c(aVar);
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(a2);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onRenderedFirstFrame(@Nullable Surface surface) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(g2, surface);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onRepeatModeChanged(int i2) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onRepeatModeChanged(f2, i2);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onSeekProcessed() {
        if (this.f8925e.e()) {
            this.f8925e.f();
            c.a f2 = f();
            Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(f2);
            }
        }
    }

    @Override // e.j.a.a.w.b
    public final void onShuffleModeEnabledChanged(boolean z) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onShuffleModeChanged(f2, z);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onTimelineChanged(g0 g0Var, @Nullable Object obj, int i2) {
        this.f8925e.a(g0Var);
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(f2, i2);
        }
    }

    @Override // e.j.a.a.w.b
    public final void onTracksChanged(TrackGroupArray trackGroupArray, e.j.a.a.t0.g gVar) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(f2, trackGroupArray, gVar);
        }
    }

    @Override // e.j.a.a.r0.a0
    public final void onUpstreamDiscarded(int i2, @Nullable z.a aVar, a0.c cVar) {
        c.a a2 = a(i2, aVar);
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onUpstreamDiscarded(a2, cVar);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onVideoDecoderInitialized(String str, long j, long j2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(g2, 2, str, j2);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onVideoDisabled(e.j.a.a.j0.d dVar) {
        c.a d2 = d();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(d2, 2, dVar);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onVideoEnabled(e.j.a.a.j0.d dVar) {
        c.a f2 = f();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(f2, 2, dVar);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onVideoInputFormatChanged(Format format) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(g2, 2, format);
        }
    }

    @Override // e.j.a.a.x0.o
    public final void onVideoSizeChanged(int i2, int i3, int i4, float f2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(g2, i2, i3, i4, f2);
        }
    }

    @Override // e.j.a.a.i0.k
    public void a(float f2) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().a(g2, f2);
        }
    }

    @Override // e.j.a.a.x0.n
    public void a(int i2, int i3) {
        c.a g2 = g();
        Iterator<e.j.a.a.h0.c> it = this.f8922b.iterator();
        while (it.hasNext()) {
            it.next().a(g2, i2, i3);
        }
    }

    public c.a a(g0 g0Var, int i2, @Nullable z.a aVar) {
        if (g0Var.c()) {
            aVar = null;
        }
        long b2 = this.f8923c.b();
        boolean z = true;
        boolean z2 = g0Var == this.f8926f.p() && i2 == this.f8926f.h();
        long j = 0;
        if (aVar != null && aVar.a()) {
            if (!(z2 && this.f8926f.m() == aVar.f10363b && this.f8926f.g() == aVar.f10364c)) {
                z = false;
            }
            if (z) {
                j = this.f8926f.getCurrentPosition();
            }
        } else if (z2) {
            j = this.f8926f.j();
        } else if (!g0Var.c()) {
            j = g0Var.a(i2, this.f8924d).a();
        }
        return new c.a(b2, g0Var, i2, aVar, j, this.f8926f.getCurrentPosition(), this.f8926f.d());
    }

    public final c.a a(@Nullable b bVar) {
        e.j.a.a.w0.e.a(this.f8926f);
        if (bVar == null) {
            int h2 = this.f8926f.h();
            b b2 = this.f8925e.b(h2);
            if (b2 == null) {
                g0 p = this.f8926f.p();
                if (!(h2 < p.b())) {
                    p = g0.f8905a;
                }
                return a(p, h2, null);
            }
            bVar = b2;
        }
        return a(bVar.f8928b, bVar.f8929c, bVar.f8927a);
    }

    public final c.a a(int i2, @Nullable z.a aVar) {
        e.j.a.a.w0.e.a(this.f8926f);
        if (aVar != null) {
            b a2 = this.f8925e.a(aVar);
            if (a2 != null) {
                return a(a2);
            }
            return a(g0.f8905a, i2, aVar);
        }
        g0 p = this.f8926f.p();
        if (!(i2 < p.b())) {
            p = g0.f8905a;
        }
        return a(p, i2, null);
    }
}
