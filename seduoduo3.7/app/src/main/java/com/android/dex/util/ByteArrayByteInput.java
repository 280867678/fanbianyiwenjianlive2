package com.android.dex.util;

/* loaded from: classes.dex */
public final class ByteArrayByteInput implements ByteInput {

    /* renamed from: a */
    public final byte[] f9174a;

    /* renamed from: b */
    public int f9175b;

    public ByteArrayByteInput(byte... bArr) {
        this.f9174a = bArr;
    }

    @Override // com.android.dex.util.ByteInput
    public byte readByte() {
        byte[] bArr = this.f9174a;
        int i = this.f9175b;
        this.f9175b = i + 1;
        return bArr[i];
    }
}
