package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.p169a.Chunk;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes.dex */
public final class PlayerEmsgHandler implements Handler.Callback {

    /* renamed from: a */
    private static final int f16184a = 1;

    /* renamed from: b */
    private static final int f16185b = 2;

    /* renamed from: c */
    private final Allocator f16186c;

    /* renamed from: d */
    private final AbstractC2323b f16187d;

    /* renamed from: h */
    private DashManifest f16191h;

    /* renamed from: i */
    private boolean f16192i;

    /* renamed from: j */
    private long f16193j;

    /* renamed from: m */
    private boolean f16196m;

    /* renamed from: n */
    private boolean f16197n;

    /* renamed from: g */
    private final TreeMap<Long, Long> f16190g = new TreeMap<>();

    /* renamed from: f */
    private final Handler f16189f = new Handler(this);

    /* renamed from: e */
    private final EventMessageDecoder f16188e = new EventMessageDecoder();

    /* renamed from: k */
    private long f16194k = C2061C.f13111b;

    /* renamed from: l */
    private long f16195l = C2061C.f13111b;

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC2323b {
        /* renamed from: a */
        void mo21863a();

        /* renamed from: a */
        void mo21862a(long j);

        /* renamed from: b */
        void mo21861b();
    }

    public PlayerEmsgHandler(DashManifest bVar, AbstractC2323b bVar2, Allocator bVar3) {
        this.f16191h = bVar;
        this.f16187d = bVar2;
        this.f16186c = bVar3;
    }

    /* renamed from: a */
    public void m21878a(DashManifest bVar) {
        this.f16196m = false;
        this.f16193j = C2061C.f13111b;
        this.f16191h = bVar;
        m21868d();
    }

    /* renamed from: a */
    boolean m21882a(long j) {
        if (!this.f16191h.f15999d) {
            return false;
        }
        boolean z = true;
        if (this.f16196m) {
            return true;
        }
        if (!this.f16192i) {
            Map.Entry<Long, Long> b = m21874b(this.f16191h.f16003h);
            if (b == null || b.getValue().longValue() >= j) {
                z = false;
            } else {
                this.f16193j = b.getKey().longValue();
                m21866e();
            }
        }
        if (z) {
            m21864g();
        }
        return z;
    }

    /* renamed from: a */
    boolean m21879a(Chunk cVar) {
        if (!this.f16191h.f15999d) {
            return false;
        }
        if (this.f16196m) {
            return true;
        }
        long j = this.f16194k;
        if (!(j != C2061C.f13111b && j < cVar.f15772g)) {
            return false;
        }
        m21864g();
        return true;
    }

    /* renamed from: b */
    void m21872b(Chunk cVar) {
        if (this.f16194k != C2061C.f13111b || cVar.f15773h > this.f16194k) {
            this.f16194k = cVar.f15773h;
        }
    }

    /* renamed from: a */
    public static boolean m21876a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: a */
    public C2324c m21883a() {
        return new C2324c(new SampleQueue(this.f16186c));
    }

