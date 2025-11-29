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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.c;
import com.google.android.exoplayer2.drm.f;
import com.google.android.exoplayer2.drm.g;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DefaultDrmSession.java */
@TargetApi(18)
/* loaded from: classes.dex */
public class b<T extends f> implements DrmSession<T> {
    private static final int A = 0;
    private static final int B = 1;
    private static final int C = 60;
    private static final String z = "DefaultDrmSession";
    private final g<T> f;
    private final c<T> g;
    private final DrmInitData.SchemeData h;
    private final int i;
    private final HashMap<String, String> j;
    private final c.a k;
    private final int l;
    final l m;
    final UUID n;
    final b<T>.HandlerC0181b o;
    private int p;
    private int q;
    private HandlerThread r;
    private b<T>.a s;
    private T t;
    private DrmSession.DrmSessionException u;
    private byte[] v;
    private byte[] w;
    private Object x;
    private Object y;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        void a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object e;
            Object obj = message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    e = b.this.m.a(b.this.n, (g.h) obj);
                } else if (i == 1) {
                    Pair pair = (Pair) obj;
                    e = b.this.m.a(b.this.n, (g.d) pair.first, (String) pair.second);
                } else {
                    throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (a(message)) {
                    return;
                }
            }
            b.this.o.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        private boolean a(Message message) {
            int i;
            if (!(message.arg1 == 1) || (i = message.arg2 + 1) > b.this.l) {
                return false;
            }
            Message obtain = Message.obtain(message);
            obtain.arg2 = i;
            sendMessageDelayed(obtain, a(i));
            return true;
        }

        private long a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class HandlerC0181b extends Handler {
        public HandlerC0181b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                b.this.b(obj, obj2);
            } else if (i == 1) {
                b.this.a(obj, obj2);
            }
        }
    }

    /* compiled from: DefaultDrmSession.java */
    /* loaded from: classes.dex */
    public interface c<T extends f> {
        void a();

        void a(b<T> bVar);

        void a(Exception exc);
    }

    public b(UUID uuid, g<T> gVar, c<T> cVar, @Nullable DrmInitData.SchemeData schemeData, int i, @Nullable byte[] bArr, HashMap<String, String> hashMap, l lVar, Looper looper, c.a aVar, int i2) {
        this.n = uuid;
        this.g = cVar;
        this.f = gVar;
        this.i = i;
        this.w = bArr;
        this.h = bArr != null ? null : schemeData;
        this.j = hashMap;
        this.m = lVar;
        this.l = i2;
        this.k = aVar;
        this.p = 2;
        this.o = new HandlerC0181b(looper);
        this.r = new HandlerThread("DrmRequestHandler");
        this.r.start();
        this.s = new a(this.r.getLooper());
    }

    private long i() {
        if (!C.k1.equals(this.n)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> a2 = n.a(this);
        return Math.min(((Long) a2.first).longValue(), ((Long) a2.second).longValue());
    }

    private boolean j() {
        int i = this.p;
        return i == 3 || i == 4;
    }

    private void k() {
        if (this.p == 4) {
            this.p = 3;
            b(new KeysExpiredException());
        }
    }

    private boolean l() {
        try {
            this.f.a(this.v, this.w);
            return true;
        } catch (Exception e) {
            Log.e(z, "Error trying to restore Widevine keys.", e);
            b(e);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public byte[] c() {
        return this.w;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException d() {
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    public void e() {
        int i = this.q + 1;
        this.q = i;
        if (i == 1 && this.p != 1 && b(true)) {
            a(true);
        }
    }

    public void f() {
        if (b(false)) {
            a(true);
        }
    }

    public void g() {
        this.y = this.f.a();
        this.s.a(0, this.y, true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.p;
    }

    public boolean h() {
        int i = this.q - 1;
        this.q = i;
        if (i != 0) {
            return false;
        }
        this.p = 0;
        this.o.removeCallbacksAndMessages(null);
        this.s.removeCallbacksAndMessages(null);
        this.s = null;
        this.r.quit();
        this.r = null;
        this.t = null;
        this.u = null;
        this.x = null;
        this.y = null;
        byte[] bArr = this.v;
        if (bArr != null) {
            this.f.c(bArr);
            this.v = null;
        }
        return true;
    }

    private void c(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.g.a(this);
        } else {
            b(exc);
        }
    }

    public boolean b(byte[] bArr) {
        return Arrays.equals(this.v, bArr);
    }

    public boolean a(byte[] bArr) {
        DrmInitData.SchemeData schemeData = this.h;
        return Arrays.equals(schemeData != null ? schemeData.s0 : null, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final T b() {
        return this.t;
    }

    private boolean b(boolean z2) {
        if (j()) {
            return true;
        }
        try {
            this.v = this.f.b();
            this.t = this.f.b(this.v);
            this.p = 3;
            return true;
        } catch (NotProvisionedException e) {
            if (z2) {
                this.g.a(this);
                return false;
            }
            b(e);
            return false;
        } catch (Exception e2) {
            b(e2);
            return false;
        }
    }

    public void a(int i) {
        if (j()) {
            if (i == 1) {
                this.p = 3;
                this.g.a(this);
            } else if (i == 2) {
                a(false);
            } else if (i == 3) {
                k();
            }
        }
    }

    public void a(Exception exc) {
        b(exc);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map<String, String> a() {
        byte[] bArr = this.v;
        if (bArr == null) {
            return null;
        }
        return this.f.a(bArr);
    }

    private void a(boolean z2) {
        int i = this.i;
        if (i == 0 || i == 1) {
            if (this.w == null) {
                a(1, z2);
            } else if (this.p == 4 || l()) {
                long i2 = i();
                if (this.i == 0 && i2 <= 60) {
                    Log.d(z, "Offline license has expired or will expire soon. Remaining seconds: " + i2);
                    a(2, z2);
                } else if (i2 <= 0) {
                    b(new KeysExpiredException());
                } else {
                    this.p = 4;
                    this.k.c();
                }
            }
        } else if (i != 2) {
            if (i == 3 && l()) {
                a(3, z2);
            }
        } else if (this.w == null) {
            a(2, z2);
        } else if (l()) {
            a(2, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Object obj, Object obj2) {
        if (obj != this.y) {
            return;
        }
        if (this.p == 2 || j()) {
            this.y = null;
            if (obj2 instanceof Exception) {
                this.g.a((Exception) obj2);
                return;
            }
            try {
                this.f.d((byte[]) obj2);
                this.g.a();
            } catch (Exception e) {
                this.g.a(e);
            }
        }
    }

    private void b(Exception exc) {
        this.u = new DrmSession.DrmSessionException(exc);
        this.k.a(exc);
        if (this.p != 4) {
            this.p = 1;
        }
    }

    private void a(int i, boolean z2) {
        String str;
        byte[] bArr;
        byte[] bArr2 = i == 3 ? this.w : this.v;
        DrmInitData.SchemeData schemeData = this.h;
        String str2 = null;
        if (schemeData != null) {
            byte[] bArr3 = schemeData.s0;
            String str3 = schemeData.r0;
            str2 = schemeData.q0;
            str = str3;
            bArr = bArr3;
        } else {
            bArr = null;
            str = null;
        }
        try {
            this.x = Pair.create(this.f.a(bArr2, bArr, str, i, this.j), str2);
            this.s.a(1, this.x, z2);
        } catch (Exception e) {
            c(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object obj, Object obj2) {
        if (obj == this.x && j()) {
            this.x = null;
            if (obj2 instanceof Exception) {
                c((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.i == 3) {
                    this.f.b(this.w, bArr);
                    this.k.b();
                    return;
                }
                byte[] b2 = this.f.b(this.v, bArr);
                if (!((this.i != 2 && (this.i != 0 || this.w == null)) || b2 == null || b2.length == 0)) {
                    this.w = b2;
                }
                this.p = 4;
                this.k.a();
            } catch (Exception e) {
                c(e);
            }
        }
    }
}
