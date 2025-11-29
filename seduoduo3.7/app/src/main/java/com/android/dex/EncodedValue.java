package com.android.dex;

import com.android.dex.util.ByteArrayByteInput;
import com.android.dex.util.ByteInput;

/* loaded from: classes.dex */
public final class EncodedValue implements Comparable<EncodedValue> {

    /* renamed from: a */
    public final byte[] f9113a;

    /* renamed from: a */
    public ByteInput m35172a() {
        return new ByteArrayByteInput(this.f9113a);
    }

    public String toString() {
        return Integer.toHexString(this.f9113a[0] & 255) + "...(" + this.f9113a.length + ")";
    }

    /* renamed from: a */
    public int compareTo(EncodedValue encodedValue) {
        int min = Math.min(this.f9113a.length, encodedValue.f9113a.length);
        for (int i = 0; i < min; i++) {
            byte[] bArr = this.f9113a;
            byte b = bArr[i];
            byte[] bArr2 = encodedValue.f9113a;
            if (b != bArr2[i]) {
                return (bArr[i] & 255) - (bArr2[i] & 255);
            }
        }
        return this.f9113a.length - encodedValue.f9113a.length;
    }
}
