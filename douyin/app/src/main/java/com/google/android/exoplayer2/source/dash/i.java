package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: PlayerEmsgHandler.java */
/* loaded from: classes.dex */
public final class i implements Handler.Callback {
    private static final int A0 = 1;
    private static final int B0 = 2;
    private final com.google.android.exoplayer2.upstream.b o0;
    private final b p0;
    private com.google.android.exoplayer2.source.dash.k.b t0;
    private boolean u0;
    private long v0;
    private boolean y0;
    private boolean z0;
    private final TreeMap<Long, Long> s0 = new TreeMap<>();
    private final Handler r0 = new Handler(this);
    private final com.google.android.exoplayer2.metadata.emsg.a q0 = new com.google.android.exoplayer2.metadata.emsg.a();
    private long w0 = C.f4435b;
    private long x0 = C.f4435b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f5140a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5141b;

        public a(long j, long j2) {
            this.f5140a = j;
            this.f5141b = j2;
        }
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(long j);

        void b();
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public final class c implements o {

        /* renamed from: a  reason: collision with root package name */
        private final w f5142a;

        /* renamed from: b  reason: collision with root package name */
        private final l f5143b = new l();

        /* renamed from: c  reason: collision with root package name */
        private final com.google.android.exoplayer2.metadata.c f5144c = new com.google.android.exoplayer2.metadata.c();

        c(w wVar) {
            this.f5142a = wVar;
        }

        private void c() {
            i.this.r0.sendMessage(i.this.r0.obtainMessage(1));
        }

        private void d() {
            while (this.f5142a.j()) {
                com.google.android.exoplayer2.metadata.c b2 = b();
                if (b2 != null) {
                    long j = b2.r0;
                    EventMessage eventMessage = (EventMessage) i.this.q0.a(b2).a(0);
                    if (i.a(eventMessage.o0, eventMessage.p0)) {
                        a(j, eventMessage);
                    }
                }
            }
            this.f5142a.c();
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(Format format) {
            this.f5142a.a(format);
        }

        public void b(com.google.android.exoplayer2.source.d0.c cVar) {
            i.this.b(cVar);
        }

        @Nullable
        private com.google.android.exoplayer2.metadata.c b() {
            this.f5144c.b();
            if (this.f5142a.a(this.f5143b, (DecoderInputBuffer) this.f5144c, false, false, 0L) != -4) {
                return null;
            }
            this.f5144c.i();
            return this.f5144c;
        }

        @Override // com.google.android.exoplayer2.e0.o
        public int a(f fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f5142a.a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(q qVar, int i) {
            this.f5142a.a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(long j, int i, int i2, int i3, o.a aVar) {
            this.f5142a.a(j, i, i2, i3, aVar);
            d();
        }

        public boolean a(long j) {
            return i.this.a(j);
        }

        public boolean a(com.google.android.exoplayer2.source.d0.c cVar) {
            return i.this.a(cVar);
        }

        public void a() {
            this.f5142a.l();
        }

        private void a(long j, EventMessage eventMessage) {
            long c2 = i.c(eventMessage);
            if (c2 != C.f4435b) {
                if (i.d(eventMessage)) {
                    c();
                } else {
                    a(j, c2);
                }
            }
        }

        private void a(long j, long j2) {
            i.this.r0.sendMessage(i.this.r0.obtainMessage(2, new a(j, j2)));
        }
    }

    public i(com.google.android.exoplayer2.source.dash.k.b bVar, b bVar2, com.google.android.exoplayer2.upstream.b bVar3) {
        this.t0 = bVar;
        this.p0 = bVar2;
        this.o0 = bVar3;
    }

    private void c() {
        this.u0 = true;
        f();
    }

    private void d() {
        long j = this.x0;
        if (j == C.f4435b || j != this.w0) {
            this.y0 = true;
            this.x0 = this.w0;
            this.p0.a();
        }
    }

    private void e() {
        this.p0.a(this.v0);
    }

    private void f() {
        this.p0.b();
    }

    private void g() {
        Iterator<Map.Entry<Long, Long>> it = this.s0.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.t0.h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.z0) {
            return true;
        }
        int i = message.what;
        if (i == 1) {
            c();
            return true;
        } else if (i != 2) {
            return false;
        } else {
            a aVar = (a) message.obj;
            a(aVar.f5140a, aVar.f5141b);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long c(EventMessage eventMessage) {
        try {
            return b0.i(new String(eventMessage.t0));
        } catch (ParserException unused) {
            return C.f4435b;
        }
    }

    public void a(com.google.android.exoplayer2.source.dash.k.b bVar) {
        this.y0 = false;
        this.v0 = C.f4435b;
        this.t0 = bVar;
        g();
    }

    void b(com.google.android.exoplayer2.source.d0.c cVar) {
        long j = this.w0;
        if (j != C.f4435b || cVar.g > j) {
            this.w0 = cVar.g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(EventMessage eventMessage) {
        return eventMessage.r0 == 0 && eventMessage.q0 == 0;
    }

    public void b() {
        this.z0 = true;
        this.r0.removeCallbacksAndMessages(null);
    }

    @Nullable
    private Map.Entry<Long, Long> b(long j) {
        return this.s0.ceilingEntry(Long.valueOf(j));
    }

    boolean a(long j) {
        com.google.android.exoplayer2.source.dash.k.b bVar = this.t0;
        if (!bVar.f5153d) {
            return false;
        }
        boolean z = true;
        if (this.y0) {
            return true;
        }
        if (!this.u0) {
            Map.Entry<Long, Long> b2 = b(bVar.h);
            if (b2 == null || b2.getValue().longValue() >= j) {
                z = false;
            } else {
                this.v0 = b2.getKey().longValue();
                e();
            }
        }
        if (z) {
            d();
        }
        return z;
    }

    boolean a(com.google.android.exoplayer2.source.d0.c cVar) {
        if (!this.t0.f5153d) {
            return false;
        }
        if (this.y0) {
            return true;
        }
        long j = this.w0;
        if (!(j != C.f4435b && j < cVar.f)) {
            return false;
        }
        d();
        return true;
    }

    public static boolean a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    public c a() {
        return new c(new w(this.o0));
    }

    private void a(long j, long j2) {
        Long l = this.s0.get(Long.valueOf(j2));
        if (l == null) {
            this.s0.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.s0.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }
}
