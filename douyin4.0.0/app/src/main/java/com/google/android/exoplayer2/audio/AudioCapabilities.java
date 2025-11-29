package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import java.util.Arrays;

@TargetApi(21)
/* renamed from: com.google.android.exoplayer2.audio.b */
/* loaded from: classes.dex */
public final class AudioCapabilities {

    /* renamed from: a */
    public static final AudioCapabilities f15436a = new AudioCapabilities(new int[]{2}, 2);

    /* renamed from: b */
    private final int[] f15437b;

    /* renamed from: c */
    private final int f15438c;

    /* renamed from: a */
    public static AudioCapabilities m26144a(Context context) {
        return m26143a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static AudioCapabilities m26143a(Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f15436a;
        }
        return new AudioCapabilities(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    AudioCapabilities(int[] iArr, int i) {
        if (iArr != null) {
            this.f15437b = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f15437b);
        } else {
            this.f15437b = new int[0];
        }
        this.f15438c = i;
    }

    /* renamed from: a */
    public boolean m26145a(int i) {
        return Arrays.binarySearch(this.f15437b, i) >= 0;
    }

    /* renamed from: a */
    public int m26146a() {
        return this.f15438c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities bVar = (AudioCapabilities) obj;
        return Arrays.equals(this.f15437b, bVar.f15437b) && this.f15438c == bVar.f15438c;
    }

    public int hashCode() {
        return this.f15438c + (Arrays.hashCode(this.f15437b) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f15438c + ", supportedEncodings=" + Arrays.toString(this.f15437b) + "]";
    }
}
