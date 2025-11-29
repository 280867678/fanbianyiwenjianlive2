package p067e.p170j.p171a.p172a.p205s0.p206l;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p205s0.SubtitleDecoder;
import p067e.p170j.p171a.p172a.p205s0.SubtitleInputBuffer;
import p067e.p170j.p171a.p172a.p205s0.SubtitleOutputBuffer;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s0.l.e */
/* loaded from: classes.dex */
public abstract class CeaDecoder implements SubtitleDecoder {

    /* renamed from: a */
    public final ArrayDeque<C4582b> f15841a = new ArrayDeque<>();

    /* renamed from: b */
    public final ArrayDeque<SubtitleOutputBuffer> f15842b;

    /* renamed from: c */
    public final PriorityQueue<C4582b> f15843c;

    /* renamed from: d */
    public C4582b f15844d;

    /* renamed from: e */
    public long f15845e;

    /* renamed from: f */
    public long f15846f;

    /* compiled from: CeaDecoder.java */
    /* renamed from: e.j.a.a.s0.l.e$b */
    /* loaded from: classes.dex */
    public static final class C4582b extends SubtitleInputBuffer implements Comparable<C4582b> {

        /* renamed from: h */
        public long f15847h;

        public C4582b() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C4582b bVar) {
            if (m8521d() != bVar.m8521d()) {
                return m8521d() ? 1 : -1;
            }
            long j = this.f13669e - bVar.f13669e;
            if (j == 0) {
                j = this.f15847h - bVar.f15847h;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* renamed from: e.j.a.a.s0.l.e$c */
    /* loaded from: classes.dex */
    public final class C4583c extends SubtitleOutputBuffer {
        public C4583c() {
        }

        @Override // p067e.p170j.p171a.p172a.p175j0.OutputBuffer
        /* renamed from: f */
        public final void mo6872f() {
            CeaDecoder.this.m6881a((SubtitleOutputBuffer) this);
        }
    }

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f15841a.add(new C4582b());
        }
        this.f15842b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f15842b.add(new C4583c());
        }
        this.f15843c = new PriorityQueue<>();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    public abstract void mo6882a(SubtitleInputBuffer hVar);

    /* renamed from: c */
    public abstract Subtitle mo6876c();

    /* renamed from: d */
    public abstract boolean mo6875d();

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    public void flush() {
        this.f15846f = 0L;
        this.f15845e = 0L;
        while (!this.f15843c.isEmpty()) {
            m6880a(this.f15843c.poll());
        }
        C4582b bVar = this.f15844d;
        if (bVar != null) {
            m6880a(bVar);
            this.f15844d = null;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    /* renamed from: b */
    public SubtitleInputBuffer mo6878b() throws SubtitleDecoderException {
        Assertions.m6341b(this.f15844d == null);
        if (this.f15841a.isEmpty()) {
            return null;
        }
        this.f15844d = this.f15841a.pollFirst();
        return this.f15844d;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SubtitleDecoder
    /* renamed from: a */
    public void mo6883a(long j) {
        this.f15845e = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    /* renamed from: a */
    public SubtitleOutputBuffer mo6884a() throws SubtitleDecoderException {
        if (this.f15842b.isEmpty()) {
            return null;
        }
        while (!this.f15843c.isEmpty() && this.f15843c.peek().f13669e <= this.f15845e) {
            C4582b poll = this.f15843c.poll();
            if (poll.m8521d()) {
                SubtitleOutputBuffer pollFirst = this.f15842b.pollFirst();
                pollFirst.m8524b(4);
                m6880a(poll);
                return pollFirst;
            }
            mo6882a((SubtitleInputBuffer) poll);
            if (mo6875d()) {
                Subtitle c = mo6876c();
                if (!poll.m8523c()) {
                    SubtitleOutputBuffer pollFirst2 = this.f15842b.pollFirst();
                    pollFirst2.m6963a(poll.f13669e, c, RecyclerView.FOREVER_NS);
                    m6880a(poll);
                    return pollFirst2;
                }
            }
            m6880a(poll);
        }
        return null;
    }

    /* renamed from: b */
    public void mo6879a(SubtitleInputBuffer hVar) throws SubtitleDecoderException {
        Assertions.m6343a(hVar == this.f15844d);
        if (hVar.m8523c()) {
            m6880a(this.f15844d);
        } else {
            C4582b bVar = this.f15844d;
            long j = this.f15846f;
            this.f15846f = 1 + j;
            bVar.f15847h = j;
            this.f15843c.add(this.f15844d);
        }
        this.f15844d = null;
    }

    /* renamed from: a */
    public final void m6880a(C4582b bVar) {
        bVar.mo6962b();
        this.f15841a.add(bVar);
    }

    /* renamed from: a */
    public void m6881a(SubtitleOutputBuffer iVar) {
        iVar.mo6962b();
        this.f15842b.add(iVar);
    }
}
