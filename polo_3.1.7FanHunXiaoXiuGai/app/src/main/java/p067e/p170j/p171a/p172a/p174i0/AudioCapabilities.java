package p067e.p170j.p171a.p172a.p174i0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.Nullable;
import java.util.Arrays;

@TargetApi(21)
/* renamed from: e.j.a.a.i0.i */
/* loaded from: classes.dex */
public final class AudioCapabilities {

    /* renamed from: c */
    public static final AudioCapabilities f13483c = new AudioCapabilities(new int[]{2}, 8);

    /* renamed from: a */
    public final int[] f13484a;

    /* renamed from: b */
    public final int f13485b;

    public AudioCapabilities(@Nullable int[] iArr, int i) {
        if (iArr != null) {
            this.f13484a = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f13484a);
        } else {
            this.f13484a = new int[0];
        }
        this.f13485b = i;
    }

    /* renamed from: a */
    public static AudioCapabilities m8672a(Context context) {
        return m8671a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities iVar = (AudioCapabilities) obj;
        return Arrays.equals(this.f13484a, iVar.f13484a) && this.f13485b == iVar.f13485b;
    }

    public int hashCode() {
        return this.f13485b + (Arrays.hashCode(this.f13484a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f13485b + ", supportedEncodings=" + Arrays.toString(this.f13484a) + "]";
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static AudioCapabilities m8671a(@Nullable Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f13483c;
        }
        return new AudioCapabilities(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    /* renamed from: a */
    public boolean m8673a(int i) {
        return Arrays.binarySearch(this.f13484a, i) >= 0;
    }

    /* renamed from: a */
    public int m8674a() {
        return this.f13485b;
    }
}
