package com.google.android.exoplayer2.text.p194a;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* renamed from: com.google.android.exoplayer2.text.a.d */
/* loaded from: classes.dex */
abstract class CeaDecoder implements SubtitleDecoder {

    /* renamed from: a */
    private static final int f19221a = 10;

    /* renamed from: b */
    private static final int f19222b = 2;

    /* renamed from: c */
    private final ArrayDeque<C2769a> f19223c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<SubtitleOutputBuffer> f19224d;

    /* renamed from: e */
    private final PriorityQueue<C2769a> f19225e;

    /* renamed from: f */
    private C2769a f19226f;

    /* renamed from: g */
    private long f19227g;

    /* renamed from: h */
    private long f19228h;

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public abstract String mo23828a();

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    protected abstract void mo23826a(SubtitleInputBuffer fVar);

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo23819e() {
    }

    /* renamed from: f */
    protected abstract boolean mo23818f();

    /* renamed from: g */
    protected abstract Subtitle mo23817g();

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f19223c.add(new C2769a());
        }
        this.f19224d = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f19224d.add(new C2770b());
        }
        this.f19225e = new PriorityQueue<>();
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo23779a(long j) {
        this.f19227g = j;
    }

    /* renamed from: i */
    public SubtitleInputBuffer mo23823b() throws SubtitleDecoderException {
        Assertions.m22985b(this.f19226f == null);
        if (this.f19223c.isEmpty()) {
            return null;
        }
        this.f19226f = this.f19223c.pollFirst();
        return this.f19226f;
    }

    /* renamed from: b */
    public void mo23824a(SubtitleInputBuffer fVar) throws SubtitleDecoderException {
        Assertions.m22987a(fVar == this.f19226f);
        if (fVar.m25990j_()) {
            m23827a(this.f19226f);
        } else {
            C2769a aVar = this.f19226f;
            long j = this.f19228h;
            this.f19228h = 1 + j;
            aVar.f19229h = j;
            this.f19225e.add(this.f19226f);
        }
        this.f19226f = null;
    }

    /* renamed from: h */
    public SubtitleOutputBuffer mo23821c() throws SubtitleDecoderException {
        if (this.f19224d.isEmpty()) {
            return null;
        }
        while (!this.f19225e.isEmpty() && this.f19225e.peek().f15696f <= this.f19227g) {
            C2769a poll = this.f19225e.poll();
            if (poll.m25995c()) {
                SubtitleOutputBuffer pollFirst = this.f19224d.pollFirst();
                pollFirst.m25996b(4);
                m23827a(poll);
                return pollFirst;
            }
            mo23826a((SubtitleInputBuffer) poll);
            if (mo23818f()) {
                Subtitle g = mo23817g();
                if (!poll.m25990j_()) {
                    SubtitleOutputBuffer pollFirst2 = this.f19224d.pollFirst();
                    pollFirst2.m23760a(poll.f15696f, g, Long.MAX_VALUE);
                    m23827a(poll);
                    return pollFirst2;
                }
            }
            m23827a(poll);
        }
        return null;
    }

    /* renamed from: a */
    private void m23827a(C2769a aVar) {
        aVar.mo23761a();
        this.f19223c.add(aVar);
    }

    /* renamed from: a */
    protected void m23825a(SubtitleOutputBuffer gVar) {
        gVar.mo23761a();
        this.f19224d.add(gVar);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo23820d() {
        this.f19228h = 0L;
        this.f19227g = 0L;
        while (!this.f19225e.isEmpty()) {
            m23827a(this.f19225e.poll());
        }
        C2769a aVar = this.f19226f;
        if (aVar != null) {
            m23827a(aVar);
            this.f19226f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CeaDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.d$a */
    /* loaded from: classes.dex */
    public static final class C2769a extends SubtitleInputBuffer implements Comparable<C2769a> {

        /* renamed from: h */
        private long f19229h;

        private C2769a() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2769a aVar) {
            if (m25995c() != aVar.m25995c()) {
                return m25995c() ? 1 : -1;
            }
            long j = this.f15696f - aVar.f15696f;
            if (j == 0) {
                j = this.f19229h - aVar.f19229h;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.d$b */
    /* loaded from: classes.dex */
    private final class C2770b extends SubtitleOutputBuffer {
        private C2770b() {
        }

        @Override // com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.decoder.OutputBuffer
        /* renamed from: e */
        public final void mo23759e() {
            CeaDecoder.this.m23825a((SubtitleOutputBuffer) this);
        }
    }
}
