package com.google.android.exoplayer2.p160a;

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
import com.google.android.exoplayer2.p160a.AnalyticsListener;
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
public class AnalyticsCollector implements Player.AbstractC2064b, AudioRendererEventListener, DefaultDrmSessionEventListener, MetadataOutput, MediaSourceEventListener, BandwidthMeter.AbstractC2479a, VideoRendererEventListener {

    /* renamed from: b */
    private final Clock f13234b;
    @MonotonicNonNull

    /* renamed from: e */
    private Player f13237e;

    /* renamed from: a */
    private final CopyOnWriteArraySet<AnalyticsListener> f13233a = new CopyOnWriteArraySet<>();

    /* renamed from: d */
    private final C2072b f13236d = new C2072b();

    /* renamed from: c */
    private final Timeline.C2080b f13235c = new Timeline.C2080b();

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$a */
    /* loaded from: classes.dex */
    public static class C2071a {
        /* renamed from: a */
        public AnalyticsCollector m23742a(@Nullable Player player, Clock cVar) {
            return new AnalyticsCollector(player, cVar);
        }
    }

    protected AnalyticsCollector(@Nullable Player player, Clock cVar) {
        this.f13237e = player;
        this.f13234b = (Clock) Assertions.m20406a(cVar);
    }

    /* renamed from: a */
    public void m23752a(AnalyticsListener bVar) {
        this.f13233a.add(bVar);
    }

    /* renamed from: b */
    public void m23750b(AnalyticsListener bVar) {
        this.f13233a.remove(bVar);
    }

    /* renamed from: a */
    public void m23754a(Player player) {
        Assertions.m20400b(this.f13237e == null);
        this.f13237e = (Player) Assertions.m20406a(player);
    }

    /* renamed from: b */
    public final void m23751b() {
        if (!this.f13236d.m23729e()) {
            AnalyticsListener.C2074a i = m23745i();
            this.f13236d.m23728f();
            Iterator<AnalyticsListener> it = this.f13233a.iterator();
            while (it.hasNext()) {
                it.next().mo351a(i);
            }
        }
    }

