package com.google.android.gms.internal.measurement;

/* JADX WARN: Init of enum zzi can be incorrect */
/* JADX WARN: Init of enum zzj can be incorrect */
/* JADX WARN: Init of enum zzk can be incorrect */
/* JADX WARN: Init of enum zzl can be incorrect */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public enum zzim {
    DOUBLE(zzip.DOUBLE, 1),
    FLOAT(zzip.FLOAT, 5),
    INT64(zzip.LONG, 0),
    UINT64(zzip.LONG, 0),
    INT32(zzip.INT, 0),
    FIXED64(zzip.LONG, 1),
    FIXED32(zzip.INT, 5),
    BOOL(zzip.BOOLEAN, 0),
    STRING(r2, 2) { // from class: com.google.android.gms.internal.measurement.hj
    },
    GROUP(r2, 3) { // from class: com.google.android.gms.internal.measurement.hl
    },
    MESSAGE(r2, 2) { // from class: com.google.android.gms.internal.measurement.hk
    },
    BYTES(r2, 2) { // from class: com.google.android.gms.internal.measurement.hm
    },
    UINT32(zzip.INT, 0),
    ENUM(zzip.ENUM, 0),
    SFIXED32(zzip.INT, 5),
    SFIXED64(zzip.LONG, 1),
    SINT32(zzip.INT, 0),
    SINT64(zzip.LONG, 0);
    
    private final zzip zzs;
    private final int zzt;

    zzim(zzip zzipVar, int i) {
        this.zzs = zzipVar;
        this.zzt = i;
    }

    public final zzip zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* synthetic */ zzim(zzip zzipVar, int i, C3645hh hhVar) {
        this(zzipVar, i);
    }

    static {
        final zzip zzipVar = zzip.STRING;
        final zzip zzipVar2 = zzip.MESSAGE;
        final zzip zzipVar3 = zzip.MESSAGE;
        final zzip zzipVar4 = zzip.BYTE_STRING;
    }
}
