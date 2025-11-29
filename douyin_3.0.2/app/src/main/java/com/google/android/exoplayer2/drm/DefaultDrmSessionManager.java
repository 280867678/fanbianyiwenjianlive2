package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes.dex */
public class DefaultDrmSessionManager<T extends ExoMediaCrypto> implements DefaultDrmSession.AbstractC2123c<T>, DrmSessionManager<T> {

    /* renamed from: a */
    public static final String f13712a = "PRCustomData";

    /* renamed from: b */
    public static final int f13713b = 0;

    /* renamed from: c */
    public static final int f13714c = 1;

    /* renamed from: d */
    public static final int f13715d = 2;

    /* renamed from: e */
    public static final int f13716e = 3;

    /* renamed from: f */
    public static final int f13717f = 3;

    /* renamed from: h */
    private static final String f13718h = "DefaultDrmSessionMgr";

    /* renamed from: g */
    volatile DefaultDrmSessionManager<T>.HandlerC2118c f13719g;

    /* renamed from: i */
    private final UUID f13720i;

    /* renamed from: j */
    private final ExoMediaDrm<T> f13721j;

    /* renamed from: k */
    private final MediaDrmCallback f13722k;

    /* renamed from: l */
    private final HashMap<String, String> f13723l;

    /* renamed from: m */
    private final DefaultDrmSessionEventListener.C2124a f13724m;

    /* renamed from: n */
    private final boolean f13725n;

    /* renamed from: o */
    private final int f13726o;

    /* renamed from: p */
    private final List<DefaultDrmSession<T>> f13727p;

    /* renamed from: q */
    private final List<DefaultDrmSession<T>> f13728q;

    /* renamed from: r */
    private Looper f13729r;

    /* renamed from: s */
    private int f13730s;

