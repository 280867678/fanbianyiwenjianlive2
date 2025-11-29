package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public interface PrimitiveSink {
    /* renamed from: putBoolean */
    PrimitiveSink mo1225putBoolean(boolean z);

    /* renamed from: putByte */
    PrimitiveSink mo1251putByte(byte b2);

    /* renamed from: putBytes */
    PrimitiveSink mo1252putBytes(ByteBuffer byteBuffer);

    /* renamed from: putBytes */
    PrimitiveSink mo1227putBytes(byte[] bArr);

    /* renamed from: putBytes */
    PrimitiveSink mo1253putBytes(byte[] bArr, int i, int i2);

    /* renamed from: putChar */
    PrimitiveSink mo1254putChar(char c);

    /* renamed from: putDouble */
    PrimitiveSink mo1230putDouble(double d);

    /* renamed from: putFloat */
    PrimitiveSink mo1231putFloat(float f);

    /* renamed from: putInt */
    PrimitiveSink mo1255putInt(int i);

    /* renamed from: putLong */
    PrimitiveSink mo1256putLong(long j);

    /* renamed from: putShort */
    PrimitiveSink mo1246putShort(short s);

    /* renamed from: putString */
    PrimitiveSink mo1257putString(CharSequence charSequence, Charset charset);

    /* renamed from: putUnencodedChars */
    PrimitiveSink mo1236putUnencodedChars(CharSequence charSequence);
}