    /* renamed from: a */
    public final void m23756a(int i, int i2) {
        AnalyticsListener.C2074a i3 = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo349a(i3, i, i2);
        }
    }

    /* renamed from: a */
    public final void m23755a(@Nullable NetworkInfo networkInfo) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo342a(i, networkInfo);
        }
    }

    /* renamed from: c */
    public final void m23749c() {
        for (C2073c cVar : new ArrayList(this.f13236d.f13238a)) {
            mo417b(cVar.f13244a, cVar.f13245b);
        }
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    /* renamed from: a */
    public final void mo424a(Metadata metadata) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo339a(i, metadata);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public final void mo408c(DecoderCounters dVar) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo344a(i, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo437a(int i) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo309d(j, i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public final void mo412b(String str, long j, long j2) {
        AnalyticsListener.C2074a j3 = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo343a(j3, 1, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public final void mo414b(Format format) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo345a(j, 1, format);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo433a(int i, long j, long j2) {
        AnalyticsListener.C2074a j3 = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo319b(j3, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: d */
    public final void mo404d(DecoderCounters dVar) {
        AnalyticsListener.C2074a h = m23746h();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo318b(h, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo425a(DecoderCounters dVar) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo344a(i, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo420a(String str, long j, long j2) {
        AnalyticsListener.C2074a j3 = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo343a(j3, 2, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo426a(Format format) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo345a(j, 2, format);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo434a(int i, long j) {
        AnalyticsListener.C2074a h = m23746h();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo347a(h, i, j);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo435a(int i, int i2, int i3, float f) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo348a(j, i, i2, i3, f);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo427a(Surface surface) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo341a(j, surface);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public final void mo413b(DecoderCounters dVar) {
        AnalyticsListener.C2074a h = m23746h();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo318b(h, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo432a(int i, MediaSource.C2367a aVar) {
        this.f13236d.m23739a(i, aVar);
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo313c(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo417b(int i, MediaSource.C2367a aVar) {
        this.f13236d.m23733b(i, aVar);
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo310d(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo431a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo337a(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo416b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo317b(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public final void mo409c(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo311c(d, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo430a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo336a(d, bVar, cVar, iOException, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public final void mo410c(int i, MediaSource.C2367a aVar) {
        this.f13236d.m23731c(i, aVar);
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo308e(d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo429a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo316b(d, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo415b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
        AnalyticsListener.C2074a d = m23748d(i, aVar);
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo335a(d, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo330a(Timeline acVar, @Nullable Object obj, int i) {
        this.f13236d.m23736a(acVar);
        AnalyticsListener.C2074a i2 = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo350a(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo338a(i, trackGroupArray, gVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo325a(boolean z) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo315b(i, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo324a(boolean z, int i) {
        AnalyticsListener.C2074a i2 = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo331a(i2, z, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a_ */
    public final void mo323a_(int i) {
        AnalyticsListener.C2074a i2 = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo312c(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public final void mo314b(boolean z) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo332a(i, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo352a(ExoPlaybackException exoPlaybackException) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo340a(i, exoPlaybackException);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public final void mo322b(int i) {
        this.f13236d.m23734b(i);
        AnalyticsListener.C2074a i2 = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo320b(i2, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo327a(PlaybackParameters uVar) {
        AnalyticsListener.C2074a i = m23745i();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo334a(i, uVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo354a() {
        if (this.f13236d.m23729e()) {
            this.f13236d.m23727g();
            AnalyticsListener.C2074a i = m23745i();
            Iterator<AnalyticsListener> it = this.f13233a.iterator();
            while (it.hasNext()) {
                it.next().mo321b(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.AbstractC2479a
    /* renamed from: b */
    public final void mo20622b(int i, long j, long j2) {
        AnalyticsListener.C2074a k = m23743k();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo346a(k, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: d */
    public final void mo406d() {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo307f(j);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: a */
    public final void mo421a(Exception exc) {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo333a(j, exc);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: e */
    public final void mo403e() {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo305g(j);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: f */
    public final void mo401f() {
        AnalyticsListener.C2074a j = m23744j();
        Iterator<AnalyticsListener> it = this.f13233a.iterator();
        while (it.hasNext()) {
            it.next().mo303h(j);
        }
    }

    /* renamed from: g */
    protected Set<AnalyticsListener> m23747g() {
        return Collections.unmodifiableSet(this.f13233a);
    }

    /* renamed from: d */
    protected AnalyticsListener.C2074a m23748d(int i, @Nullable MediaSource.C2367a aVar) {
        Assertions.m20406a(this.f13237e);
        long a = this.f13234b.mo20137a();
        Timeline F = this.f13237e.mo22751F();
        long j = 0;
        if (i != this.f13237e.mo22711p()) {
            j = (i >= F.mo21559b() || (aVar != null && aVar.m21547a())) ? 0L : F.m23662a(i, this.f13235c).m23640a();
        } else if (aVar == null || !aVar.m21547a()) {
            j = this.f13237e.mo22755B();
        } else if (this.f13237e.mo22701z() == aVar.f16664b && this.f13237e.mo22756A() == aVar.f16665c) {
            j = this.f13237e.mo22707t();
        }
        return new AnalyticsListener.C2074a(a, F, i, aVar, j, this.f13237e.mo22707t(), this.f13237e.mo22706u() - this.f13237e.mo22755B());
    }

    /* renamed from: a */
    private AnalyticsListener.C2074a m23753a(@Nullable C2073c cVar) {
        if (cVar != null) {
            return m23748d(cVar.f13244a, cVar.f13245b);
        }
        int p = ((Player) Assertions.m20406a(this.f13237e)).mo22711p();
        return m23748d(p, this.f13236d.m23740a(p));
    }

    /* renamed from: h */
    private AnalyticsListener.C2074a m23746h() {
        return m23753a(this.f13236d.m23735b());
    }

    /* renamed from: i */
    private AnalyticsListener.C2074a m23745i() {
        return m23753a(this.f13236d.m23741a());
    }

    /* renamed from: j */
    private AnalyticsListener.C2074a m23744j() {
        return m23753a(this.f13236d.m23732c());
    }

    /* renamed from: k */
    private AnalyticsListener.C2074a m23743k() {
        return m23753a(this.f13236d.m23730d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$b */
    /* loaded from: classes.dex */
    public static final class C2072b {

        /* renamed from: c */
        private C2073c f13240c;

        /* renamed from: d */
        private C2073c f13241d;

        /* renamed from: f */
        private boolean f13243f;

        /* renamed from: a */
        private final ArrayList<C2073c> f13238a = new ArrayList<>();

        /* renamed from: b */
        private final Timeline.C2079a f13239b = new Timeline.C2079a();

        /* renamed from: e */
        private Timeline f13242e = Timeline.f13286a;

        @Nullable
        /* renamed from: a */
        public C2073c m23741a() {
            if (this.f13238a.isEmpty() || this.f13242e.m23665a() || this.f13243f) {
                return null;
            }
            return this.f13238a.get(0);
        }

        @Nullable
        /* renamed from: b */
        public C2073c m23735b() {
            return this.f13240c;
        }

        @Nullable
        /* renamed from: c */
        public C2073c m23732c() {
            return this.f13241d;
        }

        @Nullable
        /* renamed from: d */
        public C2073c m23730d() {
            if (this.f13238a.isEmpty()) {
                return null;
            }
            ArrayList<C2073c> arrayList = this.f13238a;
            return arrayList.get(arrayList.size() - 1);
        }

        /* renamed from: e */
        public boolean m23729e() {
            return this.f13243f;
        }

        @Nullable
        /* renamed from: a */
        public MediaSource.C2367a m23740a(int i) {
            Timeline acVar = this.f13242e;
            if (acVar == null) {
                return null;
            }
            int c = acVar.mo21556c();
            MediaSource.C2367a aVar = null;
            for (int i2 = 0; i2 < this.f13238a.size(); i2++) {
                C2073c cVar = this.f13238a.get(i2);
                int i3 = cVar.f13245b.f16663a;
                if (i3 < c && this.f13242e.m23664a(i3, this.f13239b).f13289c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = cVar.f13245b;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m23734b(int i) {
            m23726h();
        }

        /* renamed from: a */
        public void m23736a(Timeline acVar) {
            for (int i = 0; i < this.f13238a.size(); i++) {
                ArrayList<C2073c> arrayList = this.f13238a;
                arrayList.set(i, m23737a(arrayList.get(i), acVar));
            }
            C2073c cVar = this.f13241d;
            if (cVar != null) {
                this.f13241d = m23737a(cVar, acVar);
            }
            this.f13242e = acVar;
            m23726h();
        }

        /* renamed from: f */
        public void m23728f() {
            this.f13243f = true;
        }

        /* renamed from: g */
        public void m23727g() {
            this.f13243f = false;
            m23726h();
        }

        /* renamed from: a */
        public void m23739a(int i, MediaSource.C2367a aVar) {
            this.f13238a.add(new C2073c(i, aVar));
            if (this.f13238a.size() == 1 && !this.f13242e.m23665a()) {
                m23726h();
            }
        }

        /* renamed from: b */
        public void m23733b(int i, MediaSource.C2367a aVar) {
            C2073c cVar = new C2073c(i, aVar);
            this.f13238a.remove(cVar);
            if (cVar.equals(this.f13241d)) {
                this.f13241d = this.f13238a.isEmpty() ? null : this.f13238a.get(0);
            }
        }

        /* renamed from: c */
        public void m23731c(int i, MediaSource.C2367a aVar) {
            this.f13241d = new C2073c(i, aVar);
        }

        /* renamed from: h */
        private void m23726h() {
            if (!this.f13238a.isEmpty()) {
                this.f13240c = this.f13238a.get(0);
            }
        }

        /* renamed from: a */
        private C2073c m23737a(C2073c cVar, Timeline acVar) {
            int a;
            return (acVar.m23665a() || this.f13242e.m23665a() || (a = acVar.mo21567a(this.f13242e.mo21569a(cVar.f13245b.f16663a, this.f13239b, true).f13288b)) == -1) ? cVar : new C2073c(acVar.m23664a(a, this.f13239b).f13289c, cVar.f13245b.m21546a(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.a.a$c */
    /* loaded from: classes.dex */
    public static final class C2073c {

        /* renamed from: a */
        public final int f13244a;

        /* renamed from: b */
        public final MediaSource.C2367a f13245b;

        public C2073c(int i, MediaSource.C2367a aVar) {
            this.f13244a = i;
            this.f13245b = aVar;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2073c cVar = (C2073c) obj;
            return this.f13244a == cVar.f13244a && this.f13245b.equals(cVar.f13245b);
        }

        public int hashCode() {
            return (this.f13244a * 31) + this.f13245b.hashCode();
        }
    }
}
