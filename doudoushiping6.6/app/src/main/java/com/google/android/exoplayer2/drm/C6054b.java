package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.AbstractC6058c;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import com.google.android.exoplayer2.drm.AbstractC6068g;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(18)
/* renamed from: com.google.android.exoplayer2.drm.b */
/* loaded from: classes4.dex */
public class C6054b<T extends AbstractC6067f> implements DrmSession<T> {

    /* renamed from: i */
    private static final String f17894i = "DefaultDrmSession";

    /* renamed from: j */
    private static final int f17895j = 0;

    /* renamed from: k */
    private static final int f17896k = 1;

    /* renamed from: l */
    private static final int f17897l = 60;

    /* renamed from: A */
    private byte[] f17898A;

    /* renamed from: B */
    private Object f17899B;

    /* renamed from: C */
    private Object f17900C;

    /* renamed from: a */
    final AbstractC6083l f17901a;

    /* renamed from: b */
    final UUID f17902b;

    /* renamed from: c */
    final C6054b<T>.HandlerC6056b f17903c;

    /* renamed from: m */
    private final AbstractC6068g<T> f17904m;

    /* renamed from: n */
    private final AbstractC6057c<T> f17905n;

    /* renamed from: o */
    private final DrmInitData.SchemeData f17906o;

    /* renamed from: p */
    private final int f17907p;

    /* renamed from: q */
    private final HashMap<String, String> f17908q;

    /* renamed from: r */
    private final AbstractC6058c.C6059a f17909r;

    /* renamed from: s */
    private final int f17910s;

    /* renamed from: t */
    private int f17911t;

    /* renamed from: u */
    private int f17912u;

    /* renamed from: v */
    private HandlerThread f17913v;

    /* renamed from: w */
    private C6054b<T>.HandlerC6055a f17914w;

    /* renamed from: x */
    private T f17915x;

    /* renamed from: y */
    private DrmSession.DrmSessionException f17916y;

    /* renamed from: z */
    private byte[] f17917z;

    /* renamed from: com.google.android.exoplayer2.drm.b$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6057c<T extends AbstractC6067f> {
        /* renamed from: a */
        void mo50687a();

        /* renamed from: a */
        void mo50686a(C6054b<T> bVar);

