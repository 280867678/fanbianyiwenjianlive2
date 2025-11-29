package com.android.p331dx.util;

import com.android.dex.util.ByteOutput;

/* renamed from: com.android.dx.util.Output */
/* loaded from: classes.dex */
public interface Output extends ByteOutput {
    /* renamed from: a */
    int mo33270a();

    /* renamed from: a */
    void mo33269a(int i);

    /* renamed from: a */
    void mo33268a(ByteArray byteArray);

    /* renamed from: b */
    int mo33267b(int i);

    /* renamed from: c */
    void mo33266c(int i);

    /* renamed from: d */
    void mo33265d(int i);

    void write(byte[] bArr);

    @Override // com.android.dex.util.ByteOutput
    void writeByte(int i);

    void writeInt(int i);

    void writeLong(long j);

    void writeShort(int i);
}
