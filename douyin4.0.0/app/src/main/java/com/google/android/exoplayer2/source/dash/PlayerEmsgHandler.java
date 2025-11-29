package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.p189a.Chunk;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes.dex */
public final class PlayerEmsgHandler implements Handler.Callback {

    /* renamed from: a */
    private static final int f18210a = 1;

    /* renamed from: b */
    private static final int f18211b = 2;

    /* renamed from: c */
    private final Allocator f18212c;

    /* renamed from: d */
    private final AbstractC2685b f18213d;

    /* renamed from: h */
    private DashManifest f18217h;

    /* renamed from: i */
    private boolean f18218i;

    /* renamed from: j */
    private long f18219j;

    /* renamed from: m */
    private boolean f18222m;

    /* renamed from: n */
    private boolean f18223n;

    /* renamed from: g */
    private final TreeMap<Long, Long> f18216g = new TreeMap<>();

    /* renamed from: f */
    private final Handler f18215f = new Handler(this);

    /* renamed from: e */
    private final EventMessageDecoder f18214e = new EventMessageDecoder();

    /* renamed from: k */
    private long f18220k = C2423C.f15137b;

    /* renamed from: l */
    private long f18221l = C2423C.f15137b;

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC2685b {
        /* renamed from: a */
        void mo24448a();

        /* renamed from: a */
        void mo24447a(long j);

        /* renamed from: b */
        void mo24446b();
    }

    public PlayerEmsgHandler(DashManifest bVar, AbstractC2685b bVar2, Allocator bVar3) {
        this.f18217h = bVar;
        this.f18213d = bVar2;
        this.f18212c = bVar3;
    }

    /* renamed from: a */
    public void m24463a(DashManifest bVar) {
        this.f18222m = false;
        this.f18219j = C2423C.f15137b;
        this.f18217h = bVar;
        m24453d();
    }

    /* renamed from: a */
    boolean m24467a(long j) {
        if (!this.f18217h.f18025d) {
            return false;
        }
        boolean z = true;
        if (this.f18222m) {
            return true;
        }
        if (!this.f18218i) {
            Map.Entry<Long, Long> b = m24459b(this.f18217h.f18029h);
            if (b == null || b.getValue().longValue() >= j) {
                z = false;
            } else {
                this.f18219j = b.getKey().longValue();
                m24451e();
            }
        }
        if (z) {
            m24449g();
        }
        return z;
    }

    /* renamed from: a */
    boolean m24464a(Chunk cVar) {
        if (!this.f18217h.f18025d) {
            return false;
        }
        if (this.f18222m) {
            return true;
        }
        long j = this.f18220k;
        if (!(j != C2423C.f15137b && j < cVar.f17798g)) {
            return false;
        }
        m24449g();
        return true;
    }

    /* renamed from: b */
    void m24457b(Chunk cVar) {
        if (this.f18220k != C2423C.f15137b || cVar.f17799h > this.f18220k) {
            this.f18220k = cVar.f17799h;
        }
    }

    /* renamed from: a */
    public static boolean m24461a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: a */
    public C2686c m24468a() {
        return new C2686c(new SampleQueue(this.f18212c));
    }

