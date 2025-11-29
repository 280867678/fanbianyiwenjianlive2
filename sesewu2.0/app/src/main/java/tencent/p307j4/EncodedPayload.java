package tencent.p307j4;

import java.util.Arrays;
import java.util.Objects;
import tencent.p214g4.Encoding;
import tencent.p583s1.outline;

/* renamed from: tencent.j4.k */
/* loaded from: classes.dex */
public final class EncodedPayload {

    /* renamed from: a */
    public final Encoding f11473a;

    /* renamed from: b */
    public final byte[] f11474b;

    public EncodedPayload(Encoding aVar, byte[] bArr) {
        Objects.requireNonNull(aVar, "encoding is null");
        Objects.requireNonNull(bArr, "bytes is null");
        this.f11473a = aVar;
        this.f11474b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodedPayload)) {
            return false;
        }
        EncodedPayload kVar = (EncodedPayload) obj;
        if (!this.f11473a.equals(kVar.f11473a)) {
            return false;
        }
        return Arrays.equals(this.f11474b, kVar.f11474b);
    }

    public int hashCode() {
        return ((this.f11473a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11474b);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("EncodedPayload{encoding=");
        T.append(this.f11473a);
        T.append(", bytes=[...]}");
        return T.toString();
    }
}
