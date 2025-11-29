package com.google.zxing.s.c0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI01393xDecoder.java */
/* loaded from: classes2.dex */
public final class d extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final int f7579d = 8;
    private static final int e = 2;
    private static final int f = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.s.c0.g.e.j
    public String c() throws NotFoundException, FormatException {
        if (b().e() >= 48) {
            StringBuilder sb = new StringBuilder();
            a(sb, 8);
            int a2 = a().a(48, 2);
            sb.append("(393");
            sb.append(a2);
            sb.append(')');
            int a3 = a().a(50, 10);
            if (a3 / 100 == 0) {
                sb.append('0');
            }
            if (a3 / 10 == 0) {
                sb.append('0');
            }
            sb.append(a3);
            sb.append(a().a(60, (String) null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
