package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gt */
/* loaded from: classes.dex */
abstract class AbstractC3626gt<T, B> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract B mo20274a();

    /* renamed from: a */
    abstract T mo20272a(B b);

    /* renamed from: a */
    abstract void mo20271a(B b, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo20270a(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo20269a(B b, int i, zzdu zzduVar);

    /* renamed from: a */
    abstract void mo20268a(B b, int i, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo20266a(T t, AbstractC3652ho hoVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo20265a(Object obj, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract boolean mo20273a(AbstractC3609gc gcVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract T mo20264b(Object obj);

    /* renamed from: b */
    abstract void mo20263b(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo20262b(T t, AbstractC3652ho hoVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo20261b(Object obj, B b);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract B mo20260c(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract T mo20259c(T t, T t2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract void mo20258d(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo20257e(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract int mo20256f(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m20275a(B b, AbstractC3609gc gcVar) throws IOException {
        int b2 = gcVar.mo20397b();
        int i = b2 >>> 3;
        switch (b2 & 7) {
            case 0:
                mo20270a((AbstractC3626gt<T, B>) b, i, gcVar.mo20385g());
                return true;
            case 1:
                mo20263b(b, i, gcVar.mo20381i());
                return true;
            case 2:
                mo20269a((AbstractC3626gt<T, B>) b, i, gcVar.mo20371n());
                return true;
            case 3:
                B a = mo20274a();
                int i2 = (i << 3) | 4;
                while (gcVar.mo20402a() != Integer.MAX_VALUE && m20275a((AbstractC3626gt<T, B>) a, gcVar)) {
                }
                if (i2 == gcVar.mo20397b()) {
                    mo20268a((AbstractC3626gt<T, B>) b, i, (int) mo20272a((AbstractC3626gt<T, B>) a));
                    return true;
                }
                throw zzfo.m19187e();
            case 4:
                return false;
            case 5:
                mo20271a((AbstractC3626gt<T, B>) b, i, gcVar.mo20379j());
                return true;
            default:
                throw zzfo.m19186f();
        }
    }
}
