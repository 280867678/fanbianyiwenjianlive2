package p067e.p170j.p171a.p172a.p176k0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.KeysExpiredException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaDrm;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.EventDispatcher;

@TargetApi(18)
/* renamed from: e.j.a.a.k0.g */
/* loaded from: classes.dex */
public class DefaultDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {
    @Nullable

    /* renamed from: a */
    public final List<DrmInitData.SchemeData> f13694a;

    /* renamed from: b */
    public final ExoMediaDrm<T> f13695b;

    /* renamed from: c */
    public final AbstractC4389c<T> f13696c;

    /* renamed from: d */
    public final int f13697d;

    /* renamed from: e */
    public final HashMap<String, String> f13698e;

    /* renamed from: f */
    public final EventDispatcher<AbstractC4390i> f13699f;

    /* renamed from: g */
    public final int f13700g;

    /* renamed from: h */
    public final MediaDrmCallback f13701h;

    /* renamed from: i */
    public final UUID f13702i;

    /* renamed from: j */
    public final DefaultDrmSession<T>.HandlerC4388b f13703j;

    /* renamed from: k */
    public int f13704k;

    /* renamed from: l */
    public int f13705l;

    /* renamed from: m */
    public HandlerThread f13706m;

    /* renamed from: n */
    public DefaultDrmSession<T>.HandlerC4387a f13707n;

    /* renamed from: o */
    public T f13708o;

    /* renamed from: p */
    public DrmSession.DrmSessionException f13709p;

    /* renamed from: q */
    public byte[] f13710q;
    @Nullable

    /* renamed from: r */
    public byte[] f13711r;

    /* renamed from: s */
    public ExoMediaDrm.C4391a f13712s;

    /* renamed from: t */
    public ExoMediaDrm.C4394d f13713t;

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: e.j.a.a.k0.g$a */
    /* loaded from: classes.dex */
    public class HandlerC4387a extends Handler {
        public HandlerC4387a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m8466a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e;
            Object obj = message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    e = DefaultDrmSession.this.f13701h.m8441a(DefaultDrmSession.this.f13702i, (ExoMediaDrm.C4394d) obj);
                } else if (i == 1) {
                    e = DefaultDrmSession.this.f13701h.m8442a(DefaultDrmSession.this.f13702i, (ExoMediaDrm.C4391a) obj);
                } else {
                    throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (m8465a(message)) {
                    return;
                }
            }
            DefaultDrmSession.this.f13703j.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        /* renamed from: a */
        public final boolean m8465a(Message message) {
            int i;
            if (!(message.arg1 == 1) || (i = message.arg2 + 1) > DefaultDrmSession.this.f13700g) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i;
            sendMessageDelayed(obtain, m8467a(i));
            return true;
        }

