package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
abstract class t6<T, B> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract B a();

    abstract T a(B b2);

    abstract void a(B b2, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(B b2, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(B b2, int i, zzdu zzduVar);

    abstract void a(B b2, int i, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(T t, o7 o7Var) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(Object obj, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean a(c6 c6Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(B b2, c6 c6Var) throws IOException {
        int zzb = c6Var.zzb();
        int i = zzb >>> 3;
        int i2 = zzb & 7;
        if (i2 == 0) {
            a((t6<T, B>) b2, i, c6Var.p());
            return true;
        } else if (i2 == 1) {
            b(b2, i, c6Var.n());
            return true;
        } else if (i2 == 2) {
            a((t6<T, B>) b2, i, c6Var.f());
            return true;
        } else if (i2 == 3) {
            B a2 = a();
            int i3 = 4 | (i << 3);
            while (c6Var.zza() != Integer.MAX_VALUE && a((t6<T, B>) a2, c6Var)) {
            }
            if (i3 == c6Var.zzb()) {
                a((t6<T, B>) b2, i, (int) a((t6<T, B>) a2));
                return true;
            }
            throw zzfo.e();
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                a((t6<T, B>) b2, i, c6Var.w());
                return true;
            }
            throw zzfo.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T b(Object obj);

    abstract void b(B b2, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(T t, o7 o7Var) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(Object obj, B b2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract B c(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T c(T t, T t2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int e(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int f(T t);
}
