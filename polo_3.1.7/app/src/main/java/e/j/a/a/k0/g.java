package e.j.a.a.k0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.KeysExpiredException;
import e.j.a.a.d;
import e.j.a.a.k0.l;
import e.j.a.a.k0.m;
import e.j.a.a.w0.l;
import e.j.a.a.w0.o;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: DefaultDrmSession.java */
@TargetApi(18)
/* loaded from: classes.dex */
public class g<T extends l> implements DrmSession<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final List<DrmInitData.SchemeData> f9118a;

    /* renamed from: b  reason: collision with root package name */
    public final m<T> f9119b;

    /* renamed from: c  reason: collision with root package name */
    public final c<T> f9120c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9121d;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap<String, String> f9122e;

    /* renamed from: f  reason: collision with root package name */
    public final e.j.a.a.w0.l<i> f9123f;

    /* renamed from: g  reason: collision with root package name */
    public final int f9124g;

    /* renamed from: h  reason: collision with root package name */
    public final o f9125h;

    /* renamed from: i  reason: collision with root package name */
    public final UUID f9126i;
    public final g<T>.b j;
    public int k;
    public int l;
    public HandlerThread m;
    public g<T>.a n;
    public T o;
    public DrmSession.DrmSessionException p;
    public byte[] q;
    @Nullable
    public byte[] r;
    public m.a s;
    public m.d t;

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void a(int i2, Object obj, boolean z) {
            obtainMessage(i2, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e2;
            Object obj = message.obj;
            try {
                int i2 = message.what;
                if (i2 == 0) {
                    e2 = g.this.f9125h.a(g.this.f9126i, (m.d) obj);
                } else if (i2 == 1) {
                    e2 = g.this.f9125h.a(g.this.f9126i, (m.a) obj);
                } else {
                    throw new RuntimeException();
                }
            } catch (Exception e3) {
                e2 = e3;
                if (a(message)) {
                    return;
                }
            }
            g.this.j.obtainMessage(message.what, Pair.create(obj, e2)).sendToTarget();
        }

        public final boolean a(Message message) {
            int i2;
            if (!(message.arg1 == 1) || (i2 = message.arg2 + 1) > g.this.f9124g) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i2;
            sendMessageDelayed(obtain, a(i2));
            return true;
        }

        public final long a(int i2) {
            return Math.min((i2 - 1) * 1000, 5000);
        }
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i2 = message.what;
            if (i2 == 0) {
                g.this.b(obj, obj2);
            } else if (i2 == 1) {
                g.this.a(obj, obj2);
            }
        }
    }

    /* compiled from: DefaultDrmSession.java */
    /* loaded from: classes.dex */
    public interface c<T extends l> {
        void a();

        void a(g<T> gVar);

        void a(Exception exc);
    }

    public g(UUID uuid, m<T> mVar, c<T> cVar, @Nullable List<DrmInitData.SchemeData> list, int i2, @Nullable byte[] bArr, HashMap<String, String> hashMap, o oVar, Looper looper, e.j.a.a.w0.l<i> lVar, int i3) {
        this.f9126i = uuid;
        this.f9120c = cVar;
        this.f9119b = mVar;
        this.f9121d = i2;
        this.r = bArr;
        this.f9118a = bArr == null ? Collections.unmodifiableList(list) : null;
        this.f9122e = hashMap;
        this.f9125h = oVar;
        this.f9124g = i3;
        this.f9123f = lVar;
        this.k = 2;
        this.j = new b(looper);
        this.m = new HandlerThread("DrmRequestHandler");
        this.m.start();
        this.n = new a(this.m.getLooper());
    }

    public void c(Exception exc) {
        a(exc);
    }

    public void d() {
        int i2 = this.l + 1;
        this.l = i2;
        if (i2 == 1 && this.k != 1 && b(true)) {
            a(true);
        }
    }

    public final long e() {
        if (!d.f8881d.equals(this.f9126i)) {
            return RecyclerView.FOREVER_NS;
        }
        Pair<Long, Long> a2 = p.a(this);
        return Math.min(((Long) a2.first).longValue(), ((Long) a2.second).longValue());
    }

    public final boolean f() {
        int i2 = this.k;
        return i2 == 3 || i2 == 4;
    }

    public final void g() {
        if (this.k == 4) {
            this.k = 3;
            a(new KeysExpiredException());
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.k;
    }

    public void h() {
        if (b(false)) {
            a(true);
        }
    }

    public void i() {
        this.t = this.f9119b.a();
        this.n.a(0, this.t, true);
    }

    public boolean j() {
        int i2 = this.l - 1;
        this.l = i2;
        if (i2 != 0) {
            return false;
        }
        this.k = 0;
        this.j.removeCallbacksAndMessages(null);
        this.n.removeCallbacksAndMessages(null);
        this.n = null;
        this.m.quit();
        this.m = null;
        this.o = null;
        this.p = null;
        this.s = null;
        this.t = null;
        byte[] bArr = this.q;
        if (bArr != null) {
            this.f9119b.c(bArr);
            this.q = null;
            this.f9123f.a(e.j.a.a.k0.a.f9112a);
        }
        return true;
    }

    public final boolean k() {
        try {
            this.f9119b.a(this.q, this.r);
            return true;
        } catch (Exception e2) {
            o.a("DefaultDrmSession", "Error trying to restore Widevine keys.", e2);
            a(e2);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final T b() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException c() {
        if (this.k == 1) {
            return this.p;
        }
        return null;
    }

    public boolean a(byte[] bArr) {
        return Arrays.equals(this.q, bArr);
    }

    public final boolean b(boolean z) {
        if (f()) {
            return true;
        }
        try {
            this.q = this.f9119b.b();
            this.f9123f.a(d.f9115a);
            this.o = this.f9119b.b(this.q);
            this.k = 3;
            return true;
        } catch (NotProvisionedException e2) {
            if (z) {
                this.f9120c.a(this);
                return false;
            }
            a(e2);
            return false;
        } catch (Exception e3) {
            a(e3);
            return false;
        }
    }

    public void a(int i2) {
        if (f()) {
            if (i2 == 1) {
                this.k = 3;
                this.f9120c.a(this);
            } else if (i2 == 2) {
                a(false);
            } else if (i2 == 3) {
                g();
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map<String, String> a() {
        byte[] bArr = this.q;
        if (bArr == null) {
            return null;
        }
        return this.f9119b.a(bArr);
    }

    public final void a(boolean z) {
        int i2 = this.f9121d;
        if (i2 == 0 || i2 == 1) {
            if (this.r == null) {
                a(1, z);
            } else if (this.k == 4 || k()) {
                long e2 = e();
                if (this.f9121d == 0 && e2 <= 60) {
                    o.a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + e2);
                    a(2, z);
                } else if (e2 <= 0) {
                    a(new KeysExpiredException());
                } else {
                    this.k = 4;
                    this.f9123f.a(e.f9116a);
                }
            }
        } else if (i2 != 2) {
            if (i2 == 3 && k()) {
                a(3, z);
            }
        } else if (this.r == null) {
            a(2, z);
        } else if (k()) {
            a(2, z);
        }
    }

    public final void b(Object obj, Object obj2) {
        if (obj != this.t) {
            return;
        }
        if (this.k == 2 || f()) {
            this.t = null;
            if (obj2 instanceof Exception) {
                this.f9120c.a((Exception) obj2);
                return;
            }
            try {
                this.f9119b.d((byte[]) obj2);
                this.f9120c.a();
            } catch (Exception e2) {
                this.f9120c.a(e2);
            }
        }
    }

    public final void b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f9120c.a(this);
        } else {
            a(exc);
        }
    }

    public final void a(int i2, boolean z) {
        try {
            this.s = this.f9119b.a(i2 == 3 ? this.r : this.q, this.f9118a, i2, this.f9122e);
            this.n.a(1, this.s, z);
        } catch (Exception e2) {
            b(e2);
        }
    }

    public final void a(Object obj, Object obj2) {
        if (obj == this.s && f()) {
            this.s = null;
            if (obj2 instanceof Exception) {
                b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f9121d == 3) {
                    this.f9119b.b(this.r, bArr);
                    this.f9123f.a(e.f9116a);
                    return;
                }
                byte[] b2 = this.f9119b.b(this.q, bArr);
                if (!((this.f9121d != 2 && (this.f9121d != 0 || this.r == null)) || b2 == null || b2.length == 0)) {
                    this.r = b2;
                }
                this.k = 4;
                this.f9123f.a(f.f9117a);
            } catch (Exception e2) {
                b(e2);
            }
        }
    }

    public final void a(final Exception exc) {
        this.p = new DrmSession.DrmSessionException(exc);
        this.f9123f.a(new l.a() { // from class: e.j.a.a.k0.b
            @Override // e.j.a.a.w0.l.a
            public final void a(Object obj) {
                ((i) obj).onDrmSessionManagerError(exc);
            }
        });
        if (this.k != 4) {
            this.k = 1;
        }
    }
}
