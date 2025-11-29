package p063c.p118i.p119a.p120a.p122c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.o */
/* loaded from: classes.dex */
public final class C1717o {

    /* renamed from: a */
    public static final C1717o f7519a = new C1717o(new int[]{2}, 8);

    /* renamed from: b */
    private static final C1717o f7520b = new C1717o(new int[]{2, 5, 6}, 8);

    /* renamed from: c */
    private final int[] f7521c;

    /* renamed from: d */
    private final int f7522d;

    public C1717o(int[] iArr, int i) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f7521c = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f7521c = new int[0];
        }
        this.f7522d = i;
    }

    /* renamed from: a */
    private static boolean m20086a() {
        return C2476p0.f10472a >= 17 && "Amazon".equals(C2476p0.f10474c);
    }

    /* renamed from: b */
    public static C1717o m20085b(Context context) {
        return m20084c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: c */
    static C1717o m20084c(Context context, Intent intent) {
        return (!m20086a() || Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) != 1) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f7519a : new C1717o(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : f7520b;
    }

    /* renamed from: d */
    public int m20083d() {
        return this.f7522d;
    }

    /* renamed from: e */
    public boolean m20082e(int i) {
        return Arrays.binarySearch(this.f7521c, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717o)) {
            return false;
        }
        C1717o c1717o = (C1717o) obj;
        return Arrays.equals(this.f7521c, c1717o.f7521c) && this.f7522d == c1717o.f7522d;
    }

    public int hashCode() {
        return this.f7522d + (Arrays.hashCode(this.f7521c) * 31);
    }

    public String toString() {
        int i = this.f7522d;
        String arrays = Arrays.toString(this.f7521c);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", supportedEncodings=");
        sb.append(arrays);
        sb.append("]");
        return sb.toString();
    }
}
