package com.google.zxing.p219a.p220a;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7073c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.umeng.commonsdk.proguard.C16075n;
import java.util.Map;

/* renamed from: com.google.zxing.a.a.c */
/* loaded from: classes4.dex */
public final class C7004c {

    /* renamed from: a */
    private static final int f23031a = 0;

    /* renamed from: b */
    private static final int f23032b = 1;

    /* renamed from: c */
    private static final int f23033c = 2;

    /* renamed from: d */
    private final C7073c f23034d = new C7073c(C7071a.f23276h);

    /* renamed from: a */
    public C7063d m47086a(C7061b bVar) throws ChecksumException, FormatException {
        return m47085a(bVar, null);
    }

    /* renamed from: a */
    public C7063d m47085a(C7061b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a = new C7002a(bVar).m47096a();
        m47084a(a, 0, 10, 10, 0);
        int i = a[0] & C16075n.f50006m;
        if (i == 2 || i == 3 || i == 4) {
            m47084a(a, 20, 84, 40, 1);
            m47084a(a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else if (i == 5) {
            m47084a(a, 20, 68, 56, 1);
            m47084a(a, 20, 68, 56, 2);
            bArr = new byte[78];
        } else {
            throw FormatException.getFormatInstance();
        }
        System.arraycopy(a, 0, bArr, 0, 10);
        System.arraycopy(a, 20, bArr, 10, bArr.length - 10);
        return C7003b.m47093a(bArr, i);
    }

    /* renamed from: a */
    private void m47084a(byte[] bArr, int i, int i2, int i3, int i4) throws ChecksumException {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f23034d.m46706a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
