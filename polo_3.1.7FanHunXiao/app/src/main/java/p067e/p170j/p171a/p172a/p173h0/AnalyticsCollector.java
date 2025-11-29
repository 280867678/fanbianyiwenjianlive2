package p067e.p170j.p171a.p172a.p173h0;

import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p173h0.AbstractC4358c;
import p067e.p170j.p171a.p172a.p174i0.AudioListener;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p176k0.AbstractC4390i;
import p067e.p170j.p171a.p172a.p190o0.MetadataOutput;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.Clock;
import p067e.p170j.p171a.p172a.p220x0.AbstractC4663n;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;

/* renamed from: e.j.a.a.h0.a */
/* loaded from: classes.dex */
public class AnalyticsCollector implements Player.AbstractC4632b, MetadataOutput, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener, BandwidthMeter.AbstractC4623a, AbstractC4390i, AbstractC4663n, AudioListener {

    /* renamed from: b */
    public final CopyOnWriteArraySet<AbstractC4358c> f13429b;

    /* renamed from: c */
    public final Clock f13430c;

    /* renamed from: d */
    public final Timeline.C4353c f13431d;

    /* renamed from: e */
    public final C4357c f13432e;

    /* renamed from: f */
    public Player f13433f;

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: e.j.a.a.h0.a$a */
    /* loaded from: classes.dex */
    public static class C4355a {
        /* renamed from: a */
        public AnalyticsCollector m8716a(@Nullable Player wVar, Clock gVar) {
            return new AnalyticsCollector(wVar, gVar);
        }
    }

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: e.j.a.a.h0.a$b */
    /* loaded from: classes.dex */
    public static final class C4356b {

        /* renamed from: a */
        public final MediaSource.C4574a f13434a;

        /* renamed from: b */
        public final Timeline f13435b;

        /* renamed from: c */
        public final int f13436c;

        public C4356b(MediaSource.C4574a aVar, Timeline g0Var, int i) {
            this.f13434a = aVar;
            this.f13435b = g0Var;
            this.f13436c = i;
        }
    }

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: e.j.a.a.h0.a$c */
    /* loaded from: classes.dex */
    public static final class C4357c {
        @Nullable

        /* renamed from: d */
        public C4356b f13440d;
        @Nullable

        /* renamed from: e */
        public C4356b f13441e;

        /* renamed from: g */
        public boolean f13443g;

        /* renamed from: a */
        public final ArrayList<C4356b> f13437a = new ArrayList<>();

        /* renamed from: b */
        public final HashMap<MediaSource.C4574a, C4356b> f13438b = new HashMap<>();

        /* renamed from: c */
        public final Timeline.C4352b f13439c = new Timeline.C4352b();

        /* renamed from: f */
        public Timeline f13442f = Timeline.f13412a;

        @Nullable
        /* renamed from: b */
        public C4356b m8708b() {
            if (this.f13437a.isEmpty()) {
                return null;
            }
            ArrayList<C4356b> arrayList = this.f13437a;
            return arrayList.get(arrayList.size() - 1);
        }

        @Nullable
        /* renamed from: c */
        public C4356b m8705c() {
            if (this.f13437a.isEmpty() || this.f13442f.m8757c() || this.f13443g) {
                return null;
            }
            return this.f13437a.get(0);
        }

        @Nullable
        /* renamed from: d */
        public C4356b m8703d() {
            return this.f13441e;
        }

        /* renamed from: e */
        public boolean m8702e() {
            return this.f13443g;
        }

        /* renamed from: f */
        public void m8701f() {
            this.f13443g = false;
            m8699h();
        }

        /* renamed from: g */
        public void m8700g() {
            this.f13443g = true;
        }

        /* renamed from: h */
        public final void m8699h() {
            if (!this.f13437a.isEmpty()) {
                this.f13440d = this.f13437a.get(0);
            }
        }

        @Nullable
        /* renamed from: a */
        public C4356b m8715a() {
            return this.f13440d;
        }

        @Nullable
        /* renamed from: a */
        public C4356b m8709a(MediaSource.C4574a aVar) {
            return this.f13438b.get(aVar);
        }

        @Nullable
        /* renamed from: b */
        public C4356b m8707b(int i) {
            C4356b bVar = null;
            for (int i2 = 0; i2 < this.f13437a.size(); i2++) {
                C4356b bVar2 = this.f13437a.get(i2);
                int a = this.f13442f.mo7047a(bVar2.f13434a.f15708a);
                if (a != -1 && this.f13442f.m8764a(a, this.f13439c).f13414b == i) {
                    if (bVar != null) {
                        return null;
                    }
                    bVar = bVar2;
                }
            }
            return bVar;
        }

        /* renamed from: c */
        public void m8704c(MediaSource.C4574a aVar) {
            this.f13441e = this.f13438b.get(aVar);
        }

        /* renamed from: a */
        public void m8714a(int i) {
            m8699h();
        }

