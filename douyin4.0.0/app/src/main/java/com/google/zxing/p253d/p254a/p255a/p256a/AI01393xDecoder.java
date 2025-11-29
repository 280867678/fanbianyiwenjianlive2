package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.d */
/* loaded from: classes2.dex */
public final class AI01393xDecoder extends AI01decoder {

    /* renamed from: b */
    private static final int f25984b = 8;

    /* renamed from: c */
    private static final int f25985c = 2;

    /* renamed from: d */
    private static final int f25986d = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01393xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo15571a() throws NotFoundException, FormatException {
        if (m15573b().m15722a() >= 48) {
            StringBuilder sb = new StringBuilder();
            m15578b(sb, 8);
            int a = m15572c().m15542a(48, 2);
            sb.append("(393");
            sb.append(a);
            sb.append(')');
            int a2 = m15572c().m15542a(50, 10);
            if (a2 / 100 == 0) {
                sb.append('0');
            }
            if (a2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(a2);
            sb.append(m15572c().m15541a(60, (String) null).m15557a());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
