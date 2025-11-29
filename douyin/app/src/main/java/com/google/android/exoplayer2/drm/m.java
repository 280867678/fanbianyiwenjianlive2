package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.f;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import java.util.HashMap;
import java.util.UUID;

/* compiled from: OfflineLicenseHelper.java */
/* loaded from: classes.dex */
public final class m<T extends f> {

    /* renamed from: b  reason: collision with root package name */
    private final DefaultDrmSessionManager<T> f4607b;

    /* renamed from: c  reason: collision with root package name */
    private final HandlerThread f4608c = new HandlerThread("OfflineLicenseHelper");

    /* renamed from: a  reason: collision with root package name */
    private final ConditionVariable f4606a = new ConditionVariable();

    /* compiled from: OfflineLicenseHelper.java */
    /* loaded from: classes.dex */
    class a implements c {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.c
        public void a(Exception exc) {
            m.this.f4606a.open();
        }

        @Override // com.google.android.exoplayer2.drm.c
        public void b() {
            m.this.f4606a.open();
        }

        @Override // com.google.android.exoplayer2.drm.c
        public void c() {
            m.this.f4606a.open();
        }

        @Override // com.google.android.exoplayer2.drm.c
        public void a() {
            m.this.f4606a.open();
        }
    }

    public m(UUID uuid, g<T> gVar, l lVar, HashMap<String, String> hashMap) {
        this.f4608c.start();
        a aVar = new a();
        this.f4607b = new DefaultDrmSessionManager<>(uuid, gVar, lVar, hashMap);
        this.f4607b.a(new Handler(this.f4608c.getLooper()), aVar);
    }

    public synchronized String b(String str) {
        return this.f4607b.b(str);
    }

    public synchronized byte[] c(byte[] bArr) throws DrmSession.DrmSessionException {
        com.google.android.exoplayer2.util.a.a(bArr);
        return a(2, bArr, (DrmInitData) null);
    }

    public static m<h> a(String str, HttpDataSource.c cVar) throws UnsupportedDrmException {
        return a(str, false, cVar, null);
    }

    public synchronized void b(byte[] bArr) throws DrmSession.DrmSessionException {
        com.google.android.exoplayer2.util.a.a(bArr);
        a(3, bArr, (DrmInitData) null);
    }

    public static m<h> a(String str, boolean z, HttpDataSource.c cVar) throws UnsupportedDrmException {
        return a(str, z, cVar, null);
    }

    public static m<h> a(String str, boolean z, HttpDataSource.c cVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        UUID uuid = C.k1;
        return new m<>(uuid, i.a(uuid), new j(str, z, cVar), hashMap);
    }

    private DrmSession<T> b(int i, byte[] bArr, DrmInitData drmInitData) {
        this.f4607b.a(i, bArr);
        this.f4606a.close();
        DrmSession<T> a2 = this.f4607b.a(this.f4608c.getLooper(), drmInitData);
        this.f4606a.block();
        return a2;
    }

    public synchronized byte[] a(String str) {
        return this.f4607b.a(str);
    }

    public synchronized void a(String str, byte[] bArr) {
        this.f4607b.a(str, bArr);
    }

    public synchronized void a(String str, String str2) {
        this.f4607b.a(str, str2);
    }

    public synchronized byte[] a(DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        com.google.android.exoplayer2.util.a.a(drmInitData != null);
        return a(2, (byte[]) null, drmInitData);
    }

    public synchronized Pair<Long, Long> a(byte[] bArr) throws DrmSession.DrmSessionException {
        com.google.android.exoplayer2.util.a.a(bArr);
        DrmSession<T> b2 = b(1, bArr, null);
        DrmSession.DrmSessionException d2 = b2.d();
        Pair<Long, Long> a2 = n.a(b2);
        this.f4607b.a(b2);
        if (d2 == null) {
            return a2;
        }
        if (d2.getCause() instanceof KeysExpiredException) {
            return Pair.create(0L, 0L);
        }
        throw d2;
    }

    public void a() {
        this.f4608c.quit();
    }

    private byte[] a(int i, byte[] bArr, DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        DrmSession<T> b2 = b(i, bArr, drmInitData);
        DrmSession.DrmSessionException d2 = b2.d();
        byte[] c2 = b2.c();
        this.f4607b.a(b2);
        if (d2 == null) {
            return c2;
        }
        throw d2;
    }
}
