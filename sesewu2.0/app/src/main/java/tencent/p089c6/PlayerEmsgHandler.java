package tencent.p089c6;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import java.util.TreeMap;
import tencent.p120d5.TrackOutput;
import tencent.p121d6.DashManifest;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p587s5.EventMessage;
import tencent.p587s5.EventMessageDecoder;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.ParserException;
import tencent.p712w6.DataReader;
import tencent.p712w6.DefaultAllocator;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p804z5.SampleDataQueue;
import tencent.p804z5.SampleQueue;

/* renamed from: tencent.c6.j */
/* loaded from: classes.dex */
public final class PlayerEmsgHandler implements Handler.Callback {

    /* renamed from: a */
    public final DefaultAllocator f6572a;

    /* renamed from: b */
    public final AbstractC1251b f6573b;

    /* renamed from: f */
    public DashManifest f6577f;

    /* renamed from: g */
    public long f6578g;

    /* renamed from: h */
    public boolean f6579h;

    /* renamed from: i */
    public boolean f6580i;

    /* renamed from: j */
    public boolean f6581j;

    /* renamed from: e */
    public final TreeMap<Long, Long> f6576e = new TreeMap<>();

    /* renamed from: d */
    public final Handler f6575d = C6958m0.m616m(this);

    /* renamed from: c */
    public final EventMessageDecoder f6574c = new EventMessageDecoder();

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: tencent.c6.j$a */
    /* loaded from: classes.dex */
    public static final class C1250a {

        /* renamed from: a */
        public final long f6582a;

        /* renamed from: b */
        public final long f6583b;

        public C1250a(long j, long j2) {
            this.f6582a = j;
            this.f6583b = j2;
        }
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: tencent.c6.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC1251b {
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* renamed from: tencent.c6.j$c */
    /* loaded from: classes.dex */
    public final class C1252c implements TrackOutput {

        /* renamed from: a */
        public final SampleQueue f6584a;

        /* renamed from: b */
        public final FormatHolder f6585b = new FormatHolder();

        /* renamed from: c */
        public final MetadataInputBuffer f6586c = new MetadataInputBuffer();

        /* renamed from: d */
        public long f6587d = -9223372036854775807L;

        public C1252c(DefaultAllocator nVar) {
            this.f6584a = SampleQueue.m295g(nVar);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: b */
        public int mo299b(DataReader hVar, int i, boolean z, int i2) {
            return this.f6584a.m9211f(hVar, i, z);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: c */
        public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
            long h;
            MetadataInputBuffer dVar;
            long j2;
            this.f6584a.mo298c(j, i, i2, i3, aVar);
            while (true) {
                boolean z = false;
                if (!this.f6584a.m279w(false)) {
                    break;
                }
                this.f6586c.mo375n();
                if (this.f6584a.m306C(this.f6585b, this.f6586c, 0, false) == -4) {
                    this.f6586c.m372q();
                    dVar = this.f6586c;
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    long j3 = dVar.f26957e;
                    Metadata a = PlayerEmsgHandler.this.f6574c.mo4715a(dVar);
                    if (a != null) {
                        EventMessage aVar2 = (EventMessage) a.f17734a[0];
                        String str = aVar2.f20113a;
                        String str2 = aVar2.f20114b;
                        if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                            z = true;
                        }
                        if (z) {
                            try {
                                j2 = C6958m0.m640M(C6958m0.m614o(aVar2.f20117e));
                            } catch (ParserException unused) {
                                j2 = -9223372036854775807L;
                            }
                            if (j2 != -9223372036854775807L) {
                                C1250a aVar3 = new C1250a(j3, j2);
                                Handler handler = PlayerEmsgHandler.this.f6575d;
                                handler.sendMessage(handler.obtainMessage(1, aVar3));
                            }
                        }
                    }
                }
            }
            SampleQueue k0Var = this.f6584a;
            SampleDataQueue j0Var = k0Var.f27128a;
            synchronized (k0Var) {
                int i4 = k0Var.f27147t;
                h = i4 == 0 ? -1L : k0Var.m294h(i4);
            }
            j0Var.m315b(h);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: d */
        public void mo297d(Format y0Var) {
            this.f6584a.mo297d(y0Var);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: e */
        public void mo296e(ParsableByteArray b0Var, int i, int i2) {
            this.f6584a.m9212a(b0Var, i);
        }
    }

    public PlayerEmsgHandler(DashManifest bVar, AbstractC1251b bVar2, DefaultAllocator nVar) {
        this.f6577f = bVar;
        this.f6573b = bVar2;
        this.f6572a = nVar;
    }

    /* renamed from: a */
    public final void m9504a() {
        if (this.f6579h) {
            this.f6580i = true;
            this.f6579h = false;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.f1464B.removeCallbacks(dashMediaSource.f1490u);
            dashMediaSource.m12018H();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f6581j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        C1250a aVar = (C1250a) message.obj;
        long j = aVar.f6582a;
        long j2 = aVar.f6583b;
        Long l = this.f6576e.get(Long.valueOf(j2));
        if (l == null) {
            this.f6576e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f6576e.put(Long.valueOf(j2), Long.valueOf(j));
        }
        return true;
    }
}
