package com.google.android.gms.tagmanager;

/* access modifiers changed from: package-private */
public final class zzgj extends Number implements Comparable<zzgj> {
    private double zzkki;
    private long zzkkj;
    private boolean zzkkk = false;

    private zzgj(double d) {
        this.zzkki = d;
    }

    private zzgj(long j) {
        this.zzkkj = j;
    }

    public static zzgj zza(Double d) {
        return new zzgj(d.doubleValue());
    }

    public static zzgj zzbi(long j) {
        return new zzgj(j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        return new com.google.android.gms.tagmanager.zzgj(java.lang.Double.parseDouble(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.valueOf(r3).concat(" is not a valid TypedNumber"));
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000a */
    public static zzgj zzmb(String str) throws NumberFormatException {
        return new zzgj(Long.parseLong(str));
    }

    public final byte byteValue() {
        return (byte) ((int) longValue());
    }

    public final double doubleValue() {
        return this.zzkkk ? (double) this.zzkkj : this.zzkki;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgj) && compareTo((zzgj) obj) == 0;
    }

    public final float floatValue() {
        return (float) doubleValue();
    }

    public final int hashCode() {
        return new Long(longValue()).hashCode();
    }

    public final int intValue() {
        return (int) longValue();
    }

    public final long longValue() {
        return this.zzkkk ? this.zzkkj : (long) this.zzkki;
    }

    public final short shortValue() {
        return (short) ((int) longValue());
    }

    public final String toString() {
        return this.zzkkk ? Long.toString(this.zzkkj) : Double.toString(this.zzkki);
    }

    /* renamed from: zza */
    public final int compareTo(zzgj zzgj) {
        return (!this.zzkkk || !zzgj.zzkkk) ? Double.compare(doubleValue(), zzgj.doubleValue()) : new Long(this.zzkkj).compareTo(Long.valueOf(zzgj.zzkkj));
    }

    public final boolean zzbgk() {
        return !this.zzkkk;
    }

    public final boolean zzbgl() {
        return this.zzkkk;
    }
}
