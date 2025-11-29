package com.tencent.liteav.muxer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.muxer.a */
/* loaded from: classes4.dex */
public interface AbstractC12830a {
    /* renamed from: a */
    int mo28237a();

    /* renamed from: a */
    void mo28236a(int i);

    /* renamed from: a */
    void mo28234a(MediaFormat mediaFormat);

    /* renamed from: a */
    void mo28233a(String str);

    /* renamed from: a */
    void mo28232a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    /* renamed from: a */
    void mo28230a(byte[] bArr, int i, int i2, long j, int i3);

    /* renamed from: b */
    int mo28229b();

    /* renamed from: b */
    void mo28228b(MediaFormat mediaFormat);

    /* renamed from: b */
    void mo28226b(byte[] bArr, int i, int i2, long j, int i3);

    /* renamed from: c */
    boolean mo28225c();

    /* renamed from: d */
    boolean mo28223d();
}
