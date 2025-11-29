package com.tencent.liteav.audio.impl.Record;

/* renamed from: com.tencent.liteav.audio.impl.Record.h */
/* loaded from: classes5.dex */
public interface AbstractC12350h {
    void onAudioRecordError(int i, String str);

    void onAudioRecordPCM(byte[] bArr, int i, long j);

    void onAudioRecordStart();

    void onAudioRecordStop();
}
