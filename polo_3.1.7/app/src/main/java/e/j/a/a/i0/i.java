package e.j.a.a.i0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.Nullable;
import java.util.Arrays;

/* compiled from: AudioCapabilities.java */
@TargetApi(21)
/* loaded from: classes.dex */
public final class i {

    /* renamed from: c  reason: collision with root package name */
    public static final i f8976c = new i(new int[]{2}, 8);

    /* renamed from: a  reason: collision with root package name */
    public final int[] f8977a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8978b;

    public i(@Nullable int[] iArr, int i2) {
        if (iArr != null) {
            this.f8977a = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.f8977a);
        } else {
            this.f8977a = new int[0];
        }
        this.f8978b = i2;
    }

    public static i a(Context context) {
        return a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Arrays.equals(this.f8977a, iVar.f8977a) && this.f8978b == iVar.f8978b;
    }

    public int hashCode() {
        return this.f8978b + (Arrays.hashCode(this.f8977a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f8978b + ", supportedEncodings=" + Arrays.toString(this.f8977a) + "]";
    }

    @SuppressLint({"InlinedApi"})
    public static i a(@Nullable Intent intent) {
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return f8976c;
        }
        return new i(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    public boolean a(int i2) {
        return Arrays.binarySearch(this.f8977a, i2) >= 0;
    }

    public int a() {
        return this.f8978b;
    }
}
