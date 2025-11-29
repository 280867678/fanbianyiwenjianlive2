package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.j */
/* loaded from: classes.dex */
public abstract class AbstractExpandedDecoder {

    /* renamed from: a */
    public final BitArray f16835a;

    /* renamed from: b */
    public final GeneralAppIdDecoder f16836b;

    public AbstractExpandedDecoder(BitArray aVar) {
        this.f16835a = aVar;
        this.f16836b = new GeneralAppIdDecoder(aVar);
    }

    /* renamed from: a */
    public final GeneralAppIdDecoder m5549a() {
        return this.f16836b;
    }

    /* renamed from: b */
    public final BitArray m5547b() {
        return this.f16835a;
    }

    /* renamed from: c */
    public abstract String mo5546c() throws NotFoundException, FormatException;

    /* renamed from: a */
    public static AbstractExpandedDecoder m5548a(BitArray aVar) {
        if (aVar.m5833b(1)) {
            return new AI01AndOtherAIs(aVar);
        }
        if (!aVar.m5833b(2)) {
            return new AnyAIDecoder(aVar);
        }
        int a = GeneralAppIdDecoder.m5526a(aVar, 1, 4);
        if (a == 4) {
            return new AI013103decoder(aVar);
        }
        if (a == 5) {
            return new AI01320xDecoder(aVar);
        }
        int a2 = GeneralAppIdDecoder.m5526a(aVar, 1, 5);
        if (a2 == 12) {
            return new AI01392xDecoder(aVar);
        }
        if (a2 == 13) {
            return new AI01393xDecoder(aVar);
        }
        switch (GeneralAppIdDecoder.m5526a(aVar, 1, 7)) {
            case 56:
                return new AI013x0x1xDecoder(aVar, "310", "11");
            case 57:
                return new AI013x0x1xDecoder(aVar, "320", "11");
            case 58:
                return new AI013x0x1xDecoder(aVar, "310", "13");
            case 59:
                return new AI013x0x1xDecoder(aVar, "320", "13");
            case 60:
                return new AI013x0x1xDecoder(aVar, "310", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 61:
                return new AI013x0x1xDecoder(aVar, "320", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 62:
                return new AI013x0x1xDecoder(aVar, "310", "17");
            case 63:
                return new AI013x0x1xDecoder(aVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
        }
    }
}
