package com.google.android.exoplayer2.text.p209a;

import android.support.annotation.AbstractC0208af;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.AbstractC6635f;
import com.google.android.exoplayer2.text.AbstractC6666i;
import com.google.android.exoplayer2.text.C6650h;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6808a;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.text.a.d */
/* loaded from: classes4.dex */
public abstract class AbstractC6604d implements AbstractC6635f {

    /* renamed from: a */
    private static final int f21313a = 10;

    /* renamed from: b */
    private static final int f21314b = 2;

    /* renamed from: c */
    private final ArrayDeque<C6606a> f21315c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<AbstractC6666i> f21316d;

    /* renamed from: e */
    private final PriorityQueue<C6606a> f21317e;

    /* renamed from: f */
    private C6606a f21318f;

    /* renamed from: g */
    private long f21319g;

    /* renamed from: h */
    private long f21320h;

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: a */
    public abstract String mo48638a();

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    protected abstract void mo48675a(C6650h hVar);

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: e */
    public void mo48668e() {
    }

    /* renamed from: f */
    protected abstract boolean mo48667f();

    /* renamed from: g */
    protected abstract AbstractC6632e mo48666g();

    public AbstractC6604d() {
        for (int i = 0; i < 10; i++) {
            this.f21315c.add(new C6606a());
        }
        this.f21316d = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f21316d.add(new C6607b());
        }
        this.f21317e = new PriorityQueue<>();
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6635f
    /* renamed from: a */
    public void mo48609a(long j) {
        this.f21319g = j;
    }

    /* renamed from: i */
    public C6650h mo48672b() throws SubtitleDecoderException {
        C6808a.m47822b(this.f21318f == null);
        if (this.f21315c.isEmpty()) {
            return null;
        }
        this.f21318f = this.f21315c.pollFirst();
        return this.f21318f;
    }

    /* renamed from: b */
    public void mo48673a(C6650h hVar) throws SubtitleDecoderException {
        C6808a.m47824a(hVar == this.f21318f);
        if (hVar.m50774x_()) {
            m48676a(this.f21318f);
        } else {
            C6606a aVar = this.f21318f;
            long j = this.f21320h;
            this.f21320h = 1 + j;
            aVar.f21321h = j;
            this.f21317e.add(this.f21318f);
        }
        this.f21318f = null;
    }

    /* renamed from: h */
    public AbstractC6666i mo48670c() throws SubtitleDecoderException {
        if (this.f21316d.isEmpty()) {
            return null;
        }
        while (!this.f21317e.isEmpty() && this.f21317e.peek().f17826f <= this.f21319g) {
            C6606a poll = this.f21317e.poll();
            if (poll.m50779c()) {
                AbstractC6666i pollFirst = this.f21316d.pollFirst();
                pollFirst.m50780b(4);
                m48676a(poll);
                return pollFirst;
            }
            mo48675a((C6650h) poll);
            if (mo48667f()) {
                AbstractC6632e g = mo48666g();
                if (!poll.m50774x_()) {
                    AbstractC6666i pollFirst2 = this.f21316d.pollFirst();
                    pollFirst2.m48453a(poll.f17826f, g, Long.MAX_VALUE);
                    m48676a(poll);
                    return pollFirst2;
                }
            }
            m48676a(poll);
        }
        return null;
    }

    /* renamed from: a */
    private void m48676a(C6606a aVar) {
        aVar.mo48456a();
        this.f21315c.add(aVar);
    }

    /* renamed from: a */
    protected void m48674a(AbstractC6666i iVar) {
        iVar.mo48456a();
        this.f21316d.add(iVar);
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: d */
    public void mo48669d() {
        this.f21320h = 0L;
        this.f21319g = 0L;
        while (!this.f21317e.isEmpty()) {
            m48676a(this.f21317e.poll());
        }
        C6606a aVar = this.f21318f;
        if (aVar != null) {
            m48676a(aVar);
            this.f21318f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.a.d$a */
    /* loaded from: classes4.dex */
    public static final class C6606a extends C6650h implements Comparable<C6606a> {

        /* renamed from: h */
        private long f21321h;

        private C6606a() {
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6606a aVar) {
            if (m50779c() != aVar.m50779c()) {
                return m50779c() ? 1 : -1;
            }
            long j = this.f17826f - aVar.f17826f;
            if (j == 0) {
                j = this.f21321h - aVar.f21321h;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.text.a.d$b */
    /* loaded from: classes4.dex */
    private final class C6607b extends AbstractC6666i {
        private C6607b() {
        }

        @Override // com.google.android.exoplayer2.text.AbstractC6666i, com.google.android.exoplayer2.p194c.AbstractC6035f
        /* renamed from: e */
        public final void mo48450e() {
            AbstractC6604d.this.m48674a((AbstractC6666i) this);
        }
    }
}