        /* renamed from: a */
        void mo50685a(Exception exc);
    }

    public C6054b(UUID uuid, AbstractC6068g<T> gVar, AbstractC6057c<T> cVar, @AbstractC0209ag DrmInitData.SchemeData schemeData, int i, @AbstractC0209ag byte[] bArr, HashMap<String, String> hashMap, AbstractC6083l lVar, Looper looper, AbstractC6058c.C6059a aVar, int i2) {
        this.f17902b = uuid;
        this.f17905n = cVar;
        this.f17904m = gVar;
        this.f17907p = i;
        this.f17898A = bArr;
        this.f17906o = bArr != null ? null : schemeData;
        this.f17908q = hashMap;
        this.f17901a = lVar;
        this.f17910s = i2;
        this.f17909r = aVar;
        this.f17911t = 2;
        this.f17903c = new HandlerC6056b(looper);
        this.f17913v = new HandlerThread("DrmRequestHandler");
        this.f17913v.start();
        this.f17914w = new HandlerC6055a(this.f17913v.getLooper());
    }

    /* renamed from: a */
    public void m50712a() {
        int i = this.f17912u + 1;
        this.f17912u = i;
        if (i == 1 && this.f17911t != 1 && m50705a(true)) {
            m50699b(true);
        }
    }

    /* renamed from: b */
    public boolean m50703b() {
        int i = this.f17912u - 1;
        this.f17912u = i;
        if (i != 0) {
            return false;
        }
        this.f17911t = 0;
        this.f17903c.removeCallbacksAndMessages(null);
        this.f17914w.removeCallbacksAndMessages(null);
        this.f17914w = null;
        this.f17913v.quit();
        this.f17913v = null;
        this.f17915x = null;
        this.f17916y = null;
        this.f17899B = null;
        this.f17900C = null;
        byte[] bArr = this.f17917z;
        if (bArr != null) {
            this.f17904m.mo50655a(bArr);
            this.f17917z = null;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m50704a(byte[] bArr) {
        DrmInitData.SchemeData schemeData = this.f17906o;
        return Arrays.equals(schemeData != null ? schemeData.f17884c : null, bArr);
    }

    /* renamed from: b */
    public boolean m50698b(byte[] bArr) {
        return Arrays.equals(this.f17917z, bArr);
    }

    /* renamed from: a */
    public void m50711a(int i) {
        if (m50691m()) {
            if (i == 1) {
                this.f17911t = 3;
                this.f17905n.mo50686a(this);
            } else if (i == 2) {
                m50699b(false);
            } else if (i == 3) {
                m50692l();
            }
        }
    }

    /* renamed from: c */
    public void m50697c() {
        this.f17900C = this.f17904m.mo50652b();
        this.f17914w.m50689a(0, this.f17900C, true);
    }

    /* renamed from: d */
    public void m50695d() {
        if (m50705a(false)) {
            m50699b(true);
        }
    }

    /* renamed from: a */
    public void m50707a(Exception exc) {
        m50696c(exc);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public final int mo50675e() {
        return this.f17911t;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public final DrmSession.DrmSessionException mo50674f() {
        if (this.f17911t == 1) {
            return this.f17916y;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public final T mo50673g() {
        return this.f17915x;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo50672h() {
        byte[] bArr = this.f17917z;
        if (bArr == null) {
            return null;
        }
        return this.f17904m.mo50647c(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo50671i() {
        return this.f17898A;
    }

    /* renamed from: a */
    private boolean m50705a(boolean z) {
        if (m50691m()) {
            return true;
        }
        try {
            this.f17917z = this.f17904m.mo50660a();
            this.f17915x = this.f17904m.mo50645d(this.f17917z);
            this.f17911t = 3;
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f17905n.mo50686a(this);
                return false;
            }
            m50696c(e);
            return false;
        } catch (Exception e2) {
            m50696c(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m50706a(Object obj, Object obj2) {
        if (obj != this.f17900C) {
            return;
        }
        if (this.f17911t == 2 || m50691m()) {
            this.f17900C = null;
            if (obj2 instanceof Exception) {
                this.f17905n.mo50685a((Exception) obj2);
                return;
            }
            try {
                this.f17904m.mo50650b((byte[]) obj2);
                this.f17905n.mo50687a();
            } catch (Exception e) {
                this.f17905n.mo50685a(e);
            }
        }
    }

    /* renamed from: b */
    private void m50699b(boolean z) {
        int i = this.f17907p;
        if (i == 0 || i == 1) {
            if (this.f17898A == null) {
                m50710a(1, z);
            } else if (this.f17911t == 4 || m50694j()) {
                long k = m50693k();
                if (this.f17907p == 0 && k <= 60) {
                    Log.d(f17894i, "Offline license has expired or will expire soon. Remaining seconds: " + k);
                    m50710a(2, z);
                } else if (k <= 0) {
                    m50696c(new KeysExpiredException());
                } else {
                    this.f17911t = 4;
                    this.f17909r.m50680b();
                }
            }
        } else if (i != 2) {
            if (i == 3 && m50694j()) {
                m50710a(3, z);
            }
        } else if (this.f17898A == null) {
            m50710a(2, z);
        } else if (m50694j()) {
            m50710a(2, z);
        }
    }

    /* renamed from: j */
    private boolean m50694j() {
        try {
            this.f17904m.mo50649b(this.f17917z, this.f17898A);
            return true;
        } catch (Exception e) {
            Log.e(f17894i, "Error trying to restore Widevine keys.", e);
            m50696c(e);
            return false;
        }
    }

    /* renamed from: k */
    private long m50693k() {
        if (!C6011c.f17759bk.equals(this.f17902b)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> a = C6086n.m50621a(this);
        return Math.min(((Long) a.first).longValue(), ((Long) a.second).longValue());
    }

    /* renamed from: a */
    private void m50710a(int i, boolean z) {
        String str;
        byte[] bArr;
        byte[] bArr2 = i == 3 ? this.f17898A : this.f17917z;
        DrmInitData.SchemeData schemeData = this.f17906o;
        String str2 = null;
        if (schemeData != null) {
            byte[] bArr3 = schemeData.f17884c;
            str = this.f17906o.f17883b;
            str2 = this.f17906o.f17882a;
            bArr = bArr3;
        } else {
            bArr = null;
            str = null;
        }
        try {
            this.f17899B = Pair.create(this.f17904m.mo50653a(bArr2, bArr, str, i, this.f17908q), str2);
            this.f17914w.m50689a(1, this.f17899B, z);
        } catch (Exception e) {
            m50701b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m50700b(Object obj, Object obj2) {
        if (obj == this.f17899B && m50691m()) {
            this.f17899B = null;
            if (obj2 instanceof Exception) {
                m50701b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f17907p == 3) {
                    this.f17904m.mo50654a(this.f17898A, bArr);
                    this.f17909r.m50679c();
                    return;
                }
                byte[] a = this.f17904m.mo50654a(this.f17917z, bArr);
                if (!((this.f17907p != 2 && (this.f17907p != 0 || this.f17898A == null)) || a == null || a.length == 0)) {
                    this.f17898A = a;
                }
                this.f17911t = 4;
                this.f17909r.m50684a();
            } catch (Exception e) {
                m50701b(e);
            }
        }
    }

    /* renamed from: l */
    private void m50692l() {
        if (this.f17911t == 4) {
            this.f17911t = 3;
            m50696c(new KeysExpiredException());
        }
    }

    /* renamed from: b */
    private void m50701b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f17905n.mo50686a(this);
        } else {
            m50696c(exc);
        }
    }

    /* renamed from: c */
    private void m50696c(Exception exc) {
        this.f17916y = new DrmSession.DrmSessionException(exc);
        this.f17909r.m50681a(exc);
        if (this.f17911t != 4) {
            this.f17911t = 1;
        }
    }

    /* renamed from: m */
    private boolean m50691m() {
        int i = this.f17911t;
        return i == 3 || i == 4;
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$b */
    /* loaded from: classes4.dex */
    private class HandlerC6056b extends Handler {
        public HandlerC6056b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                C6054b.this.m50706a(obj, obj2);
            } else if (i == 1) {
                C6054b.this.m50700b(obj, obj2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$a */
    /* loaded from: classes4.dex */
    public class HandlerC6055a extends Handler {
        public HandlerC6055a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        void m50689a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e;
            Object obj = message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    e = C6054b.this.f17901a.mo50637a(C6054b.this.f17902b, (AbstractC6068g.AbstractC6076h) obj);
                } else if (i == 1) {
                    Pair pair = (Pair) obj;
                    e = C6054b.this.f17901a.mo50638a(C6054b.this.f17902b, (AbstractC6068g.AbstractC6072d) pair.first, (String) pair.second);
                } else {
                    throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (m50688a(message)) {
                    return;
                }
            }
            C6054b.this.f17903c.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        /* renamed from: a */
        private boolean m50688a(Message message) {
            int i;
            if (!(message.arg1 == 1) || (i = message.arg2 + 1) > C6054b.this.f17910s) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i;
            sendMessageDelayed(obtain, m50690a(i));
            return true;
        }

        /* renamed from: a */
        private long m50690a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
