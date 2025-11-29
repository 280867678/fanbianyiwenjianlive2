package com.google.android.exoplayer2.text.p174a;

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
    private static final int f17195a = 10;

    /* renamed from: b */
    private static final int f17196b = 2;

    /* renamed from: c */
    private final ArrayDeque<C2407a> f17197c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<SubtitleOutputBuffer> f17198d;

    /* renamed from: e */
    private final PriorityQueue<C2407a> f17199e;

    /* renamed from: f */
    private C2407a f17200f;

    /* renamed from: g */
    private long f17201g;

    /* renamed from: h */
    private long f17202h;

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public abstract String mo21243a();

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    protected abstract void mo21241a(SubtitleInputBuffer fVar);

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo21234e() {
    }

    /* renamed from: f */
    protected abstract boolean mo21233f();

    /* renamed from: g */
    protected abstract Subtitle mo21232g();

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f17197c.add(new C2407a());
        }
        this.f17198d = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f17198d.add(new C2408b());
        }
        this.f17199e = new PriorityQueue<>();
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo21194a(long j) {
        this.f17201g = j;
    }

    /* renamed from: i */
    public SubtitleInputBuffer mo21238b() throws SubtitleDecoderException {
        Assertions.m20400b(this.f17200f == null);
        if (this.f17197c.isEmpty()) {
            return null;
        }
        this.f17200f = this.f17197c.pollFirst();
        return this.f17200f;
    }

    /* renamed from: b */
    public void mo21239a(SubtitleInputBuffer fVar) throws SubtitleDecoderException {
        Assertions.m20402a(fVar == this.f17200f);
        if (fVar.m23405k_()) {
            m21242a(this.f17200f);
        } else {
            C2407a aVar = this.f17200f;
            long j = this.f17202h;
            this.f17202h = 1 + j;
            aVar.f17203h = j;
            this.f17199e.add(this.f17200f);
        }
        this.f17200f = null;
    }

    /* renamed from: h */
    public SubtitleOutputBuffer mo21236c() throws SubtitleDecoderException {
        if (this.f17198d.isEmpty()) {
            return null;
        }
        while (!this.f17199e.isEmpty() && this.f17199e.peek().f13670f <= this.f17201g) {
            C2407a poll = this.f17199e.poll();
            if (poll.m23409c()) {
                SubtitleOutputBuffer pollFirst = this.f17198d.pollFirst();
                pollFirst.m23411b(4);
                m21242a(poll);
                return pollFirst;
            }
            mo21241a((SubtitleInputBuffer) poll);
            if (mo21233f()) {
                Subtitle g = mo21232g();
                if (!poll.m23405k_()) {
                    SubtitleOutputBuffer pollFirst2 = this.f17198d.pollFirst();
                    pollFirst2.m21175a(poll.f13670f, g, Long.MAX_VALUE);
                    m21242a(poll);
                    return pollFirst2;
                }
            }
            m21242a(poll);
        }
        return null;
    }

    /* renamed from: a */
    private void m21242a(C2407a aVar) {
        aVar.mo21176a();
        this.f17197c.add(aVar);
    }

    /* renamed from: a */
    protected void m21240a(SubtitleOutputBuffer gVar) {
        gVar.mo21176a();
        this.f17198d.add(gVar);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo21235d() {
        this.f17202h = 0L;
        this.f17201g = 0L;
        while (!this.f17199e.isEmpty()) {
            m21242a(this.f17199e.poll());
        }
        C2407a aVar = this.f17200f;
        if (aVar != null) {
            m21242a(aVar);
            this.f17200f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CeaDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.d$a */
    /* loaded from: classes.dex */
    public static final class C2407a extends SubtitleInputBuffer implements Comparable<C2407a> {

        /* renamed from: h */
        private long f17203h;

        private C2407a() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2407a aVar) {
            if (m23409c() != aVar.m23409c()) {
                return m23409c() ? 1 : -1;
            }
            long j = this.f13670f - aVar.f13670f;
            if (j == 0) {
                j = this.f17203h - aVar.f17203h;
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
    private final class C2408b extends SubtitleOutputBuffer {
        private C2408b() {
        }

        @Override // com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.decoder.OutputBuffer
        /* renamed from: e */
        public final void mo21174e() {
            CeaDecoder.this.m21240a((SubtitleOutputBuffer) this);
        }
    }
}
