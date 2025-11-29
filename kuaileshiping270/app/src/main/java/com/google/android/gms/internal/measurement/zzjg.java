package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzjg implements zzit {
    public final zziw zza;
    public final String zzb;
    public final Object[] zzc;
    public final int zzd;

    public zzjg(zziw zziwVar, String str, Object[] objArr) {
        char c;
        Throwable e;
        this.zza = zziwVar;
        this.zzb = str;
        this.zzc = objArr;
        int i = 1;
        try {
            c = str.charAt(0);
        } catch (StringIndexOutOfBoundsException unused) {
            char[] charArray = str.toCharArray();
            String str2 = new String(charArray);
            try {
                try {
                    c = str2.charAt(0);
                    str = str2;
                } catch (StringIndexOutOfBoundsException unused2) {
                    char[] cArr = new char[str2.length()];
                    str2.getChars(0, str2.length(), cArr, 0);
                    String str3 = new String(cArr);
                    try {
                        c = str3.charAt(0);
                        str = str3;
                    } catch (ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException e2) {
                        e = e2;
                        str2 = str3;
                        throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                e = e3;
                throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
            } catch (StringIndexOutOfBoundsException e4) {
                e = e4;
                throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
            }
        }
        if (c < 55296) {
            this.zzd = c;
            return;
        }
        int i2 = c & 8191;
        int i3 = 13;
        while (true) {
            i++;
            char charAt = str.charAt(i);
            if (charAt >= 55296) {
                i2 |= (charAt & 8191) << i3;
                i3 += 13;
            } else {
                this.zzd = (charAt << i3) | i2;
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    public final boolean zza() {
        return (this.zzd & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    public final zziw zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    public final int zzc() {
        return (this.zzd & 1) == 1 ? 1 : 2;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
