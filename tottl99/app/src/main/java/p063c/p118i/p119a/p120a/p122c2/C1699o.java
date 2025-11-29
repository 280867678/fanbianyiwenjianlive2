package p063c.p118i.p119a.p120a.p122c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.o */
/* loaded from: classes.dex */
public final class C1699o {

    /* renamed from: a */
    public static final C1699o f7513a = new C1699o(new int[]{2}, 8);

    /* renamed from: b */
    private static final C1699o f7514b = new C1699o(new int[]{2, 5, 6}, 8);

    /* renamed from: c */
    private final int[] f7515c;

    /* renamed from: d */
    private final int f7516d;

    public C1699o(int[] iArr, int i) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f7515c = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f7515c = new int[0];
        }
        this.f7516d = i;
    }

    /* renamed from: a */
    private static boolean m8148a() {
        return C2458p0.f10466a >= 17 && "Amazon".equals(C2458p0.f10468c);
    }

    /* renamed from: b */
    public static C1699o m8149b(Context context) {
        return m8150c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: c */
    static C1699o m8150c(Context context, Intent intent) {
        return (!m8148a() || Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) != 1) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f7513a : new C1699o(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : f7514b;
    }

    /* renamed from: d */
    public int mo7230d() {
        return this.f7516d;
    }

    /* renamed from: e */
    public boolean mo7231e(int i) {
        return Arrays.binarySearch(this.f7515c, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1699o)) {
            return false;
        }
        C1699o c1699o = (C1699o) obj;
        return Arrays.equals(this.f7515c, c1699o.f7515c) && this.f7516d == c1699o.f7516d;
    }

    public int hashCode() {
        return this.f7516d + (Arrays.hashCode(this.f7515c) * 31);
    }

    public String toString() {
        int i = this.f7516d;
        String arrays = Arrays.toString(this.f7515c);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", supportedEncodings=");
        sb.append(arrays);
        sb.append("]");
        return sb.toString();
    }
}
