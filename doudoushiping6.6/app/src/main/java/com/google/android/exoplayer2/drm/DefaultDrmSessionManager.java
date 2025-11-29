package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.AbstractC6058c;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import com.google.android.exoplayer2.drm.AbstractC6068g;
import com.google.android.exoplayer2.drm.C6054b;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.extractor.mp4.C6225g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes4.dex */
public class DefaultDrmSessionManager<T extends AbstractC6067f> implements C6054b.AbstractC6057c<T>, AbstractC6065d<T> {

    /* renamed from: a */
    public static final String f17856a = "PRCustomData";

    /* renamed from: b */
    public static final int f17857b = 0;

    /* renamed from: c */
    public static final int f17858c = 1;

    /* renamed from: d */
    public static final int f17859d = 2;

    /* renamed from: e */
    public static final int f17860e = 3;

    /* renamed from: f */
    public static final int f17861f = 3;

    /* renamed from: h */
    private static final String f17862h = "DefaultDrmSessionMgr";

    /* renamed from: g */
    volatile DefaultDrmSessionManager<T>.HandlerC6047c f17863g;

    /* renamed from: i */
    private final UUID f17864i;

    /* renamed from: j */
    private final AbstractC6068g<T> f17865j;

    /* renamed from: k */
    private final AbstractC6083l f17866k;

    /* renamed from: l */
    private final HashMap<String, String> f17867l;

    /* renamed from: m */
    private final AbstractC6058c.C6059a f17868m;

    /* renamed from: n */
    private final boolean f17869n;

    /* renamed from: o */
    private final int f17870o;

    /* renamed from: p */
    private final List<C6054b<T>> f17871p;

    /* renamed from: q */
    private final List<C6054b<T>> f17872q;

    /* renamed from: r */
    private Looper f17873r;

    /* renamed from: s */
    private int f17874s;