    /* renamed from: t */
    private byte[] f13731t;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC2116a extends DefaultDrmSessionEventListener {
    }

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23375a(MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m23376a(lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m23382a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23376a(MediaDrmCallback lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return m23371a(C2061C.f13127bk, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23377a(MediaDrmCallback lVar, String str, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m23378a(lVar, str);
        if (!(handler == null || cVar == null)) {
            a.m23382a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23378a(MediaDrmCallback lVar, String str) throws UnsupportedDrmException {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str)) {
            hashMap = new HashMap();
            hashMap.put(f13712a, str);
        } else {
            hashMap = null;
        }
        return m23371a(C2061C.f13128bl, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23370a(UUID uuid, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> a = m23371a(uuid, lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m23382a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<FrameworkMediaCrypto> m23371a(UUID uuid, MediaDrmCallback lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new DefaultDrmSessionManager<>(uuid, (ExoMediaDrm<FrameworkMediaCrypto>) FrameworkMediaDrm.m23291a(uuid), lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar) {
        this(uuid, gVar, lVar, hashMap);
        if (handler != null && cVar != null) {
            m23382a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap) {
        this(uuid, (ExoMediaDrm) gVar, lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar, boolean z) {
        this(uuid, gVar, lVar, hashMap, z);
        if (handler != null && cVar != null) {
            m23382a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, boolean z) {
        this(uuid, gVar, lVar, hashMap, z, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener cVar, boolean z, int i) {
        this(uuid, gVar, lVar, hashMap, z, i);
        if (handler != null && cVar != null) {
            m23382a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap, boolean z, int i) {
        Assertions.m20406a(uuid);
        Assertions.m20406a(gVar);
        Assertions.m20401a(!C2061C.f13125bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f13720i = uuid;
        this.f13721j = gVar;
        this.f13722k = lVar;
        this.f13723l = hashMap;
        this.f13724m = new DefaultDrmSessionEventListener.C2124a();
        this.f13725n = z;
        this.f13726o = i;
        this.f13730s = 0;
        this.f13727p = new ArrayList();
        this.f13728q = new ArrayList();
        if (z) {
            gVar.mo23293a("sessionSharing", "enable");
        }
        gVar.mo23296a(new C2117b());
    }

    /* renamed from: a */
    public final void m23382a(Handler handler, DefaultDrmSessionEventListener cVar) {
        this.f13724m.m23320a(handler, cVar);
    }

    /* renamed from: a */
    public final void m23379a(DefaultDrmSessionEventListener cVar) {
        this.f13724m.m23319a(cVar);
    }

    /* renamed from: a */
    public final String m23374a(String str) {
        return this.f13721j.mo23294a(str);
    }

    /* renamed from: a */
    public final void m23373a(String str, String str2) {
        this.f13721j.mo23293a(str, str2);
    }

    /* renamed from: b */
    public final byte[] m23368b(String str) {
        return this.f13721j.mo23286b(str);
    }

    /* renamed from: a */
    public final void m23372a(String str, byte[] bArr) {
        this.f13721j.mo23292a(str, bArr);
    }

    /* renamed from: a */
    public void m23383a(int i, byte[] bArr) {
        Assertions.m20400b(this.f13727p.isEmpty());
        if (i == 1 || i == 3) {
            Assertions.m20406a(bArr);
        }
        this.f13730s = i;
        this.f13731t = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public boolean mo23314a(@NonNull DrmInitData drmInitData) {
        if (this.f13731t != null) {
            return true;
        }
        if (m23380a(drmInitData, this.f13720i, true) == null) {
            if (drmInitData.f13735b != 1 || !drmInitData.m23367a(0).m23357a(C2061C.f13125bi)) {
                return false;
            }
            Log.w(f13718h, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f13720i);
        }
        String str = drmInitData.f13734a;
        if (str == null || C2061C.f13120bd.equals(str)) {
            return true;
        }
        return (!C2061C.f13121be.equals(str) && !C2061C.f13123bg.equals(str) && !C2061C.f13122bf.equals(str)) || C2493ab.f18334a >= 25;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public DrmSession<T> mo23315a(Looper looper, DrmInitData drmInitData) {
        DrmInitData.SchemeData schemeData;
        DefaultDrmSession<T> bVar;
        Looper looper2 = this.f13729r;
        Assertions.m20400b(looper2 == null || looper2 == looper);
        if (this.f13727p.isEmpty()) {
            this.f13729r = looper;
            if (this.f13719g == null) {
                this.f13719g = new HandlerC2118c(looper);
            }
        }
        DefaultDrmSession<T> bVar2 = null;
        if (this.f13731t == null) {
            DrmInitData.SchemeData a = m23380a(drmInitData, this.f13720i, false);
            if (a == null) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f13720i);
                this.f13724m.m23318a(missingSchemeDataException);
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
            schemeData = a;
        } else {
            schemeData = null;
        }
        if (this.f13725n) {
            byte[] bArr = schemeData != null ? schemeData.f13740c : null;
            Iterator<DefaultDrmSession<T>> it = this.f13727p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession<T> next = it.next();
                if (next.m23341a(bArr)) {
                    bVar2 = next;
                    break;
                }
            }
        } else if (!this.f13727p.isEmpty()) {
            bVar2 = this.f13727p.get(0);
        }
        if (bVar2 == null) {
            bVar = new DefaultDrmSession<>(this.f13720i, this.f13721j, this, schemeData, this.f13730s, this.f13731t, this.f13723l, this.f13722k, looper, this.f13724m, this.f13726o);
            this.f13727p.add(bVar);
        } else {
            bVar = bVar2;
        }
        bVar.m23349a();
        return bVar;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* renamed from: a */
    public void mo23313a(DrmSession<T> drmSession) {
        if (!(drmSession instanceof ErrorStateDrmSession)) {
            DefaultDrmSession<T> bVar = (DefaultDrmSession) drmSession;
            if (bVar.m23340b()) {
                this.f13727p.remove(bVar);
                if (this.f13728q.size() > 1 && this.f13728q.get(0) == bVar) {
                    this.f13728q.get(1).m23334c();
                }
                this.f13728q.remove(bVar);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2123c
    /* renamed from: a */
    public void mo23323a(DefaultDrmSession<T> bVar) {
        this.f13728q.add(bVar);
        if (this.f13728q.size() == 1) {
            bVar.m23334c();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2123c
    /* renamed from: a */
    public void mo23324a() {
        for (DefaultDrmSession<T> bVar : this.f13728q) {
            bVar.m23332d();
        }
        this.f13728q.clear();
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.AbstractC2123c
    /* renamed from: a */
    public void mo23322a(Exception exc) {
        for (DefaultDrmSession<T> bVar : this.f13728q) {
            bVar.m23344a(exc);
        }
        this.f13728q.clear();
    }

    /* renamed from: a */
    private static DrmInitData.SchemeData m23380a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f13735b);
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= drmInitData.f13735b) {
                break;
            }
            DrmInitData.SchemeData a = drmInitData.m23367a(i);
            if (!a.m23357a(uuid) && (!C2061C.f13126bj.equals(uuid) || !a.m23357a(C2061C.f13125bi))) {
                z2 = false;
            }
            if (z2 && (a.f13740c != null || z)) {
                arrayList.add(a);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (C2061C.f13127bk.equals(uuid)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i2);
                int b = schemeData.m23359a() ? PsshAtomUtil.m22914b(schemeData.f13740c) : -1;
                if (C2493ab.f18334a < 23 && b == 0) {
                    return schemeData;
                }
                if (C2493ab.f18334a >= 23 && b == 1) {
                    return schemeData;
                }
            }
        }
        return (DrmInitData.SchemeData) arrayList.get(0);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$c */
    /* loaded from: classes.dex */
    private class HandlerC2118c extends Handler {
        public HandlerC2118c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (DefaultDrmSession bVar : DefaultDrmSessionManager.this.f13727p) {
                if (bVar.m23335b(bArr)) {
                    bVar.m23348a(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$b */
    /* loaded from: classes.dex */
    private class C2117b implements ExoMediaDrm.AbstractC2135f<T> {
        private C2117b() {
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2135f
        /* renamed from: a */
        public void mo23303a(ExoMediaDrm<? extends T> gVar, byte[] bArr, int i, int i2, byte[] bArr2) {
            if (DefaultDrmSessionManager.this.f13730s == 0) {
                DefaultDrmSessionManager.this.f13719g.obtainMessage(i, bArr).sendToTarget();
            }
        }
    }
}
