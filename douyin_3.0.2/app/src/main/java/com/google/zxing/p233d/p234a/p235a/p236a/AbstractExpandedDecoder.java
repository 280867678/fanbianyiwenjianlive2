package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.a.a.a.j */
/* loaded from: classes.dex */
public abstract class AbstractExpandedDecoder {

    /* renamed from: a */
    private final BitArray f23970a;

    /* renamed from: b */
    private final GeneralAppIdDecoder f23971b;

    /* renamed from: a */
    public abstract String mo12986a() throws NotFoundException, FormatException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractExpandedDecoder(BitArray aVar) {
        this.f23970a = aVar;
        this.f23971b = new GeneralAppIdDecoder(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final BitArray m12988b() {
        return this.f23970a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final GeneralAppIdDecoder m12987c() {
        return this.f23971b;
    }

    /* renamed from: a */
    public static AbstractExpandedDecoder m12989a(BitArray aVar) {
        if (aVar.m13136a(1)) {
            return new AI01AndOtherAIs(aVar);
        }
        if (!aVar.m13136a(2)) {
            return new AnyAIDecoder(aVar);
        }
        switch (GeneralAppIdDecoder.m12955a(aVar, 1, 4)) {
            case 4:
                return new AI013103decoder(aVar);
            case 5:
                return new AI01320xDecoder(aVar);
            default:
                switch (GeneralAppIdDecoder.m12955a(aVar, 1, 5)) {
                    case 12:
                        return new AI01392xDecoder(aVar);
                    case 13:
                        return new AI01393xDecoder(aVar);
                    default:
                        switch (GeneralAppIdDecoder.m12955a(aVar, 1, 7)) {
                            case 56:
                                return new AI013x0x1xDecoder(aVar, "310", "11");
                            case 57:
                                return new AI013x0x1xDecoder(aVar, "320", "11");
                            case 58:
                                return new AI013x0x1xDecoder(aVar, "310", "13");
                            case 59:
                                return new AI013x0x1xDecoder(aVar, "320", "13");
                            case 60:
                                return new AI013x0x1xDecoder(aVar, "310", "15");
                            case 61:
                                return new AI013x0x1xDecoder(aVar, "320", "15");
                            case 62:
                                return new AI013x0x1xDecoder(aVar, "310", "17");
                            case 63:
                                return new AI013x0x1xDecoder(aVar, "320", "17");
                            default:
                                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
                        }
                }
        }
    }
}
