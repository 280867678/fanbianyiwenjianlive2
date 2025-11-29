package com.google.android.exoplayer2.p192a;

import android.net.NetworkInfo;
import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.drm.AbstractC6058c;
import com.google.android.exoplayer2.metadata.AbstractC6271d;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p192a.AbstractC5948b;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.upstream.AbstractC6751c;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.video.AbstractC6863f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.a.a */
/* loaded from: classes3.dex */
public class C5944a implements AbstractC5982e, AbstractC6058c, AbstractC6271d, AbstractC6568t, AbstractC6751c.AbstractC6752a, AbstractC6863f, AbstractC6873x.AbstractC6876c {

    /* renamed from: b */
    private final AbstractC6817c f17228b;
    @MonotonicNonNull

    /* renamed from: e */
    private AbstractC6873x f17231e;

    /* renamed from: a */
    private final CopyOnWriteArraySet<AbstractC5948b> f17227a = new CopyOnWriteArraySet<>();

    /* renamed from: d */
    private final C5946b f17230d = new C5946b();

    /* renamed from: c */
    private final AbstractC5959af.C5962b f17229c = new AbstractC5959af.C5962b();

    /* renamed from: com.google.android.exoplayer2.a.a$a */
    /* loaded from: classes4.dex */
    public static class C5945a {
        /* renamed from: a */
        public C5944a m51093a(@AbstractC0209ag AbstractC6873x xVar, AbstractC6817c cVar) {
            return new C5944a(xVar, cVar);
        }
    }

    protected C5944a(@AbstractC0209ag AbstractC6873x xVar, AbstractC6817c cVar) {
        this.f17231e = xVar;
        this.f17228b = (AbstractC6817c) C6808a.m47828a(cVar);
    }

    /* renamed from: a */
    public void m51102a(AbstractC5948b bVar) {
        this.f17227a.add(bVar);
    }

    /* renamed from: b */
    public void m51099b(AbstractC5948b bVar) {
        this.f17227a.remove(bVar);
    }

    /* renamed from: a */
    public void m51101a(AbstractC6873x xVar) {
        C6808a.m47822b(this.f17231e == null);
        this.f17231e = (AbstractC6873x) C6808a.m47828a(xVar);
    }

    /* renamed from: a */
    public final void m51107a() {
        if (!this.f17230d.m51080e()) {
            AbstractC5948b.C5949a e = m51096e();
            this.f17230d.m51079f();
            Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
            while (it2.hasNext()) {
                it2.next().onSeekStarted(e);
            }
        }
    }

