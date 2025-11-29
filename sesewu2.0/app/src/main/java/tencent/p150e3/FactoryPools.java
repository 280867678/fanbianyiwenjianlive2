package tencent.p150e3;

import android.util.Log;
import tencent.p150e3.StateVerifier;
import tencent.p427n0.C3331e;
import tencent.p427n0.Pools;
import tencent.p583s1.outline;

/* renamed from: tencent.e3.a */
/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a */
    public static final AbstractC1692e<Object> f8201a = new C1688a();

    /* compiled from: FactoryPools.java */
    /* renamed from: tencent.e3.a$a */
    /* loaded from: classes.dex */
    public class C1688a implements AbstractC1692e<Object> {
        @Override // tencent.p150e3.FactoryPools.AbstractC1692e
        /* renamed from: a */
        public void mo8951a(Object obj) {
        }
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: tencent.e3.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1689b<T> {
        /* renamed from: a */
        T mo7249a();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: tencent.e3.a$c */
    /* loaded from: classes.dex */
    public static final class C1690c<T> implements Pools<T> {

        /* renamed from: a */
        public final AbstractC1689b<T> f8202a;

        /* renamed from: b */
        public final AbstractC1692e<T> f8203b;

        /* renamed from: c */
        public final Pools<T> f8204c;

        public C1690c(Pools<T> cVar, AbstractC1689b<T> bVar, AbstractC1692e<T> eVar) {
            this.f8204c = cVar;
            this.f8202a = bVar;
            this.f8203b = eVar;
        }

        @Override // tencent.p427n0.Pools
        /* renamed from: a */
        public boolean mo6911a(T t) {
            if (t instanceof AbstractC1691d) {
                ((StateVerifier.C1696b) ((AbstractC1691d) t).mo7248g()).f8205a = true;
            }
            this.f8203b.mo8951a(t);
            return this.f8204c.mo6911a(t);
        }

        @Override // tencent.p427n0.Pools
        /* renamed from: b */
        public T mo6910b() {
            T b = this.f8204c.mo6910b();
            if (b == null) {
                b = this.f8202a.mo7249a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder T = outline.m3646T("Created new ");
                    T.append(b.getClass());
                    Log.v("FactoryPools", T.toString());
                }
            }
            if (b instanceof AbstractC1691d) {
                ((StateVerifier.C1696b) ((AbstractC1691d) b).mo7248g()).f8205a = false;
            }
            return b;
        }
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: tencent.e3.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC1691d {
        /* renamed from: g */
        StateVerifier mo7248g();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: tencent.e3.a$e */
    /* loaded from: classes.dex */
    public interface AbstractC1692e<T> {
        /* renamed from: a */
        void mo8951a(T t);
    }

    /* renamed from: a */
    public static <T extends AbstractC1691d> Pools<T> m8952a(int i, AbstractC1689b<T> bVar) {
        return new C1690c(new C3331e(i), bVar, f8201a);
    }
}
