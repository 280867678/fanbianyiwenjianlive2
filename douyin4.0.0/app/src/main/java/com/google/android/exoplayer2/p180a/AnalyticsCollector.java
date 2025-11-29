package com.google.android.exoplayer2.p180a;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.p180a.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.a.a */
/* loaded from: classes.dex */
public class AnalyticsCollector implements Player.AbstractC2426b, AudioRendererEventListener, DefaultDrmSessionEventListener, MetadataOutput, MediaSourceEventListener, BandwidthMeter.AbstractC2841a, VideoRendererEventListener {

    /* renamed from: b */
    private final Clock f15260b;
    @MonotonicNonNull

    /* renamed from: e */
    private Player f15263e;

    /* renamed from: a */
    private final CopyOnWriteArraySet<AnalyticsListener> f15259a = new CopyOnWriteArraySet<>();

    /* renamed from: d */
    private final C2434b f15262d = new C2434b();

    /* renamed from: c */
    private final Timeline.C2442b f15261c = new Timeline.C2442b();

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$a */
    /* loaded from: classes.dex */
    public static class C2433a {
        /* renamed from: a */
        public AnalyticsCollector m26327a(@Nullable Player player, Clock cVar) {
            return new AnalyticsCollector(player, cVar);
        }
    }

    protected AnalyticsCollector(@Nullable Player player, Clock cVar) {
        this.f15263e = player;
        this.f15260b = (Clock) Assertions.m22991a(cVar);
    }

    /* renamed from: a */
    public void m26337a(AnalyticsListener bVar) {
        this.f15259a.add(bVar);
    }

    /* renamed from: b */
    public void m26335b(AnalyticsListener bVar) {
        this.f15259a.remove(bVar);
    }

    /* renamed from: a */
    public void m26339a(Player player) {
        Assertions.m22985b(this.f15263e == null);
        this.f15263e = (Player) Assertions.m22991a(player);
    }

    /* renamed from: b */
    public final void m26336b() {
        if (!this.f15262d.m26314e()) {
            AnalyticsListener.C2436a i = m26330i();
            this.f15262d.m26313f();
            Iterator<AnalyticsListener> it = this.f15259a.iterator();
            while (it.hasNext()) {
                it.next().mo351a(i);
            }
        }
    }

