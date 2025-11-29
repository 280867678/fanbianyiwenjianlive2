package tencent.p465o7;

import com.umeng.commonsdk.statistics.UMErrorCode;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.fa */
/* loaded from: classes.dex */
public abstract class AbstractC3752fa {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final boolean m6189a(byte[] bArr, int i, int i2) {
        int i3;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i < i2) {
            while (i < i2) {
                int i4 = i + 1;
                i3 = bArr[i];
                if (i3 < 0) {
                    if (i3 >= -32) {
                        if (i3 >= -16) {
                            if (i4 < i2 - 2) {
                                int i5 = i4 + 1;
                                int i6 = bArr[i4];
                                if (i6 <= -65) {
                                    if ((((i6 + UMErrorCode.E_UM_BE_DEFLATE_FAILED) + (i3 << 28)) >> 30) == 0) {
                                        int i7 = i5 + 1;
                                        if (bArr[i5] <= -65) {
                                            i4 = i7 + 1;
                                            if (bArr[i7] > -65) {
                                            }
                                        }
                                    }
                                }
                                i3 = -1;
                                break;
                            }
                            i3 = C3812ja.m6099a(bArr, i4, i2);
                            break;
                        } else if (i4 < i2 - 1) {
                            int i8 = i4 + 1;
                            char c = bArr[i4];
                            if (c <= -65 && ((i3 != -32 || c >= -96) && (i3 != -19 || c < -96))) {
                                i = i8 + 1;
                                if (bArr[i8] > -65) {
                                }
                            }
                            i3 = -1;
                            break;
                        } else {
                            i3 = C3812ja.m6099a(bArr, i4, i2);
                            break;
                        }
                    } else if (i4 < i2) {
                        if (i3 >= -62) {
                            i = i4 + 1;
                            if (bArr[i4] > -65) {
                            }
                        }
                        i3 = -1;
                        break;
                    } else {
                        break;
                    }
                }
                i = i4;
            }
        }
        i3 = 0;
        return i3 == 0;
    }
}
