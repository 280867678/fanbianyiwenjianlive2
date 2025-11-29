package com;

import android.support.p014f.C0460a;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ۖۢۖۢۢۢۖۖۢۖۖۖۖۖۢۢۖۖۢۢۖۖۖۖۢۢۖۖۖۖ */
/* renamed from: com.er */
/* loaded from: classes6.dex */
public final class C4600er implements AbstractC2027O {
    @Override // com.AbstractC2027O
    /* renamed from: a */
    public int mo55348a(InputStream inputStream, AbstractC7969js jsVar) {
        C8112mc mcVar = new C8112mc(inputStream);
        C8056lZ b = mcVar.m43434b(C0460a.f1921f);
        int i = 1;
        if (b != null) {
            try {
                i = b.m43536b(mcVar.f26391f);
            } catch (NumberFormatException unused) {
            }
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    @Override // com.AbstractC2027O
    /* renamed from: a */
    public EnumC12073tP mo55349a(InputStream inputStream) {
        return EnumC12073tP.UNKNOWN;
    }

    @Override // com.AbstractC2027O
    /* renamed from: a */
    public EnumC12073tP mo55347a(ByteBuffer byteBuffer) {
        return EnumC12073tP.UNKNOWN;
    }
}
