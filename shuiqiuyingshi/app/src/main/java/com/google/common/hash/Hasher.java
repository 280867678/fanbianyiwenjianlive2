package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public interface Hasher extends PrimitiveSink {
    HashCode hash();

    @Deprecated
    int hashCode();

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putBoolean */
    Hasher mo1225putBoolean(boolean z);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putByte */
    Hasher mo1251putByte(byte b2);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putBytes */
    Hasher mo1252putBytes(ByteBuffer byteBuffer);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putBytes */
    Hasher mo1227putBytes(byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putBytes */
    Hasher mo1253putBytes(byte[] bArr, int i, int i2);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putChar */
    Hasher mo1254putChar(char c);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putDouble */
    Hasher mo1230putDouble(double d);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putFloat */
    Hasher mo1231putFloat(float f);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putInt */
    Hasher mo1255putInt(int i);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putLong */
    Hasher mo1256putLong(long j);

    <T> Hasher putObject(T t, Funnel<? super T> funnel);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putShort */
    Hasher mo1246putShort(short s);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putString */
    Hasher mo1257putString(CharSequence charSequence, Charset charset);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: putUnencodedChars */
    Hasher mo1236putUnencodedChars(CharSequence charSequence);
}
