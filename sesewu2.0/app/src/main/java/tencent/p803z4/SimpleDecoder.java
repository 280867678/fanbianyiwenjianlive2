package tencent.p803z4;

import java.util.ArrayDeque;
import java.util.Objects;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.SimpleSubtitleOutputBuffer;
import tencent.p340k6.SubtitleInputBuffer;
import tencent.p681v6.C5817h0;
import tencent.p803z4.DecoderException;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p803z4.OutputBuffer;

/* renamed from: tencent.z4.i */
/* loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {

    /* renamed from: a */
    public final Thread f26967a;

    /* renamed from: b */
    public final Object f26968b = new Object();

    /* renamed from: c */
    public final ArrayDeque<I> f26969c = new ArrayDeque<>();

    /* renamed from: d */
    public final ArrayDeque<O> f26970d = new ArrayDeque<>();

    /* renamed from: e */
    public final I[] f26971e;

    /* renamed from: f */
    public final O[] f26972f;

    /* renamed from: g */
    public int f26973g;

    /* renamed from: h */
    public int f26974h;

    /* renamed from: i */
    public I f26975i;

    /* renamed from: j */
    public E f26976j;

    /* renamed from: k */
    public boolean f26977k;

    /* renamed from: l */
    public boolean f26978l;

    /* renamed from: m */
    public int f26979m;

    /* compiled from: SimpleDecoder.java */
    /* renamed from: tencent.z4.i$a */
    /* loaded from: classes.dex */
    public class C7128a extends Thread {
        public C7128a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SimpleDecoder iVar = SimpleDecoder.this;
            Objects.requireNonNull(iVar);
            do {
                try {
                } catch (InterruptedException e) {
                    throw new IllegalStateException(e);
                }
            } while (iVar.m365f());
        }
    }

    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.f26971e = iArr;
        this.f26973g = iArr.length;
        for (int i = 0; i < this.f26973g; i++) {
            this.f26971e[i] = new SubtitleInputBuffer();
        }
        this.f26972f = oArr;
        this.f26974h = oArr.length;
        for (int i2 = 0; i2 < this.f26974h; i2++) {
            final SimpleSubtitleDecoder cVar = (SimpleSubtitleDecoder) this;
            this.f26972f[i2] = new SimpleSubtitleOutputBuffer(new OutputBuffer.AbstractC7127a() { // from class: tencent.k6.a
                @Override // tencent.p803z4.OutputBuffer.AbstractC7127a
                /* renamed from: a */
                public final void mo370a(OutputBuffer hVar) {
                    SimpleSubtitleDecoder cVar2 = SimpleSubtitleDecoder.this;
                    SubtitleOutputBuffer jVar = (SubtitleOutputBuffer) hVar;
                    synchronized (cVar2.f26968b) {
                        jVar.m7455o();
                        O[] oArr2 = cVar2.f26972f;
                        int i3 = cVar2.f26974h;
                        cVar2.f26974h = i3 + 1;
                        oArr2[i3] = jVar;
                        cVar2.m364g();
                    }
                }
            });
        }
        C7128a aVar = new C7128a("ExoPlayer:SimpleDecoder");
        this.f26967a = aVar;
        aVar.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p803z4.Decoder
    /* renamed from: b */
    public void mo369b(Object obj) {
        DecoderInputBuffer fVar = (DecoderInputBuffer) obj;
        synchronized (this.f26968b) {
            m363h();
            C5817h0.m2460f(fVar == this.f26975i);
            this.f26969c.addLast(fVar);
            m364g();
            this.f26975i = null;
        }
    }

    @Override // tencent.p803z4.Decoder
    /* renamed from: c */
    public Object mo368c() {
        O removeFirst;
        synchronized (this.f26968b) {
            m363h();
            removeFirst = this.f26970d.isEmpty() ? null : this.f26970d.removeFirst();
        }
        return removeFirst;
    }

    @Override // tencent.p803z4.Decoder
    /* renamed from: d */
    public Object mo367d() {
        I i;
        synchronized (this.f26968b) {
            m363h();
            C5817h0.m2426r(this.f26975i == null);
            int i2 = this.f26973g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.f26971e;
                int i3 = i2 - 1;
                this.f26973g = i3;
                i = iArr[i3];
            }
            this.f26975i = i;
        }
        return i;
    }

    /* renamed from: e */
    public abstract E mo366e(I i, O o, boolean z);

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m365f() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f26968b
            monitor-enter(r0)
        L3:
            boolean r1 = r7.f26978l     // Catch: java.lang.Throwable -> L9e
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L20
            java.util.ArrayDeque<I extends tencent.z4.f> r1 = r7.f26969c     // Catch: java.lang.Throwable -> L9e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L9e
            if (r1 != 0) goto L17
            int r1 = r7.f26974h     // Catch: java.lang.Throwable -> L9e
            if (r1 <= 0) goto L17
            r1 = r2
            goto L18
        L17:
            r1 = r3
        L18:
            if (r1 != 0) goto L20
            java.lang.Object r1 = r7.f26968b     // Catch: java.lang.Throwable -> L9e
            r1.wait()     // Catch: java.lang.Throwable -> L9e
            goto L3
        L20:
            boolean r1 = r7.f26978l     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9e
            return r3
        L26:
            java.util.ArrayDeque<I extends tencent.z4.f> r1 = r7.f26969c     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L9e
            tencent.z4.f r1 = (tencent.p803z4.DecoderInputBuffer) r1     // Catch: java.lang.Throwable -> L9e
            O extends tencent.z4.h[] r4 = r7.f26972f     // Catch: java.lang.Throwable -> L9e
            int r5 = r7.f26974h     // Catch: java.lang.Throwable -> L9e
            int r5 = r5 - r2
            r7.f26974h = r5     // Catch: java.lang.Throwable -> L9e
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L9e
            boolean r5 = r7.f26977k     // Catch: java.lang.Throwable -> L9e
            r7.f26977k = r3     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9e
            boolean r0 = r1.m377l()
            if (r0 == 0) goto L47
            r0 = 4
            r4.m381h(r0)
            goto L75
        L47:
            boolean r0 = r1.m378k()
            if (r0 == 0) goto L52
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.m381h(r0)
        L52:
            tencent.z4.e r0 = r7.mo366e(r1, r4, r5)     // Catch: java.lang.OutOfMemoryError -> L57 java.lang.RuntimeException -> L60
            goto L69
        L57:
            r0 = move-exception
            tencent.k6.g r5 = new tencent.k6.g
            java.lang.String r6 = "Unexpected decode error"
            r5.<init>(r6, r0)
            goto L68
        L60:
            r0 = move-exception
            tencent.k6.g r5 = new tencent.k6.g
            java.lang.String r6 = "Unexpected decode error"
            r5.<init>(r6, r0)
        L68:
            r0 = r5
        L69:
            if (r0 == 0) goto L75
            java.lang.Object r5 = r7.f26968b
            monitor-enter(r5)
            r7.f26976j = r0     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            return r3
        L72:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r0
        L75:
            java.lang.Object r5 = r7.f26968b
            monitor-enter(r5)
            boolean r0 = r7.f26977k     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L80
            r4.mo127n()     // Catch: java.lang.Throwable -> L9b
            goto L96
        L80:
            boolean r0 = r4.m378k()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8f
            int r0 = r7.f26979m     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r2
            r7.f26979m = r0     // Catch: java.lang.Throwable -> L9b
            r4.mo127n()     // Catch: java.lang.Throwable -> L9b
            goto L96
        L8f:
            r7.f26979m = r3     // Catch: java.lang.Throwable -> L9b
            java.util.ArrayDeque<O extends tencent.z4.h> r0 = r7.f26970d     // Catch: java.lang.Throwable -> L9b
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L9b
        L96:
            r7.m362i(r1)     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9b
            return r2
        L9b:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9b
            throw r0
        L9e:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9e
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p803z4.SimpleDecoder.m365f():boolean");
    }

    @Override // tencent.p803z4.Decoder
    public final void flush() {
        synchronized (this.f26968b) {
            this.f26977k = true;
            this.f26979m = 0;
            I i = this.f26975i;
            if (i != null) {
                m362i(i);
                this.f26975i = null;
            }
            while (!this.f26969c.isEmpty()) {
                m362i(this.f26969c.removeFirst());
            }
            while (!this.f26970d.isEmpty()) {
                this.f26970d.removeFirst().mo127n();
            }
        }
    }

    /* renamed from: g */
    public final void m364g() {
        if (!this.f26969c.isEmpty() && this.f26974h > 0) {
            this.f26968b.notify();
        }
    }

    /* renamed from: h */
    public final void m363h() {
        E e = this.f26976j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: i */
    public final void m362i(I i) {
        i.mo375n();
        I[] iArr = this.f26971e;
        int i2 = this.f26973g;
        this.f26973g = i2 + 1;
        iArr[i2] = i;
    }

    @Override // tencent.p803z4.Decoder
    public void release() {
        synchronized (this.f26968b) {
            this.f26978l = true;
            this.f26968b.notify();
        }
        try {
            this.f26967a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
