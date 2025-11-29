package tencent.p805z6;

import java.util.ArrayList;
import java.util.List;
import tencent.p679v4.ParserException;
import tencent.p774y6.CodecSpecificDataUtil;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.z6.l */
/* loaded from: classes.dex */
public final class AvcConfig {

    /* renamed from: a */
    public final List<byte[]> f27271a;

    /* renamed from: b */
    public final int f27272b;

    /* renamed from: c */
    public final int f27273c;

    /* renamed from: d */
    public final int f27274d;

    /* renamed from: e */
    public final float f27275e;

    /* renamed from: f */
    public final String f27276f;

    public AvcConfig(List<byte[]> list, int i, int i2, int i3, float f, String str) {
        this.f27271a = list;
        this.f27272b = i;
        this.f27273c = i2;
        this.f27274d = i3;
        this.f27275e = f;
        this.f27276f = str;
    }

    /* renamed from: a */
    public static byte[] m189a(ParsableByteArray b0Var) {
        int y = b0Var.m706y();
        int i = b0Var.f26284b;
        b0Var.m731F(y);
        byte[] bArr = b0Var.f26283a;
        byte[] bArr2 = CodecSpecificDataUtil.f26322a;
        byte[] bArr3 = new byte[bArr2.length + y];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, y);
        return bArr3;
    }

    /* renamed from: b */
    public static AvcConfig m188b(ParsableByteArray b0Var) {
        int i;
        try {
            b0Var.m731F(4);
            int t = (b0Var.m711t() & 3) + 1;
            if (t != 3) {
                ArrayList arrayList = new ArrayList();
                int t2 = b0Var.m711t() & 31;
                for (int i2 = 0; i2 < t2; i2++) {
                    arrayList.add(m189a(b0Var));
                }
                int t3 = b0Var.m711t();
                for (int i3 = 0; i3 < t3; i3++) {
                    arrayList.add(m189a(b0Var));
                }
                float f = 1.0f;
                String str = null;
                int i4 = -1;
                if (t2 > 0) {
                    NalUnitUtil.C6970b d = NalUnitUtil.m561d((byte[]) arrayList.get(0), t, ((byte[]) arrayList.get(0)).length);
                    int i5 = d.f26408e;
                    int i6 = d.f26409f;
                    float f2 = d.f26410g;
                    str = CodecSpecificDataUtil.m681a(d.f26404a, d.f26405b, d.f26406c);
                    i4 = i5;
                    i = i6;
                    f = f2;
                } else {
                    i = -1;
                }
                return new AvcConfig(arrayList, t, i4, i, f, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
