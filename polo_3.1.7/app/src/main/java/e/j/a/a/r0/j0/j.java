package e.j.a.a.r0.j0;

import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e.j.a.a.j0.e;
import e.j.a.a.m0.h;
import e.j.a.a.m0.q;
import e.j.a.a.o;
import e.j.a.a.r0.c0;
import e.j.a.a.v0.d;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: PlayerEmsgHandler.java */
/* loaded from: classes.dex */
public final class j implements Handler.Callback {

    /* renamed from: b  reason: collision with root package name */
    public final d f10038b;

    /* renamed from: c  reason: collision with root package name */
    public final b f10039c;

    /* renamed from: g  reason: collision with root package name */
    public e.j.a.a.r0.j0.k.b f10043g;

    /* renamed from: h  reason: collision with root package name */
    public long f10044h;
    public boolean k;
    public boolean l;

    /* renamed from: f  reason: collision with root package name */
    public final TreeMap<Long, Long> f10042f = new TreeMap<>();

    /* renamed from: e  reason: collision with root package name */
    public final Handler f10041e = i0.a((Handler.Callback) this);

    /* renamed from: d  reason: collision with root package name */
    public final e.j.a.a.o0.f.a f10040d = new e.j.a.a.o0.f.a();

    /* renamed from: i  reason: collision with root package name */
    public long f10045i = -9223372036854775807L;
    public long j = -9223372036854775807L;

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f10046a;

        /* renamed from: b  reason: collision with root package name */
        public final long f10047b;

        public a(long j, long j2) {
            this.f10046a = j;
            this.f10047b = j2;
        }
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(long j);
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public final class c implements q {

        /* renamed from: a  reason: collision with root package name */
        public final c0 f10048a;

        /* renamed from: b  reason: collision with root package name */
        public final o f10049b = new o();

        /* renamed from: c  reason: collision with root package name */
        public final e.j.a.a.o0.c f10050c = new e.j.a.a.o0.c();

        public c(c0 c0Var) {
            this.f10048a = c0Var;
        }

        @Override // e.j.a.a.m0.q
        public void a(Format format) {
            this.f10048a.a(format);
        }

        public void b(e.j.a.a.r0.i0.d dVar) {
            j.this.b(dVar);
        }

        public void c() {
            this.f10048a.l();
        }

        @Override // e.j.a.a.m0.q
        public int a(h hVar, int i2, boolean z) throws IOException, InterruptedException {
            return this.f10048a.a(hVar, i2, z);
        }

        public final void b() {
            while (this.f10048a.j()) {
                e.j.a.a.o0.c a2 = a();
                if (a2 != null) {
                    long j = a2.f9097e;
                    EventMessage eventMessage = (EventMessage) j.this.f10040d.a(a2).a(0);
                    if (j.a(eventMessage.f2435b, eventMessage.f2436c)) {
                        a(j, eventMessage);
                    }
                }
            }
            this.f10048a.c();
        }

        @Override // e.j.a.a.m0.q
        public void a(v vVar, int i2) {
            this.f10048a.a(vVar, i2);
        }

        @Override // e.j.a.a.m0.q
        public void a(long j, int i2, int i3, int i4, @Nullable q.a aVar) {
            this.f10048a.a(j, i2, i3, i4, aVar);
            b();
        }

        public boolean a(long j) {
            return j.this.b(j);
        }

        public boolean a(e.j.a.a.r0.i0.d dVar) {
            return j.this.a(dVar);
        }

        @Nullable
        public final e.j.a.a.o0.c a() {
            this.f10050c.b();
            if (this.f10048a.a(this.f10049b, (e) this.f10050c, false, false, 0L) != -4) {
                return null;
            }
            this.f10050c.f();
            return this.f10050c;
        }

        public final void a(long j, EventMessage eventMessage) {
            long b2 = j.b(eventMessage);
            if (b2 != -9223372036854775807L) {
                a(j, b2);
            }
        }

        public final void a(long j, long j2) {
            j.this.f10041e.sendMessage(j.this.f10041e.obtainMessage(1, new a(j, j2)));
        }
    }

    public j(e.j.a.a.r0.j0.k.b bVar, b bVar2, d dVar) {
        this.f10043g = bVar;
        this.f10039c = bVar2;
        this.f10038b = dVar;
    }

    public final void c() {
        this.f10039c.a(this.f10044h);
    }

    public void d() {
        this.l = true;
        this.f10041e.removeCallbacksAndMessages(null);
    }

    public final void e() {
        Iterator<Map.Entry<Long, Long>> it = this.f10042f.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f10043g.f10064h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.l) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        a(aVar.f10046a, aVar.f10047b);
        return true;
    }

    public boolean b(long j) {
        e.j.a.a.r0.j0.k.b bVar = this.f10043g;
        boolean z = false;
        if (!bVar.f10060d) {
            return false;
        }
        if (this.k) {
            return true;
        }
        Map.Entry<Long, Long> a2 = a(bVar.f10064h);
        if (a2 != null && a2.getValue().longValue() < j) {
            this.f10044h = a2.getKey().longValue();
            c();
            z = true;
        }
        if (z) {
            a();
        }
        return z;
    }

    public void a(e.j.a.a.r0.j0.k.b bVar) {
        this.k = false;
        this.f10044h = -9223372036854775807L;
        this.f10043g = bVar;
        e();
    }

    public boolean a(e.j.a.a.r0.i0.d dVar) {
        if (!this.f10043g.f10060d) {
            return false;
        }
        if (this.k) {
            return true;
        }
        long j = this.f10045i;
        if (!(j != -9223372036854775807L && j < dVar.f9927f)) {
            return false;
        }
        a();
        return true;
    }

    public void b(e.j.a.a.r0.i0.d dVar) {
        long j = this.f10045i;
        if (j != -9223372036854775807L || dVar.f9928g > j) {
            this.f10045i = dVar.f9928g;
        }
    }

    public static boolean a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    public c b() {
        return new c(new c0(this.f10038b));
    }

    public static long b(EventMessage eventMessage) {
        try {
            return i0.g(i0.a(eventMessage.f2440g));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    public final void a(long j, long j2) {
        Long l = this.f10042f.get(Long.valueOf(j2));
        if (l == null) {
            this.f10042f.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f10042f.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    @Nullable
    public final Map.Entry<Long, Long> a(long j) {
        return this.f10042f.ceilingEntry(Long.valueOf(j));
    }

    public final void a() {
        long j = this.j;
        if (j == -9223372036854775807L || j != this.f10045i) {
            this.k = true;
            this.j = this.f10045i;
            this.f10039c.a();
        }
    }
}
