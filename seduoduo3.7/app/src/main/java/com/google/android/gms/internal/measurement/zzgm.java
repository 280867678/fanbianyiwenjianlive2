package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzgm implements Serializable, Iterable<Byte> {

    /* renamed from: a */
    public static final zzgm f20515a = new zzgw(zzhx.f20666c);

    /* renamed from: b */
    public static final zzgs f20516b;

    /* renamed from: c */
    public static final Comparator<zzgm> f20517c;

    /* renamed from: d */
    public int f20518d = 0;

    static {
        f20516b = zzgj.m23791a() ? new zzgz(null) : new zzgq(null);
        f20517c = new zzgo();
    }

    /* renamed from: a */
    public static zzgm m23782a(byte[] bArr, int i, int i2) {
        m23780b(i, i + i2, bArr.length);
        return new zzgw(f20516b.mo23760a(bArr, i, i2));
    }

    /* renamed from: b */
    public static int m23781b(byte b) {
        return b & 255;
    }

    /* renamed from: b */
    public static int m23780b(int i, int i2, int i3) {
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

    /* renamed from: c */
    public static zzgu m23779c(int i) {
        return new zzgu(i, null);
    }

    /* renamed from: a */
    public abstract byte mo23773a(int i);

    /* renamed from: a */
    public abstract int mo23771a(int i, int i2, int i3);

    /* renamed from: a */
    public abstract zzgm mo23772a(int i, int i2);

    /* renamed from: a */
    public abstract String mo23768a(Charset charset);

    /* renamed from: a */
    public abstract void mo23769a(zzgn zzgnVar) throws IOException;

    /* renamed from: b */
    public abstract byte mo23766b(int i);

    /* renamed from: b */
    public abstract int mo23767b();

    /* renamed from: e */
    public abstract boolean mo23765e();

    public abstract boolean equals(Object obj);

    /* renamed from: h */
    public final int m23778h() {
        return this.f20518d;
    }

    public final int hashCode() {
        int i = this.f20518d;
        if (i == 0) {
            int b = mo23767b();
            i = mo23771a(b, 0, b);
            if (i == 0) {
                i = 1;
            }
            this.f20518d = i;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzgp(this);
    }

    /* renamed from: l */
    public final String m23777l() {
        return mo23767b() == 0 ? "" : mo23768a(zzhx.f20664a);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(mo23767b());
        objArr[2] = mo23767b() <= 50 ? zzkj.m23267a(this) : String.valueOf(zzkj.m23267a(mo23772a(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    /* renamed from: a */
    public static zzgm m23783a(byte[] bArr) {
        return new zzgw(bArr);
    }

    /* renamed from: a */
    public static zzgm m23784a(String str) {
        return new zzgw(str.getBytes(zzhx.f20664a));
    }
}
