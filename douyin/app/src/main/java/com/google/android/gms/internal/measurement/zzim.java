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
    STRING(r1, 2) { // from class: com.google.android.gms.internal.measurement.j7
    },
    GROUP(r1, 3) { // from class: com.google.android.gms.internal.measurement.l7
    },
    MESSAGE(r1, 2) { // from class: com.google.android.gms.internal.measurement.k7
    },
    BYTES(r1, 2) { // from class: com.google.android.gms.internal.measurement.m7
    },
    UINT32(zzip.INT, 0),
    ENUM(zzip.ENUM, 0),
    SFIXED32(zzip.INT, 5),
    SFIXED64(zzip.LONG, 1),
    SINT32(zzip.INT, 0),
    SINT64(zzip.LONG, 0);
    
    private final zzip zzs;
    private final int zzt;

    static {
        final zzip zzipVar = zzip.STRING;
        final zzip zzipVar2 = zzip.MESSAGE;
        final zzip zzipVar3 = zzip.MESSAGE;
        final zzip zzipVar4 = zzip.BYTE_STRING;
    }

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
    /* synthetic */ zzim(zzip zzipVar, int i, h7 h7Var) {
        this(zzipVar, i);
    }
}
