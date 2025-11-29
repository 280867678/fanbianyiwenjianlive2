package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class PlayerEmsgHandler implements Handler.Callback {

    /* renamed from: a */
    public final Allocator f17131a;

    /* renamed from: b */
    public final PlayerEmsgCallback f17132b;

    /* renamed from: f */
    public DashManifest f17136f;

    /* renamed from: g */
    public long f17137g;

    /* renamed from: h */
    public boolean f17138h;

    /* renamed from: i */
    public boolean f17139i;

    /* renamed from: j */
    public boolean f17140j;

    /* renamed from: e */
    public final TreeMap<Long, Long> f17135e = new TreeMap<>();

    /* renamed from: d */
    public final Handler f17134d = Util.m25348a((Handler.Callback) this);

    /* renamed from: c */
    public final EventMessageDecoder f17133c = new EventMessageDecoder();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ManifestExpiryEventInfo {

        /* renamed from: a */
        public final long f17141a;

        /* renamed from: b */
        public final long f17142b;

        public ManifestExpiryEventInfo(long j, long j2) {
            this.f17141a = j;
            this.f17142b = j2;
        }
    }

    /* loaded from: classes.dex */
    public interface PlayerEmsgCallback {
        /* renamed from: a */
        void mo27739a();

        /* renamed from: a */
        void mo27738a(long j);
    }

    /* loaded from: classes.dex */
    public final class PlayerTrackEmsgHandler implements TrackOutput {

        /* renamed from: a */
        public final SampleQueue f17143a;

        /* renamed from: b */
        public final FormatHolder f17144b = new FormatHolder();

        /* renamed from: c */
        public final MetadataInputBuffer f17145c = new MetadataInputBuffer();

        /* renamed from: d */
        public long f17146d = -9223372036854775807L;

        public PlayerTrackEmsgHandler(Allocator allocator) {
            this.f17143a = SampleQueue.m28041a(allocator);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ int mo27490a(DataReader dataReader, int i, boolean z) throws IOException {
            return p013c.p017b.p018a.p019a.p024e.TrackOutput.m35958a(this, dataReader, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27492a(Format format) {
            this.f17143a.mo27492a(format);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ void mo27488a(ParsableByteArray parsableByteArray, int i) {
            p013c.p017b.p018a.p019a.p024e.TrackOutput.m35957a(this, parsableByteArray, i);
        }

        /* renamed from: b */
        public boolean m27731b(Chunk chunk) {
            long j = this.f17146d;
            return PlayerEmsgHandler.this.m27748a(j != -9223372036854775807L && j < chunk.f16954g);
        }

        /* renamed from: c */
        public void m27730c() {
            this.f17143a.m28007r();
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            return this.f17143a.mo27490a(dataReader, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27487a(ParsableByteArray parsableByteArray, int i, int i2) {
            this.f17143a.mo27488a(parsableByteArray, i);
        }

        /* renamed from: b */
        public final void m27732b() {
            while (this.f17143a.m28039a(false)) {
                MetadataInputBuffer a = m27737a();
                if (a != null) {
                    long j = a.f14853e;
                    Metadata a2 = PlayerEmsgHandler.this.f17133c.mo28493a(a);
                    if (a2 != null) {
                        EventMessage eventMessage = (EventMessage) a2.m28503a(0);
                        if (PlayerEmsgHandler.m27743b(eventMessage.f16214c, eventMessage.f16215d)) {
                            m27734a(j, eventMessage);
                        }
                    }
                }
            }
            this.f17143a.m28028d();
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27486a(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
            this.f17143a.mo27486a(j, i, i2, i3, cryptoData);
            m27732b();
        }

        /* renamed from: a */
        public boolean m27736a(long j) {
            return PlayerEmsgHandler.this.m27746b(j);
        }

        /* renamed from: a */
        public void m27733a(Chunk chunk) {
            long j = this.f17146d;
            if (j == -9223372036854775807L || chunk.f16955h > j) {
                this.f17146d = chunk.f16955h;
            }
            PlayerEmsgHandler.this.m27752a(chunk);
        }

        @Nullable
        /* renamed from: a */
        public final MetadataInputBuffer m27737a() {
            this.f17145c.mo26949c();
            if (this.f17143a.m28045a(this.f17144b, (DecoderInputBuffer) this.f17145c, 0, false) != -4) {
                return null;
            }
            this.f17145c.m29581h();
            return this.f17145c;
        }

        /* renamed from: a */
        public final void m27734a(long j, EventMessage eventMessage) {
            long b = PlayerEmsgHandler.m27745b(eventMessage);
            if (b != -9223372036854775807L) {
                m27735a(j, b);
            }
        }

        /* renamed from: a */
        public final void m27735a(long j, long j2) {
            PlayerEmsgHandler.this.f17134d.sendMessage(PlayerEmsgHandler.this.f17134d.obtainMessage(1, new ManifestExpiryEventInfo(j, j2)));
        }
    }

    public PlayerEmsgHandler(DashManifest dashManifest, PlayerEmsgCallback playerEmsgCallback, Allocator allocator) {
        this.f17136f = dashManifest;
        this.f17132b = playerEmsgCallback;
        this.f17131a = allocator;
    }

    /* renamed from: c */
    public final void m27742c() {
        this.f17132b.mo27738a(this.f17137g);
    }

    /* renamed from: d */
    public void m27741d() {
        this.f17140j = true;
        this.f17134d.removeCallbacksAndMessages(null);
    }

    /* renamed from: e */
    public final void m27740e() {
        Iterator<Map.Entry<Long, Long>> it = this.f17135e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f17136f.f17160h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f17140j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        ManifestExpiryEventInfo manifestExpiryEventInfo = (ManifestExpiryEventInfo) message.obj;
        m27754a(manifestExpiryEventInfo.f17141a, manifestExpiryEventInfo.f17142b);
        return true;
    }

    /* renamed from: b */
    public PlayerTrackEmsgHandler m27747b() {
        return new PlayerTrackEmsgHandler(this.f17131a);
    }

    /* renamed from: b */
    public boolean m27746b(long j) {
        DashManifest dashManifest = this.f17136f;
        boolean z = false;
        if (!dashManifest.f17156d) {
            return false;
        }
        if (this.f17139i) {
            return true;
        }
        Map.Entry<Long, Long> a = m27755a(dashManifest.f17160h);
        if (a != null && a.getValue().longValue() < j) {
            this.f17137g = a.getKey().longValue();
            m27742c();
            z = true;
        }
        if (z) {
            m27756a();
        }
        return z;
    }

    /* renamed from: a */
    public void m27750a(DashManifest dashManifest) {
        this.f17139i = false;
        this.f17137g = -9223372036854775807L;
        this.f17136f = dashManifest;
        m27740e();
    }

    /* renamed from: a */
    public void m27752a(Chunk chunk) {
        this.f17138h = true;
    }

    /* renamed from: a */
    public boolean m27748a(boolean z) {
        if (!this.f17136f.f17156d) {
            return false;
        }
        if (this.f17139i) {
            return true;
        }
        if (!z) {
            return false;
        }
        m27756a();
        return true;
    }

    /* renamed from: b */
    public static long m27745b(EventMessage eventMessage) {
        try {
            return Util.m25265h(Util.m25320a(eventMessage.f16218g));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: b */
    public static boolean m27743b(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: a */
    public final void m27754a(long j, long j2) {
        Long l = this.f17135e.get(Long.valueOf(j2));
        if (l == null) {
            this.f17135e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f17135e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    @Nullable
    /* renamed from: a */
    public final Map.Entry<Long, Long> m27755a(long j) {
        return this.f17135e.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: a */
    public final void m27756a() {
        if (this.f17138h) {
            this.f17139i = true;
            this.f17138h = false;
            this.f17132b.mo27739a();
        }
    }
}
