package tencent.p465o7;

/* JADX WARN: Init of enum c can be incorrect */
/* JADX WARN: Init of enum d can be incorrect */
/* JADX WARN: Init of enum e can be incorrect */
/* JADX WARN: Init of enum f can be incorrect */
/* JADX WARN: Init of enum g can be incorrect */
/* JADX WARN: Init of enum j can be incorrect */
/* JADX WARN: Init of enum k can be incorrect */
/* JADX WARN: Init of enum m can be incorrect */
/* JADX WARN: Init of enum o can be incorrect */
/* JADX WARN: Init of enum p can be incorrect */
/* JADX WARN: Init of enum q can be incorrect */
/* JADX WARN: Init of enum r can be incorrect */
/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.ka */
/* loaded from: classes.dex */
public enum EnumC3827ka {
    DOUBLE(EnumC3842la.DOUBLE),
    FLOAT(EnumC3842la.FLOAT),
    INT64(r4),
    UINT64(r4),
    INT32(r10),
    FIXED64(r4),
    FIXED32(r10),
    BOOL(EnumC3842la.BOOLEAN),
    STRING(EnumC3842la.STRING),
    GROUP(r14),
    MESSAGE(r14),
    BYTES(EnumC3842la.BYTE_STRING),
    UINT32(r10),
    ENUM(EnumC3842la.ENUM),
    SFIXED32(r10),
    SFIXED64(r4),
    SINT32(r10),
    SINT64(r4);
    
    private final EnumC3842la zzt;

    static {
        EnumC3842la laVar = EnumC3842la.LONG;
        EnumC3842la laVar2 = EnumC3842la.INT;
        EnumC3842la laVar3 = EnumC3842la.MESSAGE;
    }

    EnumC3827ka(EnumC3842la laVar) {
        this.zzt = laVar;
    }

    /* renamed from: a */
    public final EnumC3842la m6080a() {
        return this.zzt;
    }
}
