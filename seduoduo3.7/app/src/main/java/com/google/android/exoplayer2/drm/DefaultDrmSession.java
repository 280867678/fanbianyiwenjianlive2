package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.CopyOnWriteMultiset;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p013c.p017b.p018a.p019a.p023d.C0853a;
import p013c.p017b.p018a.p019a.p023d.C0868p;
import p013c.p017b.p018a.p019a.p023d.C0869q;

/* loaded from: classes.dex */
public class DefaultDrmSession implements DrmSession {
    @Nullable

    /* renamed from: a */
    public final List<DrmInitData.SchemeData> f14886a;

    /* renamed from: b */
    public final ExoMediaDrm f14887b;

    /* renamed from: c */
    public final ProvisioningManager f14888c;

    /* renamed from: d */
    public final ReferenceCountListener f14889d;

    /* renamed from: e */
    public final int f14890e;

    /* renamed from: f */
    public final boolean f14891f;

    /* renamed from: g */
    public final boolean f14892g;

    /* renamed from: h */
    public final HashMap<String, String> f14893h;

    /* renamed from: i */
    public final CopyOnWriteMultiset<DrmSessionEventListener.EventDispatcher> f14894i;

    /* renamed from: j */
    public final LoadErrorHandlingPolicy f14895j;

    /* renamed from: k */
    public final MediaDrmCallback f14896k;

    /* renamed from: l */
    public final UUID f14897l;

    /* renamed from: m */
    public final ResponseHandler f14898m;

    /* renamed from: n */
    public int f14899n;

    /* renamed from: o */
    public int f14900o;
    @Nullable

    /* renamed from: p */
    public HandlerThread f14901p;
    @Nullable

    /* renamed from: q */
    public RequestHandler f14902q;
    @Nullable

    /* renamed from: r */
    public ExoMediaCrypto f14903r;
    @Nullable

    /* renamed from: s */
    public DrmSession.DrmSessionException f14904s;
    @Nullable

    /* renamed from: t */
    public byte[] f14905t;

    /* renamed from: u */
    public byte[] f14906u;
    @Nullable

    /* renamed from: v */
    public ExoMediaDrm.KeyRequest f14907v;
    @Nullable

    /* renamed from: w */
    public ExoMediaDrm.ProvisionRequest f14908w;

    /* loaded from: classes.dex */
    public interface ProvisioningManager {
        /* renamed from: a */
        void mo29501a();

        /* renamed from: a */
        void mo29500a(DefaultDrmSession defaultDrmSession);

        /* renamed from: a */
        void mo29499a(Exception exc);
    }

    /* loaded from: classes.dex */
    public interface ReferenceCountListener {
        /* renamed from: a */
        void mo29496a(DefaultDrmSession defaultDrmSession, int i);

