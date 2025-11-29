package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: AudioCapabilities.java */
@TargetApi(21)
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    public static final b f4479c = new b(new int[]{2}, 2);

    /* renamed from: a  reason: collision with root package name */
    private final int[] f4480a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4481b;

    b(int[] iArr, int i) {
        if (iArr != null) {
            this.f4480a = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f4480a);
        } else {
            this.f4480a = new int[0];
        }
        this.f4481b = i;
    }

    public static b a(Context context) {
        return a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Arrays.equals(this.f4480a, bVar.f4480a) && this.f4481b == bVar.f4481b;
    }

    public int hashCode() {
        return this.f4481b + (Arrays.hashCode(this.f4480a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f4481b + ", supportedEncodings=" + Arrays.toString(this.f4480a) + "]";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InlinedApi"})
    public static b a(Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f4479c;
        }
        return new b(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    public boolean a(int i) {
        return Arrays.binarySearch(this.f4480a, i) >= 0;
    }

    public int a() {
        return this.f4481b;
    }
}
