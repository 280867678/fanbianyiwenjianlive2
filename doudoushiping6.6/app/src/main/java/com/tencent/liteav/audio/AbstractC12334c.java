package com.tencent.liteav.audio;

import com.tencent.liteav.basic.p365g.C12454a;

/* renamed from: com.tencent.liteav.audio.c */
/* loaded from: classes5.dex */
public interface AbstractC12334c {
    void onPlayAudioInfoChanged(C12454a aVar, C12454a aVar2);

    void onPlayError(int i, String str);

    void onPlayJitterStateNotify(int i);

    void onPlayPcmData(byte[] bArr, long j);
}
