package com.google.zxing.s.c0.g.e;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* compiled from: AI013x0xDecoder.java */
/* loaded from: classes2.dex */
abstract class f extends i {

    /* renamed from: d  reason: collision with root package name */
    private static final int f7581d = 5;
    private static final int e = 15;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.s.c0.g.e.j
    public String c() throws NotFoundException {
        if (b().e() == 60) {
            StringBuilder sb = new StringBuilder();
            a(sb, 5);
            b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
