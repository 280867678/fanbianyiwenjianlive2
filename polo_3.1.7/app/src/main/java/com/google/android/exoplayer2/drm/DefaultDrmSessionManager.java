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
import e.j.a.a.d;
import e.j.a.a.k0.g;
import e.j.a.a.k0.i;
import e.j.a.a.k0.j;
import e.j.a.a.k0.k;
import e.j.a.a.k0.l;
import e.j.a.a.k0.m;
import e.j.a.a.k0.o;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes.dex */
public class DefaultDrmSessionManager<T extends l> implements j<T>, g.c<T> {

    /* renamed from: a  reason: collision with root package name */
    public final UUID f2401a;

    /* renamed from: b  reason: collision with root package name */
    public final m<T> f2402b;

    /* renamed from: c  reason: collision with root package name */
    public final o f2403c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap<String, String> f2404d;

    /* renamed from: e  reason: collision with root package name */
    public final e.j.a.a.w0.l<i> f2405e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2406f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2407g;

    /* renamed from: h  reason: collision with root package name */
    public final List<g<T>> f2408h;

    /* renamed from: i  reason: collision with root package name */
    public final List<g<T>> f2409i;
    public Looper j;
    public int k;
    public byte[] l;
    public volatile DefaultDrmSessionManager<T>.b m;

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (g gVar : DefaultDrmSessionManager.this.f2408h) {
                if (gVar.a(bArr)) {
                    gVar.a(message.what);
                    return;
                }
            }
        }
    }

    public final void a(Handler handler, i iVar) {
        this.f2405e.a(handler, iVar);
    }

    @Override // e.j.a.a.k0.j
    public boolean a(@NonNull DrmInitData drmInitData) {
        if (this.l != null) {
            return true;
        }
        if (a(drmInitData, this.f2401a, true).isEmpty()) {
            if (drmInitData.f2414e != 1 || !drmInitData.a(0).a(d.f8879b)) {
                return false;
            }
            e.j.a.a.w0.o.d("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f2401a);
        }
        String str = drmInitData.f2413d;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return (!"cbc1".equals(str) && !"cbcs".equals(str) && !"cens".equals(str)) || i0.f10860a >= 25;
    }

    @Override // e.j.a.a.k0.j
    public DrmSession<T> a(Looper looper, DrmInitData drmInitData) {
        List<DrmInitData.SchemeData> list;
        g<T> gVar;
        Looper looper2 = this.j;
        e.b(looper2 == null || looper2 == looper);
        if (this.f2408h.isEmpty()) {
            this.j = looper;
            if (this.m == null) {
                this.m = new b(looper);
            }
        }
        g<T> gVar2 = null;
        if (this.l == null) {
            List<DrmInitData.SchemeData> a2 = a(drmInitData, this.f2401a, false);
            if (a2.isEmpty()) {
                final MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f2401a);
                this.f2405e.a(new l.a() { // from class: e.j.a.a.k0.c
                    @Override // e.j.a.a.w0.l.a
                    public final void a(Object obj) {
                        ((i) obj).onDrmSessionManagerError(DefaultDrmSessionManager.MissingSchemeDataException.this);
                    }
                });
                return new k(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
            list = a2;
        } else {
            list = null;
        }
        if (this.f2406f) {
            Iterator<g<T>> it = this.f2408h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                g<T> next = it.next();
                if (i0.a(next.f9118a, list)) {
                    gVar2 = next;
                    break;
                }
            }
        } else if (!this.f2408h.isEmpty()) {
            gVar2 = this.f2408h.get(0);
        }
        if (gVar2 == null) {
            gVar = new g<>(this.f2401a, this.f2402b, this, list, this.k, this.l, this.f2404d, this.f2403c, looper, this.f2405e, this.f2407g);
            this.f2408h.add(gVar);
        } else {
            gVar = gVar2;
        }
        gVar.d();
        return gVar;
    }

    @Override // e.j.a.a.k0.j
    public void a(DrmSession<T> drmSession) {
        if (!(drmSession instanceof k)) {
            g<T> gVar = (g) drmSession;
            if (gVar.j()) {
                this.f2408h.remove(gVar);
                if (this.f2409i.size() > 1 && this.f2409i.get(0) == gVar) {
                    this.f2409i.get(1).i();
                }
                this.f2409i.remove(gVar);
            }
        }
    }

    @Override // e.j.a.a.k0.g.c
    public void a(g<T> gVar) {
        this.f2409i.add(gVar);
        if (this.f2409i.size() == 1) {
            gVar.i();
        }
    }

    @Override // e.j.a.a.k0.g.c
    public void a() {
        for (g<T> gVar : this.f2409i) {
            gVar.h();
        }
        this.f2409i.clear();
    }

    @Override // e.j.a.a.k0.g.c
    public void a(Exception exc) {
        for (g<T> gVar : this.f2409i) {
            gVar.c(exc);
        }
        this.f2409i.clear();
    }

    public static List<DrmInitData.SchemeData> a(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f2414e);
        for (int i2 = 0; i2 < drmInitData.f2414e; i2++) {
            DrmInitData.SchemeData a2 = drmInitData.a(i2);
            if ((a2.a(uuid) || (d.f8880c.equals(uuid) && a2.a(d.f8879b))) && (a2.f2419f != null || z)) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }
}
