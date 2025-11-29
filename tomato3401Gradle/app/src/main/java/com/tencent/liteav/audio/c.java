package com.tencent.liteav.audio;

import com.tencent.liteav.basic.g.a;

/* compiled from: TXIAudioPlayListener.java */
/* loaded from: classes3.dex */
public interface c {
    void onPlayAudioInfoChanged(a aVar, a aVar2);

    void onPlayError(int i, String str);

    void onPlayJitterStateNotify(int i);

    void onPlayPcmData(byte[] bArr, long j);
}
