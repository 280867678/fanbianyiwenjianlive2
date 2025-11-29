package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzdu implements Serializable, Iterable<Byte> {
    private static final b3 o0;
    private static final Comparator<zzdu> p0;
    public static final zzdu zza = new f3(f4.f6201c);
    private int zzc = 0;

    static {
        o0 = s2.a() ? new i3(null) : new y2(null);
        p0 = new w2();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzdu a(byte[] bArr) {
        return new f3(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(byte b2) {
        return b2 & 255;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        } else if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder(37);
            sb3.append("End index: ");
            sb3.append(i2);
            sb3.append(" >= ");
            sb3.append(i3);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d3 i(int i) {
        return new d3(i, null);
    }

    public static zzdu zza(byte[] bArr, int i, int i2) {
        b(i, i + i2, bArr.length);
        return new f3(o0.a(bArr, i, i2));
    }

    protected abstract int a(int i, int i2, int i3);

    protected abstract String a(Charset charset);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(v2 v2Var) throws IOException;

    public abstract boolean equals(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte h(int i);

    public final int hashCode() {
        int i = this.zzc;
        if (i == 0) {
            int zza2 = zza();
            i = a(zza2, 0, zza2);
            if (i == 0) {
                i = 1;
            }
            this.zzc = i;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new x2(this);
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zza()));
    }

    public abstract byte zza(int i);

    public abstract int zza();

    public abstract zzdu zza(int i, int i2);

    public final String zzb() {
        return zza() == 0 ? "" : a(f4.f6199a);
    }

    public abstract boolean zzc();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int a() {
        return this.zzc;
    }

    public static zzdu zza(String str) {
        return new f3(str.getBytes(f4.f6199a));
    }
}
