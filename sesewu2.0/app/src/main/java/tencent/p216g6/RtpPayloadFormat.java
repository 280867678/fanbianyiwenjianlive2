package tencent.p216g6;

import java.util.Map;
import tencent.p092c9.ImmutableMap;
import tencent.p679v4.Format;

/* renamed from: tencent.g6.o */
/* loaded from: classes.dex */
public final class RtpPayloadFormat {

    /* renamed from: a */
    public final int f9763a;

    /* renamed from: b */
    public final int f9764b;

    /* renamed from: c */
    public final Format f9765c;

    /* renamed from: d */
    public final ImmutableMap<String, String> f9766d;

    public RtpPayloadFormat(Format y0Var, int i, int i2, Map<String, String> map) {
        this.f9763a = i;
        this.f9764b = i2;
        this.f9765c = y0Var;
        this.f9766d = ImmutableMap.m9411a(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPayloadFormat.class != obj.getClass()) {
            return false;
        }
        RtpPayloadFormat oVar = (RtpPayloadFormat) obj;
        return this.f9763a == oVar.f9763a && this.f9764b == oVar.f9764b && this.f9765c.equals(oVar.f9765c) && this.f9766d.equals(oVar.f9766d);
    }

    public int hashCode() {
        int hashCode = this.f9765c.hashCode();
        return this.f9766d.hashCode() + ((hashCode + ((((217 + this.f9763a) * 31) + this.f9764b) * 31)) * 31);
    }
}
