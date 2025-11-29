package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes.dex */
public class DefaultDrmSessionManager<T extends ExoMediaCrypto> implements DefaultDrmSession.AbstractC2485c<T>, DrmSessionManager<T> {

    /* renamed from: a */
    public static final String f15738a = "PRCustomData";

    /* renamed from: b */
    public static final int f15739b = 0;

    /* renamed from: c */
    public static final int f15740c = 1;

    /* renamed from: d */
    public static final int f15741d = 2;

    /* renamed from: e */
    public static final int f15742e = 3;

    /* renamed from: f */
    public static final int f15743f = 3;

    /* renamed from: h */
    private static final String f15744h = "DefaultDrmSessionMgr";

    /* renamed from: g */
    volatile DefaultDrmSessionManager<T>.HandlerC2480c f15745g;

    /* renamed from: i */
    private final UUID f15746i;

    /* renamed from: j */
    private final ExoMediaDrm<T> f15747j;

    /* renamed from: k */
    private final MediaDrmCallback f15748k;

    /* renamed from: l */
    private final HashMap<String, String> f15749l;

    /* renamed from: m */
    private final DefaultDrmSessionEventListener.C2486a f15750m;

    /* renamed from: n */
    private final boolean f15751n;

    /* renamed from: o */
    private final int f15752o;

    /* renamed from: p */
    private final List<DefaultDrmSession<T>> f15753p;

    /* renamed from: q */
    private final List<DefaultDrmSession<T>> f15754q;

    /* renamed from: r */
    private Looper f15755r;

    /* renamed from: s */
    private int f15756s;

