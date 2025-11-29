package com.google.android.exoplayer2.text.j;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.text.g;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* compiled from: CeaDecoder.java */
/* loaded from: classes.dex */
abstract class d implements com.google.android.exoplayer2.text.d {
    private static final int g = 10;
    private static final int h = 2;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayDeque<b> f5353a = new ArrayDeque<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<g> f5354b;

    /* renamed from: c  reason: collision with root package name */
    private final PriorityQueue<b> f5355c;

    /* renamed from: d  reason: collision with root package name */
    private b f5356d;
    private long e;
    private long f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    public static final class b extends f implements Comparable<b> {
        private long x0;

        private b() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull b bVar) {
            if (g() != bVar.g()) {
                return g() ? 1 : -1;
            }
            long j = this.r0 - bVar.r0;
            if (j == 0) {
                j = this.x0 - bVar.x0;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    private final class c extends g {
        private c() {
        }

        @Override // com.google.android.exoplayer2.text.g, com.google.android.exoplayer2.decoder.e
        public final void i() {
            d.this.a((g) this);
        }
    }

    public d() {
        for (int i = 0; i < 10; i++) {
            this.f5353a.add(new b());
        }
        this.f5354b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f5354b.add(new c());
        }
        this.f5355c = new PriorityQueue<>();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    protected abstract void a(f fVar);

    protected abstract com.google.android.exoplayer2.text.c c();

    protected abstract boolean d();

    @Override // com.google.android.exoplayer2.decoder.c
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.f5355c.isEmpty()) {
            a(this.f5355c.poll());
        }
        b bVar = this.f5356d;
        if (bVar != null) {
            a(bVar);
            this.f5356d = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public abstract String getName();

    @Override // com.google.android.exoplayer2.decoder.c
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.c
    public f b() throws SubtitleDecoderException {
        com.google.android.exoplayer2.util.a.b(this.f5356d == null);
        if (this.f5353a.isEmpty()) {
            return null;
        }
        this.f5356d = this.f5353a.pollFirst();
        return this.f5356d;
    }

    @Override // com.google.android.exoplayer2.text.d
    public void a(long j) {
        this.e = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.c
    public g a() throws SubtitleDecoderException {
        if (this.f5354b.isEmpty()) {
            return null;
        }
        while (!this.f5355c.isEmpty() && this.f5355c.peek().r0 <= this.e) {
            b poll = this.f5355c.poll();
            if (poll.g()) {
                g pollFirst = this.f5354b.pollFirst();
                pollFirst.b(4);
                a(poll);
                return pollFirst;
            }
            a((f) poll);
            if (d()) {
                com.google.android.exoplayer2.text.c c2 = c();
                if (!poll.f()) {
                    g pollFirst2 = this.f5354b.pollFirst();
                    pollFirst2.a(poll.r0, c2, Long.MAX_VALUE);
                    a(poll);
                    return pollFirst2;
                }
            }
            a(poll);
        }
        return null;
    }

    /* renamed from: b */
    public void a(f fVar) throws SubtitleDecoderException {
        com.google.android.exoplayer2.util.a.a(fVar == this.f5356d);
        if (fVar.f()) {
            a(this.f5356d);
        } else {
            b bVar = this.f5356d;
            long j = this.f;
            this.f = 1 + j;
            bVar.x0 = j;
            this.f5355c.add(this.f5356d);
        }
        this.f5356d = null;
    }

    private void a(b bVar) {
        bVar.b();
        this.f5353a.add(bVar);
    }

    protected void a(g gVar) {
        gVar.b();
        this.f5354b.add(gVar);
    }
}
