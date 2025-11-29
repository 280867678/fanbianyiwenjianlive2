package tencent.p371l6;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.PriorityQueue;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleDecoder;
import tencent.p340k6.SubtitleInputBuffer;
import tencent.p340k6.SubtitleOutputBuffer;
import tencent.p371l6.CeaDecoder;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p803z4.OutputBuffer;

/* renamed from: tencent.l6.e */
/* loaded from: classes.dex */
public abstract class CeaDecoder implements SubtitleDecoder {

    /* renamed from: a */
    public final ArrayDeque<C3049b> f13225a = new ArrayDeque<>();

    /* renamed from: b */
    public final ArrayDeque<SubtitleOutputBuffer> f13226b;

    /* renamed from: c */
    public final PriorityQueue<C3049b> f13227c;

    /* renamed from: d */
    public C3049b f13228d;

    /* renamed from: e */
    public long f13229e;

    /* renamed from: f */
    public long f13230f;

    /* compiled from: CeaDecoder.java */
    /* renamed from: tencent.l6.e$b */
    /* loaded from: classes.dex */
    public static final class C3049b extends SubtitleInputBuffer implements Comparable<C3049b> {

        /* renamed from: j */
        public long f13231j;

        public C3049b() {
        }

        @Override // java.lang.Comparable
        public int compareTo(C3049b bVar) {
            C3049b bVar2 = bVar;
            if (m377l() == bVar2.m377l()) {
                long j = this.f26957e - bVar2.f26957e;
                if (j == 0) {
                    j = this.f13231j - bVar2.f13231j;
                    if (j == 0) {
                        return 0;
                    }
                }
                if (j > 0) {
                    return 1;
                }
            } else if (m377l()) {
                return 1;
            }
            return -1;
        }

        public C3049b(C3048a aVar) {
        }
    }

    /* compiled from: CeaDecoder.java */
    /* renamed from: tencent.l6.e$c */
    /* loaded from: classes.dex */
    public static final class C3050c extends SubtitleOutputBuffer {

        /* renamed from: e */
        public OutputBuffer.AbstractC7127a<C3050c> f13232e;

        public C3050c(OutputBuffer.AbstractC7127a<C3050c> aVar) {
            this.f13232e = aVar;
        }

        @Override // tencent.p803z4.OutputBuffer
        /* renamed from: n */
        public final void mo127n() {
            this.f13232e.mo370a(this);
        }
    }

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f13225a.add(new C3049b(null));
        }
        this.f13226b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f13226b.add(new C3050c(new OutputBuffer.AbstractC7127a() { // from class: tencent.l6.b
                @Override // tencent.p803z4.OutputBuffer.AbstractC7127a
                /* renamed from: a */
                public final void mo370a(OutputBuffer hVar) {
                    CeaDecoder eVar = CeaDecoder.this;
                    CeaDecoder.C3050c cVar = (CeaDecoder.C3050c) hVar;
                    Objects.requireNonNull(eVar);
                    cVar.f26930a = 0;
                    cVar.f12601c = null;
                    eVar.f13226b.add(cVar);
                }
            }));
        }
        this.f13227c = new PriorityQueue<>();
    }

    @Override // tencent.p340k6.SubtitleDecoder
    /* renamed from: a */
    public void mo7212a(long j) {
        this.f13229e = j;
    }

    @Override // tencent.p803z4.Decoder
    /* renamed from: b */
    public void mo369b(SubtitleInputBuffer iVar) {
        SubtitleInputBuffer iVar2 = iVar;
        C5817h0.m2460f(iVar2 == this.f13228d);
        C3049b bVar = (C3049b) iVar2;
        if (bVar.m378k()) {
            m7207i(bVar);
        } else {
            long j = this.f13230f;
            this.f13230f = 1 + j;
            bVar.f13231j = j;
            this.f13227c.add(bVar);
        }
        this.f13228d = null;
    }

    @Override // tencent.p803z4.Decoder
    /* renamed from: d */
    public SubtitleInputBuffer mo367d() {
        C5817h0.m2426r(this.f13228d == null);
        if (this.f13225a.isEmpty()) {
            return null;
        }
        C3049b pollFirst = this.f13225a.pollFirst();
        this.f13228d = pollFirst;
        return pollFirst;
    }

    /* renamed from: e */
    public abstract Subtitle mo7211e();

    /* renamed from: f */
    public abstract void mo7210f(SubtitleInputBuffer iVar);

    @Override // tencent.p803z4.Decoder
    public void flush() {
        this.f13230f = 0L;
        this.f13229e = 0L;
        while (!this.f13227c.isEmpty()) {
            int i = C6958m0.f26345a;
            m7207i(this.f13227c.poll());
        }
        C3049b bVar = this.f13228d;
        if (bVar != null) {
            m7207i(bVar);
            this.f13228d = null;
        }
    }

    /* renamed from: g */
    public SubtitleOutputBuffer mo368c() {
        if (this.f13226b.isEmpty()) {
            return null;
        }
        while (!this.f13227c.isEmpty()) {
            int i = C6958m0.f26345a;
            if (this.f13227c.peek().f26957e > this.f13229e) {
                break;
            }
            C3049b poll = this.f13227c.poll();
            if (poll.m377l()) {
                SubtitleOutputBuffer pollFirst = this.f13226b.pollFirst();
                pollFirst.m381h(4);
                m7207i(poll);
                return pollFirst;
            }
            mo7210f(poll);
            if (mo7208h()) {
                Subtitle e = mo7211e();
                SubtitleOutputBuffer pollFirst2 = this.f13226b.pollFirst();
                pollFirst2.m7454p(poll.f26957e, e, RecyclerView.FOREVER_NS);
                m7207i(poll);
                return pollFirst2;
            }
            m7207i(poll);
        }
        return null;
    }

    /* renamed from: h */
    public abstract boolean mo7208h();

    /* renamed from: i */
    public final void m7207i(C3049b bVar) {
        bVar.mo375n();
        this.f13225a.add(bVar);
    }

    @Override // tencent.p803z4.Decoder
    public void release() {
    }
}
