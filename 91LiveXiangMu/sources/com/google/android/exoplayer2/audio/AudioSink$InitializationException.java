package com.google.android.exoplayer2.audio;

/* loaded from: classes3.dex */
public final class AudioSink$InitializationException extends Exception {
    public final int audioTrackState;

    public AudioSink$InitializationException(int i, int i2, int i3, int i4) {
        super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
        this.audioTrackState = i;
    }
}
