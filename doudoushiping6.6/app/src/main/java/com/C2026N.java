package com;

import java.io.InputStream;

/* compiled from: ۖۢۖۢۖۢۖۢۢۢۢۢۖۢۖۖۖۖۖۢۖۖۢۢۢۖۢۢۢۖ */
/* renamed from: com.N */
/* loaded from: classes6.dex */
public final class C2026N implements AbstractC2022J {

    /* renamed from: a */
    public final InputStream f4016a;

    public C2026N(InputStream inputStream) {
        this.f4016a = inputStream;
    }

    @Override // com.AbstractC2022J
    /* renamed from: a */
    public int mo68446a(byte[] bArr, int i) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = this.f4016a.read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 != 0 || i3 != -1) {
            return i2;
        }
        throw new C2025M();
    }

    @Override // com.AbstractC2022J
    /* renamed from: a */
    public short mo68447a() {
        int read = this.f4016a.read();
        if (read != -1) {
            return (short) read;
        }
        throw new C2025M();
    }

    @Override // com.AbstractC2022J
    /* renamed from: b */
    public int mo68445b() {
        return (mo68447a() << 8) | mo68447a();
    }

    @Override // com.AbstractC2022J
    public long skip(long j) {
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long skip = this.f4016a.skip(j2);
            if (skip <= 0) {
                if (this.f4016a.read() == -1) {
                    break;
                }
                skip = 1;
            }
            j2 -= skip;
        }
        return j - j2;
    }
}
