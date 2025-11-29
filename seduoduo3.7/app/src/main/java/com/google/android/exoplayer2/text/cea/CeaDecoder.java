package com.google.android.exoplayer2.text.cea;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.text.cea.CeaDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public abstract class CeaDecoder implements SubtitleDecoder {

    /* renamed from: a */
    public final ArrayDeque<CeaInputBuffer> f18154a = new ArrayDeque<>();

    /* renamed from: b */
    public final ArrayDeque<SubtitleOutputBuffer> f18155b;

    /* renamed from: c */
    public final PriorityQueue<CeaInputBuffer> f18156c;
    @Nullable

    /* renamed from: d */
    public CeaInputBuffer f18157d;

    /* renamed from: e */
    public long f18158e;

    /* renamed from: f */
    public long f18159f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {

        /* renamed from: j */
        public long f18160j;

        public CeaInputBuffer() {
        }

        /* renamed from: a */
        public int compareTo(CeaInputBuffer ceaInputBuffer) {
            if (m29593f() != ceaInputBuffer.m29593f()) {
                return m29593f() ? 1 : -1;
            }
            long j = this.f14853e - ceaInputBuffer.f14853e;
            if (j == 0) {
                j = this.f18160j - ceaInputBuffer.f18160j;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CeaOutputBuffer extends SubtitleOutputBuffer {

        /* renamed from: f */
        public OutputBuffer.Owner<CeaOutputBuffer> f18161f;

        public CeaOutputBuffer(OutputBuffer.Owner<CeaOutputBuffer> owner) {
            this.f18161f = owner;
        }

        @Override // com.google.android.exoplayer2.decoder.OutputBuffer
        /* renamed from: h */
        public final void mo25122h() {
            this.f18161f.mo29577a(this);
        }
    }

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f18154a.add(new CeaInputBuffer());
        }
        this.f18155b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f18155b.add(new CeaOutputBuffer(new OutputBuffer.Owner() { // from class: c.b.a.a.k.a.b
                @Override // com.google.android.exoplayer2.decoder.OutputBuffer.Owner
                /* renamed from: a */
                public final void mo29577a(OutputBuffer outputBuffer) {
                    CeaDecoder.this.m26854a((SubtitleOutputBuffer) ((CeaDecoder.CeaOutputBuffer) outputBuffer));
                }
            }));
        }
        this.f18156c = new PriorityQueue<>();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    public abstract void mo26855a(SubtitleInputBuffer subtitleInputBuffer);

    /* renamed from: c */
    public abstract Subtitle mo26849c();

    @Nullable
    /* renamed from: d */
    public final SubtitleOutputBuffer m26848d() {
        return this.f18155b.pollFirst();
    }

    /* renamed from: e */
    public final long m26847e() {
        return this.f18158e;
    }

    /* renamed from: f */
    public abstract boolean mo26846f();

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        this.f18159f = 0L;
        this.f18158e = 0L;
        while (!this.f18156c.isEmpty()) {
            CeaInputBuffer poll = this.f18156c.poll();
            Util.m25335a(poll);
            m26853a(poll);
        }
        CeaInputBuffer ceaInputBuffer = this.f18157d;
        if (ceaInputBuffer != null) {
            m26853a(ceaInputBuffer);
            this.f18157d = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    /* renamed from: b */
    public SubtitleInputBuffer mo26851b() throws SubtitleDecoderException {
        Assertions.m25710b(this.f18157d == null);
        if (this.f18154a.isEmpty()) {
            return null;
        }
        this.f18157d = this.f18154a.pollFirst();
        return this.f18157d;
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo26856a(long j) {
        this.f18158e = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    /* renamed from: a */
    public SubtitleOutputBuffer mo26857a() throws SubtitleDecoderException {
        if (this.f18155b.isEmpty()) {
            return null;
        }
        while (!this.f18156c.isEmpty()) {
            CeaInputBuffer peek = this.f18156c.peek();
            Util.m25335a(peek);
            if (peek.f14853e > this.f18158e) {
                break;
            }
            CeaInputBuffer poll = this.f18156c.poll();
            Util.m25335a(poll);
            CeaInputBuffer ceaInputBuffer = poll;
            if (ceaInputBuffer.m29593f()) {
                SubtitleOutputBuffer pollFirst = this.f18155b.pollFirst();
                Util.m25335a(pollFirst);
                SubtitleOutputBuffer subtitleOutputBuffer = pollFirst;
                subtitleOutputBuffer.m29599b(4);
                m26853a(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            mo26855a((SubtitleInputBuffer) ceaInputBuffer);
            if (mo26846f()) {
                Subtitle c = mo26849c();
                SubtitleOutputBuffer pollFirst2 = this.f18155b.pollFirst();
                Util.m25335a(pollFirst2);
                SubtitleOutputBuffer subtitleOutputBuffer2 = pollFirst2;
                subtitleOutputBuffer2.m26950a(ceaInputBuffer.f14853e, c, Long.MAX_VALUE);
                m26853a(ceaInputBuffer);
                return subtitleOutputBuffer2;
            }
            m26853a(ceaInputBuffer);
        }
        return null;
    }

    /* renamed from: b */
    public void mo26852a(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        Assertions.m25714a(subtitleInputBuffer == this.f18157d);
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) subtitleInputBuffer;
        if (ceaInputBuffer.m29595e()) {
            m26853a(ceaInputBuffer);
        } else {
            long j = this.f18159f;
            this.f18159f = 1 + j;
            ceaInputBuffer.f18160j = j;
            this.f18156c.add(ceaInputBuffer);
        }
        this.f18157d = null;
    }

    /* renamed from: a */
    public final void m26853a(CeaInputBuffer ceaInputBuffer) {
        ceaInputBuffer.mo26949c();
        this.f18154a.add(ceaInputBuffer);
    }

    /* renamed from: a */
    public void m26854a(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.mo26949c();
        this.f18155b.add(subtitleOutputBuffer);
    }
}
