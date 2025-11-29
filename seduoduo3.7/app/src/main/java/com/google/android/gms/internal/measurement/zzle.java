package com.google.android.gms.internal.measurement;

/* JADX WARN: Init of enum i can be incorrect */
/* JADX WARN: Init of enum j can be incorrect */
/* JADX WARN: Init of enum k can be incorrect */
/* JADX WARN: Init of enum l can be incorrect */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public enum zzle {
    DOUBLE(zzlh.DOUBLE, 1),
    FLOAT(zzlh.FLOAT, 5),
    INT64(zzlh.LONG, 0),
    UINT64(zzlh.LONG, 0),
    INT32(zzlh.INT, 0),
    FIXED64(zzlh.LONG, 1),
    FIXED32(zzlh.INT, 5),
    BOOL(zzlh.BOOLEAN, 0),
    STRING(r1, 2) { // from class: com.google.android.gms.internal.measurement.zzld
    },
    GROUP(r1, 3) { // from class: com.google.android.gms.internal.measurement.zzlg
    },
    MESSAGE(r1, 2) { // from class: com.google.android.gms.internal.measurement.zzlf
    },
    BYTES(r1, 2) { // from class: com.google.android.gms.internal.measurement.zzli
    },
    UINT32(zzlh.INT, 0),
    ENUM(zzlh.ENUM, 0),
    SFIXED32(zzlh.INT, 5),
    SFIXED64(zzlh.LONG, 1),
    SINT32(zzlh.INT, 0),
    SINT64(zzlh.LONG, 0);
    

    /* renamed from: t */
    public final zzlh f20836t;

    /* renamed from: u */
    public final int f20837u;

    static {
        final zzlh zzlhVar = zzlh.STRING;
        final zzlh zzlhVar2 = zzlh.MESSAGE;
        final zzlh zzlhVar3 = zzlh.MESSAGE;
        final zzlh zzlhVar4 = zzlh.BYTE_STRING;
    }

    zzle(zzlh zzlhVar, int i) {
        this.f20836t = zzlhVar;
        this.f20837u = i;
    }

    /* renamed from: b */
    public final zzlh m23139b() {
        return this.f20836t;
    }

    /* renamed from: l */
    public final int m23138l() {
        return this.f20837u;
    }

    /* synthetic */ zzle(zzlh zzlhVar, int i, zzlb zzlbVar) {
        this(zzlhVar, i);
    }
}