    /* renamed from: b */
    public void m21875b() {
        this.f16197n = true;
        this.f16189f.removeCallbacksAndMessages(null);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f16197n) {
            return true;
        }
        switch (message.what) {
            case 1:
                m21870c();
                return true;
            case 2:
                C2322a aVar = (C2322a) message.obj;
                m21881a(aVar.f16198a, aVar.f16199b);
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    private void m21881a(long j, long j2) {
        Long l = this.f16190g.get(Long.valueOf(j2));
        if (l == null) {
            this.f16190g.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f16190g.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* renamed from: c */
    private void m21870c() {
        this.f16192i = true;
        m21865f();
    }

    @Nullable
    /* renamed from: b */
    private Map.Entry<Long, Long> m21874b(long j) {
        return this.f16190g.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: d */
    private void m21868d() {
        Iterator<Map.Entry<Long, Long>> it = this.f16190g.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f16191h.f16003h) {
                it.remove();
            }
        }
    }

    /* renamed from: e */
    private void m21866e() {
        this.f16187d.mo21862a(this.f16193j);
    }

    /* renamed from: f */
    private void m21865f() {
        this.f16187d.mo21861b();
    }

    /* renamed from: g */
    private void m21864g() {
        long j = this.f16195l;
        if (j == C2061C.f13111b || j != this.f16194k) {
            this.f16196m = true;
            this.f16195l = this.f16194k;
            this.f16187d.mo21863a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static long m21869c(EventMessage eventMessage) {
        try {
            return C2493ab.m20323g(new String(eventMessage.f15415f));
        } catch (ParserException unused) {
            return C2061C.f13111b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m21867d(EventMessage eventMessage) {
        return eventMessage.f15413d == 0 && eventMessage.f15412c == 0;
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$c */
    /* loaded from: classes.dex */
    public final class C2324c implements TrackOutput {

        /* renamed from: b */
        private final SampleQueue f16201b;

        /* renamed from: c */
        private final FormatHolder f16202c = new FormatHolder();

        /* renamed from: d */
        private final MetadataInputBuffer f16203d = new MetadataInputBuffer();

        C2324c(SampleQueue wVar) {
            this.f16201b = wVar;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21383a(Format format) {
            this.f16201b.mo21383a(format);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo21380a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f16201b.mo21380a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21376a(ParsableByteArray qVar, int i) {
            this.f16201b.mo21376a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21387a(long j, int i, int i2, int i3, TrackOutput.C2185a aVar) {
            this.f16201b.mo21387a(j, i, i2, i3, aVar);
            m21855b();
        }

        /* renamed from: a */
        public boolean m21859a(long j) {
            return PlayerEmsgHandler.this.m21882a(j);
        }

        /* renamed from: a */
        public void m21856a(Chunk cVar) {
            PlayerEmsgHandler.this.m21872b(cVar);
        }

        /* renamed from: b */
        public boolean m21854b(Chunk cVar) {
            return PlayerEmsgHandler.this.m21879a(cVar);
        }

        /* renamed from: a */
        public void m21860a() {
            this.f16201b.m21390a();
        }

        /* renamed from: b */
        private void m21855b() {
            while (this.f16201b.m21367d()) {
                MetadataInputBuffer c = m21853c();
                if (c != null) {
                    long j = c.f13670f;
                    EventMessage eventMessage = (EventMessage) PlayerEmsgHandler.this.f16188e.mo22450a(c).m22541a(0);
                    if (PlayerEmsgHandler.m21876a(eventMessage.f15410a, eventMessage.f15411b)) {
                        m21857a(j, eventMessage);
                    }
                }
            }
            this.f16201b.m21357l();
        }

        @Nullable
        /* renamed from: c */
        private MetadataInputBuffer m21853c() {
            this.f16203d.mo21176a();
            if (this.f16201b.m21379a(this.f16202c, (DecoderInputBuffer) this.f16203d, false, false, 0L) != -4) {
                return null;
            }
            this.f16203d.m23412h();
            return this.f16203d;
        }

        /* renamed from: a */
        private void m21857a(long j, EventMessage eventMessage) {
            long c = PlayerEmsgHandler.m21869c(eventMessage);
            if (c != C2061C.f13111b) {
                if (PlayerEmsgHandler.m21867d(eventMessage)) {
                    m21852d();
                } else {
                    m21858a(j, c);
                }
            }
        }

        /* renamed from: d */
        private void m21852d() {
            PlayerEmsgHandler.this.f16189f.sendMessage(PlayerEmsgHandler.this.f16189f.obtainMessage(1));
        }

        /* renamed from: a */
        private void m21858a(long j, long j2) {
            PlayerEmsgHandler.this.f16189f.sendMessage(PlayerEmsgHandler.this.f16189f.obtainMessage(2, new C2322a(j, j2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$a */
    /* loaded from: classes.dex */
    public static final class C2322a {

        /* renamed from: a */
        public final long f16198a;

        /* renamed from: b */
        public final long f16199b;

        public C2322a(long j, long j2) {
            this.f16198a = j;
            this.f16199b = j2;
        }
    }
}
