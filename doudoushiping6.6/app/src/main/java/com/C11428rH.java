package com;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* compiled from: ۢۖۖۢۖۢۖۖۖۢۢۖۢۖۢۢۖۖۖۢۖۢۢۖۢۖۢۢۢۖ */
/* renamed from: com.rH */
/* loaded from: classes6.dex */
public class C11428rH extends ByteArrayOutputStream {

    /* renamed from: a */
    public final /* synthetic */ C11429rI f39130a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11428rH(C11429rI rIVar, int i) {
        super(i);
        this.f39130a = rIVar;
    }

    @Override // java.io.ByteArrayOutputStream
    public String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, (i <= 0 || ((ByteArrayOutputStream) this).buf[i + (-1)] != 13) ? ((ByteArrayOutputStream) this).count : i - 1, this.f39130a.f39132b.name());
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
