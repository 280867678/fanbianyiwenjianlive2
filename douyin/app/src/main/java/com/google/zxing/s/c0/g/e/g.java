package com.google.zxing.s.c0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI01AndOtherAIs.java */
/* loaded from: classes2.dex */
public final class g extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final int f7582d = 4;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.s.c0.g.e.j
    public String c() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(a().a(4, 4));
        a(sb, 8, length);
        return a().a(sb, 48);
    }
}
