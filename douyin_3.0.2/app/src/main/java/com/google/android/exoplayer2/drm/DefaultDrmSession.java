package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(18)
/* renamed from: com.google.android.exoplayer2.drm.b */
/* loaded from: classes.dex */
public class DefaultDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {

    /* renamed from: i */
    private static final String f13750i = "DefaultDrmSession";

    /* renamed from: j */
    private static final int f13751j = 0;

    /* renamed from: k */
    private static final int f13752k = 1;

    /* renamed from: l */
    private static final int f13753l = 60;

    /* renamed from: A */
    private byte[] f13754A;

    /* renamed from: B */
    private Object f13755B;

    /* renamed from: C */
    private Object f13756C;

    /* renamed from: a */
    final MediaDrmCallback f13757a;

    /* renamed from: b */
    final UUID f13758b;

    /* renamed from: c */
    final DefaultDrmSession<T>.HandlerC2122b f13759c;

    /* renamed from: m */
    private final ExoMediaDrm<T> f13760m;

    /* renamed from: n */
    private final AbstractC2123c<T> f13761n;

    /* renamed from: o */
    private final DrmInitData.SchemeData f13762o;

    /* renamed from: p */
    private final int f13763p;

    /* renamed from: q */
    private final HashMap<String, String> f13764q;

    /* renamed from: r */
    private final DefaultDrmSessionEventListener.C2124a f13765r;

    /* renamed from: s */
    private final int f13766s;

    /* renamed from: t */
    private int f13767t;

    /* renamed from: u */
    private int f13768u;

    /* renamed from: v */
    private HandlerThread f13769v;

    /* renamed from: w */
    private DefaultDrmSession<T>.HandlerC2121a f13770w;

    /* renamed from: x */
    private T f13771x;

    /* renamed from: y */
    private DrmSession.DrmSessionException f13772y;

    /* renamed from: z */
    private byte[] f13773z;

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: com.google.android.exoplayer2.drm.b$c */
    /* loaded from: classes.dex */
    public interface AbstractC2123c<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void mo23324a();

        /* renamed from: a */
        void mo23323a(DefaultDrmSession<T> bVar);

