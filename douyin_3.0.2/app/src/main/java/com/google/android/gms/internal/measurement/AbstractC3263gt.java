package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gt */
/* loaded from: classes.dex */
abstract class AbstractC3263gt<T, B> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract B mo17689a();

    /* renamed from: a */
    abstract T mo17687a(B b);

    /* renamed from: a */
    abstract void mo17686a(B b, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo17685a(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo17684a(B b, int i, zzdu zzduVar);

    /* renamed from: a */
    abstract void mo17683a(B b, int i, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo17681a(T t, AbstractC3289ho hoVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo17680a(Object obj, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract boolean mo17688a(AbstractC3246gc gcVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract T mo17679b(Object obj);

    /* renamed from: b */
    abstract void mo17678b(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo17677b(T t, AbstractC3289ho hoVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo17676b(Object obj, B b);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract B mo17675c(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract T mo17674c(T t, T t2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract void mo17673d(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo17672e(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract int mo17671f(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m17690a(B b, AbstractC3246gc gcVar) throws IOException {
        int b2 = gcVar.mo17812b();
        int i = b2 >>> 3;
        switch (b2 & 7) {
            case 0:
                mo17685a((AbstractC3263gt<T, B>) b, i, gcVar.mo17800g());
                return true;
            case 1:
                mo17678b(b, i, gcVar.mo17796i());
                return true;
            case 2:
                mo17684a((AbstractC3263gt<T, B>) b, i, gcVar.mo17786n());
                return true;
            case 3:
                B a = mo17689a();
                int i2 = (i << 3) | 4;
                while (gcVar.mo17817a() != Integer.MAX_VALUE && m17690a((AbstractC3263gt<T, B>) a, gcVar)) {
                }
                if (i2 == gcVar.mo17812b()) {
                    mo17683a((AbstractC3263gt<T, B>) b, i, (int) mo17687a((AbstractC3263gt<T, B>) a));
                    return true;
                }
                throw zzfo.m16602e();
            case 4:
                return false;
            case 5:
                mo17686a((AbstractC3263gt<T, B>) b, i, gcVar.mo17794j());
                return true;
            default:
                throw zzfo.m16601f();
        }
    }
}
