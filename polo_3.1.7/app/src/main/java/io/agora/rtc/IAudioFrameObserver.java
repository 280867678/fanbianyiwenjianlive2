package io.agora.rtc;

/* loaded from: classes2.dex */
public interface IAudioFrameObserver {
    boolean onPlaybackFrame(byte[] bArr, int i2, int i3, int i4, int i5);

    boolean onRecordFrame(byte[] bArr, int i2, int i3, int i4, int i5);
}
