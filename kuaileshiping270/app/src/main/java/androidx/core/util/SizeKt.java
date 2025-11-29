package androidx.core.util;

import android.util.Size;
import android.util.SizeF;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class SizeKt {
    @RequiresApi(21)
    public static final int component1(Size size) {
        C1907tw.OooO0o0(size, "<this>");
        return size.getWidth();
    }

    @RequiresApi(21)
    public static final int component2(Size size) {
        C1907tw.OooO0o0(size, "<this>");
        return size.getHeight();
    }

    @RequiresApi(21)
    public static final float component1(SizeF sizeF) {
        C1907tw.OooO0o0(sizeF, "<this>");
        return sizeF.getWidth();
    }

    @RequiresApi(21)
    public static final float component2(SizeF sizeF) {
        C1907tw.OooO0o0(sizeF, "<this>");
        return sizeF.getHeight();
    }
}
