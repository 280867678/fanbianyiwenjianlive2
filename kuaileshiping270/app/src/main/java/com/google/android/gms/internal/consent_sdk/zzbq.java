package com.google.android.gms.internal.consent_sdk;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzbq {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[zzbs.values().length];
        zzb = iArr;
        try {
            iArr[zzbs.DEBUG_PARAM_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzb[zzbs.ALWAYS_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zzb[zzbs.GEO_OVERRIDE_EEA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzb[zzbs.GEO_OVERRIDE_NON_EEA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[zzbu.zza().length];
        zza = iArr2;
        try {
            iArr2[zzbu.zza - 1] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zza[zzbu.zzb - 1] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            zza[zzbu.zzc - 1] = 3;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
