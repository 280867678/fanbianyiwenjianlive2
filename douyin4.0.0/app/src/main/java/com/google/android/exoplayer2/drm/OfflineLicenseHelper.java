package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.m */
/* loaded from: classes.dex */
public final class OfflineLicenseHelper<T extends ExoMediaCrypto> {

    /* renamed from: b */
    private final DefaultDrmSessionManager<T> f15843b;

    /* renamed from: c */
    private final HandlerThread f15844c = new HandlerThread("OfflineLicenseHelper");

    /* renamed from: a */
    private final ConditionVariable f15842a = new ConditionVariable();

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m25851a(String str, HttpDataSource.AbstractC2834b bVar) throws UnsupportedDrmException {
        return m25848a(str, false, bVar, null);
    }

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m25849a(String str, boolean z, HttpDataSource.AbstractC2834b bVar) throws UnsupportedDrmException {
        return m25848a(str, z, bVar, null);
    }

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m25848a(String str, boolean z, HttpDataSource.AbstractC2834b bVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new OfflineLicenseHelper<>(C2423C.f15153bk, FrameworkMediaDrm.m25876a(C2423C.f15153bk), new HttpMediaDrmCallback(str, z, bVar), hashMap);
    }

    public OfflineLicenseHelper(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap) {
        this.f15844c.start();
        DefaultDrmSessionEventListener cVar = new DefaultDrmSessionEventListener() { // from class: com.google.android.exoplayer2.drm.m.1
            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: d */
            public void mo406d() {
                OfflineLicenseHelper.this.f15842a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: a */
            public void mo421a(Exception exc) {
                OfflineLicenseHelper.this.f15842a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: e */
            public void mo403e() {
                OfflineLicenseHelper.this.f15842a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: f */
            public void mo401f() {
                OfflineLicenseHelper.this.f15842a.open();
            }
        };
        this.f15843b = new DefaultDrmSessionManager<>(uuid, gVar, lVar, hashMap);
        this.f15843b.m25967a(new Handler(this.f15844c.getLooper()), cVar);
    }

    /* renamed from: a */
    public synchronized byte[] m25852a(String str) {
        return this.f15843b.m25953b(str);
    }

    /* renamed from: a */
    public synchronized void m25847a(String str, byte[] bArr) {
        this.f15843b.m25957a(str, bArr);
    }

    /* renamed from: b */
    public synchronized String m25844b(String str) {
        return this.f15843b.m25959a(str);
    }

    /* renamed from: a */
    public synchronized void m25850a(String str, String str2) {
        this.f15843b.m25958a(str, str2);
    }

    /* renamed from: a */
    public synchronized byte[] m25854a(DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        Assertions.m22987a(drmInitData != null);
        return m25855a(2, (byte[]) null, drmInitData);
    }

    /* renamed from: a */
    public synchronized byte[] m25846a(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m22991a(bArr);
        return m25855a(2, bArr, (DrmInitData) null);
    }

    /* renamed from: b */
    public synchronized void m25843b(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m22991a(bArr);
        m25855a(3, bArr, (DrmInitData) null);
    }

    /* renamed from: c */
    public synchronized Pair<Long, Long> m25842c(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m22991a(bArr);
        DrmSession<T> b = m25845b(1, bArr, null);
        DrmSession.DrmSessionException f = b.mo25896f();
        Pair<Long, Long> a = WidevineUtil.m25841a(b);
        this.f15843b.mo25898a(b);
        if (f == null) {
            return a;
        }
        if (f.getCause() instanceof KeysExpiredException) {
            return Pair.create(0L, 0L);
        }
        throw f;
    }

    /* renamed from: a */
    public void m25856a() {
        this.f15844c.quit();
    }

    /* renamed from: a */
    private byte[] m25855a(int i, byte[] bArr, DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        DrmSession<T> b = m25845b(i, bArr, drmInitData);
        DrmSession.DrmSessionException f = b.mo25896f();
        byte[] i2 = b.mo25893i();
        this.f15843b.mo25898a(b);
        if (f == null) {
            return i2;
        }
        throw f;
    }

    /* renamed from: b */
    private DrmSession<T> m25845b(int i, byte[] bArr, DrmInitData drmInitData) {
        this.f15843b.m25968a(i, bArr);
        this.f15842a.close();
        DrmSession<T> a = this.f15843b.mo25900a(this.f15844c.getLooper(), drmInitData);
        this.f15842a.block();
        return a;
    }
}
