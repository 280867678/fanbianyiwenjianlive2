package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.AbstractC0209ag;
import java.util.Arrays;

@TargetApi(21)
/* renamed from: com.google.android.exoplayer2.audio.c */
/* loaded from: classes4.dex */
public final class C5977c {

    /* renamed from: a */
    public static final C5977c f17419a = new C5977c(new int[]{2}, 2);

    /* renamed from: b */
    private final int[] f17420b;

    /* renamed from: c */
    private final int f17421c;

    /* renamed from: a */
    public static C5977c m50925a(Context context) {
        return m50924a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static C5977c m50924a(Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f17419a;
        }
        return new C5977c(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    C5977c(int[] iArr, int i) {
        if (iArr != null) {
            this.f17420b = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f17420b);
        } else {
            this.f17420b = new int[0];
        }
        this.f17421c = i;
    }

    /* renamed from: a */
    public boolean m50926a(int i) {
        return Arrays.binarySearch(this.f17420b, i) >= 0;
    }

    /* renamed from: a */
    public int m50927a() {
        return this.f17421c;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5977c)) {
            return false;
        }
        C5977c cVar = (C5977c) obj;
        return Arrays.equals(this.f17420b, cVar.f17420b) && this.f17421c == cVar.f17421c;
    }

    public int hashCode() {
        return this.f17421c + (Arrays.hashCode(this.f17420b) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f17421c + ", supportedEncodings=" + Arrays.toString(this.f17420b) + "]";
    }
}
