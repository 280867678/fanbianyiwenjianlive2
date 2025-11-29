package com.google.zxing.s;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.a;
import com.google.zxing.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UPCEANExtensionSupport.java */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f7639c = {1, 1, 2};

    /* renamed from: a  reason: collision with root package name */
    private final v f7640a = new v();

    /* renamed from: b  reason: collision with root package name */
    private final w f7641b = new w();

    /* JADX INFO: Access modifiers changed from: package-private */
    public k a(int i, a aVar, int i2) throws NotFoundException {
        int[] a2 = y.a(aVar, i2, false, f7639c);
        try {
            return this.f7641b.a(i, aVar, a2);
        } catch (ReaderException unused) {
            return this.f7640a.a(i, aVar, a2);
        }
    }
}