    /* renamed from: a */
    public final void m26341a(int i, int i2) {
        AnalyticsListener.C2436a i3 = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo349a(i3, i, i2);
        }
    }

    /* renamed from: a */
    public final void m26340a(@Nullable NetworkInfo networkInfo) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo342a(i, networkInfo);
        }
    }

    /* renamed from: c */
    public final void m26334c() {
        for (C2435c cVar : new ArrayList(this.f15262d.f15264a)) {
            mo417b(cVar.f15270a, cVar.f15271b);
        }
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    /* renamed from: a */
    public final void mo424a(Metadata metadata) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo339a(i, metadata);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public final void mo408c(DecoderCounters dVar) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo344a(i, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo437a(int i) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo309d(j, i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public final void mo412b(String str, long j, long j2) {
        AnalyticsListener.C2436a j3 = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo343a(j3, 1, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public final void mo414b(Format format) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo345a(j, 1, format);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo433a(int i, long j, long j2) {
        AnalyticsListener.C2436a j3 = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo320b(j3, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: d */
    public final void mo404d(DecoderCounters dVar) {
        AnalyticsListener.C2436a h = m26331h();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo319b(h, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo425a(DecoderCounters dVar) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo344a(i, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo420a(String str, long j, long j2) {
        AnalyticsListener.C2436a j3 = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo343a(j3, 2, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo426a(Format format) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo345a(j, 2, format);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo434a(int i, long j) {
        AnalyticsListener.C2436a h = m26331h();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo347a(h, i, j);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo435a(int i, int i2, int i3, float f) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo348a(j, i, i2, i3, f);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo427a(Surface surface) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo341a(j, surface);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public final void mo413b(DecoderCounters dVar) {
        AnalyticsListener.C2436a h = m26331h();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo319b(h, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo432a(int i, MediaSource.C2729a aVar) {
        this.f15262d.m26324a(i, aVar);
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo314c(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo417b(int i, MediaSource.C2729a aVar) {
        this.f15262d.m26318b(i, aVar);
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo310d(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo431a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo337a(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo416b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo318b(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public final void mo409c(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo312c(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo430a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo336a(d, bVar, cVar, iOException, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public final void mo410c(int i, MediaSource.C2729a aVar) {
        this.f15262d.m26316c(i, aVar);
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo308e(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo429a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo317b(d, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo415b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
        AnalyticsListener.C2436a d = m26333d(i, aVar);
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo335a(d, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo330a(Timeline acVar, @Nullable Object obj, int i) {
        this.f15262d.m26321a(acVar);
        AnalyticsListener.C2436a i2 = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo350a(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo338a(i, trackGroupArray, gVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo325a(boolean z) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo316b(i, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo324a(boolean z, int i) {
        AnalyticsListener.C2436a i2 = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo331a(i2, z, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: c_ */
    public final void mo311c_(int i) {
        AnalyticsListener.C2436a i2 = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo313c(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public final void mo315b(boolean z) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo332a(i, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo352a(ExoPlaybackException exoPlaybackException) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo340a(i, exoPlaybackException);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public final void mo323b(int i) {
        this.f15262d.m26319b(i);
        AnalyticsListener.C2436a i2 = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo321b(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo327a(PlaybackParameters uVar) {
        AnalyticsListener.C2436a i = m26330i();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo334a(i, uVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo354a() {
        if (this.f15262d.m26314e()) {
            this.f15262d.m26312g();
            AnalyticsListener.C2436a i = m26330i();
            Iterator<AnalyticsListener> it = this.f15259a.iterator();
            while (it.hasNext()) {
                it.next().mo322b(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.AbstractC2841a
    /* renamed from: b */
    public final void mo23207b(int i, long j, long j2) {
        AnalyticsListener.C2436a k = m26328k();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo346a(k, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: d */
    public final void mo406d() {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo307f(j);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: a */
    public final void mo421a(Exception exc) {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo333a(j, exc);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: e */
    public final void mo403e() {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo305g(j);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: f */
    public final void mo401f() {
        AnalyticsListener.C2436a j = m26329j();
        Iterator<AnalyticsListener> it = this.f15259a.iterator();
        while (it.hasNext()) {
            it.next().mo303h(j);
        }
    }

    /* renamed from: g */
    protected Set<AnalyticsListener> m26332g() {
        return Collections.unmodifiableSet(this.f15259a);
    }

    /* renamed from: d */
    protected AnalyticsListener.C2436a m26333d(int i, @Nullable MediaSource.C2729a aVar) {
        Assertions.m22991a(this.f15263e);
        long a = this.f15260b.mo22722a();
        Timeline F = this.f15263e.mo25336F();
        long j = 0;
        if (i != this.f15263e.mo25296p()) {
            j = (i >= F.mo24144b() || (aVar != null && aVar.m24132a())) ? 0L : F.m26247a(i, this.f15261c).m26225a();
        } else if (aVar == null || !aVar.m24132a()) {
            j = this.f15263e.mo25340B();
        } else if (this.f15263e.mo25286z() == aVar.f18690b && this.f15263e.mo25341A() == aVar.f18691c) {
            j = this.f15263e.mo25292t();
        }
        return new AnalyticsListener.C2436a(a, F, i, aVar, j, this.f15263e.mo25292t(), this.f15263e.mo25291u() - this.f15263e.mo25340B());
    }

    /* renamed from: a */
    private AnalyticsListener.C2436a m26338a(@Nullable C2435c cVar) {
        if (cVar != null) {
            return m26333d(cVar.f15270a, cVar.f15271b);
        }
        int p = ((Player) Assertions.m22991a(this.f15263e)).mo25296p();
        return m26333d(p, this.f15262d.m26325a(p));
    }

    /* renamed from: h */
    private AnalyticsListener.C2436a m26331h() {
        return m26338a(this.f15262d.m26320b());
    }

    /* renamed from: i */
    private AnalyticsListener.C2436a m26330i() {
        return m26338a(this.f15262d.m26326a());
    }

    /* renamed from: j */
    private AnalyticsListener.C2436a m26329j() {
        return m26338a(this.f15262d.m26317c());
    }

    /* renamed from: k */
    private AnalyticsListener.C2436a m26328k() {
        return m26338a(this.f15262d.m26315d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$b */
    /* loaded from: classes.dex */
    public static final class C2434b {

        /* renamed from: c */
        private C2435c f15266c;

        /* renamed from: d */
        private C2435c f15267d;

        /* renamed from: f */
        private boolean f15269f;

        /* renamed from: a */
        private final ArrayList<C2435c> f15264a = new ArrayList<>();

        /* renamed from: b */
        private final Timeline.C2441a f15265b = new Timeline.C2441a();

        /* renamed from: e */
        private Timeline f15268e = Timeline.f15312a;

        @Nullable
        /* renamed from: a */
        public C2435c m26326a() {
            if (this.f15264a.isEmpty() || this.f15268e.m26250a() || this.f15269f) {
                return null;
            }
            return this.f15264a.get(0);
        }

        @Nullable
        /* renamed from: b */
        public C2435c m26320b() {
            return this.f15266c;
        }

        @Nullable
        /* renamed from: c */
        public C2435c m26317c() {
            return this.f15267d;
        }

        @Nullable
        /* renamed from: d */
        public C2435c m26315d() {
            if (this.f15264a.isEmpty()) {
                return null;
            }
            ArrayList<C2435c> arrayList = this.f15264a;
            return arrayList.get(arrayList.size() - 1);
        }

        /* renamed from: e */
        public boolean m26314e() {
            return this.f15269f;
        }

        @Nullable
        /* renamed from: a */
        public MediaSource.C2729a m26325a(int i) {
            Timeline acVar = this.f15268e;
            if (acVar == null) {
                return null;
            }
            int c = acVar.mo24141c();
            MediaSource.C2729a aVar = null;
            for (int i2 = 0; i2 < this.f15264a.size(); i2++) {
                C2435c cVar = this.f15264a.get(i2);
                int i3 = cVar.f15271b.f18689a;
                if (i3 < c && this.f15268e.m26249a(i3, this.f15265b).f15315c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = cVar.f15271b;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m26319b(int i) {
            m26311h();
        }

        /* renamed from: a */
        public void m26321a(Timeline acVar) {
            for (int i = 0; i < this.f15264a.size(); i++) {
                ArrayList<C2435c> arrayList = this.f15264a;
                arrayList.set(i, m26322a(arrayList.get(i), acVar));
            }
            C2435c cVar = this.f15267d;
            if (cVar != null) {
                this.f15267d = m26322a(cVar, acVar);
            }
            this.f15268e = acVar;
            m26311h();
        }

        /* renamed from: f */
        public void m26313f() {
            this.f15269f = true;
        }

        /* renamed from: g */
        public void m26312g() {
            this.f15269f = false;
            m26311h();
        }

        /* renamed from: a */
        public void m26324a(int i, MediaSource.C2729a aVar) {
            this.f15264a.add(new C2435c(i, aVar));
            if (this.f15264a.size() == 1 && !this.f15268e.m26250a()) {
                m26311h();
            }
        }

        /* renamed from: b */
        public void m26318b(int i, MediaSource.C2729a aVar) {
            C2435c cVar = new C2435c(i, aVar);
            this.f15264a.remove(cVar);
            if (cVar.equals(this.f15267d)) {
                this.f15267d = this.f15264a.isEmpty() ? null : this.f15264a.get(0);
            }
        }

        /* renamed from: c */
        public void m26316c(int i, MediaSource.C2729a aVar) {
            this.f15267d = new C2435c(i, aVar);
        }

        /* renamed from: h */
        private void m26311h() {
            if (!this.f15264a.isEmpty()) {
                this.f15266c = this.f15264a.get(0);
            }
        }

        /* renamed from: a */
        private C2435c m26322a(C2435c cVar, Timeline acVar) {
            int a;
            return (acVar.m26250a() || this.f15268e.m26250a() || (a = acVar.mo24152a(this.f15268e.mo24154a(cVar.f15271b.f18689a, this.f15265b, true).f15314b)) == -1) ? cVar : new C2435c(acVar.m26249a(a, this.f15265b).f15315c, cVar.f15271b.m24131a(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$c */
    /* loaded from: classes.dex */
    public static final class C2435c {

        /* renamed from: a */
        public final int f15270a;

        /* renamed from: b */
        public final MediaSource.C2729a f15271b;

        public C2435c(int i, MediaSource.C2729a aVar) {
            this.f15270a = i;
            this.f15271b = aVar;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2435c cVar = (C2435c) obj;
            return this.f15270a == cVar.f15270a && this.f15271b.equals(cVar.f15271b);
        }

        public int hashCode() {
            return (this.f15270a * 31) + this.f15271b.hashCode();
        }
    }
}