    /* renamed from: t */
    private byte[] f15757t;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC2478a extends DefaultDrmSessionEventListener {
    }

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25960a(MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m25961a(lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m25967a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25961a(MediaDrmCallback lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return m25956a(C2423C.f15153bk, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25962a(MediaDrmCallback lVar, String str, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m25963a(lVar, str);
        if (!(handler == null || cVar == null)) {
            a.m25967a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25963a(MediaDrmCallback lVar, String str) throws UnsupportedDrmException {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str)) {
            hashMap = new HashMap();
            hashMap.put(f15738a, str);
        } else {
            hashMap = null;
        }
        return m25956a(C2423C.f15154bl, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25955a(UUID uuid, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m25956a(uuid, lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m25967a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m25956a(UUID uuid, MediaDrmCallback lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new DefaultDrmSessionManager<>(uuid, (ExoMediaDrm<FrameworkMediaCrypto>) FrameworkMediaDrm.m25876a(uuid), lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) {
        this(uuid, gVar, lVar, hashMap);
        if (handler != null && cVar != null) {
            m25967a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap) {
        this(uuid, (ExoMediaDrm) gVar, lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar, boolean z) {
        this(uuid, gVar, lVar, hashMap, z);
        if (handler != null && cVar != null) {
            m25967a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, boolean z) {
        this(uuid, gVar, lVar, hashMap, z, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar, boolean z, int i) {
        this(uuid, gVar, lVar, hashMap, z, i);
        if (handler != null && cVar != null) {
            m25967a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, boolean z, int i) {
        Assertions.m22991a(uuid);
        Assertions.m22991a(gVar);
        Assertions.m22986a(!C2423C.f15151bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f15746i = uuid;
        this.f15747j = gVar;
        this.f15748k = lVar;
        this.f15749l = hashMap;
        this.f15750m = new DefaultDrmSessionEventListener.C2486a();
        this.f15751n = z;
        this.f15752o = i;
        this.f15756s = 0;
        this.f15753p = new ArrayList();
        this.f15754q = new ArrayList();
        if (z) {
            gVar.mo25878a("sessionSharing", "enable");
        }
        gVar.mo25881a(new C2479b());
    }

    /* renamed from: a */
    public final void m25967a(Handler handler, DefaultDrmSessionEventListener cVar) {
        this.f15750m.m25905a(handler, cVar);
    }

    /* renamed from: a */
    public final void m25964a(DefaultDrmSessionEventListener cVar) {
        this.f15750m.m25904a(cVar);
    }

    /* renamed from: a */
    public final String m25959a(String str) {
        return this.f15747j.mo25879a(str);
    }

    /* renamed from: a */
    public final void m25958a(String str, String str2) {
        this.f15747j.mo25878a(str, str2);
    }

    /* renamed from: b */
    public final byte[] m25953b(String str) {
        return this.f15747j.mo25871b(str);
    }

    /* renamed from: a */
    public final void m25957a(String str, byte[] bArr) {
        this.f15747j.mo25877a(str, bArr);
    }

    /* renamed from: a */
    public void m25968a(int i, byte[] bArr) {
        Assertions.m22985b(this.f15753p.isEmpty());
        if (i == 1 || i == 3) {
            Assertions.m22991a(bArr);
        }
        this.f15756s = i;
        this.f15757t = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public boolean mo25899a(@NonNull DrmInitData drmInitData) {
        if (this.f15757t != null) {
            return true;
        }
        if (m25965a(drmInitData, this.f15746i, true) == null) {
            if (drmInitData.f15761b != 1 || !drmInitData.m25952a(0).m25942a(C2423C.f15151bi)) {
                return false;
            }
            Log.w(f15744h, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f15746i);
        }
        String str = drmInitData.f15760a;
        if (str == null || C2423C.f15146bd.equals(str)) {
            return true;
        }
        return (!C2423C.f15147be.equals(str) && !C2423C.f15149bg.equals(str) && !C2423C.f15148bf.equals(str)) || C2855ab.f20360a >= 25;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public DrmSession<T> mo25900a(Looper looper, DrmInitData drmInitData) {
        DrmInitData.SchemeData schemeData;
        DefaultDrmSession<T> bVar;
        Looper looper2 = this.f15755r;
        Assertions.m22985b(looper2 == null || looper2 == looper);
        if (this.f15753p.isEmpty()) {
            this.f15755r = looper;
            if (this.f15745g == null) {
                this.f15745g = new HandlerC2480c(looper);
            }
        }
        DefaultDrmSession<T> bVar2 = null;
        if (this.f15757t == null) {
            DrmInitData.SchemeData a = m25965a(drmInitData, this.f15746i, false);
            if (a == null) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f15746i);
                this.f15750m.m25903a(missingSchemeDataException);
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
            schemeData = a;
        } else {
            schemeData = null;
        }
        if (this.f15751n) {
            byte[] bArr = schemeData != null ? schemeData.f15766c : null;
            Iterator<DefaultDrmSession<T>> it = this.f15753p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession<T> next = it.next();
                if (next.m25926a(bArr)) {
                    bVar2 = next;
                    break;
                }
            }
        } else if (!this.f15753p.isEmpty()) {
            bVar2 = this.f15753p.get(0);
        }
        if (bVar2 == null) {
            bVar = new DefaultDrmSession<>(this.f15746i, this.f15747j, this, schemeData, this.f15756s, this.f15757t, this.f15749l, this.f15748k, looper, this.f15750m, this.f15752o);
            this.f15753p.add(bVar);
        } else {
            bVar = bVar2;
        }
        bVar.m25934a();
        return bVar;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public void mo25898a(DrmSession<T> drmSession) {
        if (!(drmSession instanceof ErrorStateDrmSession)) {
            DefaultDrmSession<T> bVar = (DefaultDrmSession) drmSession;
            if (bVar.m25925b()) {
                this.f15753p.remove(bVar);
                if (this.f15754q.size() > 1 && this.f15754q.get(0) == bVar) {
                    this.f15754q.get(1).m25919c();
                }
                this.f15754q.remove(bVar);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2485c
    /* renamed from: a */
    public void mo25908a(DefaultDrmSession<T> bVar) {
        this.f15754q.add(bVar);
        if (this.f15754q.size() == 1) {
            bVar.m25919c();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2485c
    /* renamed from: a */
    public void mo25909a() {
        for (DefaultDrmSession<T> bVar : this.f15754q) {
            bVar.m25917d();
        }
        this.f15754q.clear();
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2485c
    /* renamed from: a */
    public void mo25907a(Exception exc) {
        for (DefaultDrmSession<T> bVar : this.f15754q) {
            bVar.m25929a(exc);
        }
        this.f15754q.clear();
    }

    /* renamed from: a */
    private static DrmInitData.SchemeData m25965a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f15761b);
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= drmInitData.f15761b) {
                break;
            }
            DrmInitData.SchemeData a = drmInitData.m25952a(i);
            if (!a.m25942a(uuid) && (!C2423C.f15152bj.equals(uuid) || !a.m25942a(C2423C.f15151bi))) {
                z2 = false;
            }
            if (z2 && (a.f15766c != null || z)) {
                arrayList.add(a);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (C2423C.f15153bk.equals(uuid)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i2);
                int b = schemeData.m25944a() ? PsshAtomUtil.m25499b(schemeData.f15766c) : -1;
                if (C2855ab.f20360a < 23 && b == 0) {
                    return schemeData;
                }
                if (C2855ab.f20360a >= 23 && b == 1) {
                    return schemeData;
                }
            }
        }
        return (DrmInitData.SchemeData) arrayList.get(0);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$c */
    /* loaded from: classes.dex */
    private class HandlerC2480c extends Handler {
        public HandlerC2480c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (DefaultDrmSession bVar : DefaultDrmSessionManager.this.f15753p) {
                if (bVar.m25920b(bArr)) {
                    bVar.m25933a(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$b */
    /* loaded from: classes.dex */
    private class C2479b implements ExoMediaDrm.AbstractC2497f<T> {
        private C2479b() {
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2497f
        /* renamed from: a */
        public void mo25888a(ExoMediaDrm<? extends T> gVar, byte[] bArr, int i, int i2, byte[] bArr2) {
            if (DefaultDrmSessionManager.this.f15756s == 0) {
                DefaultDrmSessionManager.this.f15745g.obtainMessage(i, bArr).sendToTarget();
            }
        }
    }
}
