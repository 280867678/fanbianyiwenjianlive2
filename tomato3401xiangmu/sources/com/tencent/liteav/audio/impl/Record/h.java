package com.tencent.liteav.audio.impl.Record;

/* compiled from: TXIAudioPcmRecordListener.java */
/* loaded from: classes3.dex */
public interface h {
    void onAudioRecordError(int i, String str);

    void onAudioRecordPCM(byte[] bArr, int i, long j);

    void onAudioRecordStart();

    void onAudioRecordStop();
}