        /* renamed from: a */
        public final long m8467a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: e.j.a.a.k0.g$b */
    /* loaded from: classes.dex */
    public class HandlerC4388b extends Handler {
        public HandlerC4388b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.m8478b(obj, obj2);
            } else if (i == 1) {
                DefaultDrmSession.this.m8483a(obj, obj2);
            }
        }
    }

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: e.j.a.a.k0.g$c */
    /* loaded from: classes.dex */
    public interface AbstractC4389c<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void mo8464a();

        /* renamed from: a */
        void mo8463a(DefaultDrmSession<T> gVar);

        /* renamed from: a */
        void mo8462a(Exception exc);
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm<T> mVar, AbstractC4389c<T> cVar, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback oVar, Looper looper, EventDispatcher<AbstractC4390i> lVar, int i2) {
        this.f13702i = uuid;
        this.f13696c = cVar;
        this.f13695b = mVar;
        this.f13697d = i;
        this.f13711r = bArr;
        this.f13694a = bArr == null ? Collections.unmodifiableList(list) : null;
        this.f13698e = hashMap;
        this.f13701h = oVar;
        this.f13700g = i2;
        this.f13699f = lVar;
        this.f13704k = 2;
        this.f13703j = new HandlerC4388b(looper);
        this.f13706m = new HandlerThread("DrmRequestHandler");
        this.f13706m.start();
        this.f13707n = new HandlerC4387a(this.f13706m.getLooper());
    }

    /* renamed from: c */
    public void m8476c(Exception exc) {
        m8485a(exc);
    }

    /* renamed from: d */
    public void m8475d() {
        int i = this.f13705l + 1;
        this.f13705l = i;
        if (i == 1 && this.f13704k != 1 && m8477b(true)) {
            m8482a(true);
        }
    }

    /* renamed from: e */
    public final long m8474e() {
        if (!C.f13363d.equals(this.f13702i)) {
            return RecyclerView.FOREVER_NS;
        }
        Pair<Long, Long> a = WidevineUtil.m8440a(this);
        return Math.min(((Long) a.first).longValue(), ((Long) a.second).longValue());
    }

    /* renamed from: f */
    public final boolean m8473f() {
        int i = this.f13704k;
        return i == 3 || i == 4;
    }

    /* renamed from: g */
    public final void m8472g() {
        if (this.f13704k == 4) {
            this.f13704k = 3;
            m8485a(new KeysExpiredException());
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f13704k;
    }

    /* renamed from: h */
    public void m8471h() {
        if (m8477b(false)) {
            m8482a(true);
        }
    }

    /* renamed from: i */
    public void m8470i() {
        this.f13713t = this.f13695b.m8453a();
        this.f13707n.m8466a(0, this.f13713t, true);
    }

    /* renamed from: j */
    public boolean m8469j() {
        int i = this.f13705l - 1;
        this.f13705l = i;
        if (i != 0) {
            return false;
        }
        this.f13704k = 0;
        this.f13703j.removeCallbacksAndMessages(null);
        this.f13707n.removeCallbacksAndMessages(null);
        this.f13707n = null;
        this.f13706m.quit();
        this.f13706m = null;
        this.f13708o = null;
        this.f13709p = null;
        this.f13712s = null;
        this.f13713t = null;
        byte[] bArr = this.f13710q;
        if (bArr != null) {
            this.f13695b.m8446c(bArr);
            this.f13710q = null;
            this.f13699f.m6203a(C4381a.f13688a);
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m8468k() {
        try {
            this.f13695b.m8450a(this.f13710q, this.f13711r);
            return true;
        } catch (Exception e) {
            C4646o.m6187a("DefaultDrmSession", "Error trying to restore Widevine keys.", e);
            m8485a(e);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: b */
    public final T mo8455b() {
        return this.f13708o;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: c */
    public final DrmSession.DrmSessionException mo8454c() {
        if (this.f13704k == 1) {
            return this.f13709p;
        }
        return null;
    }

    /* renamed from: a */
    public boolean m8481a(byte[] bArr) {
        return Arrays.equals(this.f13710q, bArr);
    }

    /* renamed from: b */
    public final boolean m8477b(boolean z) {
        if (m8473f()) {
            return true;
        }
        try {
            this.f13710q = this.f13695b.m8449b();
            this.f13699f.m6203a(C4384d.f13691a);
            this.f13708o = this.f13695b.m8448b(this.f13710q);
            this.f13704k = 3;
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f13696c.mo8463a(this);
                return false;
            }
            m8485a(e);
            return false;
        } catch (Exception e2) {
            m8485a(e2);
            return false;
        }
    }

    /* renamed from: a */
    public void m8489a(int i) {
        if (m8473f()) {
            if (i == 1) {
                this.f13704k = 3;
                this.f13696c.mo8463a(this);
            } else if (i == 2) {
                m8482a(false);
            } else if (i == 3) {
                m8472g();
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: a */
    public Map<String, String> mo8456a() {
        byte[] bArr = this.f13710q;
        if (bArr == null) {
            return null;
        }
        return this.f13695b.m8452a(bArr);
    }

    /* renamed from: a */
    public final void m8482a(boolean z) {
        int i = this.f13697d;
        if (i == 0 || i == 1) {
            if (this.f13711r == null) {
                m8488a(1, z);
            } else if (this.f13704k == 4 || m8468k()) {
                long e = m8474e();
                if (this.f13697d == 0 && e <= 60) {
                    C4646o.m6188a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + e);
                    m8488a(2, z);
                } else if (e <= 0) {
                    m8485a(new KeysExpiredException());
                } else {
                    this.f13704k = 4;
                    this.f13699f.m6203a(C4385e.f13692a);
                }
            }
        } else if (i != 2) {
            if (i == 3 && m8468k()) {
                m8488a(3, z);
            }
        } else if (this.f13711r == null) {
            m8488a(2, z);
        } else if (m8468k()) {
            m8488a(2, z);
        }
    }

    /* renamed from: b */
    public final void m8478b(Object obj, Object obj2) {
        if (obj != this.f13713t) {
            return;
        }
        if (this.f13704k == 2 || m8473f()) {
            this.f13713t = null;
            if (obj2 instanceof Exception) {
                this.f13696c.mo8462a((Exception) obj2);
                return;
            }
            try {
                this.f13695b.m8445d((byte[]) obj2);
                this.f13696c.mo8464a();
            } catch (Exception e) {
                this.f13696c.mo8462a(e);
            }
        }
    }

    /* renamed from: b */
    public final void m8479b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f13696c.mo8463a(this);
        } else {
            m8485a(exc);
        }
    }

    /* renamed from: a */
    public final void m8488a(int i, boolean z) {
        try {
            this.f13712s = this.f13695b.m8451a(i == 3 ? this.f13711r : this.f13710q, this.f13694a, i, this.f13698e);
            this.f13707n.m8466a(1, this.f13712s, z);
        } catch (Exception e) {
            m8479b(e);
        }
    }

    /* renamed from: a */
    public final void m8483a(Object obj, Object obj2) {
        if (obj == this.f13712s && m8473f()) {
            this.f13712s = null;
            if (obj2 instanceof Exception) {
                m8479b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f13697d == 3) {
                    this.f13695b.m8447b(this.f13711r, bArr);
                    this.f13699f.m6203a(C4385e.f13692a);
                    return;
                }
                byte[] b = this.f13695b.m8447b(this.f13710q, bArr);
                if (!((this.f13697d != 2 && (this.f13697d != 0 || this.f13711r == null)) || b == null || b.length == 0)) {
                    this.f13711r = b;
                }
                this.f13704k = 4;
                this.f13699f.m6203a(C4386f.f13693a);
            } catch (Exception e) {
                m8479b(e);
            }
        }
    }

    /* renamed from: a */
    public final void m8485a(final Exception exc) {
        this.f13709p = new DrmSession.DrmSessionException(exc);
        this.f13699f.m6203a(new EventDispatcher.AbstractC4644a() { // from class: e.j.a.a.k0.b
            @Override // p067e.p170j.p171a.p172a.p219w0.EventDispatcher.AbstractC4644a
            /* renamed from: a */
            public final void mo6201a(Object obj) {
                ((AbstractC4390i) obj).onDrmSessionManagerError(exc);
            }
        });
        if (this.f13704k != 4) {
            this.f13704k = 1;
        }
    }
}
