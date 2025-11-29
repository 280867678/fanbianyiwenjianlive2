package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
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
    private final DefaultDrmSessionManager<T> f13817b;

    /* renamed from: c */
    private final HandlerThread f13818c = new HandlerThread("OfflineLicenseHelper");

    /* renamed from: a */
    private final ConditionVariable f13816a = new ConditionVariable();

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m23266a(String str, HttpDataSource.AbstractC2472b bVar) throws UnsupportedDrmException {
        return m23263a(str, false, bVar, null);
    }

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m23264a(String str, boolean z, HttpDataSource.AbstractC2472b bVar) throws UnsupportedDrmException {
        return m23263a(str, z, bVar, null);
    }

    /* renamed from: a */
    public static OfflineLicenseHelper<FrameworkMediaCrypto> m23263a(String str, boolean z, HttpDataSource.AbstractC2472b bVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new OfflineLicenseHelper<>(C2061C.f13127bk, FrameworkMediaDrm.m23291a(C2061C.f13127bk), new HttpMediaDrmCallback(str, z, bVar), hashMap);
    }

    public OfflineLicenseHelper(UUID uuid, ExoMediaDrm<T> gVar, MediaDrmCallback lVar, HashMap<String, String> hashMap) {
        this.f13818c.start();
        DefaultDrmSessionEventListener cVar = new DefaultDrmSessionEventListener() { // from class: com.google.android.exoplayer2.drm.m.1
            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: d */
            public void mo406d() {
                OfflineLicenseHelper.this.f13816a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: a */
            public void mo421a(Exception exc) {
                OfflineLicenseHelper.this.f13816a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: e */
            public void mo403e() {
                OfflineLicenseHelper.this.f13816a.open();
            }

            @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
            /* renamed from: f */
            public void mo401f() {
                OfflineLicenseHelper.this.f13816a.open();
            }
        };
        this.f13817b = new DefaultDrmSessionManager<>(uuid, gVar, lVar, hashMap);
        this.f13817b.m23382a(new Handler(this.f13818c.getLooper()), cVar);
    }

    /* renamed from: a */
    public synchronized byte[] m23267a(String str) {
        return this.f13817b.m23368b(str);
    }

    /* renamed from: a */
    public synchronized void m23262a(String str, byte[] bArr) {
        this.f13817b.m23372a(str, bArr);
    }

    /* renamed from: b */
    public synchronized String m23259b(String str) {
        return this.f13817b.m23374a(str);
    }

    /* renamed from: a */
    public synchronized void m23265a(String str, String str2) {
        this.f13817b.m23373a(str, str2);
    }

    /* renamed from: a */
    public synchronized byte[] m23269a(DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        Assertions.m20402a(drmInitData != null);
        return m23270a(2, (byte[]) null, drmInitData);
    }

    /* renamed from: a */
    public synchronized byte[] m23261a(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m20406a(bArr);
        return m23270a(2, bArr, (DrmInitData) null);
    }

    /* renamed from: b */
    public synchronized void m23258b(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m20406a(bArr);
        m23270a(3, bArr, (DrmInitData) null);
    }

    /* renamed from: c */
    public synchronized Pair<Long, Long> m23257c(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.m20406a(bArr);
        DrmSession<T> b = m23260b(1, bArr, null);
        DrmSession.DrmSessionException f = b.mo23311f();
        Pair<Long, Long> a = WidevineUtil.m23256a(b);
        this.f13817b.mo23313a(b);
        if (f == null) {
            return a;
        }
        if (f.getCause() instanceof KeysExpiredException) {
            return Pair.create(0L, 0L);
        }
        throw f;
    }

    /* renamed from: a */
    public void m23271a() {
        this.f13818c.quit();
    }

    /* renamed from: a */
    private byte[] m23270a(int i, byte[] bArr, DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        DrmSession<T> b = m23260b(i, bArr, drmInitData);
        DrmSession.DrmSessionException f = b.mo23311f();
        byte[] i2 = b.mo23308i();
        this.f13817b.mo23313a(b);
        if (f == null) {
            return i2;
        }
        throw f;
    }

    /* renamed from: b */
    private DrmSession<T> m23260b(int i, byte[] bArr, DrmInitData drmInitData) {
        this.f13817b.m23383a(i, bArr);
        this.f13816a.close();
        DrmSession<T> a = this.f13817b.mo23315a(this.f13818c.getLooper(), drmInitData);
        this.f13816a.block();
        return a;
    }
}
