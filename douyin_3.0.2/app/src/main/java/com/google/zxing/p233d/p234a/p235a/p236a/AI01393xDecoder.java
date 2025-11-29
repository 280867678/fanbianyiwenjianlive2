package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.d */
/* loaded from: classes.dex */
public final class AI01393xDecoder extends AI01decoder {

    /* renamed from: b */
    private static final int f23958b = 8;

    /* renamed from: c */
    private static final int f23959c = 2;

    /* renamed from: d */
    private static final int f23960d = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01393xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException, FormatException {
        if (m12988b().m13137a() >= 48) {
            StringBuilder sb = new StringBuilder();
            m12993b(sb, 8);
            int a = m12987c().m12957a(48, 2);
            sb.append("(393");
            sb.append(a);
            sb.append(')');
            int a2 = m12987c().m12957a(50, 10);
            if (a2 / 100 == 0) {
                sb.append('0');
            }
            if (a2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(a2);
            sb.append(m12987c().m12956a(60, (String) null).m12972a());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
