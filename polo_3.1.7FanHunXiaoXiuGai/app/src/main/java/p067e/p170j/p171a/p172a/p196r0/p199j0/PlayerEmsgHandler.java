package p067e.p170j.p171a.p172a.p196r0.p199j0;

import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p190o0.MetadataInputBuffer;
import p067e.p170j.p171a.p172a.p190o0.p191f.EventMessageDecoder;
import p067e.p170j.p171a.p172a.p196r0.SampleQueue;
import p067e.p170j.p171a.p172a.p196r0.p198i0.Chunk;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifest;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.r0.j0.j */
/* loaded from: classes.dex */
public final class PlayerEmsgHandler implements Handler.Callback {

    /* renamed from: b */
    public final Allocator f15173b;

    /* renamed from: c */
    public final AbstractC4525b f15174c;

    /* renamed from: g */
    public DashManifest f15178g;

    /* renamed from: h */
    public long f15179h;

    /* renamed from: k */
    public boolean f15182k;

    /* renamed from: l */
    public boolean f15183l;

    /* renamed from: f */
    public final TreeMap<Long, Long> f15177f = new TreeMap<>();

    /* renamed from: e */
    public final Handler f15176e = C4643i0.m6272a((Handler.Callback) this);

    /* renamed from: d */
    public final EventMessageDecoder f15175d = new EventMessageDecoder();

    /* renamed from: i */
    public long f15180i = -9223372036854775807L;

    /* renamed from: j */
    public long f15181j = -9223372036854775807L;

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: e.j.a.a.r0.j0.j$a */
    /* loaded from: classes.dex */
    public static final class C4524a {

        /* renamed from: a */
        public final long f15184a;

        /* renamed from: b */
        public final long f15185b;

