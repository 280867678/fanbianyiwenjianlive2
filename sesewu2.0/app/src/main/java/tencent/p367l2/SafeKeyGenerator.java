package tencent.p367l2;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import tencent.p118d3.C1479j;
import tencent.p118d3.LruCache;
import tencent.p150e3.FactoryPools;
import tencent.p150e3.StateVerifier;
import tencent.p212g2.Key;
import tencent.p427n0.Pools;

/* renamed from: tencent.l2.k */
/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a */
    public final LruCache<Key, String> f13072a = new LruCache<>(1000);

    /* renamed from: b */
    public final Pools<C3031b> f13073b = FactoryPools.m8952a(10, new C3030a(this));

    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: tencent.l2.k$a */
    /* loaded from: classes.dex */
    public class C3030a implements FactoryPools.AbstractC1689b<C3031b> {
        public C3030a(SafeKeyGenerator kVar) {
        }

        @Override // tencent.p150e3.FactoryPools.AbstractC1689b
        /* renamed from: a */
        public C3031b mo7249a() {
            try {
                return new C3031b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: tencent.l2.k$b */
    /* loaded from: classes.dex */
    public static final class C3031b implements FactoryPools.AbstractC1691d {

        /* renamed from: a */
        public final MessageDigest f13074a;

        /* renamed from: b */
        public final StateVerifier f13075b = new StateVerifier.C1696b();

        public C3031b(MessageDigest messageDigest) {
            this.f13074a = messageDigest;
        }

        @Override // tencent.p150e3.FactoryPools.AbstractC1691d
        /* renamed from: g */
        public StateVerifier mo7248g() {
            return this.f13075b;
        }
    }

    /* renamed from: a */
    public String m7250a(Key mVar) {
        String a;
        synchronized (this.f13072a) {
            a = this.f13072a.m9261a(mVar);
        }
        if (a == null) {
            C3031b b = this.f13073b.mo6910b();
            Objects.requireNonNull(b, "Argument must not be null");
            C3031b bVar = b;
            try {
                mVar.mo3141b(bVar.f13074a);
                byte[] digest = bVar.f13074a.digest();
                char[] cArr = C1479j.f7213b;
                synchronized (cArr) {
                    for (int i = 0; i < digest.length; i++) {
                        int i2 = digest[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = C1479j.f7212a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    a = new String(cArr);
                }
            } finally {
                this.f13073b.mo6911a(bVar);
            }
        }
        synchronized (this.f13072a) {
            this.f13072a.m9260d(mVar, a);
        }
        return a;
    }
}
