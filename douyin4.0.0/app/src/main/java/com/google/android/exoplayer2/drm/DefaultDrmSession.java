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
import com.google.android.exoplayer2.C2423C;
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
    private static final String f15776i = "DefaultDrmSession";

    /* renamed from: j */
    private static final int f15777j = 0;

    /* renamed from: k */
    private static final int f15778k = 1;

    /* renamed from: l */
    private static final int f15779l = 60;

    /* renamed from: A */
    private byte[] f15780A;

    /* renamed from: B */
    private Object f15781B;

    /* renamed from: C */
    private Object f15782C;

    /* renamed from: a */
    final MediaDrmCallback f15783a;

    /* renamed from: b */
    final UUID f15784b;

    /* renamed from: c */
    final DefaultDrmSession<T>.HandlerC2484b f15785c;

    /* renamed from: m */
    private final ExoMediaDrm<T> f15786m;

    /* renamed from: n */
    private final AbstractC2485c<T> f15787n;

    /* renamed from: o */
    private final DrmInitData.SchemeData f15788o;

    /* renamed from: p */
    private final int f15789p;

    /* renamed from: q */
    private final HashMap<String, String> f15790q;

    /* renamed from: r */
    private final DefaultDrmSessionEventListener.C2486a f15791r;

    /* renamed from: s */
    private final int f15792s;

    /* renamed from: t */
    private int f15793t;

    /* renamed from: u */
    private int f15794u;

    /* renamed from: v */
    private HandlerThread f15795v;

    /* renamed from: w */
    private DefaultDrmSession<T>.HandlerC2483a f15796w;

    /* renamed from: x */
    private T f15797x;

    /* renamed from: y */
    private DrmSession.DrmSessionException f15798y;

    /* renamed from: z */
    private byte[] f15799z;

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: com.google.android.exoplayer2.drm.b$c */
    /* loaded from: classes.dex */
    public interface AbstractC2485c<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void mo25909a();

        /* renamed from: a */
        void mo25908a(DefaultDrmSession<T> bVar);

        /* renamed from: a */
        void mo25907a(Exception exc);
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm<T> gVar, AbstractC2485c<T> cVar, @Nullable DrmInitData.SchemeData schemeData, int i, @Nullable byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback lVar, Looper looper, DefaultDrmSessionEventListener.C2486a aVar, int i2) {
        this.f15784b = uuid;
        this.f15787n = cVar;
        this.f15786m = gVar;
        this.f15789p = i;
        this.f15780A = bArr;
        this.f15788o = bArr != null ? null : schemeData;
        this.f15790q = hashMap;
        this.f15783a = lVar;
        this.f15792s = i2;
        this.f15791r = aVar;
        this.f15793t = 2;
        this.f15785c = new HandlerC2484b(looper);
        this.f15795v = new HandlerThread("DrmRequestHandler");
        this.f15795v.start();
        this.f15796w = new HandlerC2483a(this.f15795v.getLooper());
    }

    /* renamed from: a */
    public void m25934a() {
        int i = this.f15794u + 1;
        this.f15794u = i;
        if (i == 1 && this.f15793t != 1 && m25927a(true)) {
            m25921b(true);
        }
    }

    /* renamed from: b */
    public boolean m25925b() {
        int i = this.f15794u - 1;
        this.f15794u = i;
        if (i != 0) {
            return false;
        }
        this.f15793t = 0;
        this.f15785c.removeCallbacksAndMessages(null);
        this.f15796w.removeCallbacksAndMessages(null);
        this.f15796w = null;
        this.f15795v.quit();
        this.f15795v = null;
        this.f15797x = null;
        this.f15798y = null;
        this.f15781B = null;
        this.f15782C = null;
        byte[] bArr = this.f15799z;
        if (bArr != null) {
            this.f15786m.mo25875a(bArr);
            this.f15799z = null;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m25926a(byte[] bArr) {
        DrmInitData.SchemeData schemeData = this.f15788o;
        return Arrays.equals(schemeData != null ? schemeData.f15766c : null, bArr);
    }

    /* renamed from: b */
    public boolean m25920b(byte[] bArr) {
        return Arrays.equals(this.f15799z, bArr);
    }

    /* renamed from: a */
    public void m25933a(int i) {
        if (m25913m()) {
            switch (i) {
                case 1:
                    this.f15793t = 3;
                    this.f15787n.mo25908a(this);
                    return;
                case 2:
                    m25921b(false);
                    return;
                case 3:
                    m25914l();
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: c */
    public void m25919c() {
        this.f15782C = this.f15786m.mo25872b();
        this.f15796w.m25911a(0, this.f15782C, true);
    }

    /* renamed from: d */
    public void m25917d() {
        if (m25927a(false)) {
            m25921b(true);
        }
    }

    /* renamed from: a */
    public void m25929a(Exception exc) {
        m25918c(exc);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public final int mo25897e() {
        return this.f15793t;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public final DrmSession.DrmSessionException mo25896f() {
        if (this.f15793t == 1) {
            return this.f15798y;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public final T mo25895g() {
        return this.f15797x;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo25894h() {
        byte[] bArr = this.f15799z;
        if (bArr == null) {
            return null;
        }
        return this.f15786m.mo25867c(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo25893i() {
        return this.f15780A;
    }

    /* renamed from: a */
    private boolean m25927a(boolean z) {
        if (m25913m()) {
            return true;
        }
        try {
            this.f15799z = this.f15786m.mo25882a();
            this.f15797x = this.f15786m.mo25865d(this.f15799z);
            this.f15793t = 3;
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f15787n.mo25908a(this);
                return false;
            }
            m25918c(e);
            return false;
        } catch (Exception e2) {
            m25918c(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25928a(Object obj, Object obj2) {
        if (obj != this.f15782C) {
            return;
        }
        if (this.f15793t == 2 || m25913m()) {
            this.f15782C = null;
            if (obj2 instanceof Exception) {
                this.f15787n.mo25907a((Exception) obj2);
                return;
            }
            try {
                this.f15786m.mo25870b((byte[]) obj2);
                this.f15787n.mo25909a();
            } catch (Exception e) {
                this.f15787n.mo25907a(e);
            }
        }
    }

    /* renamed from: b */
    private void m25921b(boolean z) {
        switch (this.f15789p) {
            case 0:
            case 1:
                if (this.f15780A == null) {
                    m25932a(1, z);
                    return;
                } else if (this.f15793t == 4 || m25916j()) {
                    long k = m25915k();
                    if (this.f15789p == 0 && k <= 60) {
                        Log.d(f15776i, "Offline license has expired or will expire soon. Remaining seconds: " + k);
                        m25932a(2, z);
                        return;
                    } else if (k <= 0) {
                        m25918c(new KeysExpiredException());
                        return;
                    } else {
                        this.f15793t = 4;
                        this.f15791r.m25902b();
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                if (this.f15780A == null) {
                    m25932a(2, z);
                    return;
                } else if (m25916j()) {
                    m25932a(2, z);
                    return;
                } else {
                    return;
                }
            case 3:
                if (m25916j()) {
                    m25932a(3, z);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: j */
    private boolean m25916j() {
        try {
            this.f15786m.mo25869b(this.f15799z, this.f15780A);
            return true;
        } catch (Exception e) {
            Log.e(f15776i, "Error trying to restore Widevine keys.", e);
            m25918c(e);
            return false;
        }
    }

    /* renamed from: k */
    private long m25915k() {
        if (!C2423C.f15153bk.equals(this.f15784b)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> a = WidevineUtil.m25841a(this);
        return Math.min(((Long) a.first).longValue(), ((Long) a.second).longValue());
    }

    /* renamed from: a */
    private void m25932a(int i, boolean z) {
        String str;
        byte[] bArr;
        byte[] bArr2 = i == 3 ? this.f15780A : this.f15799z;
        DrmInitData.SchemeData schemeData = this.f15788o;
        String str2 = null;
        if (schemeData != null) {
            byte[] bArr3 = schemeData.f15766c;
            str = this.f15788o.f15765b;
            str2 = this.f15788o.f15764a;
            bArr = bArr3;
        } else {
            bArr = null;
            str = null;
        }
        try {
            this.f15781B = Pair.create(this.f15786m.mo25873a(bArr2, bArr, str, i, this.f15790q), str2);
            this.f15796w.m25911a(1, this.f15781B, z);
        } catch (Exception e) {
            m25923b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25922b(Object obj, Object obj2) {
        if (obj == this.f15781B && m25913m()) {
            this.f15781B = null;
            if (obj2 instanceof Exception) {
                m25923b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f15789p == 3) {
                    this.f15786m.mo25874a(this.f15780A, bArr);
                    this.f15791r.m25901c();
                    return;
                }
                byte[] a = this.f15786m.mo25874a(this.f15799z, bArr);
                if (!((this.f15789p != 2 && (this.f15789p != 0 || this.f15780A == null)) || a == null || a.length == 0)) {
                    this.f15780A = a;
                }
                this.f15793t = 4;
                this.f15791r.m25906a();
            } catch (Exception e) {
                m25923b(e);
            }
        }
    }

    /* renamed from: l */
    private void m25914l() {
        if (this.f15793t == 4) {
            this.f15793t = 3;
            m25918c(new KeysExpiredException());
        }
    }

    /* renamed from: b */
    private void m25923b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f15787n.mo25908a(this);
        } else {
            m25918c(exc);
        }
    }

    /* renamed from: c */
    private void m25918c(Exception exc) {
        this.f15798y = new DrmSession.DrmSessionException(exc);
        this.f15791r.m25903a(exc);
        if (this.f15793t != 4) {
            this.f15793t = 1;
        }
    }

    /* renamed from: m */
    private boolean m25913m() {
        int i = this.f15793t;
        return i == 3 || i == 4;
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$b */
    /* loaded from: classes.dex */
    private class HandlerC2484b extends Handler {
        public HandlerC2484b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            switch (message.what) {
                case 0:
                    DefaultDrmSession.this.m25928a(obj, obj2);
                    return;
                case 1:
                    DefaultDrmSession.this.m25922b(obj, obj2);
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
    public class HandlerC2483a extends Handler {
        public HandlerC2483a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        void m25911a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e;
            Object obj = message.obj;
            try {
                switch (message.what) {
                    case 0:
                        e = DefaultDrmSession.this.f15783a.mo25857a(DefaultDrmSession.this.f15784b, (ExoMediaDrm.AbstractC2499h) obj);
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        e = DefaultDrmSession.this.f15783a.mo25858a(DefaultDrmSession.this.f15784b, (ExoMediaDrm.AbstractC2495d) pair.first, (String) pair.second);
                        break;
                    default:
                        throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (m25910a(message)) {
                    return;
                }
            }
            DefaultDrmSession.this.f15785c.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        /* renamed from: a */
        private boolean m25910a(Message message) {
            int i;
            if (!(message.arg1 == 1) || (i = message.arg2 + 1) > DefaultDrmSession.this.f15792s) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i;
            sendMessageDelayed(obtain, m25912a(i));
            return true;
        }

        /* renamed from: a */
        private long m25912a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