        /* renamed from: b */
        void mo29495b(DefaultDrmSession defaultDrmSession, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class RequestTask {

        /* renamed from: a */
        public final long f14910a;

        /* renamed from: b */
        public final boolean f14911b;

        /* renamed from: c */
        public final long f14912c;

        /* renamed from: d */
        public final Object f14913d;

        /* renamed from: e */
        public int f14914e;

        public RequestTask(long j, boolean z, long j2, Object obj) {
            this.f14910a = j;
            this.f14911b = z;
            this.f14912c = j2;
            this.f14913d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    private class ResponseHandler extends Handler {
        public ResponseHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.m29548b(obj, obj2);
            } else if (i == 1) {
                DefaultDrmSession.this.m29554a(obj, obj2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@Nullable Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, @Nullable List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, @Nullable byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        if (i == 1 || i == 3) {
            Assertions.m25717a(bArr);
        }
        this.f14897l = uuid;
        this.f14888c = provisioningManager;
        this.f14889d = referenceCountListener;
        this.f14887b = exoMediaDrm;
        this.f14890e = i;
        this.f14891f = z;
        this.f14892g = z2;
        if (bArr != null) {
            this.f14906u = bArr;
            this.f14886a = null;
        } else {
            Assertions.m25717a(list);
            this.f14886a = Collections.unmodifiableList(list);
        }
        this.f14893h = hashMap;
        this.f14896k = mediaDrmCallback;
        this.f14894i = new CopyOnWriteMultiset<>();
        this.f14895j = loadErrorHandlingPolicy;
        this.f14899n = 2;
        this.f14898m = new ResponseHandler(looper);
    }

    /* renamed from: c */
    public void m29547c(Exception exc) {
        m29556a(exc);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    /* renamed from: d */
    public final DrmSession.DrmSessionException mo29459d() {
        if (this.f14899n == 1) {
            return this.f14904s;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    /* renamed from: e */
    public Map<String, String> mo29458e() {
        byte[] bArr = this.f14905t;
        if (bArr == null) {
            return null;
        }
        return this.f14887b.mo29442a(bArr);
    }

    /* renamed from: f */
    public final long m29546f() {
        if (!C2980C.f13731d.equals(this.f14897l)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> a = WidevineUtil.m29421a(this);
        Assertions.m25717a(a);
        Pair<Long, Long> pair = a;
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* renamed from: g */
    public final boolean m29545g() {
        int i = this.f14899n;
        return i == 3 || i == 4;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f14899n;
    }

    /* renamed from: h */
    public final void m29544h() {
        if (this.f14890e == 0 && this.f14899n == 4) {
            Util.m25335a(this.f14905t);
            m29553a(false);
        }
    }

    /* renamed from: i */
    public void m29543i() {
        if (m29542j()) {
            m29553a(true);
        }
    }

    /* renamed from: j */
    public final boolean m29542j() {
        if (m29545g()) {
            return true;
        }
        try {
            this.f14905t = this.f14887b.mo29431d();
            this.f14903r = this.f14887b.mo29436b(this.f14905t);
            this.f14899n = 3;
            final int i = this.f14899n;
            m29557a(new Consumer() { // from class: c.b.a.a.d.b
                @Override // com.google.android.exoplayer2.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).m29482a(i);
                }
            });
            Assertions.m25717a(this.f14905t);
            return true;
        } catch (NotProvisionedException unused) {
            this.f14888c.mo29500a(this);
            return false;
        } catch (Exception e) {
            m29556a(e);
            return false;
        }
    }

    /* renamed from: k */
    public void m29541k() {
        this.f14908w = this.f14887b.mo29434c();
        RequestHandler requestHandler = this.f14902q;
        Util.m25335a(requestHandler);
        ExoMediaDrm.ProvisionRequest provisionRequest = this.f14908w;
        Assertions.m25717a(provisionRequest);
        requestHandler.m29538a(0, provisionRequest, true);
    }

    /* renamed from: l */
    public final boolean m29540l() {
        try {
            this.f14887b.mo29440a(this.f14905t, this.f14906u);
            return true;
        } catch (Exception e) {
            m29556a(e);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: b */
    public boolean mo29462b() {
        return this.f14891f;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    /* renamed from: c */
    public final ExoMediaCrypto mo29460c() {
        return this.f14903r;
    }

    /* renamed from: a */
    public boolean m29552a(byte[] bArr) {
        return Arrays.equals(this.f14905t, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: b */
    public void mo29461b(@Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m25710b(this.f14900o > 0);
        int i = this.f14900o - 1;
        this.f14900o = i;
        if (i == 0) {
            this.f14899n = 0;
            ResponseHandler responseHandler = this.f14898m;
            Util.m25335a(responseHandler);
            responseHandler.removeCallbacksAndMessages(null);
            RequestHandler requestHandler = this.f14902q;
            Util.m25335a(requestHandler);
            requestHandler.m29539a();
            this.f14902q = null;
            HandlerThread handlerThread = this.f14901p;
            Util.m25335a(handlerThread);
            handlerThread.quit();
            this.f14901p = null;
            this.f14903r = null;
            this.f14904s = null;
            this.f14907v = null;
            this.f14908w = null;
            byte[] bArr = this.f14905t;
            if (bArr != null) {
                this.f14887b.mo29430d(bArr);
                this.f14905t = null;
            }
        }
        if (eventDispatcher != null) {
            this.f14894i.remove(eventDispatcher);
            if (this.f14894i.m25684a(eventDispatcher) == 0) {
                eventDispatcher.m29471d();
            }
        }
        this.f14889d.mo29495b(this, this.f14900o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class RequestHandler extends Handler {

        /* renamed from: a */
        public boolean f14909a;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m29538a(int i, Object obj, boolean z) {
            obtainMessage(i, new RequestTask(LoadEventInfo.m28208a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, java.lang.Exception] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    bArr = DefaultDrmSession.this.f14896k.mo29423a(DefaultDrmSession.this.f14897l, (ExoMediaDrm.ProvisionRequest) requestTask.f14913d);
                } else if (i == 1) {
                    bArr = DefaultDrmSession.this.f14896k.mo29424a(DefaultDrmSession.this.f14897l, (ExoMediaDrm.KeyRequest) requestTask.f14913d);
                } else {
                    throw new RuntimeException();
                }
            } catch (MediaDrmCallbackException e) {
                boolean a = m29537a(message, e);
                bArr = e;
                if (a) {
                    return;
                }
            } catch (Exception e2) {
                Log.m25595b("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                bArr = e2;
            }
            DefaultDrmSession.this.f14895j.mo25943a(requestTask.f14910a);
            synchronized (this) {
                if (!this.f14909a) {
                    DefaultDrmSession.this.f14898m.obtainMessage(message.what, Pair.create(requestTask.f14913d, bArr)).sendToTarget();
                }
            }
        }

        /* renamed from: a */
        public final boolean m29537a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            IOException iOException;
            RequestTask requestTask = (RequestTask) message.obj;
            if (!requestTask.f14911b) {
                return false;
            }
            requestTask.f14914e++;
            if (requestTask.f14914e > DefaultDrmSession.this.f14895j.mo25944a(3)) {
                return false;
            }
            LoadEventInfo loadEventInfo = new LoadEventInfo(requestTask.f14910a, mediaDrmCallbackException.f14993a, mediaDrmCallbackException.f14994b, mediaDrmCallbackException.f14995c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - requestTask.f14912c, mediaDrmCallbackException.f14996d);
            MediaLoadData mediaLoadData = new MediaLoadData(3);
            if (mediaDrmCallbackException.getCause() instanceof IOException) {
                iOException = (IOException) mediaDrmCallbackException.getCause();
            } else {
                iOException = new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause());
            }
            long a = DefaultDrmSession.this.f14895j.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, mediaLoadData, iOException, requestTask.f14914e));
            if (a == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f14909a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), a);
                return true;
            }
        }

        /* renamed from: a */
        public synchronized void m29539a() {
            removeCallbacksAndMessages(null);
            this.f14909a = true;
        }
    }

    /* renamed from: a */
    public void m29561a(int i) {
        if (i == 2) {
            m29544h();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: a */
    public final UUID mo29464a() {
        return this.f14897l;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: a */
    public void mo29463a(@Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
        boolean z = false;
        Assertions.m25710b(this.f14900o >= 0);
        if (eventDispatcher != null) {
            this.f14894i.add(eventDispatcher);
        }
        int i = this.f14900o + 1;
        this.f14900o = i;
        if (i == 1) {
            if (this.f14899n == 2) {
                z = true;
            }
            Assertions.m25710b(z);
            this.f14901p = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f14901p.start();
            this.f14902q = new RequestHandler(this.f14901p.getLooper());
            if (m29542j()) {
                m29553a(true);
            }
        } else if (eventDispatcher != null && m29545g() && this.f14894i.m25684a(eventDispatcher) == 1) {
            eventDispatcher.m29482a(this.f14899n);
        }
        this.f14889d.mo29496a(this, this.f14900o);
    }

    /* renamed from: a */
    public final void m29553a(boolean z) {
        if (!this.f14892g) {
            byte[] bArr = this.f14905t;
            Util.m25335a(bArr);
            byte[] bArr2 = bArr;
            int i = this.f14890e;
            if (i == 0 || i == 1) {
                if (this.f14906u == null) {
                    m29551a(bArr2, 1, z);
                } else if (this.f14899n == 4 || m29540l()) {
                    long f = m29546f();
                    if (this.f14890e == 0 && f <= 60) {
                        StringBuilder sb = new StringBuilder(88);
                        sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
                        sb.append(f);
                        Log.m25600a("DefaultDrmSession", sb.toString());
                        m29551a(bArr2, 2, z);
                    } else if (f <= 0) {
                        m29556a(new KeysExpiredException());
                    } else {
                        this.f14899n = 4;
                        m29557a(C0868p.f6752a);
                    }
                }
            } else if (i != 2) {
                if (i == 3) {
                    Assertions.m25717a(this.f14906u);
                    Assertions.m25717a(this.f14905t);
                    m29551a(this.f14906u, 3, z);
                }
            } else if (this.f14906u == null || m29540l()) {
                m29551a(bArr2, 2, z);
            }
        }
    }

    /* renamed from: b */
    public final void m29548b(Object obj, Object obj2) {
        if (obj != this.f14908w) {
            return;
        }
        if (this.f14899n == 2 || m29545g()) {
            this.f14908w = null;
            if (obj2 instanceof Exception) {
                this.f14888c.mo29499a((Exception) obj2);
                return;
            }
            try {
                this.f14887b.mo29432c((byte[]) obj2);
                this.f14888c.mo29501a();
            } catch (Exception e) {
                this.f14888c.mo29499a(e);
            }
        }
    }

    /* renamed from: b */
    public final void m29549b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f14888c.mo29500a(this);
        } else {
            m29556a(exc);
        }
    }

    /* renamed from: a */
    public final void m29551a(byte[] bArr, int i, boolean z) {
        try {
            this.f14907v = this.f14887b.mo29441a(bArr, this.f14886a, i, this.f14893h);
            RequestHandler requestHandler = this.f14902q;
            Util.m25335a(requestHandler);
            ExoMediaDrm.KeyRequest keyRequest = this.f14907v;
            Assertions.m25717a(keyRequest);
            requestHandler.m29538a(1, keyRequest, z);
        } catch (Exception e) {
            m29549b(e);
        }
    }

    /* renamed from: a */
    public final void m29554a(Object obj, Object obj2) {
        if (obj == this.f14907v && m29545g()) {
            this.f14907v = null;
            if (obj2 instanceof Exception) {
                m29549b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f14890e == 3) {
                    ExoMediaDrm exoMediaDrm = this.f14887b;
                    byte[] bArr2 = this.f14906u;
                    Util.m25335a(bArr2);
                    exoMediaDrm.mo29435b(bArr2, bArr);
                    m29557a(C0869q.f6753a);
                    return;
                }
                byte[] b = this.f14887b.mo29435b(this.f14905t, bArr);
                if (!((this.f14890e != 2 && (this.f14890e != 0 || this.f14906u == null)) || b == null || b.length == 0)) {
                    this.f14906u = b;
                }
                this.f14899n = 4;
                m29557a(C0853a.f6727a);
            } catch (Exception e) {
                m29549b(e);
            }
        }
    }

    /* renamed from: a */
    public final void m29556a(final Exception exc) {
        this.f14904s = new DrmSession.DrmSessionException(exc);
        Log.m25599a("DefaultDrmSession", "DRM session error", exc);
        m29557a(new Consumer() { // from class: c.b.a.a.d.c
            @Override // com.google.android.exoplayer2.util.Consumer
            public final void accept(Object obj) {
                ((DrmSessionEventListener.EventDispatcher) obj).m29476a(exc);
            }
        });
        if (this.f14899n != 4) {
            this.f14899n = 1;
        }
    }

    /* renamed from: a */
    public final void m29557a(Consumer<DrmSessionEventListener.EventDispatcher> consumer) {
        for (DrmSessionEventListener.EventDispatcher eventDispatcher : this.f14894i.m25683f()) {
            consumer.accept(eventDispatcher);
        }
    }
}