        /* renamed from: a */
        void mo23322a(Exception exc);
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm<T> gVar, AbstractC2123c<T> cVar, @Nullable DrmInitData.SchemeData schemeData, int i, @Nullable byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback lVar, Looper looper, DefaultDrmSessionEventListener.C2124a aVar, int i2) {
        this.f13758b = uuid;
        this.f13761n = cVar;
        this.f13760m = gVar;
        this.f13763p = i;
        this.f13754A = bArr;
        this.f13762o = bArr != null ? null : schemeData;
        this.f13764q = hashMap;
        this.f13757a = lVar;
        this.f13766s = i2;
        this.f13765r = aVar;
        this.f13767t = 2;
        this.f13759c = new HandlerC2122b(looper);
        this.f13769v = new HandlerThread("DrmRequestHandler");
        this.f13769v.start();
        this.f13770w = new HandlerC2121a(this.f13769v.getLooper());
    }

    /* renamed from: a */
    public void m23349a() {
        int i = this.f13768u + 1;
        this.f13768u = i;
        if (i == 1 && this.f13767t != 1 && m23342a(true)) {
            m23336b(true);
        }
    }

    /* renamed from: b */
    public boolean m23340b() {
        int i = this.f13768u - 1;
        this.f13768u = i;
        if (i != 0) {
            return false;
        }
        this.f13767t = 0;
        this.f13759c.removeCallbacksAndMessages(null);
        this.f13770w.removeCallbacksAndMessages(null);
        this.f13770w = null;
        this.f13769v.quit();
        this.f13769v = null;
        this.f13771x = null;
        this.f13772y = null;
        this.f13755B = null;
        this.f13756C = null;
        byte[] bArr = this.f13773z;
        if (bArr != null) {
            this.f13760m.mo23290a(bArr);
            this.f13773z = null;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m23341a(byte[] bArr) {
        DrmInitData.SchemeData schemeData = this.f13762o;
        return Arrays.equals(schemeData != null ? schemeData.f13740c : null, bArr);
    }

    /* renamed from: b */
    public boolean m23335b(byte[] bArr) {
        return Arrays.equals(this.f13773z, bArr);
    }

    /* renamed from: a */
    public void m23348a(int i) {
        if (m23328m()) {
            switch (i) {
                case 1:
                    this.f13767t = 3;
                    this.f13761n.mo23323a(this);
                    return;
                case 2:
                    m23336b(false);
                    return;
                case 3:
                    m23329l();
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: c */
    public void m23334c() {
        this.f13756C = this.f13760m.mo23287b();
        this.f13770w.m23326a(0, this.f13756C, true);
    }

    /* renamed from: d */
    public void m23332d() {
        if (m23342a(false)) {
            m23336b(true);
        }
    }

    /* renamed from: a */
    public void m23344a(Exception exc) {
        m23333c(exc);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public final int mo23312e() {
        return this.f13767t;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public final DrmSession.DrmSessionException mo23311f() {
        if (this.f13767t == 1) {
            return this.f13772y;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public final T mo23310g() {
        return this.f13771x;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo23309h() {
        byte[] bArr = this.f13773z;
        if (bArr == null) {
            return null;
        }
        return this.f13760m.mo23282c(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo23308i() {
        return this.f13754A;
    }

    /* renamed from: a */
    private boolean m23342a(boolean z) {
        if (m23328m()) {
            return true;
        }
        try {
            this.f13773z = this.f13760m.mo23297a();
            this.f13771x = this.f13760m.mo23280d(this.f13773z);
            this.f13767t = 3;
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f13761n.mo23323a(this);
                return false;
            }
            m23333c(e);
            return false;
        } catch (Exception e2) {
            m23333c(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23343a(Object obj, Object obj2) {
        if (obj != this.f13756C) {
            return;
        }
        if (this.f13767t == 2 || m23328m()) {
            this.f13756C = null;
            if (obj2 instanceof Exception) {
                this.f13761n.mo23322a((Exception) obj2);
                return;
            }
            try {
                this.f13760m.mo23285b((byte[]) obj2);
                this.f13761n.mo23324a();
            } catch (Exception e) {
                this.f13761n.mo23322a(e);
            }
        }
    }

    /* renamed from: b */
    private void m23336b(boolean z) {
        switch (this.f13763p) {
            case 0:
            case 1:
                if (this.f13754A == null) {
                    m23347a(1, z);
                    return;
                } else if (this.f13767t == 4 || m23331j()) {
                    long k = m23330k();
                    if (this.f13763p == 0 && k <= 60) {
                        Log.d(f13750i, "Offline license has expired or will expire soon. Remaining seconds: " + k);
                        m23347a(2, z);
                        return;
                    } else if (k <= 0) {
                        m23333c(new KeysExpiredException());
                        return;
                    } else {
                        this.f13767t = 4;
                        this.f13765r.m23317b();
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                if (this.f13754A == null) {
                    m23347a(2, z);
                    return;
                } else if (m23331j()) {
                    m23347a(2, z);
                    return;
                } else {
                    return;
                }
            case 3:
                if (m23331j()) {
                    m23347a(3, z);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: j */
    private boolean m23331j() {
        try {
            this.f13760m.mo23284b(this.f13773z, this.f13754A);
            return true;
        } catch (Exception e) {
            Log.e(f13750i, "Error trying to restore Widevine keys.", e);
            m23333c(e);
            return false;
        }
    }

    /* renamed from: k */
    private long m23330k() {
        if (!C2061C.f13127bk.equals(this.f13758b)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> a = WidevineUtil.m23256a(this);
        return Math.min(((Long) a.first).longValue(), ((Long) a.second).longValue());
    }

    /* renamed from: a */
    private void m23347a(int i, boolean z) {
        String str;
        byte[] bArr;
        byte[] bArr2 = i == 3 ? this.f13754A : this.f13773z;
        DrmInitData.SchemeData schemeData = this.f13762o;
        String str2 = null;
        if (schemeData != null) {
            byte[] bArr3 = schemeData.f13740c;
            str = this.f13762o.f13739b;
            str2 = this.f13762o.f13738a;
            bArr = bArr3;
        } else {
            bArr = null;
            str = null;
        }
        try {
            this.f13755B = Pair.create(this.f13760m.mo23288a(bArr2, bArr, str, i, this.f13764q), str2);
            this.f13770w.m23326a(1, this.f13755B, z);
        } catch (Exception e) {
            m23338b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m23337b(Object obj, Object obj2) {
        if (obj == this.f13755B && m23328m()) {
            this.f13755B = null;
            if (obj2 instanceof Exception) {
                m23338b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f13763p == 3) {
                    this.f13760m.mo23289a(this.f13754A, bArr);
                    this.f13765r.m23316c();
                    return;
                }
                byte[] a = this.f13760m.mo23289a(this.f13773z, bArr);
                if (!((this.f13763p != 2 && (this.f13763p != 0 || this.f13754A == null)) || a == null || a.length == 0)) {
                    this.f13754A = a;
                }
                this.f13767t = 4;
                this.f13765r.m23321a();
            } catch (Exception e) {
                m23338b(e);
            }
        }
    }

    /* renamed from: l */
    private void m23329l() {
        if (this.f13767t == 4) {
            this.f13767t = 3;
            m23333c(new KeysExpiredException());
        }
    }

    /* renamed from: b */
    private void m23338b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f13761n.mo23323a(this);
        } else {
            m23333c(exc);
        }
    }

    /* renamed from: c */
    private void m23333c(Exception exc) {
        this.f13772y = new DrmSession.DrmSessionException(exc);
        this.f13765r.m23318a(exc);
        if (this.f13767t != 4) {
            this.f13767t = 1;
        }
    }

    /* renamed from: m */
    private boolean m23328m() {
        int i = this.f13767t;
        return i == 3 || i == 4;
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$b */
    /* loaded from: classes.dex */
    private class HandlerC2122b extends Handler {
        public HandlerC2122b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            switch (message.what) {
                case 0:
                    DefaultDrmSession.this.m23343a(obj, obj2);
                    return;
                case 1:
                    DefaultDrmSession.this.m23337b(obj, obj2);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$a */
    /* loaded from: classes.dex */
    public class HandlerC2121a extends Handler {
        public HandlerC2121a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        void m23326a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e;
            Object obj = message.obj;
            try {
                switch (message.what) {
                    case 0:
                        e = DefaultDrmSession.this.f13757a.mo23272a(DefaultDrmSession.this.f13758b, (ExoMediaDrm.AbstractC2137h) obj);
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        e = DefaultDrmSession.this.f13757a.mo23273a(DefaultDrmSession.this.f13758b, (ExoMediaDrm.AbstractC2133d) pair.first, (String) pair.second);
                        break;
                    default:
                        throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (m23325a(message)) {
                    return;
                }
            }
            DefaultDrmSession.this.f13759c.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        /* renamed from: a */
        private boolean m23325a(Message message) {
            int i;
            if (!(message.arg1 == 1) || (i = message.arg2 + 1) > DefaultDrmSession.this.f13766s) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i;
            sendMessageDelayed(obtain, m23327a(i));
            return true;
        }

        /* renamed from: a */
        private long m23327a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
