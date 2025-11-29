package tencent.p056b5;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import tencent.p679v4.C;
import tencent.p679v4.MediaItem;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b5.t */
/* loaded from: classes.dex */
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {

    /* renamed from: a */
    public final Object f5838a = new Object();

    /* renamed from: b */
    public MediaItem.C5723e f5839b;

    /* renamed from: c */
    public DrmSessionManager f5840c;

    /* renamed from: a */
    public final DrmSessionManager m9770a(MediaItem.C5723e eVar) {
        DefaultHttpDataSource.Factory userAgent = new DefaultHttpDataSource.Factory().setUserAgent(null);
        Uri uri = eVar.f21758b;
        HttpMediaDrmCallback f0Var = new HttpMediaDrmCallback(uri == null ? null : uri.toString(), eVar.f21762f, userAgent);
        for (Map.Entry<String, String> entry : eVar.f21759c.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Objects.requireNonNull(key);
            Objects.requireNonNull(value);
            synchronized (f0Var.f5760d) {
                f0Var.f5760d.put(key, value);
            }
        }
        HashMap hashMap = new HashMap();
        UUID uuid = C.f21915d;
        int i = FrameworkMediaDrm.f5752d;
        DefaultLoadErrorHandlingPolicy rVar = new DefaultLoadErrorHandlingPolicy();
        UUID uuid2 = eVar.f21757a;
        C1009n nVar = C1009n.f5776a;
        Objects.requireNonNull(uuid2);
        boolean z = eVar.f21760d;
        boolean z2 = eVar.f21761e;
        int[] v0 = AnimatorSetCompat.m2311v0(eVar.f21763g);
        for (int i2 : v0) {
            boolean z3 = true;
            if (!(i2 == 2 || i2 == 1)) {
                z3 = false;
            }
            C5817h0.m2460f(z3);
        }
        DefaultDrmSessionManager sVar = new DefaultDrmSessionManager(uuid2, nVar, f0Var, hashMap, z, (int[]) v0.clone(), z2, rVar, 300000L, null);
        byte[] bArr = eVar.f21764h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        C5817h0.m2426r(sVar.f5821m.isEmpty());
        sVar.f5830v = 0;
        sVar.f5831w = copyOf;
        return sVar;
    }

    /* renamed from: b */
    public DrmSessionManager m9769b(MediaItem d1Var) {
        DrmSessionManager xVar;
        Objects.requireNonNull(d1Var.f21719b);
        MediaItem.C5723e eVar = d1Var.f21719b.f21773c;
        if (eVar == null || C6958m0.f26345a < 18) {
            return DrmSessionManager.f5855a;
        }
        synchronized (this.f5838a) {
            if (!C6958m0.m628a(eVar, this.f5839b)) {
                this.f5839b = eVar;
                this.f5840c = m9770a(eVar);
            }
            xVar = this.f5840c;
            Objects.requireNonNull(xVar);
        }
        return xVar;
    }
}
