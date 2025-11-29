package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgpq<T> implements zzgqe, zzgpl {
    public static final Object zza = new Object();
    public volatile zzgqe<T> zzb;
    public volatile Object zzc = zza;

    public zzgpq(zzgqe<T> zzgqeVar) {
        this.zzb = zzgqeVar;
    }

    public static <P extends zzgqe<T>, T> zzgpl<T> zza(P p) {
        if (p instanceof zzgpl) {
            return (zzgpl) p;
        }
        if (p != null) {
            return new zzgpq(p);
        }
        throw null;
    }

    public static <P extends zzgqe<T>, T> zzgqe<T> zzc(P p) {
        if (p != null) {
            return p instanceof zzgpq ? p : new zzgpq(p);
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final T zzb() {
        T t = (T) this.zzc;
        if (t == zza) {
            synchronized (this) {
                t = this.zzc;
                if (t == zza) {
                    t = this.zzb.zzb();
                    Object obj = this.zzc;
                    if (!(obj == zza || obj == t)) {
                        String valueOf = String.valueOf(obj);
                        String valueOf2 = String.valueOf(t);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 118 + String.valueOf(valueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(valueOf);
                        sb.append(" & ");
                        sb.append(valueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.zzc = t;
                    this.zzb = null;
                }
            }
        }
        return t;
    }
}
