package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.C6808a;
import java.util.HashMap;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.m */
/* loaded from: classes4.dex */
public final class C6084m<T extends AbstractC6067f> {

    /* renamed from: b */
    private final DefaultDrmSessionManager<T> f17961b;

    /* renamed from: c */
    private final HandlerThread f17962c = new HandlerThread("OfflineLicenseHelper");

    /* renamed from: a */
    private final ConditionVariable f17960a = new ConditionVariable();

    /* renamed from: a */
    public static C6084m<C6077h> m50631a(String str, HttpDataSource.AbstractC6737b bVar) throws UnsupportedDrmException {
        return m50628a(str, false, bVar, null);
    }

    /* renamed from: a */
    public static C6084m<C6077h> m50629a(String str, boolean z, HttpDataSource.AbstractC6737b bVar) throws UnsupportedDrmException {
        return m50628a(str, z, bVar, null);
    }

    /* renamed from: a */
    public static C6084m<C6077h> m50628a(String str, boolean z, HttpDataSource.AbstractC6737b bVar, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new C6084m<>(C6011c.f17759bk, C6078i.m50656a(C6011c.f17759bk), new C6081j(str, z, bVar), hashMap);
    }

    public C6084m(UUID uuid, AbstractC6068g<T> gVar, AbstractC6083l lVar, HashMap<String, String> hashMap) {
        this.f17962c.start();
        AbstractC6058c cVar = new AbstractC6058c() { // from class: com.google.android.exoplayer2.drm.m.1
            @Override // com.google.android.exoplayer2.drm.AbstractC6058c
            public void onDrmKeysLoaded() {
                C6084m.this.f17960a.open();
            }

            @Override // com.google.android.exoplayer2.drm.AbstractC6058c
            public void onDrmSessionManagerError(Exception exc) {
                C6084m.this.f17960a.open();
            }

            @Override // com.google.android.exoplayer2.drm.AbstractC6058c
            public void onDrmKeysRestored() {
                C6084m.this.f17960a.open();
            }

            @Override // com.google.android.exoplayer2.drm.AbstractC6058c
            public void onDrmKeysRemoved() {
                C6084m.this.f17960a.open();
            }
        };
        this.f17961b = new DefaultDrmSessionManager<>(uuid, gVar, lVar, hashMap);
        this.f17961b.m50745a(new Handler(this.f17962c.getLooper()), cVar);
    }

    /* renamed from: a */
    public synchronized byte[] m50632a(String str) {
        return this.f17961b.m50731b(str);
    }

    /* renamed from: a */
    public synchronized void m50627a(String str, byte[] bArr) {
        this.f17961b.m50735a(str, bArr);
    }

    /* renamed from: b */
    public synchronized String m50624b(String str) {
        return this.f17961b.m50737a(str);
    }

    /* renamed from: a */
    public synchronized void m50630a(String str, String str2) {
        this.f17961b.m50736a(str, str2);
    }

    /* renamed from: a */
    public synchronized byte[] m50634a(DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        C6808a.m47824a(drmInitData != null);
        return m50635a(2, (byte[]) null, drmInitData);
    }

    /* renamed from: a */
    public synchronized byte[] m50626a(byte[] bArr) throws DrmSession.DrmSessionException {
        C6808a.m47828a(bArr);
        return m50635a(2, bArr, (DrmInitData) null);
    }

    /* renamed from: b */
    public synchronized void m50623b(byte[] bArr) throws DrmSession.DrmSessionException {
        C6808a.m47828a(bArr);
        m50635a(3, bArr, (DrmInitData) null);
    }

    /* renamed from: c */
    public synchronized Pair<Long, Long> m50622c(byte[] bArr) throws DrmSession.DrmSessionException {
        C6808a.m47828a(bArr);
        DrmSession<T> b = m50625b(1, bArr, null);
        DrmSession.DrmSessionException f = b.mo50674f();
        Pair<Long, Long> a = C6086n.m50621a(b);
        this.f17961b.mo50676a(b);
        if (f == null) {
            return a;
        }
        if (f.getCause() instanceof KeysExpiredException) {
            return Pair.create(0L, 0L);
        }
        throw f;
    }

    /* renamed from: a */
    public void m50636a() {
        this.f17962c.quit();
    }

    /* renamed from: a */
    private byte[] m50635a(int i, byte[] bArr, DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        DrmSession<T> b = m50625b(i, bArr, drmInitData);
        DrmSession.DrmSessionException f = b.mo50674f();
        byte[] i2 = b.mo50671i();
        this.f17961b.mo50676a(b);
        if (f == null) {
            return i2;
        }
        throw f;
    }

    /* renamed from: b */
    private DrmSession<T> m50625b(int i, byte[] bArr, DrmInitData drmInitData) {
        this.f17961b.m50746a(i, bArr);
        this.f17960a.close();
        DrmSession<T> a = this.f17961b.mo50678a(this.f17962c.getLooper(), drmInitData);
        this.f17960a.block();
        return a;
    }
}
