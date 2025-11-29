package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.g */
/* loaded from: classes.dex */
public final class TrackEncryptionBox {

    /* renamed from: f */
    private static final String f16743f = "TrackEncryptionBox";

    /* renamed from: a */
    public final boolean f16744a;
    @Nullable

    /* renamed from: b */
    public final String f16745b;

    /* renamed from: c */
    public final TrackOutput.C2547a f16746c;

    /* renamed from: d */
    public final int f16747d;

    /* renamed from: e */
    public final byte[] f16748e;

    public TrackEncryptionBox(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2 = true;
        Assertions.m22987a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f16744a = z;
        this.f16745b = str;
        this.f16747d = i;
        this.f16748e = bArr2;
        this.f16746c = new TrackOutput.C2547a(m25490a(str), bArr, i2, i3);
    }

    /* renamed from: a */
    private static int m25490a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 3046605) {
            if (hashCode != 3046671) {
                if (hashCode != 3049879) {
                    if (hashCode == 3049895 && str.equals(C2423C.f15148bf)) {
                        c = 1;
                    }
                } else if (str.equals(C2423C.f15146bd)) {
                    c = 0;
                }
            } else if (str.equals(C2423C.f15149bg)) {
                c = 3;
            }
        } else if (str.equals(C2423C.f15147be)) {
            c = 2;
        }
        switch (c) {
            case 0:
            case 1:
                return 1;
            case 2:
            case 3:
                return 2;
            default:
                Log.w(f16743f, "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                return 1;
        }
    }
}
