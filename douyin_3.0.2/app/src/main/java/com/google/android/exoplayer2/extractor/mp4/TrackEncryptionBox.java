package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.g */
/* loaded from: classes.dex */
public final class TrackEncryptionBox {

    /* renamed from: f */
    private static final String f14717f = "TrackEncryptionBox";

    /* renamed from: a */
    public final boolean f14718a;
    @Nullable

    /* renamed from: b */
    public final String f14719b;

    /* renamed from: c */
    public final TrackOutput.C2185a f14720c;

    /* renamed from: d */
    public final int f14721d;

    /* renamed from: e */
    public final byte[] f14722e;

    public TrackEncryptionBox(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2 = true;
        Assertions.m20402a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f14718a = z;
        this.f14719b = str;
        this.f14721d = i;
        this.f14722e = bArr2;
        this.f14720c = new TrackOutput.C2185a(m22905a(str), bArr, i2, i3);
    }

    /* renamed from: a */
    private static int m22905a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 3046605) {
            if (hashCode != 3046671) {
                if (hashCode != 3049879) {
                    if (hashCode == 3049895 && str.equals(C2061C.f13122bf)) {
                        c = 1;
                    }
                } else if (str.equals(C2061C.f13120bd)) {
                    c = 0;
                }
            } else if (str.equals(C2061C.f13123bg)) {
                c = 3;
            }
        } else if (str.equals(C2061C.f13121be)) {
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
                Log.w(f14717f, "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                return 1;
        }
    }
}
