package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class TrackEncryptionBox {

    /* renamed from: a */
    public final boolean f15534a;
    @Nullable

    /* renamed from: b */
    public final String f15535b;

    /* renamed from: c */
    public final TrackOutput.CryptoData f15536c;

    /* renamed from: d */
    public final int f15537d;
    @Nullable

    /* renamed from: e */
    public final byte[] f15538e;

    public TrackEncryptionBox(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2 = true;
        Assertions.m25714a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f15534a = z;
        this.f15535b = str;
        this.f15537d = i;
        this.f15538e = bArr2;
        this.f15536c = new TrackOutput.CryptoData(m28981a(str), bArr, i2, i3);
    }

    /* renamed from: a */
    public static int m28981a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return 1;
        }
        if (c == 2 || c == 3) {
            return 2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68);
        sb.append("Unsupported protection scheme type '");
        sb.append(str);
        sb.append("'. Assuming AES-CTR crypto mode.");
        Log.m25592d("TrackEncryptionBox", sb.toString());
        return 1;
    }
}
