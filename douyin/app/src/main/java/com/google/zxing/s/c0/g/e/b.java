package com.google.zxing.s.c0.g.e;

import com.google.zxing.common.a;

/* compiled from: AI01320xDecoder.java */
/* loaded from: classes2.dex */
final class b extends f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.s.c0.g.e.i
    protected int a(int i) {
        return i < 10000 ? i : i - 10000;
    }

    @Override // com.google.zxing.s.c0.g.e.i
    protected void b(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
