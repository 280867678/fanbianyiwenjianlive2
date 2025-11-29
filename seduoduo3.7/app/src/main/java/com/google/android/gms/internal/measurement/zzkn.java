package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzkn<T, B> {
    /* renamed from: a */
    public abstract B mo23260a();

    /* renamed from: a */
    public abstract T mo23258a(B b);

    /* renamed from: a */
    public abstract void mo23257a(B b, int i, int i2);

    /* renamed from: a */
    public abstract void mo23256a(B b, int i, long j);

    /* renamed from: a */
    public abstract void mo23255a(B b, int i, zzgm zzgmVar);

    /* renamed from: a */
    public abstract void mo23254a(B b, int i, T t);

    /* renamed from: a */
    public abstract void mo23252a(T t, zzlk zzlkVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23251a(Object obj, T t);

    /* renamed from: a */
    public abstract boolean mo23259a(zzjw zzjwVar);

    /* renamed from: a */
    public final boolean m23261a(B b, zzjw zzjwVar) throws IOException {
        int l = zzjwVar.mo23366l();
        int i = l >>> 3;
        int i2 = l & 7;
        if (i2 == 0) {
            mo23256a((zzkn<T, B>) b, i, zzjwVar.mo23368k());
            return true;
        } else if (i2 == 1) {
            mo23249b(b, i, zzjwVar.mo23356q());
            return true;
        } else if (i2 == 2) {
            mo23255a((zzkn<T, B>) b, i, zzjwVar.mo23351u());
            return true;
        } else if (i2 == 3) {
            B a = mo23260a();
            int i3 = 4 | (i << 3);
            while (zzjwVar.mo23385b() != Integer.MAX_VALUE && m23261a((zzkn<T, B>) a, zzjwVar)) {
            }
            if (i3 == zzjwVar.mo23366l()) {
                mo23254a((zzkn<T, B>) b, i, (int) mo23258a((zzkn<T, B>) a));
                return true;
            }
            throw zzig.m23521f();
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                mo23257a((zzkn<T, B>) b, i, zzjwVar.mo23354r());
                return true;
            }
            throw zzig.m23520g();
        }
    }

    /* renamed from: b */
    public abstract T mo23250b(Object obj);

    /* renamed from: b */
    public abstract void mo23249b(B b, int i, long j);

    /* renamed from: b */
    public abstract void mo23248b(T t, zzlk zzlkVar) throws IOException;

    /* renamed from: b */
    public abstract void mo23247b(Object obj, B b);

    /* renamed from: c */
    public abstract B mo23246c(Object obj);

    /* renamed from: c */
    public abstract T mo23245c(T t, T t2);

    /* renamed from: d */
    public abstract void mo23244d(Object obj);

    /* renamed from: e */
    public abstract int mo23243e(T t);

    /* renamed from: f */
    public abstract int mo23242f(T t);
}