    /* renamed from: b */
    public void m24460b() {
        this.f18223n = true;
        this.f18215f.removeCallbacksAndMessages(null);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f18223n) {
            return true;
        }
        switch (message.what) {
            case 1:
                m24455c();
                return true;
            case 2:
                C2684a aVar = (C2684a) message.obj;
                m24466a(aVar.f18224a, aVar.f18225b);
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    private void m24466a(long j, long j2) {
        Long l = this.f18216g.get(Long.valueOf(j2));
        if (l == null) {
            this.f18216g.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f18216g.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* renamed from: c */
    private void m24455c() {
        this.f18218i = true;
        m24450f();
    }

    @Nullable
    /* renamed from: b */
    private Map.Entry<Long, Long> m24459b(long j) {
        return this.f18216g.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: d */
    private void m24453d() {
        Iterator<Map.Entry<Long, Long>> it = this.f18216g.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f18217h.f18029h) {
                it.remove();
            }
        }
    }

    /* renamed from: e */
    private void m24451e() {
        this.f18213d.mo24447a(this.f18219j);
    }

    /* renamed from: f */
    private void m24450f() {
        this.f18213d.mo24446b();
    }

    /* renamed from: g */
    private void m24449g() {
        long j = this.f18221l;
        if (j == C2423C.f15137b || j != this.f18220k) {
            this.f18222m = true;
            this.f18221l = this.f18220k;
            this.f18213d.mo24448a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static long m24454c(EventMessage eventMessage) {
        try {
            return C2855ab.m22908g(new String(eventMessage.f17441f));
        } catch (ParserException unused) {
            return C2423C.f15137b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m24452d(EventMessage eventMessage) {
        return eventMessage.f17439d == 0 && eventMessage.f17438c == 0;
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$c */
    /* loaded from: classes.dex */
    public final class C2686c implements TrackOutput {

        /* renamed from: b */
        private final SampleQueue f18227b;

        /* renamed from: c */
        private final FormatHolder f18228c = new FormatHolder();

        /* renamed from: d */
        private final MetadataInputBuffer f18229d = new MetadataInputBuffer();

        C2686c(SampleQueue wVar) {
            this.f18227b = wVar;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23968a(Format format) {
            this.f18227b.mo23968a(format);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo23965a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f18227b.mo23965a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23961a(ParsableByteArray qVar, int i) {
            this.f18227b.mo23961a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23972a(long j, int i, int i2, int i3, TrackOutput.C2547a aVar) {
            this.f18227b.mo23972a(j, i, i2, i3, aVar);
            m24440b();
        }

        /* renamed from: a */
        public boolean m24444a(long j) {
            return PlayerEmsgHandler.this.m24467a(j);
        }

        /* renamed from: a */
        public void m24441a(Chunk cVar) {
            PlayerEmsgHandler.this.m24457b(cVar);
        }

        /* renamed from: b */
        public boolean m24439b(Chunk cVar) {
            return PlayerEmsgHandler.this.m24464a(cVar);
        }

        /* renamed from: a */
        public void m24445a() {
            this.f18227b.m23975a();
        }

        /* renamed from: b */
        private void m24440b() {
            while (this.f18227b.m23952d()) {
                MetadataInputBuffer c = m24438c();
                if (c != null) {
                    long j = c.f15696f;
                    EventMessage eventMessage = (EventMessage) PlayerEmsgHandler.this.f18214e.mo25035a(c).m25126a(0);
                    if (PlayerEmsgHandler.m24461a(eventMessage.f17436a, eventMessage.f17437b)) {
                        m24442a(j, eventMessage);
                    }
                }
            }
            this.f18227b.m23942l();
        }

        @Nullable
        /* renamed from: c */
        private MetadataInputBuffer m24438c() {
            this.f18229d.mo23761a();
            if (this.f18227b.m23964a(this.f18228c, (DecoderInputBuffer) this.f18229d, false, false, 0L) != -4) {
                return null;
            }
            this.f18229d.m25997h();
            return this.f18229d;
        }

        /* renamed from: a */
        private void m24442a(long j, EventMessage eventMessage) {
            long c = PlayerEmsgHandler.m24454c(eventMessage);
            if (c != C2423C.f15137b) {
                if (PlayerEmsgHandler.m24452d(eventMessage)) {
                    m24437d();
                } else {
                    m24443a(j, c);
                }
            }
        }

        /* renamed from: d */
        private void m24437d() {
            PlayerEmsgHandler.this.f18215f.sendMessage(PlayerEmsgHandler.this.f18215f.obtainMessage(1));
        }

        /* renamed from: a */
        private void m24443a(long j, long j2) {
            PlayerEmsgHandler.this.f18215f.sendMessage(PlayerEmsgHandler.this.f18215f.obtainMessage(2, new C2684a(j, j2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$a */
    /* loaded from: classes.dex */
    public static final class C2684a {

        /* renamed from: a */
        public final long f18224a;

        /* renamed from: b */
        public final long f18225b;

        public C2684a(long j, long j2) {
            this.f18224a = j;
            this.f18225b = j2;
        }
    }
}
