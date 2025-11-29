package p067e.p170j.p222b.p223n.p225e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.n.e.b */
/* loaded from: classes.dex */
public final class BinaryShiftToken extends Token {

    /* renamed from: c */
    public final short f16654c;

    /* renamed from: d */
    public final short f16655d;

    public BinaryShiftToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f16654c = (short) i;
        this.f16655d = (short) i2;
    }

    @Override // p067e.p170j.p222b.p223n.p225e.Token
    /* renamed from: a */
    public void mo5843a(BitArray aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f16655d;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.m5839a(31, 5);
                    short s2 = this.f16655d;
                    if (s2 > 62) {
                        aVar.m5839a(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.m5839a(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.m5839a(s2 - 31, 5);
                    }
                }
                aVar.m5839a(bArr[this.f16654c + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f16654c);
        sb.append("::");
        sb.append((this.f16654c + this.f16655d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