        public C4524a(long j, long j2) {
            this.f15184a = j;
            this.f15185b = j2;
        }
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: e.j.a.a.r0.j0.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC4525b {
        /* renamed from: a */
        void mo7430a();

        /* renamed from: a */
        void mo7429a(long j);
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: e.j.a.a.r0.j0.j$c */
    /* loaded from: classes.dex */
    public final class C4526c implements TrackOutput {

        /* renamed from: a */
        public final SampleQueue f15186a;

        /* renamed from: b */
        public final FormatHolder f15187b = new FormatHolder();

        /* renamed from: c */
        public final MetadataInputBuffer f15188c = new MetadataInputBuffer();

        public C4526c(SampleQueue c0Var) {
            this.f15186a = c0Var;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7242a(Format format) {
            this.f15186a.mo7242a(format);
        }

        /* renamed from: b */
        public void m7419b(Chunk dVar) {
            PlayerEmsgHandler.this.m7435b(dVar);
        }

        /* renamed from: c */
        public void m7418c() {
            this.f15186a.m7587l();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public int mo7423a(ExtractorInput hVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f15186a.mo7423a(hVar, i, z);
        }

        /* renamed from: b */
        public final void m7420b() {
            while (this.f15186a.m7589j()) {
                MetadataInputBuffer a = m7428a();
                if (a != null) {
                    long j = a.f13669e;
                    EventMessage eventMessage = (EventMessage) PlayerEmsgHandler.this.f15175d.mo7722a(a).m19122a(0);
                    if (PlayerEmsgHandler.m7439a(eventMessage.f3422b, eventMessage.f3423c)) {
                        m7424a(j, eventMessage);
                    }
                }
            }
            this.f15186a.m7600c();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7421a(ParsableByteArray vVar, int i) {
            this.f15186a.mo7421a(vVar, i);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7426a(long j, int i, int i2, int i3, @Nullable TrackOutput.C4411a aVar) {
            this.f15186a.mo7426a(j, i, i2, i3, aVar);
            m7420b();
        }

        /* renamed from: a */
        public boolean m7427a(long j) {
            return PlayerEmsgHandler.this.m7437b(j);
        }

        /* renamed from: a */
        public boolean m7422a(Chunk dVar) {
            return PlayerEmsgHandler.this.m7442a(dVar);
        }

        @Nullable
        /* renamed from: a */
        public final MetadataInputBuffer m7428a() {
            this.f15188c.mo6962b();
            if (this.f15186a.m7608a(this.f15187b, (DecoderInputBuffer) this.f15188c, false, false, 0L) != -4) {
                return null;
            }
            this.f15188c.m8510f();
            return this.f15188c;
        }

        /* renamed from: a */
        public final void m7424a(long j, EventMessage eventMessage) {
            long b = PlayerEmsgHandler.m7436b(eventMessage);
            if (b != -9223372036854775807L) {
                m7425a(j, b);
            }
        }

        /* renamed from: a */
        public final void m7425a(long j, long j2) {
            PlayerEmsgHandler.this.f15176e.sendMessage(PlayerEmsgHandler.this.f15176e.obtainMessage(1, new C4524a(j, j2)));
        }
    }

    public PlayerEmsgHandler(DashManifest bVar, AbstractC4525b bVar2, Allocator dVar) {
        this.f15178g = bVar;
        this.f15174c = bVar2;
        this.f15173b = dVar;
    }

    /* renamed from: c */
    public final void m7433c() {
        this.f15174c.mo7429a(this.f15179h);
    }

    /* renamed from: d */
    public void m7432d() {
        this.f15183l = true;
        this.f15176e.removeCallbacksAndMessages(null);
    }

    /* renamed from: e */
    public final void m7431e() {
        Iterator<Map.Entry<Long, Long>> it = this.f15177f.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f15178g.f15202h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f15183l) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        C4524a aVar = (C4524a) message.obj;
        m7444a(aVar.f15184a, aVar.f15185b);
        return true;
    }

    /* renamed from: b */
    public boolean m7437b(long j) {
        DashManifest bVar = this.f15178g;
        boolean z = false;
        if (!bVar.f15198d) {
            return false;
        }
        if (this.f15182k) {
            return true;
        }
        Map.Entry<Long, Long> a = m7445a(bVar.f15202h);
        if (a != null && a.getValue().longValue() < j) {
            this.f15179h = a.getKey().longValue();
            m7433c();
            z = true;
        }
        if (z) {
            m7446a();
        }
        return z;
    }

    /* renamed from: a */
    public void m7440a(DashManifest bVar) {
        this.f15182k = false;
        this.f15179h = -9223372036854775807L;
        this.f15178g = bVar;
        m7431e();
    }

    /* renamed from: a */
    public boolean m7442a(Chunk dVar) {
        if (!this.f15178g.f15198d) {
            return false;
        }
        if (this.f15182k) {
            return true;
        }
        long j = this.f15180i;
        if (!(j != -9223372036854775807L && j < dVar.f14985f)) {
            return false;
        }
        m7446a();
        return true;
    }

    /* renamed from: b */
    public void m7435b(Chunk dVar) {
        long j = this.f15180i;
        if (j != -9223372036854775807L || dVar.f14986g > j) {
            this.f15180i = dVar.f14986g;
        }
    }

    /* renamed from: a */
    public static boolean m7439a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: b */
    public C4526c m7438b() {
        return new C4526c(new SampleQueue(this.f15173b));
    }

    /* renamed from: b */
    public static long m7436b(EventMessage eventMessage) {
        try {
            return C4643i0.m6222g(C4643i0.m6252a(eventMessage.f3427g));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: a */
    public final void m7444a(long j, long j2) {
        Long l = this.f15177f.get(Long.valueOf(j2));
        if (l == null) {
            this.f15177f.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f15177f.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    @Nullable
    /* renamed from: a */
    public final Map.Entry<Long, Long> m7445a(long j) {
        return this.f15177f.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: a */
    public final void m7446a() {
        long j = this.f15181j;
        if (j == -9223372036854775807L || j != this.f15180i) {
            this.f15182k = true;
            this.f15181j = this.f15180i;
            this.f15174c.mo7430a();
        }
    }
}