    /* renamed from: a */
    public final void m51106a(int i, int i2) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onViewportSizeChange(e, i, i2);
        }
    }

    /* renamed from: a */
    public final void m51104a(@AbstractC0209ag NetworkInfo networkInfo) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onNetworkTypeChanged(e, networkInfo);
        }
    }

    /* renamed from: b */
    public final void m51100b() {
        for (C5947c cVar : new ArrayList(this.f17230d.f17232a)) {
            onMediaPeriodReleased(cVar.f17238a, cVar.f17239b);
        }
    }

    @Override // com.google.android.exoplayer2.metadata.AbstractC6271d
    public final void onMetadata(Metadata metadata) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onMetadata(e, metadata);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioEnabled(C6032d dVar) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderEnabled(e, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioSessionId(int i) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onAudioSessionId(f, i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioDecoderInitialized(String str, long j, long j2) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderInitialized(f, 1, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioInputFormatChanged(Format format) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderInputFormatChanged(f, 1, format);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioSinkUnderrun(int i, long j, long j2) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onAudioUnderrun(f, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public final void onAudioDisabled(C6032d dVar) {
        AbstractC5948b.C5949a d = m51097d();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderDisabled(d, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onVideoEnabled(C6032d dVar) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderEnabled(e, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onVideoDecoderInitialized(String str, long j, long j2) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderInitialized(f, 2, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onVideoInputFormatChanged(Format format) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderInputFormatChanged(f, 2, format);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onDroppedFrames(int i, long j) {
        AbstractC5948b.C5949a d = m51097d();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDroppedVideoFrames(d, i, j);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        AbstractC5948b.C5949a f2 = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onVideoSizeChanged(f2, i, i2, i3, f);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onRenderedFirstFrame(Surface surface) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onRenderedFirstFrame(f, surface);
        }
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public final void onVideoDisabled(C6032d dVar) {
        AbstractC5948b.C5949a d = m51097d();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderDisabled(d, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onMediaPeriodCreated(int i, AbstractC6541s.C6542a aVar) {
        this.f17230d.m51090a(i, aVar);
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onMediaPeriodCreated(a);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onMediaPeriodReleased(int i, AbstractC6541s.C6542a aVar) {
        this.f17230d.m51084b(i, aVar);
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onMediaPeriodReleased(a);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onLoadStarted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadStarted(a, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onLoadCompleted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadCompleted(a, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onLoadCanceled(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadCanceled(a, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadError(a, bVar, cVar, iOException, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onReadingStarted(int i, AbstractC6541s.C6542a aVar) {
        this.f17230d.m51082c(i, aVar);
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onReadingStarted(a);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onUpstreamDiscarded(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onUpstreamDiscarded(a, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public final void onDownstreamFormatChanged(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
        AbstractC5948b.C5949a a = m51105a(i, aVar);
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDownstreamFormatChanged(a, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onTimelineChanged(AbstractC5959af afVar, @AbstractC0209ag Object obj, int i) {
        this.f17230d.m51087a(afVar);
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onTimelineChanged(e, i);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onTracksChanged(e, trackGroupArray, gVar);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onLoadingChanged(boolean z) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadingChanged(e, z);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPlayerStateChanged(boolean z, int i) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayerStateChanged(e, z, i);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onRepeatModeChanged(int i) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onRepeatModeChanged(e, i);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onShuffleModeEnabledChanged(boolean z) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onShuffleModeChanged(e, z);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPlayerError(ExoPlaybackException exoPlaybackException) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayerError(e, exoPlaybackException);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPositionDiscontinuity(int i) {
        this.f17230d.m51085b(i);
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onPositionDiscontinuity(e, i);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPlaybackParametersChanged(C6849v vVar) {
        AbstractC5948b.C5949a e = m51096e();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onPlaybackParametersChanged(e, vVar);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onSeekProcessed() {
        if (this.f17230d.m51080e()) {
            this.f17230d.m51078g();
            AbstractC5948b.C5949a e = m51096e();
            Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
            while (it2.hasNext()) {
                it2.next().onSeekProcessed(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6751c.AbstractC6752a
    /* renamed from: a */
    public final void mo48053a(int i, long j, long j2) {
        AbstractC5948b.C5949a g = m51094g();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onBandwidthEstimate(g, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public final void onDrmKeysLoaded() {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDrmKeysLoaded(f);
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public final void onDrmSessionManagerError(Exception exc) {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDrmSessionManagerError(f, exc);
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public final void onDrmKeysRestored() {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDrmKeysRestored(f);
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public final void onDrmKeysRemoved() {
        AbstractC5948b.C5949a f = m51095f();
        Iterator<AbstractC5948b> it2 = this.f17227a.iterator();
        while (it2.hasNext()) {
            it2.next().onDrmKeysRemoved(f);
        }
    }

    /* renamed from: c */
    protected Set<AbstractC5948b> m51098c() {
        return Collections.unmodifiableSet(this.f17227a);
    }

    /* renamed from: a */
    protected AbstractC5948b.C5949a m51105a(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar) {
        long j;
        long a;
        C6808a.m47828a(this.f17231e);
        long a2 = this.f17228b.mo47541a();
        AbstractC5959af F = this.f17231e.mo47433F();
        long j2 = 0;
        if (i != this.f17231e.mo47406p()) {
            if (i < F.mo48984b() && (aVar == null || !aVar.m48972a())) {
                a = F.m51028a(i, this.f17229c).m51006a();
                j = a;
            }
            j = j2;
        } else if (aVar == null || !aVar.m48972a()) {
            a = this.f17231e.mo47437B();
            j = a;
        } else {
            if (this.f17231e.mo47396z() == aVar.f20813b && this.f17231e.mo47438A() == aVar.f20814c) {
                j2 = this.f17231e.mo47402t();
            }
            j = j2;
        }
        return new AbstractC5948b.C5949a(a2, F, i, aVar, j, this.f17231e.mo47402t(), this.f17231e.mo47401u() - this.f17231e.mo47437B());
    }

    /* renamed from: a */
    private AbstractC5948b.C5949a m51103a(@AbstractC0209ag C5947c cVar) {
        if (cVar != null) {
            return m51105a(cVar.f17238a, cVar.f17239b);
        }
        int p = ((AbstractC6873x) C6808a.m47828a(this.f17231e)).mo47406p();
        return m51105a(p, this.f17230d.m51091a(p));
    }

    /* renamed from: d */
    private AbstractC5948b.C5949a m51097d() {
        return m51103a(this.f17230d.m51086b());
    }

    /* renamed from: e */
    private AbstractC5948b.C5949a m51096e() {
        return m51103a(this.f17230d.m51092a());
    }

    /* renamed from: f */
    private AbstractC5948b.C5949a m51095f() {
        return m51103a(this.f17230d.m51083c());
    }

    /* renamed from: g */
    private AbstractC5948b.C5949a m51094g() {
        return m51103a(this.f17230d.m51081d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.a.a$b */
    /* loaded from: classes4.dex */
    public static final class C5946b {

        /* renamed from: c */
        private C5947c f17234c;

        /* renamed from: d */
        private C5947c f17235d;

        /* renamed from: f */
        private boolean f17237f;

        /* renamed from: a */
        private final ArrayList<C5947c> f17232a = new ArrayList<>();

        /* renamed from: b */
        private final AbstractC5959af.C5961a f17233b = new AbstractC5959af.C5961a();

        /* renamed from: e */
        private AbstractC5959af f17236e = AbstractC5959af.f17295a;

        @AbstractC0209ag
        /* renamed from: a */
        public C5947c m51092a() {
            if (this.f17232a.isEmpty() || this.f17236e.m51031a() || this.f17237f) {
                return null;
            }
            return this.f17232a.get(0);
        }

        @AbstractC0209ag
        /* renamed from: b */
        public C5947c m51086b() {
            return this.f17234c;
        }

        @AbstractC0209ag
        /* renamed from: c */
        public C5947c m51083c() {
            return this.f17235d;
        }

        @AbstractC0209ag
        /* renamed from: d */
        public C5947c m51081d() {
            if (this.f17232a.isEmpty()) {
                return null;
            }
            ArrayList<C5947c> arrayList = this.f17232a;
            return arrayList.get(arrayList.size() - 1);
        }

        /* renamed from: e */
        public boolean m51080e() {
            return this.f17237f;
        }

        @AbstractC0209ag
        /* renamed from: a */
        public AbstractC6541s.C6542a m51091a(int i) {
            AbstractC5959af afVar = this.f17236e;
            if (afVar == null) {
                return null;
            }
            int c = afVar.mo48981c();
            AbstractC6541s.C6542a aVar = null;
            for (int i2 = 0; i2 < this.f17232a.size(); i2++) {
                C5947c cVar = this.f17232a.get(i2);
                int i3 = cVar.f17239b.f20812a;
                if (i3 < c && this.f17236e.m51030a(i3, this.f17233b).f17298c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = cVar.f17239b;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m51085b(int i) {
            m51077h();
        }

        /* renamed from: a */
        public void m51087a(AbstractC5959af afVar) {
            for (int i = 0; i < this.f17232a.size(); i++) {
                ArrayList<C5947c> arrayList = this.f17232a;
                arrayList.set(i, m51088a(arrayList.get(i), afVar));
            }
            C5947c cVar = this.f17235d;
            if (cVar != null) {
                this.f17235d = m51088a(cVar, afVar);
            }
            this.f17236e = afVar;
            m51077h();
        }

        /* renamed from: f */
        public void m51079f() {
            this.f17237f = true;
        }

        /* renamed from: g */
        public void m51078g() {
            this.f17237f = false;
            m51077h();
        }

        /* renamed from: a */
        public void m51090a(int i, AbstractC6541s.C6542a aVar) {
            this.f17232a.add(new C5947c(i, aVar));
            if (this.f17232a.size() == 1 && !this.f17236e.m51031a()) {
                m51077h();
            }
        }

        /* renamed from: b */
        public void m51084b(int i, AbstractC6541s.C6542a aVar) {
            C5947c cVar = new C5947c(i, aVar);
            this.f17232a.remove(cVar);
            if (cVar.equals(this.f17235d)) {
                this.f17235d = this.f17232a.isEmpty() ? null : this.f17232a.get(0);
            }
        }

        /* renamed from: c */
        public void m51082c(int i, AbstractC6541s.C6542a aVar) {
            this.f17235d = new C5947c(i, aVar);
        }

        /* renamed from: h */
        private void m51077h() {
            if (!this.f17232a.isEmpty()) {
                this.f17234c = this.f17232a.get(0);
            }
        }

        /* renamed from: a */
        private C5947c m51088a(C5947c cVar, AbstractC5959af afVar) {
            int a;
            return (afVar.m51031a() || this.f17236e.m51031a() || (a = afVar.mo48992a(this.f17236e.mo48994a(cVar.f17239b.f20812a, this.f17233b, true).f17297b)) == -1) ? cVar : new C5947c(afVar.m51030a(a, this.f17233b).f17298c, cVar.f17239b.m48971a(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.a.a$c */
    /* loaded from: classes4.dex */
    public static final class C5947c {

        /* renamed from: a */
        public final int f17238a;

        /* renamed from: b */
        public final AbstractC6541s.C6542a f17239b;

        public C5947c(int i, AbstractC6541s.C6542a aVar) {
            this.f17238a = i;
            this.f17239b = aVar;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C5947c cVar = (C5947c) obj;
            return this.f17238a == cVar.f17238a && this.f17239b.equals(cVar.f17239b);
        }

        public int hashCode() {
            return (this.f17238a * 31) + this.f17239b.hashCode();
        }
    }
}
