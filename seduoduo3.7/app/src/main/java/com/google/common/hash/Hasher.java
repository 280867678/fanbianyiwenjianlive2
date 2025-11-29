package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.nio.charset.Charset;

@Beta
/* loaded from: classes2.dex */
public interface Hasher extends PrimitiveSink {
    /* renamed from: a */
    HashCode mo17319a();

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17316a(byte b);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17315a(int i);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17314a(long j);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17313a(CharSequence charSequence);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17312a(CharSequence charSequence, Charset charset);

    /* renamed from: a */
    <T> Hasher mo17355a(T t, Funnel<? super T> funnel);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17311a(byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    Hasher mo17310a(byte[] bArr, int i, int i2);
}
