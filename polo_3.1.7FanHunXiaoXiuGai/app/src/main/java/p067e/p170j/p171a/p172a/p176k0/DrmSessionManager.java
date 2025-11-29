package p067e.p170j.p171a.p172a.p176k0;

import android.annotation.TargetApi;
import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;

@TargetApi(16)
/* renamed from: e.j.a.a.k0.j */
/* loaded from: classes.dex */
public interface DrmSessionManager<T extends ExoMediaCrypto> {
    /* renamed from: a */
    DrmSession<T> mo8459a(Looper looper, DrmInitData drmInitData);

    /* renamed from: a */
    void mo8457a(DrmSession<T> drmSession);

    /* renamed from: a */
    boolean mo8458a(DrmInitData drmInitData);
}
