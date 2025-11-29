package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzdu implements Serializable, Iterable<Byte> {

    /* renamed from: a */
    private static final AbstractC3157db f20533a;

    /* renamed from: b */
    private static final Comparator<zzdu> f20534b;
    public static final zzdu zza = new C3161df(C3195ef.f20127b);
    private int zzc = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m16694b(byte b) {
        return b & 255;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract byte mo16699a(int i);

    /* renamed from: a */
    protected abstract int mo16698a(int i, int i2, int i3);

    /* renamed from: a */
    protected abstract String mo16696a(Charset charset);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo16697a(AbstractC3150cv cvVar) throws IOException;

    public abstract boolean equals(Object obj);

    public abstract byte zza(int i);

    public abstract int zza();

    public abstract zzdu zza(int i, int i2);

    public abstract boolean zzc();

    public static zzdu zza(byte[] bArr, int i, int i2) {
        m16692b(i, i + i2, bArr.length);
        return new C3161df(f20533a.mo18085a(bArr, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static zzdu m16695a(byte[] bArr) {
        return new C3161df(bArr);
    }

    public static zzdu zza(String str) {
        return new C3161df(str.getBytes(C3195ef.f20126a));
    }

    public final String zzb() {
        return zza() == 0 ? "" : mo16696a(C3195ef.f20126a);
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i == 0) {
            int zza2 = zza();
            i = mo16698a(zza2, 0, zza2);
            if (i == 0) {
                i = 1;
            }
            this.zzc = i;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3159dd m16693b(int i) {
        return new C3159dd(i, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m16701a() {
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m16692b(int i, int i2, int i3) {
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

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zza()));
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new C3152cx(this);
    }

    static {
        f20533a = C3147cs.m18099a() ? new C3164di(null) : new C3153cy(null);
        f20534b = new C3151cw();
    }
}
