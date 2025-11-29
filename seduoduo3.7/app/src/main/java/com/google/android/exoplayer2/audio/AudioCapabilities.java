package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AudioCapabilities {

    /* renamed from: a */
    public static final AudioCapabilities f14552a = new AudioCapabilities(new int[]{2}, 8);

    /* renamed from: b */
    public static final AudioCapabilities f14553b = new AudioCapabilities(new int[]{2, 5, 6}, 8);

    /* renamed from: c */
    public static final int[] f14554c = {5, 6, 18, 17, 14, 7, 8};

    /* renamed from: d */
    public final int[] f14555d;

    /* renamed from: e */
    public final int f14556e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class AudioTrackWrapperV29 {
        @DoNotInline
        /* renamed from: a */
        public static int[] m29881a() {
            int[] iArr;
            ImmutableList.Builder n = ImmutableList.m18413n();
            for (int i : AudioCapabilities.f14554c) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    n.mo18319a((ImmutableList.Builder) Integer.valueOf(i));
                }
            }
            n.mo18319a((ImmutableList.Builder) 2);
            return Ints.m17128a(n.m18411a());
        }
    }

    public AudioCapabilities(@Nullable int[] iArr, int i) {
        if (iArr != null) {
            this.f14555d = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f14555d);
        } else {
            this.f14555d = new int[0];
        }
        this.f14556e = i;
    }

    /* renamed from: b */
    public static boolean m29883b() {
        return Util.f19577a >= 17 && ("Amazon".equals(Util.f19579c) || "Xiaomi".equals(Util.f19579c));
    }

    /* renamed from: c */
    public int m29882c() {
        return this.f14556e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Arrays.equals(this.f14555d, audioCapabilities.f14555d) && this.f14556e == audioCapabilities.f14556e;
    }

    public int hashCode() {
        return this.f14556e + (Arrays.hashCode(this.f14555d) * 31);
    }

    public String toString() {
        int i = this.f14556e;
        String arrays = Arrays.toString(this.f14555d);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", supportedEncodings=");
        sb.append(arrays);
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: a */
    public static AudioCapabilities m29885a(Context context) {
        return m29884a(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static AudioCapabilities m29884a(Context context, @Nullable Intent intent) {
        if (m29883b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return f14553b;
        }
        if (Util.f19577a >= 29) {
            return new AudioCapabilities(AudioTrackWrapperV29.m29881a(), 8);
        }
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f14552a;
        }
        return new AudioCapabilities(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    /* renamed from: a */
    public boolean m29886a(int i) {
        return Arrays.binarySearch(this.f14555d, i) >= 0;
    }
}
