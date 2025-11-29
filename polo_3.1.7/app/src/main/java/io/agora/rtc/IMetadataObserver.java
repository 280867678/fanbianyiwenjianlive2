package io.agora.rtc;

/* loaded from: classes2.dex */
public interface IMetadataObserver {
    public static final int UNKNOWN_METADATA = -1;
    public static final int VIDEO_METADATA = 0;

    int getMaxMetadataSize();

    void onMetadataReceived(byte[] bArr, int i2, long j);

    byte[] onReadyToSendMetadata(long j);
}
