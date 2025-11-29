package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* renamed from: a */
    public final UUID f14915a;

    /* renamed from: b */
    public final ExoMediaDrm.Provider f14916b;

    /* renamed from: c */
    public final MediaDrmCallback f14917c;

    /* renamed from: d */
    public final HashMap<String, String> f14918d;

    /* renamed from: e */
    public final boolean f14919e;

    /* renamed from: f */
    public final int[] f14920f;

    /* renamed from: g */
    public final boolean f14921g;

    /* renamed from: h */
    public final ProvisioningManagerImpl f14922h;

    /* renamed from: i */
    public final LoadErrorHandlingPolicy f14923i;

    /* renamed from: j */
    public final ReferenceCountListenerImpl f14924j;

    /* renamed from: k */
    public final long f14925k;

    /* renamed from: l */
    public final List<DefaultDrmSession> f14926l;

    /* renamed from: m */
    public final Set<PreacquiredSessionReference> f14927m;

    /* renamed from: n */
    public final Set<DefaultDrmSession> f14928n;

    /* renamed from: o */
    public int f14929o;
    @Nullable

    /* renamed from: p */
    public ExoMediaDrm f14930p;
    @Nullable

    /* renamed from: q */
    public DefaultDrmSession f14931q;
    @Nullable

    /* renamed from: r */
    public DefaultDrmSession f14932r;

    /* renamed from: s */
    public Looper f14933s;

    /* renamed from: t */
    public Handler f14934t;

    /* renamed from: u */
    public int f14935u;
    @Nullable

    /* renamed from: v */
    public byte[] f14936v;
    @Nullable

    /* renamed from: w */
    public volatile MediaDrmHandler f14937w;

    /* loaded from: classes.dex */
    private class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
        public MediaDrmEventListener() {
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener
        /* renamed from: a */
        public void mo29455a(ExoMediaDrm exoMediaDrm, @Nullable byte[] bArr, int i, int i2, @Nullable byte[] bArr2) {
            MediaDrmHandler mediaDrmHandler = DefaultDrmSessionManager.this.f14937w;
            Assertions.m25717a(mediaDrmHandler);
            mediaDrmHandler.obtainMessage(i, bArr).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class MediaDrmHandler extends Handler {
        public MediaDrmHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr != null) {
                for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f14926l) {
                    if (defaultDrmSession.m29552a(bArr)) {
                        defaultDrmSession.m29561a(message.what);
                        return;
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public MissingSchemeDataException(java.util.UUID r3) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                java.lang.String r0 = java.lang.String.valueOf(r3)
                int r0 = r0.length()
                int r0 = r0 + 29
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Media does not support uuid: "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MissingSchemeDataException.<init>(java.util.UUID):void");
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void prepare() {
        int i = this.f14929o;
        this.f14929o = i + 1;
        if (i == 0) {
            if (this.f14930p == null) {
                this.f14930p = this.f14916b.mo29454a(this.f14915a);
                this.f14930p.mo29449a(new MediaDrmEventListener());
            } else if (this.f14925k != -9223372036854775807L) {
                for (int i2 = 0; i2 < this.f14926l.size(); i2++) {
                    this.f14926l.get(i2).mo29463a((DrmSessionEventListener.EventDispatcher) null);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void release() {
        int i = this.f14929o - 1;
        this.f14929o = i;
        if (i == 0) {
            if (this.f14925k != -9223372036854775807L) {
                ArrayList arrayList = new ArrayList(this.f14926l);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((DefaultDrmSession) arrayList.get(i2)).mo29461b((DrmSessionEventListener.EventDispatcher) null);
                }
            }
            m29522b();
            m29536a();
        }
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: d */
        public boolean f14941d;

        /* renamed from: f */
        public boolean f14943f;

        /* renamed from: a */
        public final HashMap<String, String> f14938a = new HashMap<>();

        /* renamed from: b */
        public UUID f14939b = C2980C.f13731d;

        /* renamed from: c */
        public ExoMediaDrm.Provider f14940c = FrameworkMediaDrm.f14984a;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f14944g = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: e */
        public int[] f14942e = new int[0];

        /* renamed from: h */
        public long f14945h = 300000;

        /* renamed from: a */
        public Builder m29508a(UUID uuid, ExoMediaDrm.Provider provider) {
            Assertions.m25717a(uuid);
            this.f14939b = uuid;
            Assertions.m25717a(provider);
            this.f14940c = provider;
            return this;
        }

        /* renamed from: b */
        public Builder m29505b(boolean z) {
            this.f14943f = z;
            return this;
        }

        /* renamed from: a */
        public Builder m29507a(boolean z) {
            this.f14941d = z;
            return this;
        }

        /* renamed from: a */
        public Builder m29506a(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (!(i == 2 || i == 1)) {
                    z = false;
                }
                Assertions.m25714a(z);
            }
            this.f14942e = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: a */
        public DefaultDrmSessionManager m29509a(MediaDrmCallback mediaDrmCallback) {
            return new DefaultDrmSessionManager(this.f14939b, this.f14940c, mediaDrmCallback, this.f14938a, this.f14941d, this.f14942e, this.f14943f, this.f14944g, this.f14945h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {
        @Nullable

        /* renamed from: a */
        public final DrmSessionEventListener.EventDispatcher f14946a;
        @Nullable

        /* renamed from: b */
        public DrmSession f14947b;

        /* renamed from: c */
        public boolean f14948c;

        public PreacquiredSessionReference(@Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
            this.f14946a = eventDispatcher;
        }

        /* renamed from: a */
        public void m29503a(final Format format) {
            Handler handler = DefaultDrmSessionManager.this.f14934t;
            Assertions.m25717a(handler);
            handler.post(new Runnable() { // from class: c.b.a.a.d.d
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.PreacquiredSessionReference.this.m29502b(format);
                }
            });
        }

        /* renamed from: b */
        public /* synthetic */ void m29502b(Format format) {
            if (DefaultDrmSessionManager.this.f14929o != 0 && !this.f14948c) {
                DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
                Looper looper = defaultDrmSessionManager.f14933s;
                Assertions.m25717a(looper);
                this.f14947b = defaultDrmSessionManager.m29532a(looper, this.f14946a, format, false);
                DefaultDrmSessionManager.this.f14927m.add(this);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference
        public void release() {
            Handler handler = DefaultDrmSessionManager.this.f14934t;
            Assertions.m25717a(handler);
            Util.m25347a(handler, new Runnable() { // from class: c.b.a.a.d.e
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.PreacquiredSessionReference.this.m29504a();
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m29504a() {
            if (!this.f14948c) {
                DrmSession drmSession = this.f14947b;
                if (drmSession != null) {
                    drmSession.mo29461b(this.f14946a);
                }
                DefaultDrmSessionManager.this.f14927m.remove(this);
                this.f14948c = true;
            }
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        Assertions.m25717a(uuid);
        Assertions.m25713a(!C2980C.f13729b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f14915a = uuid;
        this.f14916b = provider;
        this.f14917c = mediaDrmCallback;
        this.f14918d = hashMap;
        this.f14919e = z;
        this.f14920f = iArr;
        this.f14921g = z2;
        this.f14923i = loadErrorHandlingPolicy;
        this.f14922h = new ProvisioningManagerImpl(this);
        this.f14924j = new ReferenceCountListenerImpl();
        this.f14935u = 0;
        this.f14926l = new ArrayList();
        this.f14927m = Sets.m17737c();
        this.f14928n = Sets.m17737c();
        this.f14925k = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
        public ReferenceCountListenerImpl() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReferenceCountListener
        /* renamed from: a */
        public void mo29496a(DefaultDrmSession defaultDrmSession, int i) {
            if (DefaultDrmSessionManager.this.f14925k != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f14928n.remove(defaultDrmSession);
                Handler handler = DefaultDrmSessionManager.this.f14934t;
                Assertions.m25717a(handler);
                handler.removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReferenceCountListener
        /* renamed from: b */
        public void mo29495b(final DefaultDrmSession defaultDrmSession, int i) {
            if (i == 1 && DefaultDrmSessionManager.this.f14929o > 0 && DefaultDrmSessionManager.this.f14925k != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f14928n.add(defaultDrmSession);
                Handler handler = DefaultDrmSessionManager.this.f14934t;
                Assertions.m25717a(handler);
                handler.postAtTime(new Runnable() { // from class: c.b.a.a.d.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultDrmSession.this.mo29461b((DrmSessionEventListener.EventDispatcher) null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f14925k);
            } else if (i == 0) {
                DefaultDrmSessionManager.this.f14926l.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f14931q == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f14931q = null;
                }
                if (DefaultDrmSessionManager.this.f14932r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f14932r = null;
                }
                DefaultDrmSessionManager.this.f14922h.m29498b(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f14925k != -9223372036854775807L) {
                    Handler handler2 = DefaultDrmSessionManager.this.f14934t;
                    Assertions.m25717a(handler2);
                    handler2.removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f14928n.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m29536a();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: b */
    public DrmSessionManager.DrmSessionReference mo29466b(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        Assertions.m25710b(this.f14929o > 0);
        m29533a(looper);
        PreacquiredSessionReference preacquiredSessionReference = new PreacquiredSessionReference(eventDispatcher);
        preacquiredSessionReference.m29503a(format);
        return preacquiredSessionReference;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {

        /* renamed from: a */
        public final Set<DefaultDrmSession> f14949a = new HashSet();
        @Nullable

        /* renamed from: b */
        public DefaultDrmSession f14950b;

        public ProvisioningManagerImpl(DefaultDrmSessionManager defaultDrmSessionManager) {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        /* renamed from: a */
        public void mo29500a(DefaultDrmSession defaultDrmSession) {
            this.f14949a.add(defaultDrmSession);
            if (this.f14950b == null) {
                this.f14950b = defaultDrmSession;
                defaultDrmSession.m29541k();
            }
        }

        /* renamed from: b */
        public void m29498b(DefaultDrmSession defaultDrmSession) {
            this.f14949a.remove(defaultDrmSession);
            if (this.f14950b == defaultDrmSession) {
                this.f14950b = null;
                if (!this.f14949a.isEmpty()) {
                    this.f14950b = this.f14949a.iterator().next();
                    this.f14950b.m29541k();
                }
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        /* renamed from: a */
        public void mo29501a() {
            this.f14950b = null;
            ImmutableList a = ImmutableList.m18421a((Collection) this.f14949a);
            this.f14949a.clear();
            UnmodifiableIterator it = a.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m29543i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        /* renamed from: a */
        public void mo29499a(Exception exc) {
            this.f14950b = null;
            ImmutableList a = ImmutableList.m18421a((Collection) this.f14949a);
            this.f14949a.clear();
            UnmodifiableIterator it = a.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m29547c(exc);
            }
        }
    }

    /* renamed from: a */
    public void m29534a(int i, @Nullable byte[] bArr) {
        Assertions.m25710b(this.f14926l.isEmpty());
        if (i == 1 || i == 3) {
            Assertions.m25717a(bArr);
        }
        this.f14935u = i;
        this.f14936v = bArr;
    }

    /* renamed from: b */
    public final void m29521b(Looper looper) {
        if (this.f14937w == null) {
            this.f14937w = new MediaDrmHandler(looper);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    @Nullable
    /* renamed from: a */
    public DrmSession mo29468a(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        Assertions.m25710b(this.f14929o > 0);
        m29533a(looper);
        return m29532a(looper, eventDispatcher, format, true);
    }

    /* renamed from: b */
    public final void m29522b() {
        Iterator it = ImmutableSet.m18364a((Collection) this.f14927m).iterator();
        while (it.hasNext()) {
            ((PreacquiredSessionReference) it.next()).release();
        }
    }

    @Nullable
    /* renamed from: a */
    public final DrmSession m29532a(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format, boolean z) {
        List<DrmInitData.SchemeData> list;
        m29521b(looper);
        DrmInitData drmInitData = format.f13935o;
        if (drmInitData == null) {
            return m29535a(MimeTypes.m25571g(format.f13932l), z);
        }
        DefaultDrmSession defaultDrmSession = null;
        if (this.f14936v == null) {
            Assertions.m25717a(drmInitData);
            list = m29527a(drmInitData, this.f14915a, false);
            if (list.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f14915a);
                Log.m25599a("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (eventDispatcher != null) {
                    eventDispatcher.m29476a(missingSchemeDataException);
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
        } else {
            list = null;
        }
        if (this.f14919e) {
            Iterator<DefaultDrmSession> it = this.f14926l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (Util.m25334a(next.f14886a, list)) {
                    defaultDrmSession = next;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f14932r;
        }
        if (defaultDrmSession == null) {
            defaultDrmSession = m29523a(list, false, eventDispatcher, z);
            if (!this.f14919e) {
                this.f14932r = defaultDrmSession;
            }
            this.f14926l.add(defaultDrmSession);
        } else {
            defaultDrmSession.mo29463a(eventDispatcher);
        }
        return defaultDrmSession;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    @Nullable
    /* renamed from: a */
    public Class<? extends ExoMediaCrypto> mo29467a(Format format) {
        ExoMediaDrm exoMediaDrm = this.f14930p;
        Assertions.m25717a(exoMediaDrm);
        Class<? extends ExoMediaCrypto> b = exoMediaDrm.mo29439b();
        DrmInitData drmInitData = format.f13935o;
        if (drmInitData != null) {
            return m29528a(drmInitData) ? b : UnsupportedMediaCrypto.class;
        }
        if (Util.m25317a(this.f14920f, MimeTypes.m25571g(format.f13932l)) != -1) {
            return b;
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public final DrmSession m29535a(int i, boolean z) {
        ExoMediaDrm exoMediaDrm = this.f14930p;
        Assertions.m25717a(exoMediaDrm);
        ExoMediaDrm exoMediaDrm2 = exoMediaDrm;
        if ((FrameworkMediaCrypto.class.equals(exoMediaDrm2.mo29439b()) && FrameworkMediaCrypto.f14980a) || Util.m25317a(this.f14920f, i) == -1 || UnsupportedMediaCrypto.class.equals(exoMediaDrm2.mo29439b())) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f14931q;
        if (defaultDrmSession == null) {
            DefaultDrmSession a = m29523a((List<DrmInitData.SchemeData>) ImmutableList.m18412o(), true, (DrmSessionEventListener.EventDispatcher) null, z);
            this.f14926l.add(a);
            this.f14931q = a;
        } else {
            defaultDrmSession.mo29463a((DrmSessionEventListener.EventDispatcher) null);
        }
        return this.f14931q;
    }

    /* renamed from: a */
    public final boolean m29528a(DrmInitData drmInitData) {
        if (this.f14936v != null) {
            return true;
        }
        if (m29527a(drmInitData, this.f14915a, true).isEmpty()) {
            if (drmInitData.f14959d != 1 || !drmInitData.m29493a(0).m29485a(C2980C.f13729b)) {
                return false;
            }
            String valueOf = String.valueOf(this.f14915a);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 72);
            sb.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb.append(valueOf);
            Log.m25592d("DefaultDrmSessionMgr", sb.toString());
        }
        String str = drmInitData.f14958c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? Util.f19577a >= 25 : !"cbc1".equals(str) && !"cens".equals(str);
    }

    /* renamed from: a */
    public final synchronized void m29533a(Looper looper) {
        if (this.f14933s == null) {
            this.f14933s = looper;
            this.f14934t = new Handler(looper);
        } else {
            Assertions.m25710b(this.f14933s == looper);
            Assertions.m25717a(this.f14934t);
        }
    }

    /* renamed from: a */
    public final DefaultDrmSession m29523a(@Nullable List<DrmInitData.SchemeData> list, boolean z, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, boolean z2) {
        DefaultDrmSession a = m29524a(list, z, eventDispatcher);
        if (m29526a(a) && !this.f14928n.isEmpty()) {
            Iterator it = ImmutableSet.m18364a((Collection) this.f14928n).iterator();
            while (it.hasNext()) {
                ((DrmSession) it.next()).mo29461b(null);
            }
            m29525a(a, eventDispatcher);
            a = m29524a(list, z, eventDispatcher);
        }
        if (!m29526a(a) || !z2 || this.f14927m.isEmpty()) {
            return a;
        }
        m29522b();
        m29525a(a, eventDispatcher);
        return m29524a(list, z, eventDispatcher);
    }

    /* renamed from: a */
    public static boolean m29526a(DrmSession drmSession) {
        if (drmSession.getState() == 1) {
            if (Util.f19577a < 19) {
                return true;
            }
            DrmSession.DrmSessionException d = drmSession.mo29459d();
            Assertions.m25717a(d);
            if (d.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m29525a(DrmSession drmSession, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
        drmSession.mo29461b(eventDispatcher);
        if (this.f14925k != -9223372036854775807L) {
            drmSession.mo29461b(null);
        }
    }

    /* renamed from: a */
    public final DefaultDrmSession m29524a(@Nullable List<DrmInitData.SchemeData> list, boolean z, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m25717a(this.f14930p);
        UUID uuid = this.f14915a;
        ExoMediaDrm exoMediaDrm = this.f14930p;
        ProvisioningManagerImpl provisioningManagerImpl = this.f14922h;
        ReferenceCountListenerImpl referenceCountListenerImpl = this.f14924j;
        int i = this.f14935u;
        byte[] bArr = this.f14936v;
        HashMap<String, String> hashMap = this.f14918d;
        MediaDrmCallback mediaDrmCallback = this.f14917c;
        Looper looper = this.f14933s;
        Assertions.m25717a(looper);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(uuid, exoMediaDrm, provisioningManagerImpl, referenceCountListenerImpl, list, i, this.f14921g | z, z, bArr, hashMap, mediaDrmCallback, looper, this.f14923i);
        defaultDrmSession.mo29463a(eventDispatcher);
        if (this.f14925k != -9223372036854775807L) {
            defaultDrmSession.mo29463a((DrmSessionEventListener.EventDispatcher) null);
        }
        return defaultDrmSession;
    }

    /* renamed from: a */
    public final void m29536a() {
        if (this.f14930p != null && this.f14929o == 0 && this.f14926l.isEmpty() && this.f14927m.isEmpty()) {
            ExoMediaDrm exoMediaDrm = this.f14930p;
            Assertions.m25717a(exoMediaDrm);
            exoMediaDrm.release();
            this.f14930p = null;
        }
    }

    /* renamed from: a */
    public static List<DrmInitData.SchemeData> m29527a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f14959d);
        for (int i = 0; i < drmInitData.f14959d; i++) {
            DrmInitData.SchemeData a = drmInitData.m29493a(i);
            if ((a.m29485a(uuid) || (C2980C.f13730c.equals(uuid) && a.m29485a(C2980C.f13729b))) && (a.f14964e != null || z)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }
}
