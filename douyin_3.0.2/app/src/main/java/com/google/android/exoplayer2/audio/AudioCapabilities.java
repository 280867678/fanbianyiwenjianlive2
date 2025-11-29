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
    public static final AudioCapabilities f13410a = new AudioCapabilities(new int[]{2}, 2);

    /* renamed from: b */
    private final int[] f13411b;

    /* renamed from: c */
    private final int f13412c;

    /* renamed from: a */
    public static AudioCapabilities m23559a(Context context) {
        return m23558a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static AudioCapabilities m23558a(Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f13410a;
        }
        return new AudioCapabilities(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    AudioCapabilities(int[] iArr, int i) {
        if (iArr != null) {
            this.f13411b = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f13411b);
        } else {
            this.f13411b = new int[0];
        }
        this.f13412c = i;
    }

    /* renamed from: a */
    public boolean m23560a(int i) {
        return Arrays.binarySearch(this.f13411b, i) >= 0;
    }

    /* renamed from: a */
    public int m23561a() {
        return this.f13412c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities bVar = (AudioCapabilities) obj;
        return Arrays.equals(this.f13411b, bVar.f13411b) && this.f13412c == bVar.f13412c;
    }

    public int hashCode() {
        return this.f13412c + (Arrays.hashCode(this.f13411b) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f13412c + ", supportedEncodings=" + Arrays.toString(this.f13411b) + "]";
    }
}
