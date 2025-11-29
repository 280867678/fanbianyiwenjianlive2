package androidx.core.util;

import android.util.Half;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class HalfKt {
    @RequiresApi(26)
    public static final Half toHalf(short s) {
        Half valueOf = Half.valueOf(s);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(float f) {
        Half valueOf = Half.valueOf(f);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(String str) {
        C1907tw.OooO0o0(str, "<this>");
        Half valueOf = Half.valueOf(str);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(double d) {
        Half valueOf = Half.valueOf((float) d);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }
}