        /* renamed from: a */
        public void m8712a(Timeline g0Var) {
            for (int i = 0; i < this.f13437a.size(); i++) {
                C4356b a = m8711a(this.f13437a.get(i), g0Var);
                this.f13437a.set(i, a);
                this.f13438b.put(a.f13434a, a);
            }
            C4356b bVar = this.f13441e;
            if (bVar != null) {
                this.f13441e = m8711a(bVar, g0Var);
            }
            this.f13442f = g0Var;
            m8699h();
        }

        /* renamed from: b */
        public boolean m8706b(MediaSource.C4574a aVar) {
            C4356b remove = this.f13438b.remove(aVar);
            if (remove == null) {
                return false;
            }
            this.f13437a.remove(remove);
            C4356b bVar = this.f13441e;
            if (bVar == null || !aVar.equals(bVar.f13434a)) {
                return true;
            }
            this.f13441e = this.f13437a.isEmpty() ? null : this.f13437a.get(0);
            return true;
        }

        /* renamed from: a */
        public void m8713a(int i, MediaSource.C4574a aVar) {
            C4356b bVar = new C4356b(aVar, this.f13442f.mo7047a(aVar.f15708a) != -1 ? this.f13442f : Timeline.f13412a, i);
            this.f13437a.add(bVar);
            this.f13438b.put(aVar, bVar);
            if (this.f13437a.size() == 1 && !this.f13442f.m8757c()) {
                m8699h();
            }
        }

        /* renamed from: a */
        public final C4356b m8711a(C4356b bVar, Timeline g0Var) {
            int a = g0Var.mo7047a(bVar.f13434a.f15708a);
            if (a == -1) {
                return bVar;
            }
            return new C4356b(bVar.f13434a, g0Var, g0Var.m8764a(a, this.f13439c).f13414b);
        }
    }

