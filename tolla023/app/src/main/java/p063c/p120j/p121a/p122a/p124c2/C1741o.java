package p063c.p120j.p121a.p122a.p124c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.o */
/* loaded from: classes.dex */
public final class C1741o {

    /* renamed from: a */
    public static final C1741o f7547a = new C1741o(new int[]{2}, 8);

    /* renamed from: b */
    private static final C1741o f7548b = new C1741o(new int[]{2, 5, 6}, 8);

    /* renamed from: c */
    private final int[] f7549c;

    /* renamed from: d */
    private final int f7550d;

    public C1741o(int[] iArr, int i) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f7549c = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f7549c = new int[0];
        }
        this.f7550d = i;
    }

    /* renamed from: a */
    private static boolean m21093a() {
        return C2500p0.f10500a >= 17 && "Amazon".equals(C2500p0.f10502c);
    }

    /* renamed from: b */
    public static C1741o m21092b(Context context) {
        return m21091c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: c */
    static C1741o m21091c(Context context, Intent intent) {
        return (!m21093a() || Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) != 1) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f7547a : new C1741o(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : f7548b;
    }

    /* renamed from: d */
    public int m21090d() {
        return this.f7550d;
    }

    /* renamed from: e */
    public boolean m21089e(int i) {
        return Arrays.binarySearch(this.f7549c, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1741o)) {
            return false;
        }
        C1741o c1741o = (C1741o) obj;
        return Arrays.equals(this.f7549c, c1741o.f7549c) && this.f7550d == c1741o.f7550d;
    }

    public int hashCode() {
        return this.f7550d + (Arrays.hashCode(this.f7549c) * 31);
    }

    public String toString() {
        int i = this.f7550d;
        String arrays = Arrays.toString(this.f7549c);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", supportedEncodings=");
        sb.append(arrays);
        sb.append("]");
        return sb.toString();
    }
}
