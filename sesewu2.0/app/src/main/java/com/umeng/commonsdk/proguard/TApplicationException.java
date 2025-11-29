package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.h */
/* loaded from: classes.dex */
public class TApplicationException extends TException {

    /* renamed from: a */
    public static final int f4435a = 0;

    /* renamed from: b */
    public static final int f4436b = 1;

    /* renamed from: c */
    public static final int f4437c = 2;

    /* renamed from: d */
    public static final int f4438d = 3;

    /* renamed from: e */
    public static final int f4439e = 4;

    /* renamed from: f */
    public static final int f4440f = 5;

    /* renamed from: g */
    public static final int f4441g = 6;

    /* renamed from: h */
    public static final int f4442h = 7;

    /* renamed from: j */
    private static final TStruct f4443j = new TStruct("TApplicationException");

    /* renamed from: k */
    private static final TField f4444k = new TField("message", (byte) 11, 1);

    /* renamed from: l */
    private static final TField f4445l = new TField("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f4446m = 1;

    /* renamed from: i */
    public int f4447i;

    public TApplicationException() {
        this.f4447i = 0;
    }

    /* renamed from: a */
    public int m10574a() {
        return this.f4447i;
    }

    /* renamed from: b */
    public void m10572b(TProtocol ahVar) {
        ahVar.mo10737a(f4443j);
        if (getMessage() != null) {
            ahVar.mo10742a(f4444k);
            ahVar.mo10736a(getMessage());
            ahVar.mo10731c();
        }
        ahVar.mo10742a(f4445l);
        ahVar.mo10744a(this.f4447i);
        ahVar.mo10731c();
        ahVar.mo10730d();
        ahVar.mo10732b();
    }

    /* renamed from: a */
    public static TApplicationException m10573a(TProtocol ahVar) {
        ahVar.mo10724j();
        String str = null;
        int i = 0;
        while (true) {
            TField l = ahVar.mo10722l();
            byte b = l.f4246b;
            if (b == 0) {
                ahVar.mo10723k();
                return new TApplicationException(i, str);
            }
            short s = l.f4247c;
            if (s != 1) {
                if (s != 2) {
                    TProtocolUtil.m10705a(ahVar, b);
                } else if (b == 8) {
                    i = ahVar.mo10711w();
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
            } else if (b == 11) {
                str = ahVar.mo10708z();
            } else {
                TProtocolUtil.m10705a(ahVar, b);
            }
            ahVar.mo10721m();
        }
    }

    public TApplicationException(int i) {
        this.f4447i = 0;
        this.f4447i = i;
    }

    public TApplicationException(int i, String str) {
        super(str);
        this.f4447i = 0;
        this.f4447i = i;
    }

    public TApplicationException(String str) {
        super(str);
        this.f4447i = 0;
    }
}