    /* renamed from: t */
    private byte[] f17875t;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6045a extends AbstractC6058c {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC6048d {
    }

    /* loaded from: classes4.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50738a(AbstractC6083l lVar, HashMap<String, String> hashMap, Handler handler, AbstractC6058c cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<C6077h> a = m50739a(lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m50745a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50739a(AbstractC6083l lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return m50734a(C6011c.f17759bk, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50740a(AbstractC6083l lVar, String str, Handler handler, AbstractC6058c cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<C6077h> a = m50741a(lVar, str);
        if (!(handler == null || cVar == null)) {
            a.m50745a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50741a(AbstractC6083l lVar, String str) throws UnsupportedDrmException {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str)) {
            hashMap = new HashMap();
            hashMap.put(f17856a, str);
        } else {
            hashMap = null;
        }
        return m50734a(C6011c.f17760bl, lVar, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50733a(UUID uuid, AbstractC6083l lVar, HashMap<String, String> hashMap, Handler handler, AbstractC6058c cVar) throws UnsupportedDrmException {
        DefaultDrmSessionManager<C6077h> a = m50734a(uuid, lVar, hashMap);
        if (!(handler == null || cVar == null)) {
            a.m50745a(handler, cVar);
        }
        return a;
    }

    /* renamed from: a */
    public static DefaultDrmSessionManager<C6077h> m50734a(UUID uuid, AbstractC6083l lVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new DefaultDrmSessionManager<>(uuid, (AbstractC6068g<C6077h>) C6078i.m50656a(uuid), lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap, Handler handler, AbstractC6058c cVar) {
        this(uuid, gVar, lVar, hashMap);
        if (handler != null && cVar != null) {
            m50745a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap) {
        this(uuid, (AbstractC6068g) gVar, lVar, hashMap, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap, Handler handler, AbstractC6058c cVar, boolean z) {
        this(uuid, gVar, lVar, hashMap, z);
        if (handler != null && cVar != null) {
            m50745a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap, boolean z) {
        this(uuid, gVar, lVar, hashMap, z, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap, Handler handler, AbstractC6058c cVar, boolean z, int i) {
        this(uuid, gVar, lVar, hashMap, z, i);
        if (handler != null && cVar != null) {
            m50745a(handler, cVar);
        }
    }

    public DefaultDrmSessionManager(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap, boolean z, int i) {
        C6808a.m47828a(uuid);
        C6808a.m47828a(gVar);
        C6808a.m47823a(!C6011c.f17757bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f17864i = uuid;
        this.f17865j = gVar;
        this.f17866k = lVar;
        this.f17867l = hashMap;
        this.f17868m = new AbstractC6058c.C6059a();
        this.f17869n = z;
        this.f17870o = i;
        this.f17874s = 0;
        this.f17871p = new ArrayList();
        this.f17872q = new ArrayList();
        if (z) {
            gVar.mo50658a("sessionSharing", "enable");
        }
        gVar.setOnEventListener(new C6046b());
    }

    /* renamed from: a */
    public final void m50745a(Handler handler, AbstractC6058c cVar) {
        this.f17868m.m50683a(handler, cVar);
    }

    /* renamed from: a */
    public final void m50742a(AbstractC6058c cVar) {
        this.f17868m.m50682a(cVar);
    }

    /* renamed from: a */
    public final String m50737a(String str) {
        return this.f17865j.mo50659a(str);
    }

    /* renamed from: a */
    public final void m50736a(String str, String str2) {
        this.f17865j.mo50658a(str, str2);
    }

    /* renamed from: b */
    public final byte[] m50731b(String str) {
        return this.f17865j.mo50651b(str);
    }

    /* renamed from: a */
    public final void m50735a(String str, byte[] bArr) {
        this.f17865j.mo50657a(str, bArr);
    }

    /* renamed from: a */
    public void m50746a(int i, byte[] bArr) {
        C6808a.m47822b(this.f17871p.isEmpty());
        if (i == 1 || i == 3) {
            C6808a.m47828a(bArr);
        }
        this.f17874s = i;
        this.f17875t = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6065d
    /* renamed from: a */
    public boolean mo50677a(@AbstractC0208af DrmInitData drmInitData) {
        if (this.f17875t != null) {
            return true;
        }
        if (m50743a(drmInitData, this.f17864i, true) == null) {
            if (drmInitData.f17879b != 1 || !drmInitData.m50730a(0).m50720a(C6011c.f17757bi)) {
                return false;
            }
            Log.w(f17862h, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f17864i);
        }
        String str = drmInitData.f17878a;
        if (str == null || C6011c.f17752bd.equals(str)) {
            return true;
        }
        return (!C6011c.f17753be.equals(str) && !C6011c.f17755bg.equals(str) && !C6011c.f17754bf.equals(str)) || C6812ad.f22479a >= 25;
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6065d
    /* renamed from: a */
    public DrmSession<T> mo50678a(Looper looper, DrmInitData drmInitData) {
        DrmInitData.SchemeData schemeData;
        C6054b<T> bVar;
        Looper looper2 = this.f17873r;
        C6808a.m47822b(looper2 == null || looper2 == looper);
        if (this.f17871p.isEmpty()) {
            this.f17873r = looper;
            if (this.f17863g == null) {
                this.f17863g = new HandlerC6047c(looper);
            }
        }
        C6054b<T> bVar2 = null;
        if (this.f17875t == null) {
            DrmInitData.SchemeData a = m50743a(drmInitData, this.f17864i, false);
            if (a == null) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f17864i);
                this.f17868m.m50681a(missingSchemeDataException);
                return new C6066e(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
            schemeData = a;
        } else {
            schemeData = null;
        }
        if (this.f17869n) {
            byte[] bArr = schemeData != null ? schemeData.f17884c : null;
            Iterator<C6054b<T>> it2 = this.f17871p.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C6054b<T> next = it2.next();
                if (next.m50704a(bArr)) {
                    bVar2 = next;
                    break;
                }
            }
        } else if (!this.f17871p.isEmpty()) {
            bVar2 = this.f17871p.get(0);
        }
        if (bVar2 == null) {
            bVar = new C6054b<>(this.f17864i, this.f17865j, this, schemeData, this.f17874s, this.f17875t, this.f17867l, this.f17866k, looper, this.f17868m, this.f17870o);
            this.f17871p.add(bVar);
        } else {
            bVar = bVar2;
        }
        bVar.m50712a();
        return bVar;
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6065d
    /* renamed from: a */
    public void mo50676a(DrmSession<T> drmSession) {
        if (!(drmSession instanceof C6066e)) {
            C6054b<T> bVar = (C6054b) drmSession;
            if (bVar.m50703b()) {
                this.f17871p.remove(bVar);
                if (this.f17872q.size() > 1 && this.f17872q.get(0) == bVar) {
                    this.f17872q.get(1).m50697c();
                }
                this.f17872q.remove(bVar);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.C6054b.AbstractC6057c
    /* renamed from: a */
    public void mo50686a(C6054b<T> bVar) {
        this.f17872q.add(bVar);
        if (this.f17872q.size() == 1) {
            bVar.m50697c();
        }
    }

    @Override // com.google.android.exoplayer2.drm.C6054b.AbstractC6057c
    /* renamed from: a */
    public void mo50687a() {
        for (C6054b<T> bVar : this.f17872q) {
            bVar.m50695d();
        }
        this.f17872q.clear();
    }

    @Override // com.google.android.exoplayer2.drm.C6054b.AbstractC6057c
    /* renamed from: a */
    public void mo50685a(Exception exc) {
        for (C6054b<T> bVar : this.f17872q) {
            bVar.m50707a(exc);
        }
        this.f17872q.clear();
    }

    /* renamed from: a */
    private static DrmInitData.SchemeData m50743a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f17879b);
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= drmInitData.f17879b) {
                break;
            }
            DrmInitData.SchemeData a = drmInitData.m50730a(i);
            if (!a.m50720a(uuid) && (!C6011c.f17758bj.equals(uuid) || !a.m50720a(C6011c.f17757bi))) {
                z2 = false;
            }
            if (z2 && (a.f17884c != null || z)) {
                arrayList.add(a);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (C6011c.f17759bk.equals(uuid)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i2);
                int b = schemeData.m50722a() ? C6225g.m50169b(schemeData.f17884c) : -1;
                if (C6812ad.f22479a < 23 && b == 0) {
                    return schemeData;
                }
                if (C6812ad.f22479a >= 23 && b == 1) {
                    return schemeData;
                }
            }
        }
        return (DrmInitData.SchemeData) arrayList.get(0);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$c */
    /* loaded from: classes4.dex */
    private class HandlerC6047c extends Handler {
        public HandlerC6047c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (C6054b bVar : DefaultDrmSessionManager.this.f17871p) {
                if (bVar.m50698b(bArr)) {
                    bVar.m50711a(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$b */
    /* loaded from: classes4.dex */
    private class C6046b implements AbstractC6068g.AbstractC6074f<T> {
        private C6046b() {
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6074f
        /* renamed from: a */
        public void mo50666a(AbstractC6068g<? extends T> gVar, byte[] bArr, int i, int i2, byte[] bArr2) {
            if (DefaultDrmSessionManager.this.f17874s == 0) {
                DefaultDrmSessionManager.this.f17863g.obtainMessage(i, bArr).sendToTarget();
            }
        }
    }
}
