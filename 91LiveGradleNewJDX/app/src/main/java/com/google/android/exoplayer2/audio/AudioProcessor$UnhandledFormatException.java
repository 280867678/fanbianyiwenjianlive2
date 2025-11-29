package com.google.android.exoplayer2.audio;

/* loaded from: classes3.dex */
public final class AudioProcessor$UnhandledFormatException extends Exception {
    public AudioProcessor$UnhandledFormatException(int i, int i2, int i3) {
        super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
    }
}
