package tencent.p556r5;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import tencent.p060b9.C1048c;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p525q5.SimpleMetadataDecoder;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.r5.b */
/* loaded from: classes.dex */
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    @Override // tencent.p525q5.SimpleMetadataDecoder
    /* renamed from: b */
    public Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            ParsableBitArray a0Var = new ParsableBitArray(byteBuffer.array(), byteBuffer.limit());
            a0Var.m738n(12);
            int d = (a0Var.m748d() + a0Var.m745g(12)) - 4;
            a0Var.m738n(44);
            a0Var.m737o(a0Var.m745g(12));
            a0Var.m738n(16);
            ArrayList arrayList = new ArrayList();
            while (a0Var.m748d() < d) {
                a0Var.m738n(48);
                int g = a0Var.m745g(8);
                a0Var.m738n(4);
                int d2 = a0Var.m748d() + a0Var.m745g(12);
                String str = null;
                String str2 = null;
                while (a0Var.m748d() < d2) {
                    int g2 = a0Var.m745g(8);
                    int g3 = a0Var.m745g(8);
                    int d3 = a0Var.m748d() + g3;
                    if (g2 == 2) {
                        int g4 = a0Var.m745g(16);
                        a0Var.m738n(8);
                        if (g4 != 3) {
                        }
                        while (a0Var.m748d() < d3) {
                            int g5 = a0Var.m745g(8);
                            Charset charset = C1048c.f5974a;
                            byte[] bArr = new byte[g5];
                            a0Var.m743i(bArr, 0, g5);
                            str = new String(bArr, charset);
                            int g6 = a0Var.m745g(8);
                            for (int i = 0; i < g6; i++) {
                                a0Var.m737o(a0Var.m745g(8));
                            }
                        }
                    } else if (g2 == 21) {
                        Charset charset2 = C1048c.f5974a;
                        byte[] bArr2 = new byte[g3];
                        a0Var.m743i(bArr2, 0, g3);
                        str2 = new String(bArr2, charset2);
                    }
                    a0Var.m740l(d3 * 8);
                }
                a0Var.m740l(d2 * 8);
                if (!(str == null || str2 == null)) {
                    arrayList.add(new AppInfoTable(g, str2.length() != 0 ? str.concat(str2) : new String(str)));
                }
            }
            if (!arrayList.isEmpty()) {
                return new Metadata(arrayList);
            }
        }
        return null;
    }
}
