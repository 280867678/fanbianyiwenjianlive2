package com.google.android.gms.internal.ads;

import java.lang.Throwable;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfve<V, X extends Throwable, F, T> extends zzfwg<V> implements Runnable {
    @CheckForNull
    public zzfxa<? extends V> zza;
    @CheckForNull
    public Class<X> zzb;
    @CheckForNull
    public F zzc;

    public zzfve(zzfxa<? extends V> zzfxaVar, Class<X> cls, F f) {
        if (zzfxaVar != null) {
            this.zza = zzfxaVar;
            this.zzb = cls;
            if (f != null) {
                this.zzc = f;
                return;
            }
            throw null;
        }
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzfxa<? extends V> r0 = r10.zza
            java.lang.Class<X extends java.lang.Throwable> r1 = r10.zzb
            F r2 = r10.zzc
            r3 = 1
            r4 = 0
            if (r0 != 0) goto Lc
            r5 = 1
            goto Ld
        Lc:
            r5 = 0
        Ld:
            if (r1 != 0) goto L11
            r6 = 1
            goto L12
        L11:
            r6 = 0
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            goto L17
        L16:
            r3 = 0
        L17:
            r3 = r3 | r5
            if (r3 != 0) goto Lb5
            boolean r3 = r10.isCancelled()
            if (r3 == 0) goto L22
            goto Lb5
        L22:
            r3 = 0
            r10.zza = r3
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.zzfxs     // Catch: java.lang.Throwable -> L39 java.util.concurrent.ExecutionException -> L3c
            if (r4 == 0) goto L31
            r4 = r0
            com.google.android.gms.internal.ads.zzfxs r4 = (com.google.android.gms.internal.ads.zzfxs) r4     // Catch: java.lang.Throwable -> L39 java.util.concurrent.ExecutionException -> L3c
            java.lang.Throwable r4 = r4.zzk()     // Catch: java.lang.Throwable -> L39 java.util.concurrent.ExecutionException -> L3c
            goto L32
        L31:
            r4 = r3
        L32:
            if (r4 != 0) goto L3a
            java.lang.Object r5 = com.google.android.gms.internal.ads.zzfwq.zzp(r0)     // Catch: java.lang.Throwable -> L39 java.util.concurrent.ExecutionException -> L3c
            goto L8b
        L39:
            r4 = move-exception
        L3a:
            r5 = r3
            goto L8b
        L3c:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L89
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r7 = java.lang.String.valueOf(r6)
            int r7 = r7.length()
            java.lang.String r8 = java.lang.String.valueOf(r4)
            int r8 = r8.length()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            int r7 = r7 + 35
            int r7 = r7 + r8
            r9.<init>(r7)
            java.lang.String r7 = "Future type "
            r9.append(r7)
            r9.append(r6)
            java.lang.String r6 = " threw "
            r9.append(r6)
            r9.append(r4)
            java.lang.String r4 = " without a cause"
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            r5.<init>(r4)
        L89:
            r4 = r5
            goto L3a
        L8b:
            if (r4 != 0) goto L91
            r10.zzs(r5)
            return
        L91:
            boolean r1 = r1.isInstance(r4)
            if (r1 == 0) goto Lb2
            java.lang.Object r0 = r10.zza(r2, r4)     // Catch: java.lang.Throwable -> La3
            r10.zzb = r3
            r10.zzc = r3
            r10.zzb(r0)
            return
        La3:
            r0 = move-exception
            r10.zzt(r0)     // Catch: java.lang.Throwable -> Lac
            r10.zzb = r3
            r10.zzc = r3
            return
        Lac:
            r0 = move-exception
            r10.zzb = r3
            r10.zzc = r3
            throw r0
        Lb2:
            r10.zzu(r0)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfve.run():void");
    }

    public abstract T zza(F f, X x) throws Exception;

    public abstract void zzb(T t);

    @Override // com.google.android.gms.internal.ads.zzfvg
    @CheckForNull
    public final String zzd() {
        String str;
        zzfxa<? extends V> zzfxaVar = this.zza;
        Class<X> cls = this.zzb;
        F f = this.zzc;
        String zzd = super.zzd();
        if (zzfxaVar != null) {
            String obj = zzfxaVar.toString();
            StringBuilder sb = new StringBuilder(obj.length() + 16);
            sb.append("inputFuture=[");
            sb.append(obj);
            sb.append("], ");
            str = sb.toString();
        } else {
            str = "";
        }
        if (cls != null && f != null) {
            String obj2 = cls.toString();
            String obj3 = f.toString();
            StringBuilder sb2 = new StringBuilder(str.length() + 29 + obj2.length() + obj3.length());
            sb2.append(str);
            sb2.append("exceptionType=[");
            sb2.append(obj2);
            sb2.append("], fallback=[");
            sb2.append(obj3);
            sb2.append("]");
            return sb2.toString();
        } else if (zzd != null) {
            return zzd.length() != 0 ? str.concat(zzd) : new String(str);
        } else {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final void zze() {
        zzq(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