    public AnalyticsCollector(@Nullable Player wVar, Clock gVar) {
        if (wVar != null) {
            this.f13433f = wVar;
        }
        Assertions.m6345a(gVar);
        this.f13430c = gVar;
        this.f13429b = new CopyOnWriteArraySet<>();
        this.f13432e = new C4357c();
        this.f13431d = new Timeline.C4353c();
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.AbstractC4663n
    /* renamed from: a */
    public final void mo5997a() {
    }

    /* renamed from: a */
    public void m8723a(AbstractC4358c cVar) {
        this.f13429b.add(cVar);
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    /* renamed from: b */
    public final void mo11b() {
        AbstractC4358c.C4359a d = m8722d();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().mo15a(d);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    /* renamed from: c */
    public final void mo10c() {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().mo12b(g);
        }
    }

    /* renamed from: d */
    public final AbstractC4358c.C4359a m8722d() {
        return m8724a(this.f13432e.m8715a());
    }

    /* renamed from: e */
    public final AbstractC4358c.C4359a m8721e() {
        return m8724a(this.f13432e.m8708b());
    }

    /* renamed from: f */
    public final AbstractC4358c.C4359a m8720f() {
        return m8724a(this.f13432e.m8705c());
    }

    /* renamed from: g */
    public final AbstractC4358c.C4359a m8719g() {
        return m8724a(this.f13432e.m8703d());
    }

    /* renamed from: h */
    public final void m8718h() {
        if (!this.f13432e.m8702e()) {
            AbstractC4358c.C4359a f = m8720f();
            this.f13432e.m8700g();
            Iterator<AbstractC4358c> it = this.f13429b.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(f);
            }
        }
    }

    /* renamed from: i */
    public final void m8717i() {
        for (C4356b bVar : new ArrayList(this.f13432e.f13437a)) {
            onMediaPeriodReleased(bVar.f13436c, bVar.f13434a);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioDecoderInitialized(String str, long j, long j2) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(g, 1, str, j2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioDisabled(DecoderCounters dVar) {
        AbstractC4358c.C4359a d = m8722d();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(d, 1, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioEnabled(DecoderCounters dVar) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(f, 1, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioInputFormatChanged(Format format) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(g, 1, format);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioSessionId(int i) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(g, i);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public final void onAudioSinkUnderrun(int i, long j, long j2) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(g, i, j, j2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BandwidthMeter.AbstractC4623a
    public final void onBandwidthSample(int i, long j, long j2) {
        AbstractC4358c.C4359a e = m8721e();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onBandwidthEstimate(e, i, j, j2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onDownstreamFormatChanged(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDownstreamFormatChanged(a, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public final void onDrmKeysLoaded() {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(g);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public final void onDrmKeysRestored() {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(g);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public final void onDrmSessionManagerError(Exception exc) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(g, exc);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onDroppedFrames(int i, long j) {
        AbstractC4358c.C4359a d = m8722d();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(d, i, j);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onLoadCanceled(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onLoadCanceled(a, bVar, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onLoadCompleted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onLoadCompleted(a, bVar, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onLoadError(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar, IOException iOException, boolean z) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(a, bVar, cVar, iOException, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onLoadStarted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onLoadStarted(a, bVar, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onLoadingChanged(boolean z) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(f, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onMediaPeriodCreated(int i, MediaSource.C4574a aVar) {
        this.f13432e.m8713a(i, aVar);
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(a);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onMediaPeriodReleased(int i, MediaSource.C4574a aVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        if (this.f13432e.m8706b(aVar)) {
            Iterator<AbstractC4358c> it = this.f13429b.iterator();
            while (it.hasNext()) {
                it.next().onMediaPeriodReleased(a);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p190o0.MetadataOutput
    public final void onMetadata(Metadata metadata) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(f, metadata);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onPlaybackParametersChanged(PlaybackParameters uVar) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onPlaybackParametersChanged(f, uVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onPlayerError(ExoPlaybackException exoPlaybackException) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(f, exoPlaybackException);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onPlayerStateChanged(boolean z, int i) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onPlayerStateChanged(f, z, i);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onPositionDiscontinuity(int i) {
        this.f13432e.m8714a(i);
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(f, i);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onReadingStarted(int i, MediaSource.C4574a aVar) {
        this.f13432e.m8704c(aVar);
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(a);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onRenderedFirstFrame(@Nullable Surface surface) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(g, surface);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onRepeatModeChanged(int i) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onRepeatModeChanged(f, i);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onSeekProcessed() {
        if (this.f13432e.m8702e()) {
            this.f13432e.m8701f();
            AbstractC4358c.C4359a f = m8720f();
            Iterator<AbstractC4358c> it = this.f13429b.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(f);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onShuffleModeEnabledChanged(boolean z) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onShuffleModeChanged(f, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onTimelineChanged(Timeline g0Var, @Nullable Object obj, int i) {
        this.f13432e.m8712a(g0Var);
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(f, i);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public final void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(f, trackGroupArray, gVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public final void onUpstreamDiscarded(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
        AbstractC4358c.C4359a a = m8726a(i, aVar);
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onUpstreamDiscarded(a, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onVideoDecoderInitialized(String str, long j, long j2) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(g, 2, str, j2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onVideoDisabled(DecoderCounters dVar) {
        AbstractC4358c.C4359a d = m8722d();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(d, 2, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onVideoEnabled(DecoderCounters dVar) {
        AbstractC4358c.C4359a f = m8720f();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(f, 2, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onVideoInputFormatChanged(Format format) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(g, 2, format);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(g, i, i2, i3, f);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioListener
    /* renamed from: a */
    public void mo8648a(float f) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().mo14a(g, f);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.AbstractC4663n
    /* renamed from: a */
    public void mo5996a(int i, int i2) {
        AbstractC4358c.C4359a g = m8719g();
        Iterator<AbstractC4358c> it = this.f13429b.iterator();
        while (it.hasNext()) {
            it.next().mo13a(g, i, i2);
        }
    }

    /* renamed from: a */
    public AbstractC4358c.C4359a m8725a(Timeline g0Var, int i, @Nullable MediaSource.C4574a aVar) {
        if (g0Var.m8757c()) {
            aVar = null;
        }
        long b = this.f13430c.mo6313b();
        boolean z = true;
        boolean z2 = g0Var == this.f13433f.mo6375p() && i == this.f13433f.mo6383h();
        long j = 0;
        if (aVar != null && aVar.m7008a()) {
            if (!(z2 && this.f13433f.mo6378m() == aVar.f15709b && this.f13433f.mo6384g() == aVar.f15710c)) {
                z = false;
            }
            if (z) {
                j = this.f13433f.getCurrentPosition();
            }
        } else if (z2) {
            j = this.f13433f.mo6381j();
        } else if (!g0Var.m8757c()) {
            j = g0Var.m8762a(i, this.f13431d).m8739a();
        }
        return new AbstractC4358c.C4359a(b, g0Var, i, aVar, j, this.f13433f.getCurrentPosition(), this.f13433f.mo6387d());
    }

    /* renamed from: a */
    public final AbstractC4358c.C4359a m8724a(@Nullable C4356b bVar) {
        Assertions.m6345a(this.f13433f);
        if (bVar == null) {
            int h = this.f13433f.mo6383h();
            C4356b b = this.f13432e.m8707b(h);
            if (b == null) {
                Timeline p = this.f13433f.mo6375p();
                if (!(h < p.mo7036b())) {
                    p = Timeline.f13412a;
                }
                return m8725a(p, h, null);
            }
            bVar = b;
        }
        return m8725a(bVar.f13435b, bVar.f13436c, bVar.f13434a);
    }

    /* renamed from: a */
    public final AbstractC4358c.C4359a m8726a(int i, @Nullable MediaSource.C4574a aVar) {
        Assertions.m6345a(this.f13433f);
        if (aVar != null) {
            C4356b a = this.f13432e.m8709a(aVar);
            if (a != null) {
                return m8724a(a);
            }
            return m8725a(Timeline.f13412a, i, aVar);
        }
        Timeline p = this.f13433f.mo6375p();
        if (!(i < p.mo7036b())) {
            p = Timeline.f13412a;
        }
        return m8725a(p, i, null);
    }
}
