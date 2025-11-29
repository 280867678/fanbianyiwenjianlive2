package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p176k0.AbstractC4390i;
import p067e.p170j.p171a.p172a.p176k0.DefaultDrmSession;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.ErrorStateDrmSession;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaDrm;
import p067e.p170j.p171a.p172a.p176k0.MediaDrmCallback;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.EventDispatcher;

@TargetApi(18)
/* loaded from: classes.dex */
public class DefaultDrmSessionManager<T extends ExoMediaCrypto> implements DrmSessionManager<T>, DefaultDrmSession.AbstractC4389c<T> {

    /* renamed from: a */
    public final UUID f3334a;

    /* renamed from: b */
    public final ExoMediaDrm<T> f3335b;

    /* renamed from: c */
    public final MediaDrmCallback f3336c;

    /* renamed from: d */
    public final HashMap<String, String> f3337d;

    /* renamed from: e */
    public final EventDispatcher<AbstractC4390i> f3338e;

    /* renamed from: f */
    public final boolean f3339f;

    /* renamed from: g */
    public final int f3340g;

    /* renamed from: h */
    public final List<DefaultDrmSession<T>> f3341h;

    /* renamed from: i */
    public final List<DefaultDrmSession<T>> f3342i;

    /* renamed from: j */
    public Looper f3343j;

    /* renamed from: k */
    public int f3344k;

    /* renamed from: l */
    public byte[] f3345l;

    /* renamed from: m */
    public volatile DefaultDrmSessionManager<T>.HandlerC1442b f3346m;

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$b */
    /* loaded from: classes.dex */
    public class HandlerC1442b extends Handler {
        public HandlerC1442b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (DefaultDrmSession gVar : DefaultDrmSessionManager.this.f3341h) {
                if (gVar.m8481a(bArr)) {
                    gVar.m8489a(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m19191a(Handler handler, AbstractC4390i iVar) {
        this.f3338e.m6204a(handler, iVar);
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DrmSessionManager
    /* renamed from: a */
    public boolean mo8458a(@NonNull DrmInitData drmInitData) {
        if (this.f3345l != null) {
            return true;
        }
        if (m19188a(drmInitData, this.f3334a, true).isEmpty()) {
            if (drmInitData.f3351e != 1 || !drmInitData.m19187a(0).m19181a(C.f13361b)) {
                return false;
            }
            C4646o.m6182d("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f3334a);
        }
        String str = drmInitData.f3350d;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return (!"cbc1".equals(str) && !"cbcs".equals(str) && !"cens".equals(str)) || C4643i0.f16423a >= 25;
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DrmSessionManager
    /* renamed from: a */
    public DrmSession<T> mo8459a(Looper looper, DrmInitData drmInitData) {
        List<DrmInitData.SchemeData> list;
        DefaultDrmSession<T> gVar;
        Looper looper2 = this.f3343j;
        Assertions.m6341b(looper2 == null || looper2 == looper);
        if (this.f3341h.isEmpty()) {
            this.f3343j = looper;
            if (this.f3346m == null) {
                this.f3346m = new HandlerC1442b(looper);
            }
        }
        DefaultDrmSession<T> gVar2 = null;
        if (this.f3345l == null) {
            List<DrmInitData.SchemeData> a = m19188a(drmInitData, this.f3334a, false);
            if (a.isEmpty()) {
                final MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f3334a);
                this.f3338e.m6203a(new EventDispatcher.AbstractC4644a() { // from class: e.j.a.a.k0.c
                    @Override // p067e.p170j.p171a.p172a.p219w0.EventDispatcher.AbstractC4644a
                    /* renamed from: a */
                    public final void mo6201a(Object obj) {
                        ((AbstractC4390i) obj).onDrmSessionManagerError(DefaultDrmSessionManager.MissingSchemeDataException.this);
                    }
                });
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
            list = a;
        } else {
            list = null;
        }
        if (this.f3339f) {
            Iterator<DefaultDrmSession<T>> it = this.f3341h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession<T> next = it.next();
                if (C4643i0.m6264a(next.f13694a, list)) {
                    gVar2 = next;
                    break;
                }
            }
        } else if (!this.f3341h.isEmpty()) {
            gVar2 = this.f3341h.get(0);
        }
        if (gVar2 == null) {
            gVar = new DefaultDrmSession<>(this.f3334a, this.f3335b, this, list, this.f3344k, this.f3345l, this.f3337d, this.f3336c, looper, this.f3338e, this.f3340g);
            this.f3341h.add(gVar);
        } else {
            gVar = gVar2;
        }
        gVar.m8475d();
        return gVar;
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DrmSessionManager
    /* renamed from: a */
    public void mo8457a(DrmSession<T> drmSession) {
        if (!(drmSession instanceof ErrorStateDrmSession)) {
            DefaultDrmSession<T> gVar = (DefaultDrmSession) drmSession;
            if (gVar.m8469j()) {
                this.f3341h.remove(gVar);
                if (this.f3342i.size() > 1 && this.f3342i.get(0) == gVar) {
                    this.f3342i.get(1).m8470i();
                }
                this.f3342i.remove(gVar);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DefaultDrmSession.AbstractC4389c
    /* renamed from: a */
    public void mo8463a(DefaultDrmSession<T> gVar) {
        this.f3342i.add(gVar);
        if (this.f3342i.size() == 1) {
            gVar.m8470i();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DefaultDrmSession.AbstractC4389c
    /* renamed from: a */
    public void mo8464a() {
        for (DefaultDrmSession<T> gVar : this.f3342i) {
            gVar.m8471h();
        }
        this.f3342i.clear();
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.DefaultDrmSession.AbstractC4389c
    /* renamed from: a */
    public void mo8462a(Exception exc) {
        for (DefaultDrmSession<T> gVar : this.f3342i) {
            gVar.m8476c(exc);
        }
        this.f3342i.clear();
    }

    /* renamed from: a */
    public static List<DrmInitData.SchemeData> m19188a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f3351e);
        for (int i = 0; i < drmInitData.f3351e; i++) {
            DrmInitData.SchemeData a = drmInitData.m19187a(i);
            if ((a.m19181a(uuid) || (C.f13362c.equals(uuid) && a.m19181a(C.f13361b))) && (a.f3356f != null || z)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }
}
