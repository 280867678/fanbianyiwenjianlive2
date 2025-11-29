package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class oOOoOOO0 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("x", "y");

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[oO0O0Oo0.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[oO0O0Oo0.OooO0O0.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[oO0O0Oo0.OooO0O0.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[oO0O0Oo0.OooO0O0.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        oo0o0oo0.OooO0O0();
        float OooOO0o = (float) oo0o0oo0.OooOO0o();
        float OooOO0o2 = (float) oo0o0oo0.OooOO0o();
        while (oo0o0oo0.OooOOo0() != oO0O0Oo0.OooO0O0.END_ARRAY) {
            oo0o0oo0.OooOo0();
        }
        oo0o0oo0.OooO0Oo();
        return new PointF(OooOO0o * f, OooOO0o2 * f);
    }

    public static PointF OooO0O0(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        float OooOO0o = (float) oo0o0oo0.OooOO0o();
        float OooOO0o2 = (float) oo0o0oo0.OooOO0o();
        while (oo0o0oo0.OooO0oo()) {
            oo0o0oo0.OooOo0();
        }
        return new PointF(OooOO0o * f, OooOO0o2 * f);
    }

    public static PointF OooO0OO(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        oo0o0oo0.OooO0OO();
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                f2 = OooO0oO(oo0o0oo0);
            } else if (OooOOoo != 1) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                f3 = OooO0oO(oo0o0oo0);
            }
        }
        oo0o0oo0.OooO0o0();
        return new PointF(f2 * f, f3 * f);
    }

    @ColorInt
    public static int OooO0Oo(oO0O0Oo0 oo0o0oo0) throws IOException {
        oo0o0oo0.OooO0O0();
        int OooOO0o = (int) (oo0o0oo0.OooOO0o() * 255.0d);
        int OooOO0o2 = (int) (oo0o0oo0.OooOO0o() * 255.0d);
        int OooOO0o3 = (int) (oo0o0oo0.OooOO0o() * 255.0d);
        while (oo0o0oo0.OooO0oo()) {
            oo0o0oo0.OooOo0();
        }
        oo0o0oo0.OooO0Oo();
        return Color.argb(255, OooOO0o, OooOO0o2, OooOO0o3);
    }

    public static List<PointF> OooO0o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        oo0o0oo0.OooO0O0();
        while (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY) {
            oo0o0oo0.OooO0O0();
            arrayList.add(OooO0o0(oo0o0oo0, f));
            oo0o0oo0.OooO0Oo();
        }
        oo0o0oo0.OooO0Oo();
        return arrayList;
    }

    public static PointF OooO0o0(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        int i = OooO00o.OooO00o[oo0o0oo0.OooOOo0().ordinal()];
        if (i == 1) {
            return OooO0O0(oo0o0oo0, f);
        }
        if (i == 2) {
            return OooO00o(oo0o0oo0, f);
        }
        if (i == 3) {
            return OooO0OO(oo0o0oo0, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + oo0o0oo0.OooOOo0());
    }

    public static float OooO0oO(oO0O0Oo0 oo0o0oo0) throws IOException {
        oO0O0Oo0.OooO0O0 OooOOo0 = oo0o0oo0.OooOOo0();
        int i = OooO00o.OooO00o[OooOOo0.ordinal()];
        if (i == 1) {
            return (float) oo0o0oo0.OooOO0o();
        }
        if (i == 2) {
            oo0o0oo0.OooO0O0();
            float OooOO0o = (float) oo0o0oo0.OooOO0o();
            while (oo0o0oo0.OooO0oo()) {
                oo0o0oo0.OooOo0();
            }
            oo0o0oo0.OooO0Oo();
            return OooOO0o;
        }
        throw new IllegalArgumentException("Unknown value for token of type " + OooOOo0);
    }
}
